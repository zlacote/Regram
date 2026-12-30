package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.AndroidUtilities.lerp;
import static org.telegram.messenger.LocaleController.getString;

import org.telegram.messenger.FileLog;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.math.MathUtils;
import androidx.core.view.WindowInsetsCompat;

import com.exteragram.messenger.ExteraConfig;
import com.exteragram.messenger.config.BottomNavigationBar;
import com.exteragram.messenger.feed.FeedController;
import com.exteragram.messenger.feed.ui.FeedActivity;
import com.exteragram.messenger.feed.ui.FeedChannelsActivity;
import com.exteragram.messenger.drawer.MainMenuItem;
import com.exteragram.messenger.utils.chats.ChatUtils;
import com.exteragram.messenger.drawer.MainMenuHelper;
import com.exteragram.messenger.utils.ui.AccountsUiHelper;
import com.exteragram.messenger.utils.ui.tabs.MainTabsUiHelper;
import com.exteragram.messenger.utils.ui.tabs.TabsVisibilityAnimator;

import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
<<<<<<< HEAD
import org.telegram.messenger.BuildVars;
||||||| 21f7d109
import org.telegram.messenger.BuildConfig;
=======
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
import org.telegram.messenger.ContactsController;
<<<<<<< HEAD
||||||| 21f7d109
import org.telegram.messenger.DialogObject;
=======
import org.telegram.messenger.BuildConfig;
import org.telegram.messenger.DialogObject;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
<<<<<<< HEAD
import org.telegram.tgnet.ConnectionsManager;
||||||| 21f7d109
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
=======
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.EdgeToEdgeSupportMode;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.HintsController;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.ProxyDrawable;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.BlurredBackgroundWithFadeDrawable;
import org.telegram.ui.Components.blur3.RenderNodeWithHash;
import org.telegram.ui.Components.blur3.capture.IBlur3Hash;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl;
import org.telegram.utils.glass.GlassEngine;
import org.telegram.utils.glass.GlassSettings;
import org.telegram.utils.glass.source.GlassSourceColor;
import org.telegram.utils.glass.source.GlassSourceRenderNode;
import org.telegram.ui.Components.chat.ViewPositionWatcher;
import org.telegram.ui.Components.glass.GlassTabView;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Wallet.WalletActivity;

import java.util.ArrayList;
import java.util.HashSet;

import me.vkryl.android.animator.FactorAnimator;

public class MainTabsActivity extends ViewPagerActivity implements NotificationCenter.NotificationCenterDelegate, FactorAnimator.Target {

<<<<<<< HEAD
    private static final String ARG_DRAWER_ACCOUNT_PREVIEW = "drawer_account_preview";

    public int getTabsCount() {
        int count = 3;
        if (hasContactsOrFeedTab()) {
            count++;
        }
        return count;
    }

    private boolean isFeedTabEnabled() {
        return ExteraConfig.getShowFeedTab();
    }

    private boolean hasContactsOrFeedTab() {
        return getUserConfig().showContactsTab || isFeedTabEnabled();
    }

    private int getPositionChats() {
        return 0;
    }

    private int getPositionContacts() {
        return 1;
    }

    private int getPositionCallsOrSettings() {
        return hasContactsOrFeedTab() ? 2 : 1;
    }

    private int getPositionProfile() {
        return hasContactsOrFeedTab() ? 3 : 2;
    }
||||||| 21f7d109
    public static final int TABS_COUNT = 4;
    private static final int POSITION_CHATS = 0;
    private static final int POSITION_CONTACTS = 1;
    private static final int POSITION_CALLS_OR_SETTINGS = 2;
    private static final int POSITION_PROFILE = 3;
=======
    public static final int TABS_COUNT = 4;
    /**
     * The first two pages follow the news_feed app config: News, Chats when it lets this user have News; Chats, Contacts
     * when it doesn't. The app starts at Chats either way ({@link #getStartPosition}).
     */
    private int positionChats() {
        return newsTabShown ? 1 : 0;
    }
    private int positionNewsOrContacts() {
        return newsTabShown ? 0 : 1;
    }
    /** Settings, or Calls when the user asked for that tab; with News there is no Calls tab. */
    private static final int POSITION_CALLS_OR_SETTINGS = 2;
    private static final int POSITION_PROFILE = 3;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

    private static final int INDEX_CHATS = 0;
<<<<<<< HEAD
    private static final int INDEX_CONTACTS = 1;
    private static final int INDEX_SETTINGS = 2;
    private static final int INDEX_CALLS = 3;
    private static final int INDEX_PROFILE = 4;
    private static final int INDEX_FEED = 5;
||||||| 21f7d109
    private static final int INDEX_CONTACTS = 1;
    private static final int INDEX_SETTINGS = 2;
    private static final int INDEX_CALLS = 3;
    private static final int INDEX_PROFILE = 4;
=======
    private static final int INDEX_NEWS = 1;
    private static final int INDEX_CONTACTS = 2;
    private static final int INDEX_SETTINGS = 3;
    private static final int INDEX_CALLS = 4;
    private static final int INDEX_PROFILE = 5;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

<<<<<<< HEAD
    private int indexToPosition(int index) {
        if (index == INDEX_CHATS) return getPositionChats();
        if (index == INDEX_CONTACTS || index == INDEX_FEED) return getPositionContacts();
        if (index == INDEX_SETTINGS || index == INDEX_CALLS) return getPositionCallsOrSettings();
        if (index == INDEX_PROFILE) return getPositionProfile();
        return 0;
||||||| 21f7d109
    private static int indexToPosition(int index) {
        return index > 2 ? index - 1 : index;
=======
    /** The tabs left to right: News before Chats, Contacts after it (only one of the two is shown). */
    private static final int[] TABS_ORDER = {INDEX_NEWS, INDEX_CHATS, INDEX_CONTACTS, INDEX_SETTINGS, INDEX_CALLS, INDEX_PROFILE};

    private int indexToPosition(int index) {
        switch (index) {
            case INDEX_CHATS: return positionChats();
            case INDEX_NEWS:
            case INDEX_CONTACTS: return positionNewsOrContacts();
            case INDEX_SETTINGS:
            case INDEX_CALLS: return POSITION_CALLS_OR_SETTINGS;
            default: return POSITION_PROFILE;
        }
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    }

    /**
     * What the first two pages and the page at {@link #POSITION_CALLS_OR_SETTINGS} are now. Known from the constructor on:
     * {@link #prepareDialogsActivity} places Chats before the fragment is created.
     */
    private boolean newsTabShown, callsTabShown;
    /** A News change came while the pager moved: it is applied at the scroll's end. */
    private boolean optionalTabsPending;
    /** Pages of a kind that is no longer theirs: each is dropped once the pager rests on another page, see {@link #checkReplacedFragments}. */
    private final boolean[] replaceFragmentAtPosition = new boolean[TABS_COUNT];

    private static final int ANIMATOR_ID_TABS_VISIBLE = 0;
    private final TabsVisibilityAnimator animatorTabsVisible = new TabsVisibilityAnimator(ANIMATOR_ID_TABS_VISIBLE, this, true, true);


    private IUpdateLayout updateLayout;

    private UpdateLayoutWrapper updateLayoutWrapper;
    private FrameLayout tabsViewWrapper;
    private MainTabsLayout tabsView;
    private BlurredBackgroundDrawable tabsViewBackground;
    private View fadeView;
    private ViewPositionWatcher viewPositionWatcher;

    private ProxyDrawable proxyDrawable;
    private ActionBarMenuSubItem proxyMenuSubItem;
    private int currentConnectionState;

    public MainTabsActivity() {
        this(null);
    }

    public MainTabsActivity(@Nullable Bundle args) {
        super();
        arguments = args;
        initBlurSources();
    }

    private void initBlurSources() {
        iBlur3SourceColor = new GlassSourceColor();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            iBlur3SourceTabGlass = createTabSource(false);
            iBlur3SourceTabFrosted = createTabSource(true);
        } else {
            iBlur3SourceTabGlass = null;
            iBlur3SourceTabFrosted = null;
        }

<<<<<<< HEAD
||||||| 21f7d109
        iBlur3SourceColor = new GlassSourceColor();

=======
        iBlur3SourceColor = new GlassSourceColor();

        // the pages are made by these two, and checkOptionalTabs() keeps them, the tabs and the pages together
        newsTabShown = getMessagesController().newsFeedAllowed();
        callsTabShown = getMessagesController().callsTabShown();

>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        Bulletin.Delegate delegate = new Bulletin.Delegate() {
            @Override
            public int getBottomOffset(int tag) {
                int tabsOffset = isBottomTabsEnabled() ? Math.round(dp(MainTabsUiHelper.getTabsFabOffsetDp()) * animatorTabsVisible.getFloatValue()) : 0;
                return navigationBarHeight + tabsOffset;
            }

            @Override
            public boolean bottomOffsetAnimated() {
                return !BottomNavigationBar.floating();
            }
        };

        Bulletin.addDelegate(this, delegate);
        Bulletin.addDelegate(contentView, delegate);
    }

    /** The pages under the tabs: an intermediate node over one or two of them, their glass or their frosted glass. */
    @RequiresApi(api = Build.VERSION_CODES.S)
    private GlassSourceRenderNode createTabSource(boolean frosted) {
        final GlassSourceRenderNode source = new GlassSourceRenderNode(iBlur3SourceColor);
        source.setupRenderer(new RenderNodeWithHash.Renderer() {
            @Override
            public void renderNodeCalculateHash(IBlur3Hash hash) {
                hash.add(getThemedColor(Theme.key_windowBackgroundWhite));
                hash.add(SharedConfig.chatBlurEnabled());

                for (int a = 0, N = fragmentsArr.size(); a < N; a++) {
                    final FragmentState state = fragmentsArr.valueAt(a);
                    final BaseFragment fragment = state.fragment;
                    if (fragment.fragmentView == null) {
                        continue;
                    }
                    if (!ViewPositionWatcher.computeRectInParent(fragment.fragmentView, contentView, fragmentPosition)) {
                        continue;
                    }
                    if (fragmentPosition.right <= 0 || fragmentPosition.left >= fragmentView.getMeasuredWidth()) {
                        continue;
                    }

                    if (fragment instanceof TabFragmentDelegate) {
                        TabFragmentDelegate delegate = (TabFragmentDelegate) fragment;
                        final GlassSourceRenderNode pageSource = frosted ? delegate.getFrostedGlassSource() : delegate.getGlassSource();
                        if (pageSource != null) {
                            hash.addF(fragmentPosition.left);
                            hash.addF(fragmentPosition.top);
                            hash.add(fragment.getClassGuid());
                        }
                    }
                }
            }

            @Override
            public void renderNodeUpdateDisplayList(Canvas canvas) {
                final int width = fragmentView.getMeasuredWidth();
                final int height = fragmentView.getMeasuredHeight();

                canvas.drawColor(getThemedColor(Theme.key_windowBackgroundWhite));

                for (int a = 0, N = fragmentsArr.size(); a < N; a++) {
                    final FragmentState state = fragmentsArr.valueAt(a);
                    final BaseFragment fragment = state.fragment;
                    if (fragment.fragmentView == null) {
                        continue;
                    }
                    if (!ViewPositionWatcher.computeRectInParent(fragment.fragmentView, contentView, fragmentPosition)) {
                        continue;
                    }
                    if (fragmentPosition.right <= 0 || fragmentPosition.left >= fragmentView.getMeasuredWidth()) {
                        continue;
                    }

                    if (fragment instanceof TabFragmentDelegate) {
                        TabFragmentDelegate delegate = (TabFragmentDelegate) fragment;
                        final GlassSourceRenderNode pageSource = frosted ? delegate.getFrostedGlassSource() : delegate.getGlassSource();
                        if (pageSource != null) {
                            canvas.save();
                            canvas.translate(fragmentPosition.left, fragmentPosition.top);
                            pageSource.draw(canvas, 0, 0, width, height);
                            canvas.restore();
                        }
                    }
                }
            }
        });
        return source;
    }

    @Override
    protected FrameLayout createContentView(Context context) {
        return new FrameLayout(context) {
            @Override
            protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
                super.onLayout(changed, left, top, right, bottom);
                checkUi_tabsPosition();
                checkUi_fadeView();
                blur3_updateFragmentsGlass();
            }

            @Override
            protected void dispatchDraw(@NonNull Canvas canvas) {
                final int color = getEstBackgroundColor();
                if (insetLeft != 0) {
                    canvas.drawRect(0, 0, insetLeft, getHeight(), Theme.fillingPaint(color));
                }
                if (insetRight != 0) {
                    canvas.drawRect(getWidth() - insetRight, 0, getWidth(), getHeight(), Theme.fillingPaint(color));
                }

                super.dispatchDraw(canvas);
                blur3_invalidateBlur();
                blur3_updateFadeColors();
            }
        };
    }

    private int getEstBackgroundColor() {
        return ColorUtils.blendARGB(
                getThemedColor(Theme.key_windowBackgroundGray),
                getThemedColor(Theme.key_windowBackgroundWhite),
                viewPager != null ? viewPager.getPositionVisibility(positionChats()) : 1);
    }

    /** The fade over the content behind the tabs; a menu's item lifted out of the content passes under it too. */
    private static class FadeView extends View implements ItemOptions.ScrimOverlay {
        FadeView(Context context) {
            super(context);
        }
    }

    private boolean tabletLayout;
    public void updateLayout() {
//        if (tabletLayout == AndroidUtilities.isTablet()) return;
//        tabletLayout = AndroidUtilities.isTablet();
//
//        final boolean isUpdateLayoutVisible = updateLayoutWrapper.isUpdateLayoutVisible();
//        final int updateLayoutHeight = isUpdateLayoutVisible ? dp(UpdateLayoutWrapper.HEIGHT) : 0;
//        int bottomMargin = isUpdateLayoutVisible ? (navigationBarHeight + updateLayoutHeight) : 0;
//        if (tabletLayout) {
//            bottomMargin = Math.max(bottomMargin, navigationBarHeight + dp(DialogsActivity.MAIN_TABS_HEIGHT_WITH_MARGINS));
//        }
//        final FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.FILL);
//        if (tabletLayout) {
//            lp.leftMargin = dp(6);
//            lp.rightMargin = dp(6);
//            lp.topMargin = dp(6);
//        }
//        lp.bottomMargin = bottomMargin;
//
//        viewPager.setLayoutParams(lp);
//        viewPager.setTabletLayout(tabletLayout);
//        checkUi_fadeView();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        updateLayout();
    }

    @Override
    public void onResume() {
        super.onResume();
        blur3_updateColors();
        checkUi_tabsPosition();
        checkUi_fadeView();
        checkContactsTabBadge();
        checkUnreadCount(true);
        checkOptionalTabs();
        checkReplacedFragments(false);

        showAccountChangeHint();
        updateProxyButton(false, false);
    }

    @Override
    public void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment instanceof TabFragmentDelegate t) {
            t.onParentBecomeFullyVisible();
        }
    }

    private void checkContactsTabBadge() {
        if (tabsView == null || tabs[INDEX_CONTACTS] == null) {
            return;
        }
        if (newsTabShown) {
            tabs[INDEX_CONTACTS].setCounter(null, true, false);
            return;
        }
        final boolean hasPermission = ContactsController.hasContactsPermission();
        if (hasPermission) {
            MessagesController.getGlobalNotificationsSettings().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (UserConfig.getInstance(currentAccount).syncContacts && !hasPermission && MessagesController.getGlobalNotificationsSettings().getBoolean("askAboutContacts2", true)) {
            tabs[INDEX_CONTACTS].setCounter("!", true, true);
        } else {
            tabs[INDEX_CONTACTS].setCounter(null, true, true);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (accountSwitchHint != null) {
            accountSwitchHint.hide();
        }
    }

    @Override
    public View createView(Context context) {
        // fix official memory leak

        // contentView may reinitialize so
        // old instance may stay in delegates

        if (contentView != null) {
            Bulletin.removeDelegate(contentView);
        }
        super.createView(context);
        tabletLayout = false;

        tabsView = new MainTabsLayout(context, resourceProvider);
        tabsView.setClipChildren(false);
        MainTabsUiHelper.applyTabsLayoutStyle(tabsView);

<<<<<<< HEAD
        tabs = new GlassTabView[6];
        tabs[INDEX_CHATS] = GlassTabView.createMainNavigationTab(context, resourceProvider, GlassTabView.TabAnimation.CHATS, R.string.MainTabsChats);
        tabs[INDEX_CHATS].setOnLongClickListener(v -> {
            int position = indexToPosition(INDEX_CHATS);
            if (viewPager.getCurrentPosition() != position) {
                selectTab(position, true);
                viewPager.scrollToPosition(position);
            }

            if (dialogsActivity == null || dialogsActivity.hasRightFragment()) {
                return false;
            }
            var filters = getMessagesController().getDialogFilters();
            var hasArchivedChats = ChatUtils.getInstance(currentAccount).hasArchivedChats();
            if (filters != null && filters.size() > 1 || hasArchivedChats) {
                return showFiltersMenu(v, filters, hasArchivedChats);
            }
            return false;
        });
        tabs[INDEX_CONTACTS] = GlassTabView.createMainNavigationTab(context, resourceProvider, GlassTabView.TabAnimation.CONTACTS, R.string.MainTabsContacts);
        tabs[INDEX_CONTACTS].setOnLongClickListener(v -> {
            ItemOptions.makeOptions(this, v)
                    .add(R.drawable.msg_contact_add, getString(R.string.NewContact), () -> {
                        new NewContactBottomSheet(this, getContext()).show();
                    })
                    .add(R.drawable.msg_calls, getString(R.string.VoipChatRecentCalls), () -> {
                        Bundle args = new Bundle();
                        args.putBoolean("needFinishFragment", false);
                        presentFragment(new CallLogActivity(args));
                    })
                    .add(R.drawable.msg_archive_hide, getString(R.string.HideContactsTab), () -> {
                        getUserConfig().setShowContactsTab(null, false);
                    })
                    .setGravity(Gravity.CENTER_HORIZONTAL)
                    .translate(0, -dp(4))
                    .setScrimViewBackground(MainTabsUiHelper.createMainTabsScrimBackground(resourceProvider, false))
                    .setDismissOnMoveOutside(true)
                    .show();
            return true;
        });
        tabs[INDEX_SETTINGS] = GlassTabView.createMainNavigationTab(context, resourceProvider, GlassTabView.TabAnimation.SETTINGS, R.string.Settings);
        tabs[INDEX_SETTINGS].setOnLongClickListener(v -> {
            openSettingsTabOptions(v);
            return true;
        });
        tabs[INDEX_CALLS] = GlassTabView.createMainNavigationTab(context, resourceProvider, GlassTabView.TabAnimation.CALLS, R.string.MainTabsCalls);
        tabs[INDEX_PROFILE] = GlassTabView.createMainNavigationAvatar(context, resourceProvider, currentAccount, R.string.MainTabsProfile);
||||||| 21f7d109
        tabs = new GlassTabView[5];
        tabs[INDEX_CHATS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CHATS, R.string.MainTabsChats);
        tabs[INDEX_CONTACTS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CONTACTS, R.string.MainTabsContacts);
        tabs[INDEX_SETTINGS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.SETTINGS, R.string.Settings);
        tabs[INDEX_CALLS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CALLS, R.string.MainTabsCalls);
        tabs[INDEX_PROFILE] = GlassTabView.createAvatar(context, resourceProvider, currentAccount, R.string.MainTabsProfile);
        tabs[INDEX_CHATS].setOnLongClickListener(this::openFoldersSelector);
        tabs[INDEX_CONTACTS].setOnLongClickListener(this::openContactsSelector);
=======
        tabs = new GlassTabView[INDEX_PROFILE + 1];
        tabs[INDEX_CHATS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CHATS, R.string.MainTabsChats);
        tabs[INDEX_NEWS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.NEWS, R.string.NewsTitle);
        tabs[INDEX_CONTACTS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CONTACTS, R.string.MainTabsContacts);
        tabs[INDEX_SETTINGS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.SETTINGS, R.string.Settings);
        tabs[INDEX_CALLS] = GlassTabView.createMainTab(context, resourceProvider, GlassTabView.TabAnimation.CALLS, R.string.MainTabsCalls);
        tabs[INDEX_PROFILE] = GlassTabView.createAvatar(context, resourceProvider, currentAccount, R.string.MainTabsProfile);
        tabs[INDEX_CHATS].setOnLongClickListener(this::openFoldersSelector);
        tabs[INDEX_NEWS].setOnLongClickListener(this::openNewsSettings);
        tabs[INDEX_CONTACTS].setOnLongClickListener(this::openContactsSelector);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        tabs[INDEX_CALLS].setOnLongClickListener(this::openCallsSelector);
        tabs[INDEX_PROFILE].setOnLongClickListener(this::openAccountSelector);
        tabs[INDEX_FEED] = GlassTabView.createMainNavigationTab(context, resourceProvider, GlassTabView.TabAnimation.FEED, R.string.Feed);
        tabs[INDEX_FEED].setOnLongClickListener(v -> {
            ItemOptions.makeOptions(this, v)
                    .add(R.drawable.msg_archive_hide, getString(R.string.HideFeedTab), () -> {
                        ExteraConfig.setShowFeedTab(false);
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.feedTabVisibleToggled);
                    })
                    .add(R.drawable.msg_markread, getString(R.string.MarkAllAsRead), () -> {
                        final FragmentState feedState = fragmentsArr.get(getPositionContacts());
                        if (feedState != null && feedState.fragment instanceof FeedActivity) {
                            ((FeedActivity) feedState.fragment).markAllRead();
                        } else {
                            FeedController.getInstance(currentAccount).markAllRead();
                        }
                        checkUnreadCount(true);
                    })
                    .add(R.drawable.msg_settings, getString(R.string.FeedSettings), () -> presentFragment(new FeedChannelsActivity()))
                    .setGravity(Gravity.CENTER_HORIZONTAL)
                    .translate(0, -dp(4))
                    .setScrimViewBackground(MainTabsUiHelper.createMainTabsScrimBackground(resourceProvider, false))
                    .setDismissOnMoveOutside(true)
                    .show();
            return true;
        });

        tabsView.addTabToIgnoreClick(tabs[INDEX_CHATS]);
        tabsView.addTabToIgnoreClick(tabs[INDEX_NEWS]);
        tabsView.addTabToIgnoreClick(tabs[INDEX_CONTACTS]);
        tabsView.addTabToIgnoreClick(tabs[INDEX_CALLS]);
<<<<<<< HEAD
        tabsView.addTabToIgnoreClick(tabs[INDEX_FEED]);
||||||| 21f7d109
=======
        tabsView.addTabToIgnoreClick(tabs[INDEX_PROFILE]);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

<<<<<<< HEAD
        for (int a = 0; a < tabs.length; a++) {
            final int index = a;
||||||| 21f7d109
        for (int index = 0; index < tabs.length; index++) {
            final GlassTabView view = tabs[index];

            final int position = indexToPosition(index);
=======
        for (final int index : TABS_ORDER) {
            final GlassTabView view = tabs[index];

>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            tabs[index].setOnClickListener(v -> {
                if (viewPager.isManualScrolling() || viewPager.isTouch()) {
                    return;
                }

<<<<<<< HEAD
                if (index == INDEX_FEED && isFeedTabEnabled() && AndroidUtilities.isTablet()) {
                    FeedActivity.presentFeed(this);
                    return;
                }

                int position = indexToPosition(index);
||||||| 21f7d109
=======
                final int position = indexToPosition(index); // News moves Chats: the position is the one now

>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
                if (viewPager.getCurrentPosition() == position) {
                    final BaseFragment fragment = getCurrentVisibleFragment();
                    if (fragment instanceof MainTabsActivity.TabFragmentDelegate) {
                        ((MainTabsActivity.TabFragmentDelegate) fragment).onParentScrollToTop();
                    }
                    return;
                }

                selectTab(position, true);
                viewPager.scrollToPosition(position);
            });
        }
<<<<<<< HEAD

        int[] tabOrder = {
                INDEX_CHATS,
                INDEX_FEED,
                INDEX_CONTACTS,
                INDEX_SETTINGS,
                INDEX_CALLS,
                INDEX_PROFILE
        };
        for (int index : tabOrder) {
            tabsView.addView(tabs[index]);
            tabsView.setViewVisible(tabs[index], true, false);
        }
        checkUi_contactsOrFeedTabVisible(false);
        checkUi_callTabVisible(getUserConfig().showCallsTab, false);
||||||| 21f7d109
        checkUi_callTabVisible(getUserConfig().showCallsTab, false);
=======
        checkUi_optionalTabsVisible(false);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

        selectTab(viewPager.getCurrentPosition(), false);

        iBlur3SourceColor.setColor(getThemedColor(Theme.key_windowBackgroundWhite));


        if (viewPositionWatcher != null) {
            viewPositionWatcher.shutdown();
        }
        viewPositionWatcher = new ViewPositionWatcher(contentView);


        BlurredBackgroundDrawableViewFactory iBlur3FactoryGlass = new BlurredBackgroundDrawableViewFactory(
            iBlur3SourceTabGlass != null ? iBlur3SourceTabGlass : iBlur3SourceColor,
            iBlur3SourceTabFrosted != null ? iBlur3SourceTabFrosted : iBlur3SourceColor,
            iBlur3SourceColor);
        iBlur3FactoryGlass.setSourceRootView(viewPositionWatcher, contentView);
        iBlur3FactoryGlass.setLiquidGlassEffectAllowed(true);

        tabsViewBackground = iBlur3FactoryGlass.create(tabsView, BlurredBackgroundProviderImpl.mainTabs(resourceProvider));
        tabsViewBackground.setRadius(MainTabsUiHelper.getBackgroundRadius());
        tabsViewBackground.setPadding(MainTabsUiHelper.getBackgroundInset());
        tabsView.setBackground(tabsViewBackground);

        BlurredBackgroundDrawableViewFactory iBlur3FactoryFade = new BlurredBackgroundDrawableViewFactory(iBlur3SourceColor);
        iBlur3FactoryFade.setSourceRootView(viewPositionWatcher, contentView);

        fadeView = new FadeView(context);
        BlurredBackgroundWithFadeDrawable fadeDrawable = new BlurredBackgroundWithFadeDrawable(iBlur3FactoryFade.create(fadeView, null));
        fadeDrawable.setFadeHeight(dp(60), true);
        fadeView.setBackground(fadeDrawable);

        contentView.addView(fadeView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 0, Gravity.BOTTOM));

        tabsViewWrapper = new FrameLayout(context);
        tabsViewWrapper.setOnClickListener(v -> {});
        tabsViewWrapper.addView(tabsView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, MainTabsUiHelper.getTabsViewHeightDp(), Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL));
        tabsViewWrapper.setClipToPadding(false);
        contentView.addView(tabsViewWrapper, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM));

        updateLayoutWrapper = new UpdateLayoutWrapper(context);
        contentView.addView(updateLayoutWrapper, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM));

        updateLayout = ApplicationLoader.applicationLoaderInstance.takeUpdateLayout(getParentActivity(), updateLayoutWrapper);
        if (updateLayout != null) {
            updateLayout.updateAppUpdateViews(currentAccount, false);
        }

        updateLayout();
        checkUnreadCount(false);
        return contentView;
    }

    private void checkUnreadCount(boolean animated) {
        if (tabsView == null) {
            return;
        }

        final int unreadCount = MessagesStorage.getInstance(currentAccount).getMainUnreadCount();
        if (unreadCount > 0) {
            final String unreadCountFmt = LocaleController.formatNumber(unreadCount, ',');
            tabs[INDEX_CHATS].setCounter(unreadCountFmt, false, animated);
        } else {
            tabs[INDEX_CHATS].setCounter(null, false, animated);
        }
        if (tabs[INDEX_FEED] != null && isFeedTabEnabled()) {
            final int feedUnreadCount = FeedController.getInstance(currentAccount).getUnreadCount();
            tabs[INDEX_FEED].setCounter(feedUnreadCount > 0 ? LocaleController.formatNumber(feedUnreadCount, ',') : null, false, animated);
        }
    }

    /** [NEWS-SETTINGS] A long press on News opens its settings, through the feed when it is open (it follows a change). */
    private boolean openNewsSettings(View anchor) {
        if (getContext() == null || getParentActivity() == null || !newsTabShown) return false;
        for (int a = 0, N = fragmentsArr.size(); a < N; a++) {
            final BaseFragment fragment = fragmentsArr.valueAt(a).fragment;
            if (fragment instanceof NewsActivity) {
                ((NewsActivity) fragment).openNewsSettings();
                return true;
            }
        }
        presentFragment(new NewsSettingsActivity(null));
        return true;
    }

    public boolean openCallsSelector(View anchor) {
        if (getContext() == null || getParentActivity() == null) return false;
        final ItemOptions o = ItemOptions.makeOptions(this, anchor);
        o.add(R.drawable.menu_call_create, getString(R.string.GroupCallCreate2), () -> CallLogActivity.openCreateCall(this));
<<<<<<< HEAD
        if (getUserConfig().showCallsTab) {
            o.add(R.drawable.msg_archive_hide, getString(R.string.HideCallTab), () -> {
                getUserConfig().setShowCallsTab(false);
                checkUi_callTabVisible(false, true);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
            });
        } else {
            o.add(R.drawable.menu_add_tab_24, getString(R.string.GroupCallShowInMainTabs), () -> {
                getUserConfig().setShowCallsTab(true);
                checkUi_callTabVisible(true, true);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
            });
        }
||||||| 21f7d109
        if (getUserConfig().showCallsTab) {
            o.add(R.drawable.msg_archive_hide, getString(R.string.HideCallTab), () -> {
                getUserConfig().setShowCallsTab(false);
                checkUi_callTabVisible(false, true);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
            });
        } else {
            o.add(R.drawable.menu_add_tab_24, getString(R.string.GroupCallShowInMainTabs), () -> {
                getUserConfig().setShowCallsTab(true);
                checkUi_callTabVisible(true, true);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
            });
        }
        o.setBlur(true);
=======
        o.add(R.drawable.msg_archive_hide, getString(R.string.HideCallTab), () -> {
            getUserConfig().setShowCallsTab(false);
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.callTabsVisibleToggled);
        });
        o.setBlur(true);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        o.translate(0, -dp(4));
        o.setScrimViewBackground(MainTabsUiHelper.createMainTabsScrimBackground(resourceProvider, false));
        o.setDismissOnMoveOutside(true);
        o.show();
        return true;
    }

<<<<<<< HEAD
||||||| 21f7d109
    private Integer pendingFolderId;

    private boolean openFoldersSelector(View anchor) {
        if (getContext() == null || getParentActivity() == null) return false;
        final ArrayList<MessagesController.DialogFilter> filters = getMessagesController().getDialogFilters();
        if (filters == null || filters.size() <= 1) return false;

        final ItemOptions o = ItemOptions.makeOptions(this, anchor);
        for (int i = 0; i < filters.size(); i++) {
            final MessagesController.DialogFilter folder = filters.get(i);
            final ActionBarMenuSubItem folderItem = new ActionBarMenuSubItem(getParentActivity(), 2, false, false, getResourceProvider());
            folderItem.setPadding(dp(18), 0, dp(18), 0);
            CharSequence title = folder.isDefault() ? getString(R.string.FilterAllChats) : folder.name;
            title = Emoji.replaceEmoji(title, folderItem.getTextView().getPaint().getFontMetricsInt(), false);
            if (!folder.isDefault()) {
                title = MessageObject.replaceAnimatedEmoji(title, folder.entities, folderItem.getTextView().getPaint().getFontMetricsInt());
            }
            final int unreadCount = folder.isDefault()
                    ? MessagesStorage.getInstance(currentAccount).getMainUnreadCount()
                    : folder.unreadCount;
            if (unreadCount > 0) {
                final SpannableStringBuilder titleWithCounter = new SpannableStringBuilder(title);
                final int counterStart = titleWithCounter.length();
                titleWithCounter.append(String.valueOf(unreadCount));
                titleWithCounter.setSpan(
                        new FolderCounterSpan(unreadCount, hasUnmutedUnreadDialogs(folder)),
                        counterStart,
                        titleWithCounter.length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );
                title = titleWithCounter;
                folderItem.setContentDescription(
                        TextUtils.concat(
                                folder.isDefault() ? getString(R.string.FilterAllChats) : folder.name,
                                "\n",
                                LocaleController.formatPluralString("AccDescrUnreadCount", unreadCount)
                        )
                );
            }
            folderItem.setEmojiCacheType(folder.title_noanimate ? AnimatedEmojiDrawable.CACHE_TYPE_NOANIMATE_FOLDER : AnimatedEmojiDrawable.CACHE_TYPE_MESSAGES);
            final int color = getMessagesController().folderTags ? folder.color : -1;
            folderItem.setTextAndIcon(title, 0, new FolderDrawable(getContext(), R.drawable.msg_folders, color));
            folderItem.getTextView().setEmojiColor(getThemedColor(Theme.key_featuredStickers_addButton));
            folderItem.setMinimumWidth(160);
            folderItem.setOnClickListener(e -> {
                o.dismiss();
                openFolder(folder.id);
            });
            o.addView(folderItem, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        }
//        o.setBlur(true);
        o.translate(-dp(8), -dp(4));
        o.setMaxHeight(dp(400));
        final ShapeDrawable bg = Theme.createRoundRectDrawable(dp(28), getThemedColor(Theme.key_windowBackgroundWhite));
        bg.getPaint().setShadowLayer(dp(6), 0, dp(1), Theme.multAlpha(0xFF000000, 0.15f));
        o.setScrimViewBackground(bg);
        o.setGravity(Gravity.LEFT);
        o.show();

        return true;
    }

    private boolean hasUnmutedUnreadDialogs(MessagesController.DialogFilter folder) {
        final MessagesController messagesController = getMessagesController();
        final ArrayList<TLRPC.Dialog> dialogs = folder.isDefault()
                ? messagesController.getDialogs(0)
                : messagesController.getAllDialogs();
        for (int i = 0; i < dialogs.size(); i++) {
            final TLRPC.Dialog dialog = dialogs.get(i);
            if (!folder.isDefault()) {
                long dialogId = dialog.id;
                if (DialogObject.isEncryptedDialog(dialogId)) {
                    final TLRPC.EncryptedChat encryptedChat = messagesController.getEncryptedChat(DialogObject.getEncryptedChatId(dialogId));
                    if (encryptedChat != null) {
                        dialogId = encryptedChat.user_id;
                    }
                }
                if (!folder.includesDialog(getAccountInstance(), dialogId, dialog)) {
                    continue;
                }
            }
            if ((messagesController.getDialogUnreadCount(dialog) > 0 || dialog.unread_mark)
                    && !messagesController.isDialogMuted(dialog.id, 0)) {
                return true;
            }
        }
        return false;
    }

    private class FolderCounterSpan extends ReplacementSpan {

        private static final float HEIGHT_DP = 17.333f;
        private final String count;
        private final boolean hasUnmutedUnreadDialogs;
        private final TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        private final Paint backgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final float counterWidth;

        FolderCounterSpan(int count, boolean hasUnmutedUnreadDialogs) {
            this.count = String.valueOf(count);
            this.hasUnmutedUnreadDialogs = hasUnmutedUnreadDialogs;
            textPaint.setTextSize(AndroidUtilities.dpf2(11));
            textPaint.setTypeface(AndroidUtilities.bold());
            counterWidth = Math.max(dp(HEIGHT_DP - 10), textPaint.measureText(this.count)) + dp(10);
        }

        @Override
        public int getSize(@NonNull Paint paint, CharSequence text, int start, int end, @Nullable Paint.FontMetricsInt fm) {
            return (int) Math.ceil(dp(5) + counterWidth);
        }

        @Override
        public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, @NonNull Paint paint) {
            final float left = x + dp(5);
            final float centerY = (top + bottom) / 2f + dp(1);
            final float halfHeight = dp(HEIGHT_DP) / 2f;
            backgroundPaint.setColor(getThemedColor(
                hasUnmutedUnreadDialogs ?
                    Theme.key_featuredStickers_addButton :
                    Theme.key_chats_tabUnreadUnactiveBackground
            ));
            textPaint.setColor(getThemedColor(Theme.key_actionBarDefault));
            AndroidUtilities.rectTmp.set(left, centerY - halfHeight, left + counterWidth, centerY + halfHeight);
            canvas.drawRoundRect(AndroidUtilities.rectTmp, halfHeight, halfHeight, backgroundPaint);
            final Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            final float baseline = centerY - (fontMetrics.ascent + fontMetrics.descent) / 2f;
            canvas.drawText(count, left + (counterWidth - textPaint.measureText(count)) / 2f, baseline, textPaint);
        }
    }

    private void openFolder(int folderId) {
        if (viewPager.getCurrentPosition() == POSITION_CHATS && dialogsActivity != null) {
            dialogsActivity.scrollToFolder(folderId);
        } else {
            if (dialogsActivity == null) {
                prepareDialogsActivity(null);
            }
            pendingFolderId = folderId;
            selectTab(POSITION_CHATS, true);
            viewPager.scrollToPosition(POSITION_CHATS);
        }
    }

=======
    private Integer pendingFolderId;

    private boolean openFoldersSelector(View anchor) {
        if (getContext() == null || getParentActivity() == null) return false;
        final ArrayList<MessagesController.DialogFilter> filters = getMessagesController().getDialogFilters();
        if (filters == null || filters.size() <= 1) return false;

        final ItemOptions o = ItemOptions.makeOptions(this, anchor);
        for (int i = 0; i < filters.size(); i++) {
            final MessagesController.DialogFilter folder = filters.get(i);
            final ActionBarMenuSubItem folderItem = new ActionBarMenuSubItem(getParentActivity(), 2, false, false, getResourceProvider());
            folderItem.setPadding(dp(18), 0, dp(18), 0);
            CharSequence title = folder.isDefault() ? getString(R.string.FilterAllChats) : folder.name;
            title = Emoji.replaceEmoji(title, folderItem.getTextView().getPaint().getFontMetricsInt(), false);
            if (!folder.isDefault()) {
                title = MessageObject.replaceAnimatedEmoji(title, folder.entities, folderItem.getTextView().getPaint().getFontMetricsInt());
            }
            final int unreadCount = folder.isDefault()
                    ? MessagesStorage.getInstance(currentAccount).getMainUnreadCount()
                    : folder.unreadCount;
            if (unreadCount > 0) {
                final SpannableStringBuilder titleWithCounter = new SpannableStringBuilder(title);
                final int counterStart = titleWithCounter.length();
                titleWithCounter.append(String.valueOf(unreadCount));
                titleWithCounter.setSpan(
                        new FolderCounterSpan(unreadCount, hasUnmutedUnreadDialogs(folder)),
                        counterStart,
                        titleWithCounter.length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );
                title = titleWithCounter;
                folderItem.setContentDescription(
                        TextUtils.concat(
                                folder.isDefault() ? getString(R.string.FilterAllChats) : folder.name,
                                "\n",
                                LocaleController.formatPluralString("AccDescrUnreadCount", unreadCount)
                        )
                );
            }
            folderItem.setEmojiCacheType(folder.title_noanimate ? AnimatedEmojiDrawable.CACHE_TYPE_NOANIMATE_FOLDER : AnimatedEmojiDrawable.CACHE_TYPE_MESSAGES);
            final int color = getMessagesController().folderTags ? folder.color : -1;
            folderItem.setTextAndIcon(title, 0, new FolderDrawable(getContext(), R.drawable.msg_folders, color));
            folderItem.getTextView().setEmojiColor(getThemedColor(Theme.key_featuredStickers_addButton));
            folderItem.setMinimumWidth(160);
            folderItem.setOnClickListener(e -> {
                o.dismiss();
                openFolder(folder.id);
            });
            o.addView(folderItem, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        }
//        o.setBlur(true);
        o.translate(-dp(8), -dp(4));
        o.setMaxHeight(dp(400));
        final ShapeDrawable bg = Theme.createRoundRectDrawable(dp(28), getThemedColor(Theme.key_windowBackgroundWhite));
        bg.getPaint().setShadowLayer(dp(6), 0, dp(1), Theme.multAlpha(0xFF000000, 0.15f));
        o.setScrimViewBackground(bg);
        o.setGravity(Gravity.LEFT);
        o.show();

        return true;
    }

    private boolean hasUnmutedUnreadDialogs(MessagesController.DialogFilter folder) {
        final MessagesController messagesController = getMessagesController();
        final ArrayList<TLGen_Dialog> dialogs = folder.isDefault()
                ? messagesController.getDialogs(0)
                : messagesController.getAllDialogs();
        for (int i = 0; i < dialogs.size(); i++) {
            final TLGen_Dialog dialog = dialogs.get(i);
            if (!folder.isDefault()) {
                long dialogId = dialog.id;
                if (DialogObject.isEncryptedDialog(dialogId)) {
                    final TLRPC.EncryptedChat encryptedChat = messagesController.getEncryptedChat(DialogObject.getEncryptedChatId(dialogId));
                    if (encryptedChat != null) {
                        dialogId = encryptedChat.user_id;
                    }
                }
                if (!folder.includesDialog(getAccountInstance(), dialogId, dialog)) {
                    continue;
                }
            }
            if ((messagesController.getDialogUnreadCount(dialog) > 0 || dialog.unread_mark)
                    && !messagesController.isDialogMuted(dialog.id, 0)) {
                return true;
            }
        }
        return false;
    }

    private class FolderCounterSpan extends ReplacementSpan {

        private static final float HEIGHT_DP = 17.333f;
        private final String count;
        private final boolean hasUnmutedUnreadDialogs;
        private final TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        private final Paint backgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final float counterWidth;

        FolderCounterSpan(int count, boolean hasUnmutedUnreadDialogs) {
            this.count = String.valueOf(count);
            this.hasUnmutedUnreadDialogs = hasUnmutedUnreadDialogs;
            textPaint.setTextSize(AndroidUtilities.dpf2(11));
            textPaint.setTypeface(AndroidUtilities.bold());
            counterWidth = Math.max(dp(HEIGHT_DP - 10), textPaint.measureText(this.count)) + dp(10);
        }

        @Override
        public int getSize(@NonNull Paint paint, CharSequence text, int start, int end, @Nullable Paint.FontMetricsInt fm) {
            return (int) Math.ceil(dp(5) + counterWidth);
        }

        @Override
        public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, @NonNull Paint paint) {
            final float left = x + dp(5);
            final float centerY = (top + bottom) / 2f + dp(1);
            final float halfHeight = dp(HEIGHT_DP) / 2f;
            backgroundPaint.setColor(getThemedColor(
                hasUnmutedUnreadDialogs ?
                    Theme.key_featuredStickers_addButton :
                    Theme.key_chats_tabUnreadUnactiveBackground
            ));
            textPaint.setColor(getThemedColor(Theme.key_actionBarDefault));
            AndroidUtilities.rectTmp.set(left, centerY - halfHeight, left + counterWidth, centerY + halfHeight);
            canvas.drawRoundRect(AndroidUtilities.rectTmp, halfHeight, halfHeight, backgroundPaint);
            final Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            final float baseline = centerY - (fontMetrics.ascent + fontMetrics.descent) / 2f;
            canvas.drawText(count, left + (counterWidth - textPaint.measureText(count)) / 2f, baseline, textPaint);
        }
    }

    private void openFolder(int folderId) {
        if (viewPager.getCurrentPosition() == positionChats() && dialogsActivity != null) {
            dialogsActivity.scrollToFolder(folderId);
        } else {
            if (dialogsActivity == null) {
                prepareDialogsActivity(null);
            }
            pendingFolderId = folderId;
            selectTab(positionChats(), true);
            viewPager.scrollToPosition(positionChats());
        }
    }

>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    public boolean openAccountSelector(View button) {
        return openAccountSelectorInternal(button, null, false);
    }

    private boolean openAccountSelector(View button, View touchRelayView) {
        return openAccountSelectorInternal(button, touchRelayView, true);
    }

    private boolean openAccountSelectorInternal(View button, View touchRelayView, boolean addAccountAtBottom) {
        final boolean shown = AccountsUiHelper.menu(this, button)
                .fromBottom(addAccountAtBottom)
                .touchRelay(touchRelayView)
                .extraItems(!BuildVars.DEBUG_PRIVATE_VERSION ? null : options ->
                        options.add(R.drawable.menu_download_round, "Dump Canvas", () -> AndroidUtilities.runOnUIThread(this::dumpCanvas, 1000)))
                .show();
        if (shown) {
            HintsController.Hint.AccountSwitchHint.doNotShowAgain();
        }
        return shown;
    }

    @SuppressLint("ClickableViewAccessibility")
    private boolean showFiltersMenu(View v, ArrayList<MessagesController.DialogFilter> filters, boolean hasArchivedChats) {
        ItemOptions options = ItemOptions.makeOptions(this, v);

        if (filters != null && !filters.isEmpty()) {
            for (int a = 0; a < filters.size(); a++) {
                MessagesController.DialogFilter filter = filters.get(a);
                if (filter.isDefault() && ExteraConfig.getHideAllChats()) {
                    continue;
                }

                CharSequence title = filter.isDefault() ? LocaleController.getString(R.string.FilterAllChats) : filter.name;
                title = Emoji.replaceEmoji(title, Theme.chat_msgTextPaint.getFontMetricsInt(), false);
                if (filter.entities != null && !filter.entities.isEmpty()) {
                    title = MessageObject.replaceAnimatedEmoji(title, filter.entities, Theme.chat_msgTextPaint.getFontMetricsInt());
                }

                final int filterId = a;
                ActionBarMenuSubItem subItem = options.add();
                subItem.setTextAndIcon(title, getIcon(filter));
                NotificationCenter.listenEmojiLoading(subItem.textView);
                subItem.imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                subItem.imageView.setLayoutParams(LayoutHelper.createFrame(24, 24, Gravity.CENTER_VERTICAL | (LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT), 0, 0, 0, 0));
                subItem.setOnClickListener(v1 -> {
                    options.dismiss();
                    dialogsActivity.switchToFilter(filterId);
                });
            }
            options.addGap();
        }

        options.add(R.drawable.msg_saved, LocaleController.getString(R.string.SavedMessages), () -> {
            options.dismiss();
            Bundle args = new Bundle();
            args.putLong("user_id", getUserConfig().getClientUserId());
            if (getMessagesController().checkCanOpenChat(args, this)) {
                presentFragment(new ChatActivity(args));
            }
        });

<<<<<<< HEAD
        options.addIf(hasArchivedChats, R.drawable.msg_archive, LocaleController.getString(R.string.ArchivedChats), () -> {
            options.dismiss();
            Bundle args = new Bundle();
            args.putInt("folderId", 1);
            presentFragment(new DialogsActivity(args));
        });
||||||| 21f7d109
        ItemOptions o = ItemOptions.makeOptions(this, button);
        if (UserConfig.getActivatedAccountsCount() < UserConfig.MAX_ACCOUNT_COUNT) {
            o.add(R.drawable.msg_addbot, getString(R.string.AddAccount), () -> {
                int freeAccounts = 0;
                Integer availableAccount = null;
                for (int a = UserConfig.MAX_ACCOUNT_COUNT - 1; a >= 0; a--) {
                    if (!UserConfig.getInstance(a).isClientActivated()) {
                        freeAccounts++;
                        if (availableAccount == null) {
                            availableAccount = a;
                        }
                    }
                }
                if (!UserConfig.hasPremiumOnAccounts()) {
                    freeAccounts -= (UserConfig.MAX_ACCOUNT_COUNT - UserConfig.MAX_ACCOUNT_DEFAULT_COUNT);
                }
                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                } else if (!UserConfig.hasPremiumOnAccounts()) {
                    showDialog(new LimitReachedBottomSheet(this, getContext(), TYPE_ACCOUNTS, currentAccount, null));
                }
            });
        }

        if (BuildConfig.DEBUG_PRIVATE_VERSION) {
            o.add(R.drawable.menu_download_round, "Dump Canvas", () -> AndroidUtilities.runOnUIThread(this::dumpCanvas, 1000));
        }

        if (accountNumbers.size() > 0) {
            if (o.getItemsCount() > 0) o.addGap();
            for (int acc : accountNumbers) {
                final int account = acc;
                final View btn = accountView(acc, currentAccount == acc);
                btn.setOnClickListener(v -> {
                    if (currentAccount == account) return;
                    o.dismiss();
                    if (LaunchActivity.instance != null) {
                        LaunchActivity.instance.switchToAccount(account, true);
                    }
                });
                o.addView(btn, LayoutHelper.createLinear(230, 48));
            }
        }

        o.setBlur(true);
        o.translate(0, -dp(4));
        final ShapeDrawable bg = Theme.createRoundRectDrawable(dp(28), getThemedColor(Theme.key_windowBackgroundWhite));
        bg.getPaint().setShadowLayer(dp(6), 0, dp(1), Theme.multAlpha(0xFF000000, 0.15f));
        o.setScrimViewBackground(bg);
        o.show();

        HintsController.Hint.AccountSwitchHint.doNotShowAgain();
=======
        ItemOptions o = ItemOptions.makeOptions(this, button);
        if (UserConfig.getActivatedAccountsCount() < UserConfig.MAX_ACCOUNT_COUNT) {
            o.add(R.drawable.msg_addbot, getString(R.string.AddAccount), () -> {
                int freeAccounts = 0;
                Integer availableAccount = null;
                for (int a = UserConfig.MAX_ACCOUNT_COUNT - 1; a >= 0; a--) {
                    if (!UserConfig.getInstance(a).isClientActivated()) {
                        freeAccounts++;
                        if (availableAccount == null) {
                            availableAccount = a;
                        }
                    }
                }
                if (!UserConfig.hasPremiumOnAccounts()) {
                    freeAccounts -= (UserConfig.MAX_ACCOUNT_COUNT - UserConfig.MAX_ACCOUNT_DEFAULT_COUNT);
                }
                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                } else if (!UserConfig.hasPremiumOnAccounts()) {
                    showDialog(new LimitReachedBottomSheet(this, getContext(), TYPE_ACCOUNTS, currentAccount, null));
                }
            });
        }

        if (BuildConfig.DEBUG_PRIVATE_VERSION) {
            o.add(R.drawable.menu_download_round, "Dump Canvas", () -> AndroidUtilities.runOnUIThread(this::dumpCanvas, 1000));
            o.add(R.drawable.menu_feature_paid, "Test", () -> presentFragment(new NestedRecyclerCoordinatorTestActivity()));
        }

        if (accountNumbers.size() > 0) {
            if (o.getItemsCount() > 0) o.addGap();
            for (int acc : accountNumbers) {
                final int account = acc;
                final View btn = accountView(acc, currentAccount == acc);
                btn.setOnClickListener(v -> {
                    if (currentAccount == account) return;
                    o.dismiss();
                    if (LaunchActivity.instance != null) {
                        LaunchActivity.instance.switchToAccount(account, true);
                    }
                });
                o.addView(btn, LayoutHelper.createLinear(230, 48));
            }
        }

        o.setBlur(true);
        o.translate(0, -dp(4));
        final ShapeDrawable bg = Theme.createRoundRectDrawable(dp(28), getThemedColor(Theme.key_windowBackgroundWhite));
        bg.getPaint().setShadowLayer(dp(6), 0, dp(1), Theme.multAlpha(0xFF000000, 0.15f));
        o.setScrimViewBackground(bg);
        o.show();

        HintsController.Hint.AccountSwitchHint.doNotShowAgain();
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

        options
                .setGravity(Gravity.NO_GRAVITY)
                .translate(0, -dp(4))
                .setScrimViewBackground(MainTabsUiHelper.createMainTabsScrimBackground(resourceProvider, false))
                .setDismissOnMoveOutside(true)
                .show();
        return true;
    }

<<<<<<< HEAD
    private static int getIcon(MessagesController.DialogFilter filter) {
        int icon;
        if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == (MessagesController.DIALOG_FILTER_FLAG_CONTACTS | MessagesController.DIALOG_FILTER_FLAG_NON_CONTACTS)) {
            icon = R.drawable.msg_openprofile;
        } else if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_EXCLUDE_READ) != 0 && (filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) {
            icon = R.drawable.msg_markunread;
        } else if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == MessagesController.DIALOG_FILTER_FLAG_CHANNELS) {
            icon = R.drawable.msg_channel;
        } else if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == MessagesController.DIALOG_FILTER_FLAG_GROUPS) {
            icon = R.drawable.msg_groups;
        } else if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == MessagesController.DIALOG_FILTER_FLAG_CONTACTS) {
            icon = R.drawable.msg_contacts;
        } else if ((filter.flags & MessagesController.DIALOG_FILTER_FLAG_ALL_CHATS) == MessagesController.DIALOG_FILTER_FLAG_BOTS) {
            icon = R.drawable.msg_bots;
        } else {
            icon = R.drawable.msg_folders;
||||||| 21f7d109
    public LinearLayout accountView(int account, boolean selected) {
        final LinearLayout btn = new LinearLayout(getContext());
        btn.setOrientation(LinearLayout.HORIZONTAL);
        ThemeBind.selectorBackground(btn, Theme.createRadSelectorDrawable(getThemedColor(Theme.key_listSelector), 0, 0), null, ThemeBind.of(Theme.key_listSelector), getResourceProvider());

        final TLRPC.User user = UserConfig.getInstance(account).getCurrentUser();

        final AvatarDrawable avatarDrawable = new AvatarDrawable();
        avatarDrawable.setInfo(user);

        final FrameLayout avatarContainer = new FrameLayout(getContext()) {
            private final Paint selectedPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            @Override
            protected void dispatchDraw(@NonNull Canvas canvas) {
                if (selected) {
                    selectedPaint.setStyle(Paint.Style.STROKE);
                    selectedPaint.setStrokeWidth(dp(1.33f));
                    selectedPaint.setColor(getThemedColor(Theme.key_featuredStickers_addButton));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, dp(16), selectedPaint);
                }
                super.dispatchDraw(canvas);
            }
        };
        btn.addView(avatarContainer, LayoutHelper.createLinear(34, 34, Gravity.CENTER_VERTICAL, 12, 0, 0, 0));

        final BackupImageView avatarView = new BackupImageView(getContext());
        if (selected) {
            avatarView.setScaleX(0.833f);
            avatarView.setScaleY(0.833f);
=======
    public LinearLayout accountView(int account, boolean selected) {
        final LinearLayout btn = new LinearLayout(getContext());
        btn.setOrientation(LinearLayout.HORIZONTAL);
        ThemeBind.selectorBackground(btn, Theme.createRadSelectorDrawable(getThemedColor(Theme.key_listSelector), 0, 0), null, ThemeBind.of(Theme.key_listSelector), getResourceProvider());

        final TLGen_User user = UserConfig.getInstance(account).getCurrentUser();

        final AvatarDrawable avatarDrawable = new AvatarDrawable();
        avatarDrawable.setInfo(user);

        final FrameLayout avatarContainer = new FrameLayout(getContext()) {
            private final Paint selectedPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            @Override
            protected void dispatchDraw(@NonNull Canvas canvas) {
                if (selected) {
                    selectedPaint.setStyle(Paint.Style.STROKE);
                    selectedPaint.setStrokeWidth(dp(1.33f));
                    selectedPaint.setColor(getThemedColor(Theme.key_featuredStickers_addButton));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, dp(16), selectedPaint);
                }
                super.dispatchDraw(canvas);
            }
        };
        btn.addView(avatarContainer, LayoutHelper.createLinear(34, 34, Gravity.CENTER_VERTICAL, 12, 0, 0, 0));

        final BackupImageView avatarView = new BackupImageView(getContext());
        if (selected) {
            avatarView.setScaleX(0.833f);
            avatarView.setScaleY(0.833f);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        }
        return icon;
    }

    @SuppressLint("ClickableViewAccessibility")
    private void openSettingsTabOptions(View v) {
        ItemOptions io = ItemOptions.makeOptions(this, v, true);

        final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
        BaseFragment pluginContextFragment = fragment != null ? fragment : this;

        var mainMenuContext = MainMenuHelper.createMenuContext(currentAccount, this,
                () -> {
                    Bundle args = new Bundle();
                    args.putInt("folderId", 1);
                    presentFragment(new DialogsActivity(args));
                },
                MainMenuHelper.createPluginContextData(currentAccount, pluginContextFragment)
        );

        final boolean isCurrentThemeDark = resourceProvider != null ? resourceProvider.isDark() : Theme.isCurrentThemeDark();
        io.add(
                isCurrentThemeDark ? R.drawable.menu_day_mode_24 : R.drawable.menu_night_mode_24,
                getString(isCurrentThemeDark ? R.string.SwitchThemeToDay : R.string.SwitchThemeToNight),
                () -> {
                    if (DialogsActivity.switchingTheme) {
                        return;
                    }
                    DialogsActivity.switchingTheme = true;

                    SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("themeconfig", Activity.MODE_PRIVATE);
                    String dayThemeName = preferences.getString("lastDayTheme", "Blue");
                    if (Theme.getTheme(dayThemeName) == null || Theme.getTheme(dayThemeName).isDark()) {
                        dayThemeName = "Blue";
                    }
                    String nightThemeName = preferences.getString("lastDarkTheme", "Dark Blue");
                    if (Theme.getTheme(nightThemeName) == null || !Theme.getTheme(nightThemeName).isDark()) {
                        nightThemeName = "Dark Blue";
                    }

                    Theme.ThemeInfo themeInfo = Theme.getActiveTheme();
                    if (dayThemeName.equals(nightThemeName)) {
                        if (themeInfo.isDark() || dayThemeName.equals("Dark Blue") || dayThemeName.equals("Night")) {
                            dayThemeName = "Blue";
                        } else {
                            nightThemeName = "Dark Blue";
                        }
                    }

                    boolean toDark;
                    if (toDark = dayThemeName.equals(themeInfo.getKey())) {
                        themeInfo = Theme.getTheme(nightThemeName);
                    } else {
                        themeInfo = Theme.getTheme(dayThemeName);
                    }

                    switchTheme(v, themeInfo, toDark);

                    Theme.turnOffAutoNight(BulletinFactory.of(this), () -> {
                        presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_NIGHT));
                    });
                });
        io.addGap();

        MainMenuHelper.addConfiguredItemOptions(io, mainMenuContext, id ->
                id == MainMenuItem.SETTINGS.getId()
                        || id == MainMenuItem.PROFILE.getId()
                        || id == MainMenuItem.ARCHIVE.getId()
                        || id == MainMenuItem.SAVED.getId()
                        || ExteraConfig.getShowFeedTab() && id == MainMenuItem.FEED.getId()
        );

        if (ApplicationLoader.applicationLoaderInstance != null) {
            ApplicationLoader.applicationLoaderInstance.addItemOptions(io);
        }

        final boolean proxyVisible = !SharedConfig.proxyList.isEmpty();
        if (proxyVisible) {
            io.addGap();

            if (proxyDrawable == null) {
                proxyDrawable = new ProxyDrawable(getContext());
            }

            proxyMenuSubItem = new ActionBarMenuSubItem(getContext(), false, false, resourceProvider);
            proxyMenuSubItem.setTextAndIcon(getString(R.string.MenuProxyTitle), 0, proxyDrawable);
            proxyMenuSubItem.setOnClickListener(v2 -> {
                io.dismiss();
                presentFragment(new ProxyListActivity());
            });

            updateProxyButton(false, false);
            io.addView(proxyMenuSubItem);
        }

        io.setGravity(Gravity.CENTER_HORIZONTAL)
                .translate(0, -dp(4))
                .setScrimViewBackground(MainTabsUiHelper.createMainTabsScrimBackground(resourceProvider, false))
                .setDismissOnMoveOutside(true)
                .setSwipebackGravity(false, true)
                .setSwipebackCenterHorizontal(true)
                .show();
    }

    private void switchTheme(View tview, Theme.ThemeInfo themeInfo, boolean toDark) {
        if (tview == null) return;
        int[] pos = new int[2];
        tview.getLocationInWindow(pos);
        pos[0] += tview.getMeasuredWidth() / 2;
        pos[1] += tview.getMeasuredHeight() / 2;
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.needSetDayNightTheme, themeInfo, false, pos, -1, toDark, null, null, null, true);
    }

    private void updateProxyButton(boolean animated, boolean force) {
        if (proxyDrawable == null || proxyMenuSubItem == null) {
            return;
        }
        final SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", Activity.MODE_PRIVATE);
        boolean proxyEnabled = preferences.getBoolean("proxy_enabled", false);
        final boolean connected = currentConnectionState == ConnectionsManager.ConnectionStateConnected || currentConnectionState == ConnectionsManager.ConnectionStateUpdating;
        int proxyIconColor = getThemedColor(Theme.key_actionBarDefaultSubmenuItemIcon);
        proxyDrawable.setColorFilter(new PorterDuffColorFilter(proxyIconColor, PorterDuff.Mode.SRC_IN));
        proxyMenuSubItem.setTextColor(getThemedColor(Theme.key_actionBarDefaultSubmenuItem));
        if (proxyEnabled) {
            proxyMenuSubItem.setItemHeight(56);
            proxyMenuSubItem.setSubtext(getString(connected ? R.string.MenuProxyConnected : R.string.MenuProxyConnecting));
        } else {
            proxyMenuSubItem.setItemHeight(48);
            proxyMenuSubItem.setSubtext(null);
        }
        proxyDrawable.setConnected(proxyEnabled, connected, animated);
    }

    @Override
    protected void onViewPagerScrollEnd() {
        if (tabsView != null) {
            selectTab(viewPager.getCurrentPosition(), true);
            setGestureSelectedOverride(0, false);
        }
        blur3_invalidateBlur();

        if (viewPager != null) {
            final int currentPosition = viewPager.getCurrentPosition();
<<<<<<< HEAD
            if (currentPosition != getPositionCallsOrSettings() && dropCallsFragmentAfterPageScroll) {
                dropFragmentAtPosition(getPositionCallsOrSettings());
                dropCallsFragmentAfterPageScroll = false;
            }
            if (currentPosition != getPositionProfile()) {
                dropFragmentAtPosition(getPositionProfile());
||||||| 21f7d109
            if (currentPosition != POSITION_CALLS_OR_SETTINGS && dropCallsFragmentAfterPageScroll) {
                dropFragmentAtPosition(POSITION_CALLS_OR_SETTINGS);
                dropCallsFragmentAfterPageScroll = false;
            }
            if (currentPosition != POSITION_PROFILE) {
                dropFragmentAtPosition(POSITION_PROFILE);
            }
            if (pendingFolderId != null && currentPosition == POSITION_CHATS && dialogsActivity != null) {
                dialogsActivity.scrollToFolder(pendingFolderId);
                pendingFolderId = null;
=======
            checkReplacedFragments(true);
            if (currentPosition != POSITION_PROFILE) {
                dropFragmentAtPosition(POSITION_PROFILE);
            }
            if (pendingFolderId != null && currentPosition == positionChats() && dialogsActivity != null) {
                dialogsActivity.scrollToFolder(pendingFolderId);
                pendingFolderId = null;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            }
        }
<<<<<<< HEAD

        final BaseFragment currentFragment = getCurrentVisibleFragment();
        if (currentFragment instanceof TabFragmentDelegate) {
            ((TabFragmentDelegate) currentFragment).updateMainTabsVisibility();
        }
||||||| 21f7d109

=======
        if (optionalTabsPending) {
            // the pager is still ending its scroll: the pages swap after that
            optionalTabsPending = false;
            AndroidUtilities.runOnUIThread(this::checkOptionalTabs);
        }
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    }

    @Override
    protected void onViewPagerTabAnimationUpdate(boolean manual) {
        final boolean isDragByGesture = !manual;

        if (tabsView != null) {
            final float position = viewPager.getPositionAnimated();
            setGestureSelectedOverride(position, isDragByGesture);
            if (isDragByGesture) {
                selectTab(Math.round(position), true);
            }
        }

        checkUi_fadeView();
        blur3_invalidateBlur();
        contentView.invalidate();
    }


    @Override
    protected int getFragmentsCount() {
        return getTabsCount();
    }

    @Override
    protected int getStartPosition() {
<<<<<<< HEAD
        return getPositionChats();
    }

    @Override
    protected boolean canScrollToPage(int position) {
        return !AndroidUtilities.isTablet() || !isFeedTabEnabled() || position != getPositionContacts();
||||||| 21f7d109
        return POSITION_CHATS;
=======
        return positionChats();
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    }

    private DialogsActivity dialogsActivity;

    public boolean canUseSystemBack() {
        return viewPager != null && !viewPager.isManualScrolling() && !viewPager.isTouch()
                && viewPager.getCurrentPosition() == getStartPosition()
                && !hasShownSheet() && getCurrentVisibleFragment() instanceof DialogsActivity
                && ((DialogsActivity) getCurrentVisibleFragment()).canUseSystemBack();
    }

    @Override
    public boolean onBackPressed(boolean invoked) {
        final boolean result = super.onBackPressed(invoked);
        if (result) {
            final int startPosition = getStartPosition();
            if (viewPager.getCurrentPosition() != startPosition) {
                if (invoked) {
                    viewPager.scrollToPosition(startPosition);
                }
                return false;
            }
        }
        return result;
    }

    private boolean isDrawerAccountPreview() {
        return arguments != null && arguments.getBoolean(ARG_DRAWER_ACCOUNT_PREVIEW, false);
    }

<<<<<<< HEAD
    private Bundle createDialogsArguments(@Nullable Bundle bundle) {
        Bundle args = bundle != null ? new Bundle(bundle) : new Bundle();
        args.putBoolean("hasMainTabs", true);
        return args;
    }

    private <T extends BaseFragment> T prepareTabFragment(T fragment) {
        fragment.setCurrentAccount(currentAccount);
        fragment.setInPreviewMode(isInPreviewMode());
        if (fragment instanceof TabFragmentDelegate) {
            ((TabFragmentDelegate) fragment).setParentTabsGlassInvalidationCallback(this::invalidateTabsGlass);
        }
        return fragment;
    }

    private DialogsActivity createDialogsActivity(@Nullable Bundle bundle) {
        DialogsActivity activity = prepareTabFragment(new DialogsActivity(createDialogsArguments(bundle)));
        activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(getPositionChats()));
        return activity;
    }

    public DialogsActivity prepareDialogsActivity(Bundle bundle) {
        dialogsActivity = createDialogsActivity(bundle);
        putFragmentAtPosition(getPositionChats(), dialogsActivity);
||||||| 21f7d109
        bundle.putBoolean("hasMainTabs", true);
        dialogsActivity = new DialogsActivity(bundle);
        dialogsActivity.setMainTabsActivityController(new MainTabsActivityControllerImpl());
        putFragmentAtPosition(POSITION_CHATS, dialogsActivity);
=======
        bundle.putBoolean("hasMainTabs", true);
        dialogsActivity = new DialogsActivity(bundle);
        dialogsActivity.setMainTabsActivityController(new MainTabsActivityControllerImpl());
        putFragmentAtPosition(positionChats(), dialogsActivity);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        return dialogsActivity;
    }

    @Override
    protected BaseFragment createBaseFragmentAt(int position) {
<<<<<<< HEAD
        if (position == getPositionContacts() && isFeedTabEnabled()) {
            Bundle args = new Bundle();
            args.putBoolean("hasMainTabs", isBottomTabsEnabled());
            FeedActivity activity = prepareTabFragment(new FeedActivity(args));
            activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(position));
            return activity;
        } else if (position == getPositionContacts() && getUserConfig().showContactsTab) {
||||||| 21f7d109
        if (position == POSITION_CONTACTS) {
=======
        if (position == positionNewsOrContacts()) {
            if (newsTabShown) {
                return new NewsActivity();
            }
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            Bundle args = new Bundle();
            args.putBoolean("needPhonebook", true);
            args.putBoolean("needFinishFragment", false);
<<<<<<< HEAD
            args.putBoolean("hasMainTabs", isBottomTabsEnabled());
            ContactsActivity activity = prepareTabFragment(new ContactsActivity(args));
            activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(position));
            return activity;
        } else if (position == getPositionCallsOrSettings()) {
            if (getUserConfig().showCallsTab) {
||||||| 21f7d109
            args.putBoolean("hasMainTabs", true);
            return new ContactsActivity(args);
        } else if (position == POSITION_CALLS_OR_SETTINGS) {
            if (getUserConfig().showCallsTab) {
=======
            args.putBoolean("hasMainTabs", true);
            return new ContactsActivity(args);
        } else if (position == POSITION_CALLS_OR_SETTINGS) {
            if (callsTabShown) {
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
                Bundle args = new Bundle();
                args.putBoolean("needFinishFragment", false);
                args.putBoolean("hasMainTabs", isBottomTabsEnabled());
                CallLogActivity activity = prepareTabFragment(new CallLogActivity(args));
                activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(position));
                return activity;
            }
            Bundle args = new Bundle();
<<<<<<< HEAD
            args.putBoolean("hasMainTabs", isBottomTabsEnabled());
            SettingsActivity activity = prepareTabFragment(new SettingsActivity(args));
            activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(position));
            return activity;
        } else if (position == getPositionChats()) {
            dialogsActivity = createDialogsActivity(arguments);
||||||| 21f7d109
            args.putBoolean("hasMainTabs", true);
            return new SettingsActivity(args);
        } else if (position == POSITION_CHATS) {
            Bundle args = new Bundle();
            args.putBoolean("hasMainTabs", true);
            dialogsActivity = new DialogsActivity(args);
            dialogsActivity.setMainTabsActivityController(new MainTabsActivityControllerImpl());
=======
            args.putBoolean("hasMainTabs", true);
            return new SettingsActivity(args);
        } else if (position == positionChats()) {
            Bundle args = new Bundle();
            args.putBoolean("hasMainTabs", true);
            dialogsActivity = new DialogsActivity(args);
            dialogsActivity.setMainTabsActivityController(new MainTabsActivityControllerImpl());
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            return dialogsActivity;
        } else if (position == getPositionProfile()) {
            Bundle args = new Bundle();
            args.putLong("user_id", UserConfig.getInstance(currentAccount).getClientUserId());
            args.putBoolean("my_profile", true);
            // args.putBoolean("expandPhoto", true);
            args.putBoolean("hasMainTabs", isBottomTabsEnabled());
            ProfileActivity activity = prepareTabFragment(new ProfileActivity(args));
            activity.setMainTabsActivityController(new MainTabsActivityControllerImpl(position));
            return activity;
        }
        return null;
    }

    /** [NEWS-PREVIEW] A tab (News) hides the tab bar while its preview stands over the blurred screen. */
    public void setTabsVisibleByTab(boolean visible) {
        animatorTabsVisible.setValue(visible, true);
    }

    public DialogsActivity getDialogsActivity() {
        return dialogsActivity;
    }

    /* */

    public GlassTabView[] tabs;

    public void selectTab(int position, boolean animated) {
        for (int a = 0; a < tabs.length; a++) {
            GlassTabView tab = tabs[a];
            tab.setSelected(indexToPosition(a) == position, animated);
        }
    }

    public void setGestureSelectedOverride(float animatedPosition, boolean allow) {
        for (int index = 0; index < tabs.length; index++) {
            final int position = indexToPosition(index);
            final float visibility = Math.max(0, 1f - Math.abs(position - animatedPosition));
            tabs[index].setGestureSelectedOverride(visibility, allow);
        }
        tabsView.invalidate();
    }

    @Override
    public void setInPreviewMode(boolean value) {
        super.setInPreviewMode(value);
        for (int a = 0, N = fragmentsArr.size(); a < N; a++) {
            FragmentState state = fragmentsArr.valueAt(a);
            if (state != null) {
                state.fragment.setInPreviewMode(value);
            }
        }
    }

    @Override
    public void onTransitionAnimationStart(boolean isOpen, boolean backward) {
        BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onTransitionAnimationStart(isOpen, backward);
        }
    }

    @Override
    public void onTransitionAnimationProgress(boolean isOpen, float progress) {
        BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onTransitionAnimationProgress(isOpen, progress);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean isOpen, boolean backward) {
        BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onTransitionAnimationEnd(isOpen, backward);
        }
    }

    @Override
    public void onPreviewOpenAnimationEnd() {
        BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onPreviewOpenAnimationEnd();
        }
    }


    /* * */

    public interface TabFragmentDelegate {
        default boolean canParentTabsSlide(MotionEvent ev, boolean forward) {
            return false;
        }

        default void onParentScrollToTop() {

        }

<<<<<<< HEAD
        default void onParentBecomeFullyVisible() {

        }

        default void updateMainTabsVisibility() {

        }

||||||| 21f7d109
=======
        default void onParentTabAppear() {

        }

>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        default GlassSourceRenderNode getGlassSource() {
            return null;
        }

        default GlassSourceRenderNode getFrostedGlassSource() {
            return null;
        }

        default void setParentTabsGlassInvalidationCallback(Runnable callback) {
        }
    }

    @Override
    protected boolean canScrollForward(MotionEvent ev) {
        return canScrollInternal(ev, true);
    }

    @Override
    protected boolean canScrollBackward(MotionEvent ev) {
        return canScrollInternal(ev, false);
    }

    private boolean canScrollInternal(MotionEvent ev, boolean forward) {
        if (!isBottomTabsEnabled()) {
            return false;
        }

        final BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment instanceof TabFragmentDelegate) {
            final TabFragmentDelegate delegate = (TabFragmentDelegate) fragment;
            return delegate.canParentTabsSlide(ev, forward);

        }

        return false;
    }


    /* * */

    private int navigationBarHeight;
    private int insetLeft;
    private int insetRight;

    private boolean isBottomTabsEnabled() {
        return BottomNavigationBar.visible();
    }

    @NonNull
    @Override
    protected WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
        if (updateLayoutWrapper == null || fadeView == null || viewPager == null || tabsViewWrapper == null) {
            return super.onApplyWindowInsets(v, insets);
        }

        final Insets systemInsets = AndroidUtilities.getDefaultWindowInsets(insets, false);

        insetLeft = systemInsets.left;
        insetRight = systemInsets.right;

        navigationBarHeight = systemInsets.bottom;
        final boolean isUpdateLayoutVisible = updateLayoutWrapper.isUpdateLayoutVisible();
        final int updateLayoutHeight = isUpdateLayoutVisible ? dp(UpdateLayoutWrapper.HEIGHT) : 0;
        updateLayoutWrapper.setPadding(0, 0, 0, navigationBarHeight);

        ViewGroup.MarginLayoutParams lp;
        {
            final int height = navigationBarHeight + updateLayoutHeight + (isBottomTabsEnabled() ? dp(MainTabsUiHelper.getTabsViewHeightDp()) : 0);
            lp = (ViewGroup.MarginLayoutParams) fadeView.getLayoutParams();
            if (lp.height != height) {
                lp.height = height;
                fadeView.setLayoutParams(lp);
            }
        }
        {
            int bottomMargin = isUpdateLayoutVisible ? (navigationBarHeight + updateLayoutHeight) : 0;
            if (tabletLayout) {
                bottomMargin = Math.max(bottomMargin, navigationBarHeight + dp(MainTabsUiHelper.getTabsViewHeightDp()));
            }
            lp = (ViewGroup.MarginLayoutParams) viewPager.getLayoutParams();
            if (lp.bottomMargin != bottomMargin || lp.leftMargin != systemInsets.left || lp.rightMargin != systemInsets.right) {
                lp.leftMargin = systemInsets.left;
                lp.rightMargin = systemInsets.right;
                lp.bottomMargin = bottomMargin;
                viewPager.setLayoutParams(lp);
            }
        }

        MainTabsUiHelper.applyTabsBottomInset(tabsView, tabsViewWrapper, systemInsets.left, systemInsets.right, navigationBarHeight);

        final WindowInsetsCompat consumed = isUpdateLayoutVisible ?
            insets.inset(0, 0, 0, navigationBarHeight) : insets;

        checkUi_tabsPosition();
        checkUi_fadeView();

        return super.onApplyWindowInsets(v, consumed);
    }

    @Override
    public void didReceivedNotification(int id, int account, Object... args) {
        if (id == NotificationCenter.notificationsCountUpdated || id == NotificationCenter.updateInterfaces || id == NotificationCenter.dialogsNeedReload) {
            checkUnreadCount(fragmentView != null && fragmentView.isAttachedToWindow());
        } else if (id == NotificationCenter.appUpdateLoading) {
            if (updateLayout != null) {
                updateLayout.updateFileProgress(null);
                updateLayout.updateAppUpdateViews(currentAccount, true);
            }
        } else if (id == NotificationCenter.fileLoaded) {
            String path = (String) args[0];
            if (SharedConfig.isAppUpdateAvailable()) {
                String name = FileLoader.getAttachFileName(SharedConfig.pendingAppUpdate.document);
                if (name.equals(path) && updateLayout != null) {
                    updateLayout.updateAppUpdateViews(currentAccount, true);
                }
            }
        } else if (id == NotificationCenter.fileLoadFailed) {
            String path = (String) args[0];
            if (SharedConfig.isAppUpdateAvailable()) {
                String name = FileLoader.getAttachFileName(SharedConfig.pendingAppUpdate.document);
                if (name.equals(path) && updateLayout != null) {
                    updateLayout.updateAppUpdateViews(currentAccount, true);
                }
            }
        } else if (id == NotificationCenter.fileLoadProgressChanged) {
            if (updateLayout != null) {
                updateLayout.updateFileProgress(args);
            }
        } else if (id == NotificationCenter.appUpdateAvailable) {
            if (updateLayout != null && LaunchActivity.instance != null) {
                updateLayout.updateAppUpdateViews(currentAccount, LaunchActivity.instance.getMainFragmentsStackSize() == 1);
            }
        } else if (id == NotificationCenter.needSetDayNightTheme) {
            clearAllHiddenFragments();
<<<<<<< HEAD
        } else if (id == NotificationCenter.callTabsVisibleToggled) {
            final boolean callTabsVisible = getUserConfig().showCallsTab;
            checkUi_callTabVisible(callTabsVisible, true);
            if (viewPager != null && viewPager.getCurrentPosition() == getPositionCallsOrSettings()) {
                viewPager.scrollToPosition(getPositionChats());
                selectTab(getPositionChats(), true);
                dropCallsFragmentAfterPageScroll = true;
            } else {
                dropFragmentAtPosition(getPositionCallsOrSettings());
            }
        } else if (id == NotificationCenter.contactsTabVisibleToggled) {
            final boolean contactsTabVisible = getUserConfig().showContactsTab;
            checkUi_contactsOrFeedTabVisible(true);

            if (viewPager != null) {
                int oldPosition = viewPager.getCurrentPosition();
                int newPosition = oldPosition;
                if (!isFeedTabEnabled()) {
                    if (contactsTabVisible) {
                        if (oldPosition >= 1) {
                            newPosition = oldPosition + 1;
                        }
                    } else {
                        if (oldPosition == 1) {
                            newPosition = 0;
                        } else if (oldPosition > 1) {
                            newPosition = oldPosition - 1;
                        }
                    }
                }
                clearAllHiddenFragments();
                for (int a = 0; a < getTabsCount() + 1; a++) {
                    dropFragmentAtPosition(a);
                }
                viewPager.currentPosition = newPosition;
                viewPager.rebuild(false);
                selectTab(newPosition, false);
            }
        } else if (id == NotificationCenter.feedTabVisibleToggled) {
            checkUi_contactsOrFeedTabVisible(true);
            checkUnreadCount(false);

            if (viewPager != null) {
                int oldPosition = viewPager.getCurrentPosition();
                int newPosition = oldPosition;
                if (!getUserConfig().showContactsTab) {
                    if (isFeedTabEnabled()) {
                        if (oldPosition >= 1) {
                            newPosition = oldPosition + 1;
                        }
                    } else {
                        if (oldPosition == 1) {
                            newPosition = 0;
                        } else if (oldPosition > 1) {
                            newPosition = oldPosition - 1;
                        }
                    }
                }
                clearAllHiddenFragments();
                for (int a = 0; a < getTabsCount() + 1; a++) {
                    dropFragmentAtPosition(a);
                }
                viewPager.currentPosition = newPosition;
                viewPager.rebuild(false);
                selectTab(newPosition, false);
            }
||||||| 21f7d109
        } else if (id == NotificationCenter.callTabsVisibleToggled) {
            final boolean callTabsVisible = getUserConfig().showCallsTab;
            checkUi_callTabVisible(callTabsVisible, true);
            if (viewPager != null && viewPager.getCurrentPosition() == POSITION_CALLS_OR_SETTINGS) {
                viewPager.scrollToPosition(POSITION_CHATS);
                selectTab(POSITION_CHATS, true);
                dropCallsFragmentAfterPageScroll = true;
            } else {
                dropFragmentAtPosition(POSITION_CALLS_OR_SETTINGS);
            }
=======
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        } else if (id == NotificationCenter.mainUserInfoChanged) {
            if (tabs != null && tabs[INDEX_PROFILE] != null) {
                tabs[INDEX_PROFILE].updateUserAvatar(currentAccount);
            }
        } else if (id == NotificationCenter.contactsPermissionBadgeCheck) {
            checkContactsTabBadge();
<<<<<<< HEAD
        } else  if (id == NotificationCenter.proxySettingsChanged) {
            updateProxyButton(false, false);
        } else if (id == NotificationCenter.didUpdateConnectionState) {
            int state = AccountInstance.getInstance(account).getConnectionsManager().getConnectionState();
            if (currentConnectionState != state) {
                currentConnectionState = state;
                updateProxyButton(true, false);
            }
||||||| 21f7d109
=======
        } else if (id == NotificationCenter.appConfigUpdated || id == NotificationCenter.currentUserPremiumStatusChanged || id == NotificationCenter.callTabsVisibleToggled) {
            checkOptionalTabs(); // news_feed changed (or Premium, for "premium"), or the user's Calls tab
        }
    }

    /** News or Contacts, Calls or Settings: the tabs and their pages follow the news_feed app config and the user's Calls tab setting. */
    private void checkOptionalTabs() {
        final boolean news = getMessagesController().newsFeedAllowed();
        final boolean calls = getMessagesController().callsTabShown();
        final boolean newsChanged = news != newsTabShown, callsChanged = calls != callsTabShown;
        if (!newsChanged && !callsChanged) {
            return;
        }
        if (destroyed) {
            return; // a deferred check after the tabs were closed
        }
        if (newsChanged && fragmentView != null && viewPager != null && (viewPager.isTouch() || viewPager.isManualScrolling())) {
            // News moves Chats between the first and the second page: the pages swap only while the pager rests. A second
            // page left from a drag the pager refused doesn't hold it up: setPosition() removes it.
            optionalTabsPending = true;
            return;
        }
        newsTabShown = news;
        callsTabShown = calls;
        if (newsChanged) {
            // Chats and the page that was News or Contacts change places, each with its fragment (Chats keeps its state
            // and stays on screen if it was); then that page, of the wrong kind now, is replaced as Calls or Settings is.
            swapFragmentPositions(0, 1);
            final boolean replaceFirst = replaceFragmentAtPosition[0];
            replaceFragmentAtPosition[0] = replaceFragmentAtPosition[1];
            replaceFragmentAtPosition[1] = replaceFirst;
            replaceFragmentAtPosition[positionNewsOrContacts()] = true;
        }
        if (callsChanged) replaceFragmentAtPosition[POSITION_CALLS_OR_SETTINGS] = true;
        if (fragmentView != null && tabsView != null) {
            checkUi_optionalTabsVisible(fragmentView.isAttachedToWindow());
            checkContactsTabBadge();
            if (newsChanged) selectTab(viewPager.getCurrentPosition(), false);
        }
        checkReplacedFragments(false);
    }

    /**
     * Drops the pages marked in {@link #replaceFragmentAtPosition}: each is made anew, of its new kind, when it is next opened.
     * A page is never dropped while the pager shows it: the one the pager rests on first gives way to Chats, and while the pager
     * moves (a swipe, or a scroll to a tab, may hold the page as one of its two) the scroll's end comes back here.
     */
    private void checkReplacedFragments(boolean fromScrollEnd) {
        if (fragmentView == null || viewPager == null) {
            // no views: the pager made with them binds the new page
            for (int position = 0; position < replaceFragmentAtPosition.length; position++) {
                if (replaceFragmentAtPosition[position]) {
                    dropFragmentAtPosition(position);
                    replaceFragmentAtPosition[position] = false;
                }
            }
            return;
        }
        if (viewPager.isTouch() || viewPager.isManualScrolling() || viewPager.getViewPages()[1] != null) {
            return;
        }
        final int currentPosition = viewPager.getCurrentPosition();
        for (int position = 0; position < replaceFragmentAtPosition.length; position++) {
            if (!replaceFragmentAtPosition[position]) {
                continue;
            }
            if (currentPosition != position) {
                dropFragmentAtPosition(position);
                replaceFragmentAtPosition[position] = false;
            } else if (fromScrollEnd) {
                // the pager is still ending its scroll: it starts the next one after that
                AndroidUtilities.runOnUIThread(() -> checkReplacedFragments(false));
            } else {
                viewPager.scrollToPosition(positionChats());
                selectTab(positionChats(), true);
            }
        }
    }

    private void checkUi_optionalTabsVisible(boolean animated) {
        if (tabsView != null) {
            tabsView.setViewVisible(tabs[INDEX_NEWS], newsTabShown, animated);
            tabsView.setViewVisible(tabs[INDEX_CONTACTS], !newsTabShown, animated);
            tabsView.setViewVisible(tabs[INDEX_SETTINGS], !callsTabShown, animated);
            tabsView.setViewVisible(tabs[INDEX_CALLS], callsTabShown, animated);
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
        }
    }

    private NotificationCenter.ObserversGroup observersGroup;

    @Override
    public boolean onFragmentCreate() {
        observersGroup = NotificationCenter.getInstance(currentAccount)
            .createObserversGroup(this)
            .add(NotificationCenter.fileLoaded)
            .add(NotificationCenter.fileLoadProgressChanged)
            .add(NotificationCenter.fileLoadFailed)
            .add(NotificationCenter.notificationsCountUpdated)
            .add(NotificationCenter.updateInterfaces)
<<<<<<< HEAD
            .add(NotificationCenter.dialogsNeedReload)
            .add(NotificationCenter.callTabsVisibleToggled)
            .add(NotificationCenter.contactsTabVisibleToggled)
            .add(NotificationCenter.feedTabVisibleToggled)
||||||| 21f7d109
            .add(NotificationCenter.callTabsVisibleToggled)
=======
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            .add(NotificationCenter.mainUserInfoChanged)
            .add(NotificationCenter.didUpdateConnectionState)
            .add(NotificationCenter.contactsPermissionBadgeCheck)
            .add(NotificationCenter.appConfigUpdated)
            .add(NotificationCenter.currentUserPremiumStatusChanged)
            .add(NotificationCenter.callTabsVisibleToggled)
            .addGlobal(NotificationCenter.appUpdateAvailable)
            .addGlobal(NotificationCenter.appUpdateLoading)
            .addGlobal(NotificationCenter.proxySettingsChanged)
            .addGlobal(NotificationCenter.needSetDayNightTheme);

        // newsTabShown and callsTabShown are set in the constructor (Chats may already be placed); a change since then
        // goes through checkOptionalTabs(), which moves the pages with them
        checkOptionalTabs();

        return super.onFragmentCreate();
    }

    private boolean destroyed;

    @Override
    public void onFragmentDestroy() {
        destroyed = true;
        Bulletin.removeDelegate(this);
        Bulletin.removeDelegate(contentView);

        if (viewPositionWatcher != null) {
            viewPositionWatcher.shutdown();
            viewPositionWatcher = null;
        }
        if (observersGroup != null) {
            observersGroup.removeAllObservers();
            observersGroup = null;
        }

        super.onFragmentDestroy();
    }

    @Override
    public void onFactorChanged(int id, float factor, float fraction, FactorAnimator callee) {
        if (id == ANIMATOR_ID_TABS_VISIBLE) {
            checkUi_tabsPosition();
            checkUi_fadeView();

            Bulletin bulletin = Bulletin.getVisibleBulletin();
            if (bulletin != null) {
                bulletin.updatePosition();
            }
        }
    }

    private void checkUi_fadeView() {
        if (viewPager == null || fadeView == null) {
            return;
        }

        if (!isBottomTabsEnabled()) {
            fadeView.setAlpha(0f);
            fadeView.setVisibility(View.GONE);
            return;
        }

        final float animatedPosition = viewPager.getPositionAnimated();
        final float isProfile = 1f - MathUtils.clamp(Math.abs(getPositionProfile() - animatedPosition), 0, 1);
        final float hide = 1f - AndroidUtilities.getNavigationBarThirdButtonsFactor(0, 1f, navigationBarHeight);
        float alpha = (1f - isProfile * hide) * animatorTabsVisible.getAlphaValue();
        if (tabletLayout) {
            alpha = 0.0f;
        }

        fadeView.setAlpha(alpha);
        fadeView.setTranslationY(isProfile * dp(48));
        fadeView.setVisibility(alpha > 0 ? View.VISIBLE : View.GONE);
    }

    private void checkUi_tabsPosition() {
        if (tabsView == null || tabsViewWrapper == null || updateLayoutWrapper == null) {
            return;
        }

        if (!isBottomTabsEnabled()) {
            tabsView.setClickable(false);
            tabsView.setEnabled(false);
            tabsView.setAlpha(0f);
            tabsView.setVisibility(View.GONE);
            return;
        }

        final boolean isUpdateLayoutVisible = updateLayoutWrapper.isUpdateLayoutVisible();
        final int updateLayoutHeight = isUpdateLayoutVisible ? dp(UpdateLayoutWrapper.HEIGHT) : 0;
        final int normalY = -(updateLayoutHeight);
        final int hiddenY = normalY + dp(40);

        final float factor = animatorTabsVisible.getFloatValue();
        final float scale = lerp(0.85f, 1f, factor);

        tabsViewWrapper.setTranslationY(lerp(hiddenY, normalY, factor));
        MainTabsUiHelper.applyTabsVisibilityScale(tabsViewWrapper, tabsView, scale);
        tabsView.setClickable(factor > 0.5f);
        tabsView.setEnabled(factor > 0.5f);
        tabsView.setAlpha(animatorTabsVisible.getAlphaValue());
        tabsView.setVisibility(factor > 0 ? View.VISIBLE : View.GONE);
    }

<<<<<<< HEAD
    private void checkUi_contactsOrFeedTabVisible(boolean animated) {
        if (tabsView != null) {
            final boolean feedTabVisible = isFeedTabEnabled();
            tabsView.setViewVisible(tabs[INDEX_FEED], feedTabVisible, animated);
            tabsView.setViewVisible(tabs[INDEX_CONTACTS], !feedTabVisible && getUserConfig().showContactsTab, animated);
        }
    }

    private void checkUi_callTabVisible(boolean callTabsVisible, boolean animated) {
        if (tabsView != null) {
            tabsView.setViewVisible(tabs[INDEX_SETTINGS], !callTabsVisible, animated);
            tabsView.setViewVisible(tabs[INDEX_CALLS], callTabsVisible, animated);
        }
    }

||||||| 21f7d109
    private void checkUi_callTabVisible(boolean callTabsVisible, boolean animated) {
        if (tabsView != null) {
            tabsView.setViewVisible(tabs[INDEX_SETTINGS], !callTabsVisible, animated);
            tabsView.setViewVisible(tabs[INDEX_CALLS], callTabsVisible, animated);
        }
    }

=======
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    @Override
    public ArrayList<ThemeDescription> getThemeDescriptions() {
        ArrayList<ThemeDescription> themeDescriptions = super.getThemeDescriptions();

        ThemeDescription.ThemeDescriptionDelegate cellDelegate = this::blur3_updateColors;

        return themeDescriptions;
    }

    /* * */

    private class MainTabsActivityControllerImpl implements MainTabsActivityController {
        private final int ownerPosition;

        private MainTabsActivityControllerImpl(int ownerPosition) {
            this.ownerPosition = ownerPosition;
        }

        @Override
        public void setTabsVisible(boolean visible) {
            if (viewPager != null && viewPager.getTargetPosition() != ownerPosition) {
                return;
            }
            if (tabsView == null) {
                animatorTabsVisible.changeValueSilently(visible);
                animatorTabsVisible.changeValueSilently(visible ? 1f : 0f);
            } else {
                animatorTabsVisible.setValue(visible, true);
            }
        }

        @Override
        public boolean openAccountSelector(View button, View touchRelayView) {
            if (button == null) {
                return false;
            }
            return MainTabsActivity.this.openAccountSelector(button, touchRelayView);
        }
    }


    /* Slide */

    @Override
    public boolean canBeginSlide() {
        final BaseFragment fragment = getCurrentVisibleFragment();
        return fragment != null && fragment.canBeginSlide();
    }

    @Override
    public void onBeginSlide() {
        super.onBeginSlide();
        final BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onBeginSlide();
        }
    }

    @Override
    public void onSlideProgress(boolean isOpen, float progress) {
        final BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.onSlideProgress(isOpen, progress);
        }
    }

    @Override
    public Animator getCustomSlideTransition(boolean topFragment, boolean backAnimation, float distanceToMove) {
        final BaseFragment fragment = getCurrentVisibleFragment();
        return fragment != null ? fragment.getCustomSlideTransition(topFragment, backAnimation, distanceToMove) : null;
    }

    @Override
    public void prepareFragmentToSlide(boolean topFragment, boolean beginSlide) {
        final BaseFragment fragment = getCurrentVisibleFragment();
        if (fragment != null) {
            fragment.prepareFragmentToSlide(topFragment, beginSlide);
        }
    }


    private HintView2 accountSwitchHint;
    private boolean accountSwitchHintShown;

    private void showAccountChangeHint() {
<<<<<<< HEAD
        if (accountSwitchHintShown) return;
        if (isDrawerAccountPreview()) return;
        if (!isBottomTabsEnabled()) return;
||||||| 21f7d109
        if (accountSwitchHintShown) return;
=======
        if (accountSwitchHintShown || UserConfig.getActivatedAccountsCount() < 2) return;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

        if (accountSwitchHint == null && HintsController.Hint.AccountSwitchHint.show()) {
            AndroidUtilities.runOnUIThread(() -> {
                if (getContext() == null || tabs == null) return;

                final View v = tabs[INDEX_PROFILE];
                final float translate = (contentView.getWidth() - ((tabsView.getX() + v.getX()) + v.getWidth()) + v.getWidth() / 2f) / AndroidUtilities.density;

                accountSwitchHint = new HintView2(getContext(), HintView2.DIRECTION_BOTTOM);
                accountSwitchHint.setTranslationY(-navigationBarHeight + dp(4));
                accountSwitchHint.setPadding(dp(7.33f), 0, dp(7.33f), 0);
                accountSwitchHint.setMultilineText(false);
                accountSwitchHint.setCloseButton(true);
                accountSwitchHint.setText(getString(R.string.SwitchAccountHint));
                accountSwitchHint.setJoint(1, -translate + 7.33f);
                contentView.addView(accountSwitchHint, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 100, Gravity.BOTTOM | Gravity.FILL_HORIZONTAL, 0, 0, 0, MainTabsUiHelper.getTabsViewHeightDp()));
                accountSwitchHint.setOnHiddenListener(() -> AndroidUtilities.removeFromParent(accountSwitchHint));
                accountSwitchHint.setDuration(8000);
                accountSwitchHint.show();

                HintsController.Hint.AccountSwitchHint.increment();
            }, 1500);
        }

        accountSwitchHintShown = true;
    }


    /* * */

    private @NonNull GlassSourceColor iBlur3SourceColor;
    private @Nullable GlassSourceRenderNode iBlur3SourceTabGlass;
    private @Nullable GlassSourceRenderNode iBlur3SourceTabFrosted;

    /** The one the tabs draw now; null with the blur off, they are on the color then. */
    @Nullable
    private GlassSourceRenderNode getActiveTabSource() {
        final GlassSettings settings = GlassEngine.getCurrentGlassSettings();
        if (!settings.isBlurEnabled) {
            return null;
        }
        return settings.isLiquidGlassEnabled && Build.VERSION.SDK_INT >= 33 ? iBlur3SourceTabGlass : iBlur3SourceTabFrosted;
    }

    private final RectF fragmentPosition = new RectF();

    private void invalidateTabsGlass() {
        blur3_onFragmentGlassCaptured();
        if (tabsView != null) {
            tabsView.invalidate();
        }
        if (tabsViewWrapper != null) {
            tabsViewWrapper.invalidate();
        }
    }

    private final RectF tabsCapturePosition = new RectF();
    private final Runnable onFragmentGlassCaptured = this::blur3_onFragmentGlassCaptured;

    private void blur3_onFragmentGlassCaptured() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && iBlur3SourceTabGlass != null) {
            iBlur3SourceTabGlass.invalidateRenderer();
            iBlur3SourceTabFrosted.invalidateRenderer();
            blur3_invalidateBlur();
        }
    }

    /** The tabs go to the capture of the page under them: the full width, the place of the shown tabs whatever they do. */
    private void blur3_updateFragmentsGlass() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || iBlur3SourceTabGlass == null || contentView == null) {
            return;
        }

        final int updateLayoutHeight = updateLayoutWrapper != null && updateLayoutWrapper.isUpdateLayoutVisible() ? dp(UpdateLayoutWrapper.HEIGHT) : 0;
        MainTabsUiHelper.setBlurBounds(tabsCapturePosition, contentView, navigationBarHeight + updateLayoutHeight);
        final int bottom = (int) tabsCapturePosition.bottom;
        final int top = (int) tabsCapturePosition.top;

        for (int a = 0, N = fragmentsArr.size(); a < N; a++) {
            final BaseFragment fragment = fragmentsArr.valueAt(a).fragment;
            final View view = fragment.fragmentView;
            if (view == null || view.getWidth() <= 0 || !(fragment instanceof TabFragmentDelegate)) {
                continue;
            }
            if (top >= view.getHeight()) {
                fragment.setParentGlass(null, null);
            } else {
                tabsCapturePosition.set(0, top - dp(1), view.getWidth(), bottom + dp(1));
                fragment.setParentGlass(tabsCapturePosition, onFragmentGlassCaptured);
            }
        }
    }
    private void blur3_invalidateBlur() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || iBlur3SourceTabGlass == null || fragmentView == null) {
            return;
        }

        final int width = fragmentView.getMeasuredWidth();
        final int height = fragmentView.getMeasuredHeight();

        blur3_updateFragmentsGlass();
        final GlassSourceRenderNode source = getActiveTabSource();
        if (source != null) {
            source.setSize(width, height);
            source.updateDisplayListIfNeeded();
        }
    }

    private void blur3_updateFadeColors() {
        iBlur3SourceColor.setColor(getEstBackgroundColor());
        if (fadeView != null) {
            fadeView.invalidate();
        }
    }

    private void blur3_updateColors() {
        blur3_updateFadeColors();
        if (tabsViewBackground != null) {
            tabsViewBackground.updateColors();
        }
        blur3_invalidateBlur();
        if (fadeView != null) {
            fadeView.invalidate();
        }
        if (tabsView != null) {
            tabsView.invalidate();
        }
        if (tabs != null) {
            for (GlassTabView tabView : tabs) {
                tabView.updateColorsLottie();
            }
        }
    }

    @Override
    public EdgeToEdgeSupportMode getEdgeToEdgeSupportMode() {
        return EdgeToEdgeSupportMode.FULL;
    }

    @Override
    public void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            blur3_updateColors();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    /** theme editor: colors this page shows (former ThemeDescription keys) */
    @Override
    public void addThemeColorKeys(HashSet<Integer> keys) {
        super.addThemeColorKeys(keys);
        keys.add(Theme.key_dialogBackground);
        keys.add(Theme.key_windowBackgroundWhite);
    }
}
