package com.metrolist.innertubex.extraction;

import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class UnavailableTokenProvider implements TokenProvider {
    public static final UnavailableTokenProvider INSTANCE = new UnavailableTokenProvider();

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public final Object getPoToken(String str, String str2, Continuation continuation) {
        return null;
    }
}
