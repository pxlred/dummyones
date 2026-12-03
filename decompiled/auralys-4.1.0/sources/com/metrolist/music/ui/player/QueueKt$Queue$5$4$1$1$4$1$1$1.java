package com.metrolist.music.ui.player;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.ExoPlayerImpl;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.menu.AlbumMenuKt;
import com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class QueueKt$Queue$5$4$1$1$4$1$1$1 extends SuspendLambda implements Function2 {
    public Object $coroutineScope;
    public final /* synthetic */ MutableState $currentItem$delegate;
    public Object $dismissBoxState;
    public final /* synthetic */ MutableState $dismissJob$delegate;
    public boolean $isListenTogetherGuest;
    public final /* synthetic */ List $mutableQueueWindows;
    public Object $playerConnection;
    public MutableState $processedDismiss$delegate;
    public final /* synthetic */ byte $r8$classId = 0;
    public Object $removedSongMsg;
    public Object $snackbarHostState;
    public final /* synthetic */ Object $undoStr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueKt$Queue$5$4$1$1$4$1$1$1(SwipeToDismissBoxState swipeToDismissBoxState, boolean z, PlayerConnection playerConnection, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, SnackbarHostState snackbarHostState, String str, String str2, SnapshotStateList snapshotStateList, Continuation continuation) {
        super(2, continuation);
        this.$dismissBoxState = swipeToDismissBoxState;
        this.$isListenTogetherGuest = z;
        this.$playerConnection = playerConnection;
        this.$coroutineScope = coroutineScope;
        this.$processedDismiss$delegate = mutableState;
        this.$currentItem$delegate = mutableState2;
        this.$dismissJob$delegate = mutableState3;
        this.$snackbarHostState = snackbarHostState;
        this.$removedSongMsg = str;
        this.$undoStr = str2;
        this.$mutableQueueWindows = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        List list = this.$mutableQueueWindows;
        Object obj2 = this.$undoStr;
        switch (b) {
            case 0:
                return new QueueKt$Queue$5$4$1$1$4$1$1$1((SwipeToDismissBoxState) this.$dismissBoxState, this.$isListenTogetherGuest, (PlayerConnection) this.$playerConnection, (CoroutineScope) this.$coroutineScope, this.$processedDismiss$delegate, this.$currentItem$delegate, this.$dismissJob$delegate, (SnackbarHostState) this.$snackbarHostState, (String) this.$removedSongMsg, (String) obj2, (SnapshotStateList) list, continuation);
            case 1:
                List list2 = this.$mutableQueueWindows;
                MutableState mutableState = this.$dismissJob$delegate;
                return new QueueKt$Queue$5$4$1$1$4$1$1$1(this.$currentItem$delegate, (MusicDatabase) obj2, list2, mutableState, continuation);
            default:
                MutableState mutableState2 = this.$dismissJob$delegate;
                return new QueueKt$Queue$5$4$1$1$4$1$1$1((SnapshotStateList) list, this.$currentItem$delegate, (MusicDatabase) obj2, mutableState2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                ((QueueKt$Queue$5$4$1$1$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return ((QueueKt$Queue$5$4$1$1$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a9 -> B:19:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x014d -> B:39:0x0150). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        MusicDatabase musicDatabase;
        Collection collection;
        List list2;
        MusicDatabase musicDatabase2;
        Collection arrayList;
        Iterator it2;
        byte b = this.$r8$classId;
        MutableState mutableState = this.$currentItem$delegate;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$undoStr;
        MutableState mutableState2 = this.$dismissJob$delegate;
        List list3 = this.$mutableQueueWindows;
        switch (b) {
            case 0:
                PlayerConnection playerConnection = (PlayerConnection) this.$playerConnection;
                ResultKt.throwOnFailure(obj);
                SwipeToDismissBoxValue currentValue = ((SwipeToDismissBoxState) this.$dismissBoxState).getCurrentValue();
                MutableState mutableState3 = this.$processedDismiss$delegate;
                if (!((Boolean) mutableState3.getValue()).booleanValue() && !this.$isListenTogetherGuest && (currentValue == SwipeToDismissBoxValue.StartToEnd || currentValue == SwipeToDismissBoxValue.EndToStart)) {
                    mutableState3.setValue(Boolean.TRUE);
                    ExoPlayerImpl playerSafe = playerConnection.getPlayerSafe();
                    MutableState mutableState4 = this.$currentItem$delegate;
                    playerSafe.removeMediaItem(((Timeline.Window) mutableState4.getValue()).firstPeriodIndex);
                    Job job = (Job) mutableState2.getValue();
                    if (job != null) {
                        job.cancel(null);
                    }
                    mutableState2.setValue(AwaitKt.launch$default((CoroutineScope) this.$coroutineScope, null, null, new QueueMenuKt$QueueMenu$7$1$1$1((SnackbarHostState) this.$snackbarHostState, (String) this.$removedSongMsg, (String) obj2, playerConnection, (SnapshotStateList) list3, mutableState4, (Continuation) null), 3));
                }
                if (currentValue == SwipeToDismissBoxValue.Settled) {
                    mutableState3.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                boolean z = this.$isListenTogetherGuest;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    List list4 = (List) mutableState.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    it = list4.iterator();
                    list = list3;
                    musicDatabase = (MusicDatabase) obj2;
                    collection = arrayList2;
                    if (it.hasNext()) {
                    }
                } else if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    MutableState mutableState5 = this.$processedDismiss$delegate;
                    Object next = this.$removedSongMsg;
                    it = (Iterator) this.$snackbarHostState;
                    collection = (Collection) this.$coroutineScope;
                    List list5 = (List) this.$playerConnection;
                    musicDatabase = (MusicDatabase) this.$dismissBoxState;
                    ResultKt.throwOnFailure(obj);
                    mutableState2 = mutableState5;
                    list = list5;
                    Object objPlaylistDuplicatesBatched = obj;
                    if (!((Collection) objPlaylistDuplicatesBatched).isEmpty()) {
                        collection.add(next);
                    }
                    if (it.hasNext()) {
                        next = it.next();
                        String str = ((Playlist) next).playlist.id;
                        this.$dismissBoxState = musicDatabase;
                        this.$playerConnection = list;
                        this.$coroutineScope = collection;
                        this.$snackbarHostState = it;
                        this.$removedSongMsg = next;
                        this.$processedDismiss$delegate = mutableState2;
                        this.$isListenTogetherGuest = true;
                        objPlaylistDuplicatesBatched = AlbumMenuKt.playlistDuplicatesBatched(musicDatabase, str, list, this);
                        if (objPlaylistDuplicatesBatched == coroutineSingletons) {
                        }
                        if (!((Collection) objPlaylistDuplicatesBatched).isEmpty()) {
                        }
                        if (it.hasNext()) {
                            List list6 = (List) collection;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                            Iterator it3 = list6.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(((Playlist) it3.next()).playlist.id);
                            }
                            mutableState2.setValue(CollectionsKt.toSet(arrayList3));
                            break;
                        }
                    }
                }
                break;
            default:
                boolean z2 = this.$isListenTogetherGuest;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    SnapshotStateList snapshotStateList = (SnapshotStateList) list3;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                    ListIterator listIterator = snapshotStateList.listIterator();
                    while (true) {
                        StateListIterator stateListIterator = (StateListIterator) listIterator;
                        if (stateListIterator.hasNext()) {
                            arrayList4.add(((Song) stateListIterator.next()).song.id);
                        } else {
                            List list7 = (List) mutableState.getValue();
                            list2 = arrayList4;
                            musicDatabase2 = (MusicDatabase) obj2;
                            arrayList = new ArrayList();
                            it2 = list7.iterator();
                            if (it2.hasNext()) {
                            }
                        }
                    }
                } else if (!z2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    MutableState mutableState6 = this.$processedDismiss$delegate;
                    Object next2 = this.$removedSongMsg;
                    it2 = (Iterator) this.$snackbarHostState;
                    arrayList = (Collection) this.$coroutineScope;
                    MusicDatabase musicDatabase3 = (MusicDatabase) this.$playerConnection;
                    list2 = (List) this.$dismissBoxState;
                    ResultKt.throwOnFailure(obj);
                    mutableState2 = mutableState6;
                    musicDatabase2 = musicDatabase3;
                    Object objPlaylistDuplicatesBatched2 = obj;
                    if (!((Collection) objPlaylistDuplicatesBatched2).isEmpty()) {
                        arrayList.add(next2);
                    }
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        String str2 = ((Playlist) next2).playlist.id;
                        this.$dismissBoxState = list2;
                        this.$playerConnection = musicDatabase2;
                        this.$coroutineScope = arrayList;
                        this.$snackbarHostState = it2;
                        this.$removedSongMsg = next2;
                        this.$processedDismiss$delegate = mutableState2;
                        this.$isListenTogetherGuest = true;
                        objPlaylistDuplicatesBatched2 = AlbumMenuKt.playlistDuplicatesBatched(musicDatabase2, str2, list2, this);
                        if (objPlaylistDuplicatesBatched2 == coroutineSingletons) {
                        }
                        if (!((Collection) objPlaylistDuplicatesBatched2).isEmpty()) {
                        }
                        if (it2.hasNext()) {
                            List list8 = (List) arrayList;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                            Iterator it4 = list8.iterator();
                            while (it4.hasNext()) {
                                arrayList5.add(((Playlist) it4.next()).playlist.id);
                            }
                            mutableState2.setValue(CollectionsKt.toSet(arrayList5));
                            break;
                        }
                    }
                }
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueKt$Queue$5$4$1$1$4$1$1$1(MutableState mutableState, MusicDatabase musicDatabase, List list, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$currentItem$delegate = mutableState;
        this.$undoStr = musicDatabase;
        this.$mutableQueueWindows = list;
        this.$dismissJob$delegate = mutableState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueKt$Queue$5$4$1$1$4$1$1$1(SnapshotStateList snapshotStateList, MutableState mutableState, MusicDatabase musicDatabase, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$mutableQueueWindows = snapshotStateList;
        this.$currentItem$delegate = mutableState;
        this.$undoStr = musicDatabase;
        this.$dismissJob$delegate = mutableState2;
    }
}
