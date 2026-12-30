package com.regram.messenger;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Renames the app in localized strings, cloud ones included. Only the strings that talk about
 * this application are listed: the service (account, Premium, Stars, servers, Support) stays Telegram.
 */
public final class Branding {

    private static final Set<String> APP_KEYS = new HashSet<>(Arrays.asList(
            "AppName",
            "AppNameBeta",
            "NoChats",
            "ContactsPermissionAlert",
            "NotificationsPermissionAlertSubtitle",
            "ImportImportingInfo",
            "EmojiSuggestionsInfo",
            "CreateNewThemeAlert",
            "ProfilePopupNotificationInfo",
            "NotificationsServiceConnectionInfo",
            "TelegramVersion",
            "UseProxySponsorInfo",
            "LowDiskSpaceMessage",
            "ClearingCacheDescription",
            "QRCodePermissionNoCameraWithHint",
            "AppUpdate",
            "AppUpdateBeta",
            "LocalDatabaseInfo",
            "ChangePasscodeInfo",
            "EnterYourPasscodeInfo",
            "EnterYourTelegramPasscode",
            "ScreenCaptureAlert",
            "LiveLocationPausedText",
            "StorageUsageTelegram",
            "StorageUsageTelegramLess",
            "IncomingCallsSystemSettingDescription",
            "UnsupportedMedia2",
            "UpdateTelegram",
            "UpdateAppAlert",
            "PermissionStorageWithHint",
            "PermissionNoAudioWithHint",
            "PermissionNoBluetoothWithHint",
            "PermissionNoAudioVideoWithHint",
            "PermissionNoCameraWithHint",
            "PermissionNoCameraMicVideo",
            "PermissionNoLocation",
            "PermissionNoLocationStory",
            "PermissionNoLocationFriends",
            "PermissionNoLocationNavigation",
            "PermissionNoContactsSharing",
            "PermissionNoContactsSaving",
            "PermissionNoStorageAvatar",
            "PermissionNoAudioStorageStory",
            "PermissionDrawAboveOtherApps",
            "PermissionDrawAboveOtherAppsGroupCall",
            "PermissionXiaomiLockscreen",
            "PermissionFSILockscreen",
            "PermissionBackgroundLocation",
            "AllowReadCall",
            "AllowReadCallAndLog",
            "AllowReadCallLog",
            "AllowFillNumber",
            "ClearTelegramCache",
            "TelegramCacheSize",
            "LocalDatabaseSize",
            "Page1Title",
            "Page2Message",
            "Page3Message",
            "Page4Message",
            "Page5Message",
            "Page6Message",
            "VoipNeedMicPermissionWithHint",
            "VoipNeedMicCameraPermissionWithHint",
            "VoipNeedCameraPermission",
            "MigrateOldFolderDescription",
            "AllowBackgroundActivityInfo",
            "AllowBackgroundActivityInfoOneUIBelowS",
            "AllowBackgroundActivityInfoOneUIAboveS",
            "DownloadedFilesMessage",
            "CreatePasscodeInfoPIN",
            "CreatePasscodeInfoPassword",
            "SdCardAlert",
            "SdCardErrorDescription",
            "StoryUnsupported",
            "NotificationHiddenName",
            "NotificationHiddenChatName",
            "SecretChatName",
            "UnlockToUse",
            "AppLocked",
            "OpenInTelegramBrowser",
            "BrowserSettingsCustomTabs",
            "BrowserSettingsNoCustomTabsInfo",
            "BrowserSettingsEnableInfo",
            "BrowserSettingsCookiesInfo",
            "BrowserExternalRestricted",
            "BotLocationPermissionRequestDeniedApp",
            "GiftOnchainErrorUnsupported",
            "UnsupportedBlockMessage",
            "UnsupportedMessageMessage",
            "RoundVideoCompositionInfo",
            "AgeVerificationNeedCameraPermission",
            "SimBindPermissionText",
            "SimLoginPermission"
    ));

    private Branding() {
    }

    public static String apply(String key, String value) {
        if (value == null || key == null || !APP_KEYS.contains(key) || value.indexOf("Telegram") < 0) {
            return value;
        }
        return value.replace("Telegram", "Regram");
    }
}
