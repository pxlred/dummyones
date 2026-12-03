package com.metrolist.music.utils;

import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.PlaylistPage;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$scheduleRemoveFromPlaylist$1$1 extends SuspendLambda implements Function1 {
    public final /* synthetic */ CoroutineScope $$this$launch;
    public final /* synthetic */ String $browseId;
    public final /* synthetic */ Function1 $getSetVideoId;
    public final /* synthetic */ String $songId;
    public int I$0;
    public String L$0;
    public String L$1;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$scheduleRemoveFromPlaylist$1$1(Function1 function1, CoroutineScope coroutineScope, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.$getSetVideoId = function1;
        this.$$this$launch = coroutineScope;
        this.$songId = str;
        this.$browseId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SyncUtils$scheduleRemoveFromPlaylist$1$1(this.$getSetVideoId, this.$$this$launch, this.$songId, this.$browseId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((SyncUtils$scheduleRemoveFromPlaylist$1$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r0 == r12) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011c, code lost:
    
        if (r0 == r12) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #0 {all -> 0x0047, blocks: (B:29:0x007e, B:33:0x0091, B:36:0x00a1, B:37:0x00b0, B:39:0x00b6, B:44:0x00c9, B:46:0x00cd, B:14:0x003d, B:19:0x004e), top: B:70:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:29:0x007e, B:33:0x0091, B:36:0x00a1, B:37:0x00b0, B:39:0x00b6, B:44:0x00c9, B:46:0x00cd, B:14:0x003d, B:19:0x004e), top: B:70:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:29:0x007e, B:33:0x0091, B:36:0x00a1, B:37:0x00b0, B:39:0x00b6, B:44:0x00c9, B:46:0x00cd, B:14:0x003d, B:19:0x004e), top: B:70:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103 A[PHI: r0
      0x0103: PHI (r0v3 java.lang.String) = (r0v8 java.lang.String), (r0v15 java.lang.String), (r0v25 java.lang.String) binds: [B:54:0x00e0, B:28:0x007c, B:26:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e2 -> B:61:0x00ff). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x00f5 -> B:60:0x00fa). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object failure;
        String str;
        Object objM1033removeFromPlaylistBWLJW6A;
        int i;
        Object objCompletedLibrary;
        String str2;
        ListIterator listIterator;
        Object objPrevious;
        Object objM1025playlistgIAlus;
        Object objInvoke;
        byte b = this.label;
        Unit unit = Unit.INSTANCE;
        String str3 = this.$browseId;
        String str4 = this.$songId;
        byte b2 = 3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = (byte) 1;
            objInvoke = this.$getSetVideoId.invoke(this);
        } else {
            if (b != 1) {
                if (b == 2) {
                    i = this.I$0;
                    str2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objM1025playlistgIAlus = ((Result) obj).value;
                    this.L$0 = null;
                    this.L$1 = str2;
                    this.I$0 = i;
                    this.label = b2;
                    objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                    if (objCompletedLibrary == coroutineSingletons) {
                    }
                    ResultKt.throwOnFailure(objCompletedLibrary);
                    List list = ((PlaylistPage) objCompletedLibrary).songs;
                    listIterator = list.listIterator(list.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                        }
                    }
                    SongItem songItem = (SongItem) objPrevious;
                    if (songItem != null) {
                    }
                    if (failure instanceof Result.Failure) {
                    }
                    str = (String) failure;
                    if (str == null) {
                    }
                    return coroutineSingletons;
                }
                if (b == 3) {
                    i = this.I$0;
                    str2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objCompletedLibrary = ((Result) obj).value;
                    ResultKt.throwOnFailure(objCompletedLibrary);
                    List list2 = ((PlaylistPage) objCompletedLibrary).songs;
                    listIterator = list2.listIterator(list2.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                        }
                    }
                    SongItem songItem2 = (SongItem) objPrevious;
                    if (songItem2 != null) {
                    }
                    if (failure instanceof Result.Failure) {
                    }
                    str = (String) failure;
                    if (str == null) {
                    }
                    return coroutineSingletons;
                }
                if (b != 4) {
                    if (b != 5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1033removeFromPlaylistBWLJW6A = ((Result) obj).value;
                    ResultKt.throwOnFailure(objM1033removeFromPlaylistBWLJW6A);
                    return unit;
                }
                int i2 = this.I$0;
                String str5 = this.L$0;
                ResultKt.throwOnFailure(obj);
                String str6 = str5;
                i = i2;
                str = str6;
                i++;
                b2 = 3;
                if (i < b2) {
                    YouTube youTube = YouTube.INSTANCE;
                    this.L$0 = null;
                    this.L$1 = str4;
                    this.I$0 = i;
                    this.label = (byte) 2;
                    objM1025playlistgIAlus = youTube.m1025playlistgIAlus(str3, this);
                    if (objM1025playlistgIAlus != coroutineSingletons) {
                        str2 = str4;
                        this.L$0 = null;
                        this.L$1 = str2;
                        this.I$0 = i;
                        this.label = b2;
                        objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                        if (objCompletedLibrary == coroutineSingletons) {
                        }
                        ResultKt.throwOnFailure(objCompletedLibrary);
                        List list22 = ((PlaylistPage) objCompletedLibrary).songs;
                        listIterator = list22.listIterator(list22.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                            if (Intrinsics.areEqual(((SongItem) objPrevious).id, str2)) {
                                break;
                            }
                        }
                        SongItem songItem22 = (SongItem) objPrevious;
                        failure = songItem22 != null ? songItem22.setVideoId : null;
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        str = (String) failure;
                        if (str == null) {
                            if (i < 2) {
                                this.L$0 = str;
                                this.L$1 = null;
                                this.I$0 = i;
                                this.label = (byte) 4;
                                if (AwaitKt.delay(2000L, this) != coroutineSingletons) {
                                    int i3 = i;
                                    str5 = str;
                                    i2 = i3;
                                    String str62 = str5;
                                    i = i2;
                                    str = str62;
                                }
                            }
                            i++;
                            b2 = 3;
                            if (i < b2) {
                            }
                        } else {
                            if (str != null) {
                                Timber.Forest.getClass();
                                ConnectionPool.w(new Object[0]);
                                return unit;
                            }
                            YouTube youTube2 = YouTube.INSTANCE;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = (byte) 5;
                            objM1033removeFromPlaylistBWLJW6A = youTube2.m1033removeFromPlaylistBWLJW6A(str3, str4, str, this);
                        }
                    }
                }
                return coroutineSingletons;
            }
            ResultKt.throwOnFailure(obj);
            objInvoke = obj;
        }
        str = (String) objInvoke;
        if (str == null) {
            Timber.Forest.getClass();
            ConnectionPool.w(new Object[0]);
            i = 0;
            if (i < b2) {
            }
            return coroutineSingletons;
        }
        if (str != null) {
        }
    }
}
