/*
 * This is the source code of Telegram for Android v. 5.x.x.
 * It is licensed under GNU GPL v. 2 or later.
 * You should have received a copy of the license in this archive (see LICENSE).
 *
 * Copyright Nikolai Kudashov, 2013-2018.
 */

package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BotWebViewVibrationEffect;
import org.telegram.messenger.LocaleController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.SimpleActionBarDoneButton;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Components.LayoutHelper;
<<<<<<< HEAD
import org.telegram.ui.Components.OutlineTextContainerView;
||||||| 21f7d109
=======
import org.telegram.ui.Components.SectionsScrollView;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

import java.util.ArrayList;
import java.util.HashSet;

public class ChangeNameActivity extends BaseFragment {

<<<<<<< HEAD
    private EditTextBoldCursor firstNameField;
    private OutlineTextContainerView firstNameFieldContainer;

    private EditTextBoldCursor lastNameField;
    private OutlineTextContainerView lastNameFieldContainer;

    private View headerLabelView;
    private View doneButton;
||||||| 21f7d109
    private EditTextBoldCursor firstNameField;
    private EditTextBoldCursor lastNameField;
    private View headerLabelView;
    private View doneButton;
=======
    private EditTextCell firstNameField;
    private EditTextCell lastNameField;
    private SimpleActionBarDoneButton doneButton;
    private SectionsScrollView scrollView;
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

    private Theme.ResourcesProvider resourcesProvider;

    private final static int done_button = 1;

    private int shiftDp = -4;

    /** Names keep the keyboard's suggestions. */
    private static final int NAME_INPUT_TYPE = InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT;

    public ChangeNameActivity(Theme.ResourcesProvider resourcesProvider) {
        this.resourcesProvider = resourcesProvider;
    }

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    protected SectionsScrollView getScrollViewForSimpleGlass() {
        return scrollView;
    }

    @Override
    public WindowInsetsCompat onInsetsInternal(@NonNull View view, @NonNull WindowInsetsCompat windowInsets) {
        final WindowInsetsCompat result = super.onInsetsInternal(view, windowInsets);
        // an edge-to-edge screen is not resized for the keyboard: the fields scroll above it
        final int imeInset = windowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        if (scrollView != null && imeInset > mSystemInsets.bottom) {
            scrollView.setPadding(scrollView.getPaddingLeft(), scrollView.getPaddingTop(), scrollView.getPaddingRight(), scrollView.getPaddingBottom() + imeInset - mSystemInsets.bottom);
        }
        return result;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        simpleActionBar.setTitle(LocaleController.getString(R.string.EditName));
        simpleActionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                } else if (id == done_button) {
                    processDone();
                }
            }
        });
        doneButton = simpleActionBar.createDoneButton(done_button, LocaleController.getString(R.string.Done));

        TLGen_User user = MessagesController.getInstance(currentAccount).getUser(UserConfig.getInstance(currentAccount).getClientUserId());
        if (user == null) {
            user = UserConfig.getInstance(currentAccount).getCurrentUser();
        }

        final FrameLayout frameLayout = new FrameLayout(context);
        fragmentView = frameLayout;

<<<<<<< HEAD
        firstNameFieldContainer = new OutlineTextContainerView(context);
        firstNameFieldContainer.setText(LocaleController.getString(R.string.FirstName));
        linearLayout.addView(firstNameFieldContainer, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 24, 24, 24, 0));

        firstNameField = new EditTextBoldCursor(context) {
||||||| 21f7d109
        firstNameField = new EditTextBoldCursor(context) {
=======
        final SectionsScrollView.SectionsLinearLayout contentLayout = new SectionsScrollView.SectionsLinearLayout(context);
        contentLayout.setOrientation(LinearLayout.VERTICAL);
        scrollView = new SectionsScrollView(context, contentLayout, resourcesProvider, false);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        ThemeBind.backgroundColor(scrollView, Theme.key_windowBackgroundGray, resourcesProvider);
        scrollView.addView(contentLayout, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        frameLayout.addView(scrollView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        firstNameField = new EditTextCell(context, LocaleController.getString(R.string.FirstName), false, false, -1, resourcesProvider) {
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
            @Override
            protected void onTextChanged(CharSequence newText) {
                super.onTextChanged(newText);
                checkDone(true);
            }
        };
<<<<<<< HEAD
        firstNameField.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        ThemeBind.textColor(firstNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        firstNameField.setBackground(null);
        firstNameField.setMaxLines(1);
        firstNameField.setLines(1);
        firstNameField.setSingleLine(true);
        firstNameField.setInputType(InputType.TYPE_TEXT_FLAG_CAP_SENTENCES | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT);
        firstNameField.setImeOptions(EditorInfo.IME_ACTION_NEXT);
        ThemeBind.cursorColor(firstNameField, Theme.key_windowBackgroundWhiteInputFieldActivated, resourcesProvider);
        firstNameField.setCursorWidth(1.5f);
        firstNameField.setCursorSize(AndroidUtilities.dp(20));
        firstNameField.setGravity(LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT);
        firstNameField.setOnFocusChangeListener((v, hasFocus) -> firstNameFieldContainer.animateSelection(hasFocus ? 1 : 0));
        int padding = AndroidUtilities.dp(16);
        firstNameField.setPadding(padding, padding, padding, padding);
        firstNameFieldContainer.addView(firstNameField, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        firstNameFieldContainer.attachEditText(firstNameField);
        firstNameField.setOnEditorActionListener((textView, i, keyEvent) -> {
            if (i == EditorInfo.IME_ACTION_NEXT || i == EditorInfo.IME_ACTION_DONE) {
                doneButton.performClick();
||||||| 21f7d109
        firstNameField.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        ThemeBind.hintTextColor(firstNameField, Theme.key_windowBackgroundWhiteHintText, resourcesProvider);
        ThemeBind.textColor(firstNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        firstNameField.setBackgroundDrawable(null);
        ThemeBind.lineColors(firstNameField, Theme.key_windowBackgroundWhiteInputField, Theme.key_windowBackgroundWhiteInputFieldActivated, Theme.key_text_RedRegular, getResourceProvider());
        firstNameField.setMaxLines(1);
        firstNameField.setLines(1);
        firstNameField.setSingleLine(true);
        firstNameField.setGravity(LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT);
        firstNameField.setInputType(InputType.TYPE_TEXT_FLAG_CAP_SENTENCES | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT);
        firstNameField.setImeOptions(EditorInfo.IME_ACTION_NEXT);
        firstNameField.setHint(LocaleController.getString(R.string.FirstName));
        ThemeBind.cursorColor(firstNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        firstNameField.setCursorSize(AndroidUtilities.dp(20));
        firstNameField.setCursorWidth(1.5f);
        linearLayout.addView(firstNameField, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 36, 24, 24, 24, 0));
        firstNameField.setOnEditorActionListener((textView, i, keyEvent) -> {
            if (i == EditorInfo.IME_ACTION_NEXT) {
                lastNameField.requestFocus();
                lastNameField.setSelection(lastNameField.length());
=======
        ThemeBind.backgroundColor(firstNameField, Theme.key_windowBackgroundWhite, resourcesProvider);
        firstNameField.setDivider(true);
        firstNameField.editText.setInputType(NAME_INPUT_TYPE);
        firstNameField.editText.setImeOptions(EditorInfo.IME_ACTION_NEXT);
        firstNameField.editText.setOnEditorActionListener((textView, i, keyEvent) -> {
            if (i == EditorInfo.IME_ACTION_NEXT) {
                lastNameField.editText.requestFocus();
                lastNameField.editText.setSelection(lastNameField.editText.length());
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
                return true;
            }
            return false;
        });
        contentLayout.addView(firstNameField, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

<<<<<<< HEAD
        lastNameFieldContainer = new OutlineTextContainerView(context);
        lastNameFieldContainer.setText(LocaleController.getString(R.string.LastName));
        linearLayout.addView(lastNameFieldContainer, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 24, 24, 24, 0));

        lastNameField = new EditTextBoldCursor(context) {
            @Override
            protected Theme.ResourcesProvider getResourcesProvider() {
                return resourcesProvider;
            }
        };
        lastNameField.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        ThemeBind.textColor(lastNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        lastNameField.setBackground(null);
        lastNameField.setMaxLines(1);
        lastNameField.setLines(1);
        lastNameField.setSingleLine(true);
        lastNameField.setInputType(InputType.TYPE_TEXT_FLAG_CAP_SENTENCES | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT);
        lastNameField.setImeOptions(EditorInfo.IME_ACTION_NEXT);
        ThemeBind.cursorColor(lastNameField, Theme.key_windowBackgroundWhiteInputFieldActivated, resourcesProvider);
        lastNameField.setCursorWidth(1.5f);
        lastNameField.setCursorSize(AndroidUtilities.dp(20));
        lastNameField.setGravity(LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT);
        lastNameField.setOnFocusChangeListener((v, hasFocus) -> lastNameFieldContainer.animateSelection(hasFocus ? 1 : 0));
        lastNameField.setPadding(padding, padding, padding, padding);
        lastNameFieldContainer.addView(lastNameField, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        lastNameFieldContainer.attachEditText(lastNameField);
        lastNameField.setOnEditorActionListener((textView, i, keyEvent) -> {
            if (i == EditorInfo.IME_ACTION_DONE) {
                doneButton.performClick();
                return true;
            }
            return false;
        });
||||||| 21f7d109
        lastNameField = new EditTextBoldCursor(context) {
            @Override
            protected Theme.ResourcesProvider getResourcesProvider() {
                return resourcesProvider;
            }
        };
        lastNameField.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        ThemeBind.hintTextColor(lastNameField, Theme.key_windowBackgroundWhiteHintText, resourcesProvider);
        ThemeBind.textColor(lastNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        lastNameField.setBackgroundDrawable(null);
        ThemeBind.lineColors(lastNameField, Theme.key_windowBackgroundWhiteInputField, Theme.key_windowBackgroundWhiteInputFieldActivated, Theme.key_text_RedRegular, getResourceProvider());
        lastNameField.setMaxLines(1);
        lastNameField.setLines(1);
        lastNameField.setSingleLine(true);
        lastNameField.setGravity(LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT);
        lastNameField.setInputType(InputType.TYPE_TEXT_FLAG_CAP_SENTENCES | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT);
        lastNameField.setImeOptions(EditorInfo.IME_ACTION_DONE);
        lastNameField.setHint(LocaleController.getString(R.string.LastName));
        ThemeBind.cursorColor(lastNameField, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        lastNameField.setCursorSize(AndroidUtilities.dp(20));
        lastNameField.setCursorWidth(1.5f);
        linearLayout.addView(lastNameField, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 36, 24, 16, 24, 0));
        lastNameField.setOnEditorActionListener((textView, i, keyEvent) -> {
            if (i == EditorInfo.IME_ACTION_DONE) {
                doneButton.performClick();
                return true;
            }
            return false;
        });
=======
        lastNameField = new EditTextCell(context, LocaleController.getString(R.string.LastName), false, false, -1, resourcesProvider);
        ThemeBind.backgroundColor(lastNameField, Theme.key_windowBackgroundWhite, resourcesProvider);
        lastNameField.editText.setInputType(NAME_INPUT_TYPE);
        lastNameField.whenHitEnter(this::processDone);
        contentLayout.addView(lastNameField, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

        if (user != null) {
            firstNameField.setText(user.first_name);
            firstNameField.editText.setSelection(firstNameField.editText.length());
            lastNameField.setText(user.last_name);
        }
        checkDone(false);

        return fragmentView;
    }

    private void checkDone(boolean animated) {
        if (doneButton == null || firstNameField == null) return;
        doneButton.setActive(!TextUtils.isEmpty(firstNameField.getText()), animated);
    }

    private void processDone() {
        if (TextUtils.isEmpty(firstNameField.getText())) {
            BotWebViewVibrationEffect.APP_ERROR.vibrate();
            AndroidUtilities.shakeViewSpring(firstNameField, shiftDp = -shiftDp);
            return;
        }
        saveName();
        finishFragment();
    }

    @Override
    public void onResume() {
        super.onResume();
        SharedPreferences preferences = MessagesController.getGlobalMainSettings();
        boolean animations = preferences.getBoolean("view_animations", true);
        if (!animations) {
            firstNameField.editText.requestFocus();
            AndroidUtilities.showKeyboard(firstNameField.editText);
        }
    }

    private void saveName() {
        TLGen_User currentUser = UserConfig.getInstance(currentAccount).getCurrentUser();
        if (currentUser == null || lastNameField.getText() == null || firstNameField.getText() == null) {
            return;
        }
        String newFirst = firstNameField.getText().toString();
        String newLast = lastNameField.getText().toString();
        if (currentUser.first_name != null && currentUser.first_name.equals(newFirst) && currentUser.last_name != null && currentUser.last_name.equals(newLast)) {
            return;
        }
        TLMethod_account_updateProfile req = new TLMethod_account_updateProfile();
        currentUser.first_name = req.first_name = newFirst;
        currentUser.last_name = req.last_name = newLast;
        TLGen_User user = MessagesController.getInstance(currentAccount).getUser(UserConfig.getInstance(currentAccount).getClientUserId());
        if (user != null) {
            user.first_name = req.first_name;
            user.last_name = req.last_name;
        }
        UserConfig.getInstance(currentAccount).saveConfig(true);
        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.updateInterfaces, MessagesController.UPDATE_MASK_NAME);
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> {

        });
    }

    @Override
    public Theme.ResourcesProvider getResourceProvider() {
        return resourcesProvider;
    }

    @Override
    public void onTransitionAnimationEnd(boolean isOpen, boolean backward) {
        if (isOpen) {
            AndroidUtilities.runOnUIThread(() -> {
                if (firstNameField != null) {
                    firstNameField.editText.requestFocus();
                    AndroidUtilities.showKeyboard(firstNameField.editText);
                }
            }, 100);
        }
    }

    @Override
    public ArrayList<ThemeDescription> getThemeDescriptions() {
        return new ArrayList<>();
    }

    /** theme editor: colors this page shows (former ThemeDescription keys) */
    @Override
    public void addThemeColorKeys(HashSet<Integer> keys) {
        super.addThemeColorKeys(keys);
        keys.add(Theme.key_windowBackgroundGray);
        keys.add(Theme.key_windowBackgroundWhite);
        keys.add(Theme.key_windowBackgroundWhiteBlackText);
        keys.add(Theme.key_windowBackgroundWhiteHintText);
    }
}
