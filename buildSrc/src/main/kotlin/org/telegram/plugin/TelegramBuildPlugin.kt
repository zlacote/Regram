package org.telegram.plugin

import com.android.build.api.artifact.SingleArtifact
import com.android.build.api.variant.AndroidComponentsExtension
import com.android.build.api.variant.ApplicationVariant
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.register
import org.telegram.tasks.GenerateLottieMetadataAssetFileTask
import org.telegram.tasks.GenerateStringResourceIdsAssetTask
import org.telegram.tasks.TelegramStringsTask
import org.telegram.tasks.localization.GenerateLocalizationUtilsJavaTask

class TelegramBuildPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val androidComponents =
            project.extensions.findByType(AndroidComponentsExtension::class.java)
                ?: error("Apply com.android.application/library before org.telegram.build-plugin")

        androidComponents.onVariants { variant ->
            val suffix = variant.name.replaceFirstChar { it.uppercase() }

            val task = project.tasks.register<GenerateLocalizationUtilsJavaTask>(
                "generate${suffix}LocalizationUtilsJava"
            ) {
                localizationFiles.from(
                    project.fileTree("src/main/res") {
                        include("values-*/strings.xml")
                        include("values-*/extera.xml")
                    }
                )

                javaOutputDir.set(
                    project.layout.buildDirectory.dir(
                        "generated/generateLocalizationUtilsJava/${variant.name}"
                    )
                )
            }

            variant.sources.java?.addGeneratedSourceDirectory(
                task,
                GenerateLocalizationUtilsJavaTask::javaOutputDir
            )

            // [Regram] TMessagesProj is the application itself, so the assets that
            // TelegramBuildAppPlugin makes for upstream's app modules are made here.
            val strings = project.tasks.register<TelegramStringsTask>("generate${suffix}TelegramStrings") {
                stringsXml.from(project.fileTree("src/main/res/values") { include("strings.xml") })
                keptStringsXml.from(project.fileTree("src/main/res/values") { include("extera.xml") })
                localizationFiles.from(project.fileTree("src/main/res") { include("values-*/strings.xml") })
                keptLocalizationFiles.from(project.fileTree("src/main/res") { include("values-*/extera.xml") })
                stringsOutputDir.set(project.layout.buildDirectory.dir("generated/telegramStrings/${variant.name}/res"))
                assetsOutputDir.set(project.layout.buildDirectory.dir("generated/telegramStrings/${variant.name}/assets"))
                stableIdsFile.set(project.layout.buildDirectory.file("generated/telegramStrings/${variant.name}/stable-ids.txt"))
                resourcePackageName.set((variant as ApplicationVariant).applicationId)
            }
            variant.sources.assets?.addGeneratedSourceDirectory(strings, TelegramStringsTask::assetsOutputDir)

            val ids = project.tasks.register<GenerateStringResourceIdsAssetTask>("generate${suffix}StringResourceIdsAsset") {
                runtimeSymbolList.set(variant.artifacts.get(SingleArtifact.RUNTIME_SYMBOL_LIST))
                outputDir.set(project.layout.buildDirectory.dir("generated/stringResourceIds/${variant.name}/assets"))
            }
            variant.sources.assets?.addGeneratedSourceDirectory(ids, GenerateStringResourceIdsAssetTask::outputDir)

            val lottie = project.tasks.register<GenerateLottieMetadataAssetFileTask>("generate${suffix}LottieMeta") {
                runtimeSymbolList.set(variant.artifacts.get(SingleArtifact.RUNTIME_SYMBOL_LIST))
                rawResourceDirs.from(project.fileTree("src/main") { include("res*/raw*/*.json") })
            }
            variant.sources.assets?.addGeneratedSourceDirectory(lottie, GenerateLottieMetadataAssetFileTask::outputDir)
        }
    }
}