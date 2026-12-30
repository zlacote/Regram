package org.telegram.messenger;

import org.telegram.tlgen.TLGen_DialogFilter;
import org.telegram.tlgen.TLGen_DialogFilter_dialogFilter;
import org.telegram.tlgen.TLGen_DialogFilter_dialogFilterChatlist;

/** The icon of a folder: the generated TL class keeps it on the concrete constructors only. */
public final class TlFilterIcons {

    public static String get(TLGen_DialogFilter filter) {
        if (filter instanceof TLGen_DialogFilter_dialogFilter) {
            return ((TLGen_DialogFilter_dialogFilter) filter).emoticon;
        }
        if (filter instanceof TLGen_DialogFilter_dialogFilterChatlist) {
            return ((TLGen_DialogFilter_dialogFilterChatlist) filter).emoticon;
        }
        return null;
    }

    public static void set(TLGen_DialogFilter filter, String emoticon) {
        if (filter instanceof TLGen_DialogFilter_dialogFilter) {
            ((TLGen_DialogFilter_dialogFilter) filter).emoticon = emoticon;
        } else if (filter instanceof TLGen_DialogFilter_dialogFilterChatlist) {
            ((TLGen_DialogFilter_dialogFilterChatlist) filter).emoticon = emoticon;
        }
    }
}
