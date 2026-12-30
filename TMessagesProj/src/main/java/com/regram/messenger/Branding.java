package com.regram.messenger;

import android.util.SparseBooleanArray;

import org.telegram.messenger.R;

/**
 * Renames the app in localized strings, cloud ones included. Only the strings that talk about
 * this application are listed: the service (account, Premium, Stars, servers, Support) stays Telegram.
 */
public final class Branding {

    private static final SparseBooleanArray APP_STRINGS = new SparseBooleanArray();

    static {
        for (int id : new int[]{
                R.string.AppName,
                R.string.AppNameBeta,
                R.string.NoChats,
                R.string.ContactsPermissionAlert,
                R.string.NotificationsPermissionAlertSubtitle,
                R.string.ImportImportingInfo,
                R.string.EmojiSuggestionsInfo,
                R.string.CreateNewThemeAlert,
                R.string.ProfilePopupNotificationInfo,
                R.string.NotificationsServiceConnectionInfo,
                R.string.TelegramVersion,
                R.string.UseProxySponsorInfo,
                R.string.LowDiskSpaceMessage,
                R.string.ClearingCacheDescription,
                R.string.QRCodePermissionNoCameraWithHint,
                R.string.AppUpdate,
                R.string.AppUpdateBeta,
                R.string.LocalDatabaseInfo,
                R.string.ChangePasscodeInfo,
                R.string.EnterYourPasscodeInfo,
                R.string.EnterYourTelegramPasscode,
                R.string.ScreenCaptureAlert,
                R.string.LiveLocationPausedText,
                R.string.StorageUsageTelegram,
                R.string.StorageUsageTelegramLess,
                R.string.IncomingCallsSystemSettingDescription,
                R.string.UnsupportedMedia2,
                R.string.UpdateTelegram,
                R.string.UpdateAppAlert,
                R.string.PermissionStorageWithHint,
                R.string.PermissionNoAudioWithHint,
                R.string.PermissionNoBluetoothWithHint,
                R.string.PermissionNoAudioVideoWithHint,
                R.string.PermissionNoCameraWithHint,
                R.string.PermissionNoCameraMicVideo,
                R.string.PermissionNoLocation,
                R.string.PermissionNoLocationStory,
                R.string.PermissionNoLocationFriends,
                R.string.PermissionNoLocationNavigation,
                R.string.PermissionNoContactsSharing,
                R.string.PermissionNoContactsSaving,
                R.string.PermissionNoStorageAvatar,
                R.string.PermissionNoAudioStorageStory,
                R.string.PermissionDrawAboveOtherApps,
                R.string.PermissionDrawAboveOtherAppsGroupCall,
                R.string.PermissionXiaomiLockscreen,
                R.string.PermissionFSILockscreen,
                R.string.PermissionBackgroundLocation,
                R.string.AllowReadCall,
                R.string.AllowReadCallAndLog,
                R.string.AllowReadCallLog,
                R.string.AllowFillNumber,
                R.string.ClearTelegramCache,
                R.string.TelegramCacheSize,
                R.string.LocalDatabaseSize,
                R.string.Page1Title,
                R.string.Page2Message,
                R.string.Page3Message,
                R.string.Page4Message,
                R.string.Page5Message,
                R.string.Page6Message,
                R.string.VoipNeedMicPermissionWithHint,
                R.string.VoipNeedMicCameraPermissionWithHint,
                R.string.VoipNeedCameraPermission,
                R.string.MigrateOldFolderDescription,
                R.string.AllowBackgroundActivityInfo,
                R.string.AllowBackgroundActivityInfoOneUIBelowS,
                R.string.AllowBackgroundActivityInfoOneUIAboveS,
                R.string.DownloadedFilesMessage,
                R.string.CreatePasscodeInfoPIN,
                R.string.CreatePasscodeInfoPassword,
                R.string.SdCardAlert,
                R.string.SdCardErrorDescription,
                R.string.StoryUnsupported,
                R.string.NotificationHiddenName,
                R.string.NotificationHiddenChatName,
                R.string.SecretChatName,
                R.string.UnlockToUse,
                R.string.AppLocked,
                R.string.OpenInTelegramBrowser,
                R.string.BrowserSettingsCustomTabs,
                R.string.BrowserSettingsNoCustomTabsInfo,
                R.string.BrowserSettingsEnableInfo,
                R.string.BrowserSettingsCookiesInfo,
                R.string.BrowserExternalRestricted,
                R.string.BotLocationPermissionRequestDeniedApp,
                R.string.GiftOnchainErrorUnsupported,
                R.string.UnsupportedBlockMessage,
                R.string.UnsupportedMessageMessage,
                R.string.RoundVideoCompositionInfo,
                R.string.AgeVerificationNeedCameraPermission,
                R.string.SimBindPermissionText,
                R.string.SimLoginPermission,
        }) {
            APP_STRINGS.put(id, true);
        }
    }

    private Branding() {
    }

    public static String apply(int stringRes, String value) {
        if (value == null || stringRes == 0 || !APP_STRINGS.get(stringRes) || value.indexOf("Telegram") < 0) {
            return value;
        }
        return value.replace("Telegram", "Regram");
    }
}
