package com.regram.messenger;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;

import com.exteragram.messenger.ExteraConfig;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Continues a list in the message field: after Enter on a "+ item" or "1. item" line the next line gets the marker.
 * Enter on an item with nothing but the marker removes the marker, which ends the list with an empty line.
 */
public class ListContinuation implements TextWatcher {

    // the space is required, so that a line starting with a phone number is not taken for an item
    private static final Pattern ITEM = Pattern.compile("^(?:\\+|(\\d{1,4})([.)])) (.*)$");

    private static final Pattern MARKER = Pattern.compile("^(?:\\+|\\d{1,4}[.)])$");

    private int newLineAt = -1;
    private boolean spaceDeleted;
    private boolean editing;

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        if (!editing) {
            spaceDeleted = count - after == 1 && s.charAt(start + count - 1) == ' ';
        }
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        if (editing) {
            return;
        }
        // one typed line break; keyboards may rewrite the word being composed along with it
        final boolean typed = count - before == 1 && s.charAt(start + count - 1) == '\n';
        newLineAt = typed ? start + count - 1 : -1;
    }

    @Override
    public void afterTextChanged(Editable s) {
        final int at = newLineAt;
        newLineAt = -1;
        if (!editing && spaceDeleted) {
            spaceDeleted = false;
            removeMarker(s);
            return;
        }
        if (editing || at < 0 || !ExteraConfig.getContinueLists() || Selection.getSelectionStart(s) != at + 1) {
            return;
        }
        int lineStart = at;
        while (lineStart > 0 && s.charAt(lineStart - 1) != '\n') {
            lineStart--;
        }
        final Matcher item = ITEM.matcher(s.subSequence(lineStart, at));
        if (!item.matches()) {
            return;
        }
        editing = true;
        try {
            if (item.group(3).isEmpty()) {
                s.delete(lineStart, at);
            } else {
                final String number = item.group(1);
                s.insert(at + 1, number == null ? "+ " : (Integer.parseInt(number) + 1) + item.group(2) + " ");
            }
        } finally {
            editing = false;
        }
    }

    private void removeMarker(Editable s) {
        final int cursor = Selection.getSelectionStart(s);
        if (!ExteraConfig.getContinueLists() || cursor <= 0 || cursor < s.length() && s.charAt(cursor) != '\n') {
            return;
        }
        int lineStart = cursor;
        while (lineStart > 0 && s.charAt(lineStart - 1) != '\n') {
            lineStart--;
        }
        if (MARKER.matcher(s.subSequence(lineStart, cursor)).matches()) {
            editing = true;
            try {
                s.delete(lineStart, cursor);
            } finally {
                editing = false;
            }
        }
    }
}
