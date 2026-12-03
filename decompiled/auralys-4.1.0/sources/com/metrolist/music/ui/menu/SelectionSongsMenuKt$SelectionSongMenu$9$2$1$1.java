package com.metrolist.music.ui.menu;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$13$1;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SelectionSongsMenuKt$SelectionSongMenu$9$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function0 $clearAction;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ MusicDatabase $database;
    public final /* synthetic */ ParcelableSnapshotMutableIntState $deleteProgress$delegate;
    public final /* synthetic */ String $deletedNSongsTemplate;
    public final /* synthetic */ MutableState $isDeleting$delegate;
    public final /* synthetic */ Function0 $onDismiss;
    public final /* synthetic */ MutableState $showDeleteUploadedDialog$delegate;
    public final /* synthetic */ List $songsToDelete;
    public int I$0;
    public Ref$IntRef L$0;
    public ParcelableSnapshotMutableIntState L$2;
    public MusicDatabase L$3;
    public Iterator L$4;
    public Song L$6;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionSongsMenuKt$SelectionSongMenu$9$2$1$1(List list, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MusicDatabase musicDatabase, Context context, String str, Function0 function0, Function0 function02, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$songsToDelete = list;
        this.$deleteProgress$delegate = parcelableSnapshotMutableIntState;
        this.$database = musicDatabase;
        this.$context = context;
        this.$deletedNSongsTemplate = str;
        this.$onDismiss = function0;
        this.$clearAction = function02;
        this.$isDeleting$delegate = mutableState;
        this.$showDeleteUploadedDialog$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionSongsMenuKt$SelectionSongMenu$9$2$1$1(this.$songsToDelete, this.$deleteProgress$delegate, this.$database, this.$context, this.$deletedNSongsTemplate, this.$onDismiss, this.$clearAction, this.$isDeleting$delegate, this.$showDeleteUploadedDialog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionSongsMenuKt$SelectionSongMenu$9$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        r11 = com.metrolist.innertube.YouTube.INSTANCE;
        r18.L$0 = r12;
        r18.L$2 = r1;
        r18.L$3 = r7;
        r18.L$4 = r6;
        r18.L$6 = r5;
        r18.I$0 = r10;
        r18.label = 1;
        r8 = r11.m1003deleteUploadedSonggIAlus(r8, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        if (r8 != r9) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        r8 = r1;
        r1 = r10;
        r10 = r8;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ca, code lost:
    
        return r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0077 -> B:21:0x007c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MusicDatabase musicDatabase;
        int i;
        Ref$IntRef ref$IntRef;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        Iterator it;
        boolean zHasNext;
        int i2;
        byte b = this.label;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            Iterator it2 = this.$songsToDelete.iterator();
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = this.$deleteProgress$delegate;
            musicDatabase = this.$database;
            i = 0;
            ref$IntRef = ref$IntRef2;
            parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
            it = it2;
            while (true) {
                zHasNext = it.hasNext();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zHasNext) {
                }
                i = i2;
            }
        } else {
            if (b != 1) {
                if (b == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i3 = this.I$0;
            Song song = this.L$6;
            it = this.L$4;
            musicDatabase = this.L$3;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = this.L$2;
            Ref$IntRef ref$IntRef3 = this.L$0;
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((Result) obj).value;
            if (!(obj2 instanceof Result.Failure)) {
                ((Boolean) obj2).getClass();
                musicDatabase.query(new SongMenuKt$$ExternalSyntheticLambda75(song, (byte) 3));
                ref$IntRef3.element++;
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4 = parcelableSnapshotMutableIntState3;
            i = i3;
            parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState4;
            ref$IntRef = ref$IntRef3;
            while (true) {
                zHasNext = it.hasNext();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (zHasNext) {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                    PlayerKt$BottomSheetPlayer$13$1 playerKt$BottomSheetPlayer$13$1 = new PlayerKt$BottomSheetPlayer$13$1(this.$context, this.$deletedNSongsTemplate, ref$IntRef, this.$onDismiss, this.$clearAction, this.$isDeleting$delegate, this.$showDeleteUploadedDialog$delegate, (Continuation) null);
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$6 = null;
                    this.label = (byte) 2;
                    if (AwaitKt.withContext(handlerContext, playerKt$BottomSheetPlayer$13$1, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    Object next = it.next();
                    i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    song = (Song) next;
                    parcelableSnapshotMutableIntState.setIntValue(i2);
                    String str = song.song.uploadEntityId;
                    if (str != null) {
                        break;
                    }
                    i = i2;
                }
            }
        }
    }
}
