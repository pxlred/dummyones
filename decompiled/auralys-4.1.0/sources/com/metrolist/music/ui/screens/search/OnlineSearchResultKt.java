package com.metrolist.music.ui.screens.search;

import androidx.compose.runtime.MutableState;
import com.metrolist.innertube.YouTube;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class OnlineSearchResultKt {
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void OnlineSearchResult(com.metrolist.music.viewmodels.OnlineSearchViewModel r118, androidx.lifecycle.SavedStateHandle r119, androidx.compose.runtime.Composer r120, int r121) {
        /*
            Method dump skipped, instructions count: 2283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.ui.screens.search.OnlineSearchResultKt.OnlineSearchResult(com.metrolist.music.viewmodels.OnlineSearchViewModel, androidx.lifecycle.SavedStateHandle, androidx.compose.runtime.Composer, int):void");
    }

    public static final String OnlineSearchResult$lambda$24(MutableState mutableState) {
        YouTube.SearchFilter searchFilter = (YouTube.SearchFilter) mutableState.getValue();
        if (searchFilter != null) {
            return searchFilter.value;
        }
        return null;
    }
}
