package com.metrolist.music.viewmodels;

import com.metrolist.music.viewmodels.ArtistSongsViewModel$songs$lambda$1$$inlined$map$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class AutoPlaylistViewModel$likedSongs$lambda$1$$inlined$map$3$2$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ArtistSongsViewModel$songs$lambda$1$$inlined$map$1.AnonymousClass2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlaylistViewModel$likedSongs$lambda$1$$inlined$map$3$2$1(ArtistSongsViewModel$songs$lambda$1$$inlined$map$1.AnonymousClass2 anonymousClass2, Continuation continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
