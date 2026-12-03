package androidx.compose.foundation;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.WindowRecomposer_androidKt;
import androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.innertubex.extraction.InnerTubeExtractor;
import com.metrolist.lrclib.LrcLib$getAllLyrics$$inlined$sortedByDescending$1;
import com.metrolist.music.constants.AddToPlaylistPosition;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.ui.menu.AddToPlaylistDialogKt$AddToPlaylistDialog$6$1$1$1$2;
import com.metrolist.music.ui.menu.AlbumMenuKt;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$executeSyncLibrarySongs$2$2$1$1;
import com.metrolist.music.utils.SyncUtils$executeSyncLikedSongs$2$1;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.NewReleaseViewModel;
import dagger.hilt.EntryPoints;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.HexFormatKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MutatorMutex {
    public final AtomicReference currentMutator = new AtomicReference(null);
    public final MutexImpl mutex = new MutexImpl();

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Mutator {
        public final Job job;
        public final MutatePriority priority;

        public Mutator(MutatePriority mutatePriority, Job job) {
            this.priority = mutatePriority;
            this.job = job;
        }
    }

    public final Object mutate(MutatePriority mutatePriority, Function1 function1, ContinuationImpl continuationImpl) {
        return AwaitKt.coroutineScope(new AnonymousClass2(mutatePriority, this, function1, null), continuationImpl);
    }

    public final void tryMutateOrCancel(Mutator mutator) {
        while (true) {
            AtomicReference atomicReference = this.currentMutator;
            Mutator mutator2 = (Mutator) atomicReference.get();
            if (mutator2 != null && mutator.priority.compareTo(mutator2.priority) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(mutator2, mutator)) {
                if (atomicReference.get() != mutator2) {
                    break;
                }
            }
            if (mutator2 != null) {
                mutator2.job.cancel(new MutationInterruptedException("Mutation interrupted", (byte) 1));
                return;
            }
            return;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.MutatorMutex$mutate$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $block;
        public Object $priority;
        public final /* synthetic */ byte $r8$classId;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public byte label;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MusicDatabase musicDatabase, AddToPlaylistPosition addToPlaylistPosition, SyncUtils syncUtils, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 3;
            this.L$1 = mutableState;
            this.L$2 = mutableState2;
            this.L$0 = mutableState3;
            this.L$3 = musicDatabase;
            this.this$0 = addToPlaylistPosition;
            this.$priority = syncUtils;
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$block;
            switch (b) {
                case 0:
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((MutatePriority) this.$priority, (MutatorMutex) this.this$0, (Function1) obj2, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                case 1:
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2((ContentResolver) this.L$0, (Uri) this.L$3, (WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1) this.this$0, (BufferedChannel) this.$priority, (Context) obj2, continuation);
                    anonymousClass22.L$2 = obj;
                    return anonymousClass22;
                case 2:
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2(obj2, continuation, (byte) 2);
                    anonymousClass23.L$2 = obj;
                    return anonymousClass23;
                case 3:
                    return new AnonymousClass2((MutableState) this.L$1, (MutableState) this.L$2, (MutableState) this.L$0, (MusicDatabase) this.L$3, (AddToPlaylistPosition) this.this$0, (SyncUtils) this.$priority, (Function0) obj2, continuation);
                case 4:
                    return new AnonymousClass2((MusicDatabase) this.L$0, (PlaylistEntity) this.L$3, (Function1) obj2, (Function0) this.this$0, (MutableState) this.$priority, continuation);
                case 5:
                    return new AnonymousClass2(obj2, continuation, (byte) 5);
                default:
                    return new AnonymousClass2((MusicDatabase) this.$priority, (NewReleaseViewModel) obj2, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
            }
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        /* JADX WARN: Code restructure failed: missing block: B:127:0x0358, code lost:
        
            if (r0.addSongsToPlaylist(r4, r2, false, r20) != r12) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
        
            if (r0 == r12) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:214:0x0559, code lost:
        
            if (r1.emit(r7, r20) == r12) goto L215;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:102:0x02b4  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x033f A[LOOP:4: B:123:0x0339->B:125:0x033f, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:185:0x04ab  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0525  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x0526  */
        /* JADX WARN: Removed duplicated region for block: B:213:0x0533 A[Catch: all -> 0x04e7, TRY_LEAVE, TryCatch #4 {all -> 0x04e7, blocks: (B:197:0x04e1, B:207:0x0516, B:211:0x052b, B:213:0x0533, B:203:0x04f8, B:206:0x050d), top: B:266:0x04d2 }] */
        /* JADX WARN: Removed duplicated region for block: B:216:0x055d A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:260:0x0484 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0190  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0223 A[Catch: Exception -> 0x0142, LOOP:1: B:82:0x021d->B:84:0x0223, LOOP_END, TryCatch #8 {Exception -> 0x0142, blocks: (B:43:0x0138, B:81:0x020e, B:82:0x021d, B:84:0x0223, B:85:0x022f), top: B:273:0x0138 }] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x026f  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x027c A[Catch: Exception -> 0x0293, TryCatch #7 {Exception -> 0x0293, blocks: (B:39:0x0119, B:91:0x0273, B:93:0x027c, B:94:0x0281), top: B:271:0x0119 }] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x02a4  */
        /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v55, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.foundation.MutatorMutex] */
        /* JADX WARN: Type inference failed for: r1v101 */
        /* JADX WARN: Type inference failed for: r1v11, types: [java.util.concurrent.atomic.AtomicReference] */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v35 */
        /* JADX WARN: Type inference failed for: r1v37 */
        /* JADX WARN: Type inference failed for: r1v42, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r2v64 */
        /* JADX WARN: Type inference failed for: r2v65 */
        /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v20, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v51 */
        /* JADX WARN: Type inference failed for: r3v52 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x0559 -> B:198:0x04e4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Function1 function1;
            Object obj2;
            Mutator mutator;
            MutatorMutex mutatorMutex;
            MutatorMutex mutatorMutex2;
            Object objInvoke;
            FlowCollector flowCollector;
            Object bufferedChannelIterator;
            Object objHasNext;
            FlowCollector flowCollector2;
            ChannelIterator channelIterator;
            DeferredCoroutine deferredCoroutineAsync$default;
            ListBuilder listBuilderCreateListBuilder;
            Object objAwait;
            ListBuilder listBuilder;
            ListBuilder listBuilder2;
            ?? r1;
            InnerTubeExtractor innerTubeExtractor;
            Object objPrewarm$fetchConfig;
            String strM;
            ListBuilder listBuilder3;
            Object objFirstOrNull;
            Object objInvoke2;
            Playlist playlist;
            MutableState mutableState;
            Iterator it;
            Object objIsLoggedIn;
            Object objM1522withRetryBWLJW6A;
            Object obj3;
            List listReversed;
            Object objLibrarySongEntitiesByNameAsc;
            Object obj4;
            Set set;
            Set setIdsRemovedRemotely;
            List list;
            Set set2;
            Object obj5;
            Set set3;
            MusicDatabase musicDatabase;
            SyncUtils$executeSyncLibrarySongs$2$2$1$1 syncUtils$executeSyncLibrarySongs$2$2$1$1;
            SyncUtils syncUtils;
            Set set4;
            List list2;
            Iterator it2;
            Object objM1023newReleaseAlbumsIoAF18A;
            Object obj6;
            NewReleaseViewModel newReleaseViewModel;
            List list3;
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            Object objFirst;
            Throwable thM1866exceptionOrNullimpl;
            byte b = this.$r8$classId;
            byte b2 = 3;
            int i = 0;
            Unit unit = Unit.INSTANCE;
            Object obj7 = this.$block;
            ?? r12 = "call to 'resume' before 'invoke' with coroutine";
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r2 = 1;
            boolean z = true;
            byte b3 = 2;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    MutatorMutex mutatorMutex3 = (MutatorMutex) this.this$0;
                    ?? r3 = this.label;
                    try {
                        try {
                            if (r3 == 0) {
                                ResultKt.throwOnFailure(obj);
                                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                MutatePriority mutatePriority = (MutatePriority) this.$priority;
                                CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
                                element.getClass();
                                Mutator mutator2 = new Mutator(mutatePriority, (Job) element);
                                mutatorMutex3.tryMutateOrCancel(mutator2);
                                MutexImpl mutexImpl = mutatorMutex3.mutex;
                                function1 = (Function1) obj7;
                                this.L$0 = mutator2;
                                this.L$1 = mutexImpl;
                                this.L$2 = function1;
                                this.L$3 = mutatorMutex3;
                                this.label = (byte) 1;
                                if (mutexImpl.lock(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                obj2 = mutexImpl;
                                mutatorMutex = mutatorMutex3;
                                mutator = mutator2;
                            } else {
                                if (r3 != 1) {
                                    if (r3 != 2) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    mutatorMutex2 = (MutatorMutex) this.L$2;
                                    Mutex mutex = (Mutex) this.L$1;
                                    Mutator mutator3 = (Mutator) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    objInvoke = obj;
                                    r2 = mutex;
                                    r3 = mutator3;
                                    while (!r12.compareAndSet(r3, null) && r12.get() == r3) {
                                    }
                                    r2.unlock(null);
                                    return objInvoke;
                                }
                                MutatorMutex mutatorMutex4 = (MutatorMutex) this.L$3;
                                Function1 function12 = (Function1) this.L$2;
                                Object obj8 = (Mutex) this.L$1;
                                Mutator mutator4 = (Mutator) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                function1 = function12;
                                mutatorMutex = mutatorMutex4;
                                obj2 = obj8;
                                mutator = mutator4;
                            }
                            mutatorMutex2 = mutatorMutex;
                            this.L$0 = mutator;
                            this.L$1 = obj2;
                            this.L$2 = mutatorMutex2;
                            this.L$3 = null;
                            this.label = (byte) 2;
                            objInvoke = function1.invoke(this);
                            r2 = obj2;
                            r3 = mutator;
                            if (objInvoke == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            while (!r12.compareAndSet(r3, null)) {
                            }
                            r2.unlock(null);
                            return objInvoke;
                        } catch (Throwable th) {
                            r2.unlock(null);
                            throw th;
                        }
                    } finally {
                        AtomicReference atomicReference = r12.currentMutator;
                        while (!atomicReference.compareAndSet(r3, null) && atomicReference.get() == r3) {
                        }
                    }
                case 1:
                    WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 = (WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1) this.this$0;
                    ContentResolver contentResolver = (ContentResolver) this.L$0;
                    byte b4 = this.label;
                    try {
                        if (b4 == 0) {
                            ResultKt.throwOnFailure(obj);
                            flowCollector = (FlowCollector) this.L$2;
                            contentResolver.registerContentObserver((Uri) this.L$3, false, windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1);
                            bufferedChannelIterator = ((BufferedChannel) this.$priority).new BufferedChannelIterator();
                            this.L$2 = flowCollector;
                            this.L$1 = bufferedChannelIterator;
                            this.label = (byte) 1;
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = (BufferedChannel.BufferedChannelIterator) bufferedChannelIterator;
                            objHasNext = bufferedChannelIterator2.hasNext(this);
                            if (objHasNext != coroutineSingletons) {
                            }
                        } else if (b4 == 1) {
                            channelIterator = (ChannelIterator) this.L$1;
                            flowCollector2 = (FlowCollector) this.L$2;
                            ResultKt.throwOnFailure(obj);
                            objHasNext = obj;
                            if (((Boolean) objHasNext).booleanValue()) {
                            }
                        } else {
                            if (b4 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj9 = (ChannelIterator) this.L$1;
                            flowCollector2 = (FlowCollector) this.L$2;
                            ResultKt.throwOnFailure(obj);
                            Object obj10 = obj9;
                            bufferedChannelIterator = obj10;
                            flowCollector = flowCollector2;
                            this.L$2 = flowCollector;
                            this.L$1 = bufferedChannelIterator;
                            this.label = (byte) 1;
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator22 = (BufferedChannel.BufferedChannelIterator) bufferedChannelIterator;
                            objHasNext = bufferedChannelIterator22.hasNext(this);
                            if (objHasNext != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            flowCollector2 = flowCollector;
                            channelIterator = bufferedChannelIterator22;
                            if (((Boolean) objHasNext).booleanValue()) {
                                return unit;
                            }
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) channelIterator;
                            bufferedChannelIterator3.next();
                            MutableScatterMap mutableScatterMap = WindowRecomposer_androidKt.animationScale;
                            Float f = new Float(Settings.Global.getFloat(((Context) obj7).getContentResolver(), "animator_duration_scale", 1.0f));
                            this.L$2 = flowCollector2;
                            this.L$1 = bufferedChannelIterator3;
                            this.label = (byte) 2;
                            obj10 = bufferedChannelIterator3;
                            break;
                        }
                    } finally {
                        contentResolver.unregisterContentObserver(windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1);
                    }
                case 2:
                    InnerTubeExtractor innerTubeExtractor2 = (InnerTubeExtractor) obj7;
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$2;
                    byte b5 = this.label;
                    try {
                        if (b5 == 0) {
                            ResultKt.throwOnFailure(obj);
                            deferredCoroutineAsync$default = AwaitKt.async$default(coroutineScope2, null, new SyncUtils.AnonymousClass2(innerTubeExtractor2, continuation, (byte) 20), 3);
                            this.L$2 = null;
                            this.L$1 = deferredCoroutineAsync$default;
                            this.label = (byte) 1;
                            if (unit == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (b5 != 1) {
                                if (b5 != 2) {
                                    if (b5 != 3) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ?? r0 = (List) this.$priority;
                                    r1 = (List) this.L$3;
                                    innerTubeExtractor = (InnerTubeExtractor) this.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        listBuilder = r0;
                                        objPrewarm$fetchConfig = obj;
                                        r1 = r1;
                                        listBuilder.add(objPrewarm$fetchConfig);
                                        listBuilder3 = r1;
                                    } catch (Exception e) {
                                        e = e;
                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = innerTubeExtractor.logger;
                                        strM = Format$$ExternalSyntheticOutline0.m(e);
                                        if (strM == null) {
                                        }
                                        Map mapSingletonMap = Collections.singletonMap("exceptionType", strM);
                                        mapSingletonMap.getClass();
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "authenticated player config prewarm failed", mapSingletonMap, 4);
                                        listBuilder3 = r1;
                                        listBuilder2 = listBuilder3;
                                        return CollectionsKt__IterablesKt.build(listBuilder2);
                                    }
                                    listBuilder2 = listBuilder3;
                                    return CollectionsKt__IterablesKt.build(listBuilder2);
                                }
                                ?? r02 = (List) this.$priority;
                                ListBuilder listBuilder4 = (ListBuilder) this.this$0;
                                ?? r32 = (List) this.L$3;
                                innerTubeExtractor2 = (InnerTubeExtractor) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                listBuilder2 = r32;
                                listBuilder = listBuilder4;
                                listBuilderCreateListBuilder = r02;
                                objAwait = obj;
                                listBuilderCreateListBuilder.add(objAwait);
                                if (innerTubeExtractor2.innerTube.hasSapCookieAuth()) {
                                    try {
                                        this.L$2 = null;
                                        this.L$1 = null;
                                        this.L$0 = innerTubeExtractor2;
                                        this.L$3 = listBuilder2;
                                        this.this$0 = null;
                                        this.$priority = listBuilder;
                                        this.label = (byte) 3;
                                        objPrewarm$fetchConfig = InnerTubeExtractor.prewarm$fetchConfig(innerTubeExtractor2, true, this);
                                    } catch (Exception e2) {
                                        e = e2;
                                        r1 = listBuilder2;
                                        innerTubeExtractor = innerTubeExtractor2;
                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = innerTubeExtractor.logger;
                                        strM = Format$$ExternalSyntheticOutline0.m(e);
                                        if (strM == null) {
                                            strM = "unknown";
                                        }
                                        Map mapSingletonMap2 = Collections.singletonMap("exceptionType", strM);
                                        mapSingletonMap2.getClass();
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "authenticated player config prewarm failed", mapSingletonMap2, 4);
                                        listBuilder3 = r1;
                                        listBuilder2 = listBuilder3;
                                        return CollectionsKt__IterablesKt.build(listBuilder2);
                                    }
                                    if (objPrewarm$fetchConfig == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    r1 = listBuilder2;
                                    innerTubeExtractor = innerTubeExtractor2;
                                    listBuilder.add(objPrewarm$fetchConfig);
                                    listBuilder3 = r1;
                                    listBuilder2 = listBuilder3;
                                }
                                return CollectionsKt__IterablesKt.build(listBuilder2);
                            }
                            deferredCoroutineAsync$default = (DeferredCoroutine) this.L$1;
                            ResultKt.throwOnFailure(obj);
                        }
                        listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
                        this.L$2 = null;
                        this.L$1 = null;
                        this.L$0 = innerTubeExtractor2;
                        this.L$3 = listBuilderCreateListBuilder;
                        this.this$0 = listBuilderCreateListBuilder;
                        this.$priority = listBuilderCreateListBuilder;
                        this.label = (byte) 2;
                        objAwait = deferredCoroutineAsync$default.await(this);
                        if (objAwait == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        listBuilder = listBuilderCreateListBuilder;
                        listBuilder2 = listBuilder;
                        listBuilderCreateListBuilder.add(objAwait);
                        if (innerTubeExtractor2.innerTube.hasSapCookieAuth()) {
                        }
                        return CollectionsKt__IterablesKt.build(listBuilder2);
                    } catch (CancellationException e3) {
                        throw e3;
                    }
                case 3:
                    byte b6 = this.label;
                    if (b6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        MusicDatabase musicDatabase2 = (MusicDatabase) this.L$3;
                        AddToPlaylistPosition addToPlaylistPosition = (AddToPlaylistPosition) this.this$0;
                        SyncUtils syncUtils2 = (SyncUtils) this.$priority;
                        Playlist playlist2 = (Playlist) ((MutableState) this.L$1).getValue();
                        playlist2.getClass();
                        List list4 = (List) ((MutableState) this.L$2).getValue();
                        list4.getClass();
                        MutableState mutableState2 = (MutableState) this.L$0;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj11 : list4) {
                            if (!((List) mutableState2.getValue()).contains((String) obj11)) {
                                arrayList.add(obj11);
                            }
                        }
                        this.label = (byte) 1;
                        if (AlbumMenuKt.AddToPlaylistDialog$addSongsAndSync(musicDatabase2, addToPlaylistPosition, syncUtils2, playlist2, arrayList, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b6 != 1) {
                        if (b6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                    AddToPlaylistDialogKt$AddToPlaylistDialog$6$1$1$1$2 addToPlaylistDialogKt$AddToPlaylistDialog$6$1$1$1$2 = new AddToPlaylistDialogKt$AddToPlaylistDialog$6$1$1$1$2((Function0) obj7, continuation, (byte) 0);
                    this.label = (byte) 2;
                    if (AwaitKt.withContext(handlerContext, addToPlaylistDialogKt$AddToPlaylistDialog$6$1$1$1$2, this) != coroutineSingletons) {
                        return unit;
                    }
                    return coroutineSingletons;
                case 4:
                    MusicDatabase musicDatabase3 = (MusicDatabase) this.L$0;
                    MutableState mutableState3 = (MutableState) this.$priority;
                    byte b7 = this.label;
                    if (b7 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowPlaylist = musicDatabase3.playlist(((PlaylistEntity) this.L$3).id);
                        this.label = (byte) 1;
                        objFirstOrNull = StateFlowKt.firstOrNull(flowPlaylist, this);
                        if (objFirstOrNull != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b7 == 1) {
                        ResultKt.throwOnFailure(obj);
                        objFirstOrNull = obj;
                    } else {
                        if (b7 != 2) {
                            if (b7 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            ((Function0) this.this$0).invoke();
                            return unit;
                        }
                        MutableState mutableState4 = (MutableState) this.L$2;
                        Playlist playlist3 = (Playlist) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        playlist = playlist3;
                        mutableState = mutableState4;
                        objInvoke2 = obj;
                        mutableState.setValue((List) objInvoke2);
                        List list5 = (List) mutableState3.getValue();
                        list5.getClass();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new Pair((String) it.next(), null));
                        }
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = (byte) 3;
                        break;
                    }
                    Playlist playlist4 = (Playlist) objFirstOrNull;
                    if (playlist4 != null) {
                        this.L$1 = playlist4;
                        this.L$2 = mutableState3;
                        this.label = (byte) 2;
                        objInvoke2 = ((Function1) obj7).invoke(this);
                        if (objInvoke2 != coroutineSingletons) {
                            playlist = playlist4;
                            mutableState = mutableState3;
                            mutableState.setValue((List) objInvoke2);
                            List list52 = (List) mutableState3.getValue();
                            list52.getClass();
                            ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list52, 10));
                            it = list52.iterator();
                            while (it.hasNext()) {
                            }
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = (byte) 3;
                        }
                        return coroutineSingletons;
                    }
                    ((Function0) this.this$0).invoke();
                    return unit;
                case 5:
                    SyncUtils syncUtils3 = (SyncUtils) obj7;
                    byte b8 = this.label;
                    if (b8 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        int i2 = SyncUtils.$r8$clinit;
                        objIsLoggedIn = syncUtils3.isLoggedIn(this);
                        if (objIsLoggedIn != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b8 == 1) {
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn = obj;
                    } else {
                        if (b8 != 2) {
                            if (b8 != 3) {
                                if (b8 != 4) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                list2 = (List) this.$priority;
                                set4 = (Set) ((Collection) this.this$0);
                                set2 = (Set) this.L$3;
                                obj3 = this.L$0;
                                syncUtils = (SyncUtils) this.L$1;
                                obj5 = this.L$2;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    if (!set2.isEmpty()) {
                                        int i3 = SyncUtils.$r8$clinit;
                                        syncUtils.writeSyncSnapshot("sync_snapshot_library_songs", set2);
                                    }
                                    ConnectionPool connectionPool = Timber.Forest;
                                    list2.size();
                                    set4.size();
                                    connectionPool.getClass();
                                    ConnectionPool.d(new Object[0]);
                                } catch (Exception unused) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                    objM1522withRetryBWLJW6A = obj5;
                                    if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                    }
                                    if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                                    }
                                }
                                objM1522withRetryBWLJW6A = obj5;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                                    return unit;
                                }
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                return unit;
                            }
                            List list6 = (List) ((Collection) this.this$0);
                            set = (Set) this.L$3;
                            obj3 = this.L$0;
                            SyncUtils syncUtils4 = (SyncUtils) this.L$1;
                            obj4 = this.L$2;
                            try {
                                ResultKt.throwOnFailure(obj);
                                listReversed = list6;
                                syncUtils3 = syncUtils4;
                                objLibrarySongEntitiesByNameAsc = obj;
                                Iterable iterable = (Iterable) objLibrarySongEntitiesByNameAsc;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                                it2 = iterable.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(((SongEntity) it2.next()).id);
                                }
                                int i4 = SyncUtils.$r8$clinit;
                                setIdsRemovedRemotely = UtilsKt.idsRemovedRemotely(arrayList3, syncUtils3.readSyncSnapshot("sync_snapshot_library_songs"), set);
                                list = listReversed;
                                set2 = set;
                                objM1522withRetryBWLJW6A = obj4;
                                set3 = setIdsRemovedRemotely;
                                int i5 = SyncUtils.$r8$clinit;
                                Set setFindSongIdsWithoutArtists = syncUtils3.findSongIdsWithoutArtists(set2);
                                LocalDateTime localDateTimeNow = LocalDateTime.now();
                                musicDatabase = syncUtils3.database;
                                syncUtils$executeSyncLibrarySongs$2$2$1$1 = new SyncUtils$executeSyncLibrarySongs$2$2$1$1(set3, list, localDateTimeNow, setFindSongIdsWithoutArtists, null);
                                this.L$2 = objM1522withRetryBWLJW6A;
                                this.L$1 = syncUtils3;
                                this.L$0 = obj3;
                                this.L$3 = set2;
                                this.this$0 = set3;
                                this.$priority = list;
                                this.label = (byte) 4;
                            } catch (Exception unused2) {
                                obj5 = obj4;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                objM1522withRetryBWLJW6A = obj5;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                                }
                            }
                            if (musicDatabase.withTransaction(syncUtils$executeSyncLibrarySongs$2$2$1$1, this) != coroutineSingletons) {
                                syncUtils = syncUtils3;
                                obj5 = objM1522withRetryBWLJW6A;
                                set4 = set3;
                                list2 = list;
                                if (!set2.isEmpty()) {
                                }
                                ConnectionPool connectionPool2 = Timber.Forest;
                                list2.size();
                                set4.size();
                                connectionPool2.getClass();
                                ConnectionPool.d(new Object[0]);
                                objM1522withRetryBWLJW6A = obj5;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                                }
                            }
                            return coroutineSingletons;
                        }
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A = ((Result) obj).value;
                        if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                            obj3 = ((Result) objM1522withRetryBWLJW6A).value;
                            if (!(obj3 instanceof Result.Failure)) {
                                try {
                                    List list7 = ((LibraryPage) obj3).items;
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj12 : list7) {
                                        if (obj12 instanceof SongItem) {
                                            arrayList4.add(obj12);
                                        }
                                    }
                                    listReversed = CollectionsKt.reversed(arrayList4);
                                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                                    Iterator it3 = listReversed.iterator();
                                    while (it3.hasNext()) {
                                        arrayList5.add(((SongItem) it3.next()).id);
                                    }
                                    Set set5 = CollectionsKt.toSet(arrayList5);
                                    if (set5.isEmpty()) {
                                        setIdsRemovedRemotely = EmptySet.INSTANCE;
                                        list = listReversed;
                                        set2 = set5;
                                        set3 = setIdsRemovedRemotely;
                                        int i52 = SyncUtils.$r8$clinit;
                                        Set setFindSongIdsWithoutArtists2 = syncUtils3.findSongIdsWithoutArtists(set2);
                                        LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                                        musicDatabase = syncUtils3.database;
                                        syncUtils$executeSyncLibrarySongs$2$2$1$1 = new SyncUtils$executeSyncLibrarySongs$2$2$1$1(set3, list, localDateTimeNow2, setFindSongIdsWithoutArtists2, null);
                                        this.L$2 = objM1522withRetryBWLJW6A;
                                        this.L$1 = syncUtils3;
                                        this.L$0 = obj3;
                                        this.L$3 = set2;
                                        this.this$0 = set3;
                                        this.$priority = list;
                                        this.label = (byte) 4;
                                        if (musicDatabase.withTransaction(syncUtils$executeSyncLibrarySongs$2$2$1$1, this) != coroutineSingletons) {
                                        }
                                        return coroutineSingletons;
                                    }
                                    MusicDatabase musicDatabase4 = syncUtils3.database;
                                    this.L$2 = objM1522withRetryBWLJW6A;
                                    this.L$1 = syncUtils3;
                                    this.L$0 = obj3;
                                    this.L$3 = set5;
                                    this.this$0 = listReversed;
                                    this.label = (byte) 3;
                                    objLibrarySongEntitiesByNameAsc = musicDatabase4.$$delegate_0.librarySongEntitiesByNameAsc(this);
                                    if (objLibrarySongEntitiesByNameAsc != coroutineSingletons) {
                                        obj4 = objM1522withRetryBWLJW6A;
                                        set = set5;
                                        Iterable iterable2 = (Iterable) objLibrarySongEntitiesByNameAsc;
                                        ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
                                        it2 = iterable2.iterator();
                                        while (it2.hasNext()) {
                                        }
                                        int i42 = SyncUtils.$r8$clinit;
                                        setIdsRemovedRemotely = UtilsKt.idsRemovedRemotely(arrayList32, syncUtils3.readSyncSnapshot("sync_snapshot_library_songs"), set);
                                        list = listReversed;
                                        set2 = set;
                                        objM1522withRetryBWLJW6A = obj4;
                                        set3 = setIdsRemovedRemotely;
                                        int i522 = SyncUtils.$r8$clinit;
                                        Set setFindSongIdsWithoutArtists22 = syncUtils3.findSongIdsWithoutArtists(set2);
                                        LocalDateTime localDateTimeNow22 = LocalDateTime.now();
                                        musicDatabase = syncUtils3.database;
                                        syncUtils$executeSyncLibrarySongs$2$2$1$1 = new SyncUtils$executeSyncLibrarySongs$2$2$1$1(set3, list, localDateTimeNow22, setFindSongIdsWithoutArtists22, null);
                                        this.L$2 = objM1522withRetryBWLJW6A;
                                        this.L$1 = syncUtils3;
                                        this.L$0 = obj3;
                                        this.L$3 = set2;
                                        this.this$0 = set3;
                                        this.$priority = list;
                                        this.label = (byte) 4;
                                        if (musicDatabase.withTransaction(syncUtils$executeSyncLibrarySongs$2$2$1$1, this) != coroutineSingletons) {
                                        }
                                    }
                                    return coroutineSingletons;
                                } catch (Exception unused3) {
                                    obj5 = objM1522withRetryBWLJW6A;
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                    objM1522withRetryBWLJW6A = obj5;
                                    if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                    }
                                    if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                                    }
                                }
                            }
                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                            }
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                        }
                    }
                    if (!((Boolean) objIsLoggedIn).booleanValue()) {
                        Timber.Forest.getClass();
                        ConnectionPool.w(new Object[0]);
                        return unit;
                    }
                    SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$1 = new SyncUtils$executeSyncLikedSongs$2$1(z ? 1 : 0, continuation, b3);
                    this.label = (byte) 2;
                    int i6 = SyncUtils.$r8$clinit;
                    objM1522withRetryBWLJW6A = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$1, this);
                    if (objM1522withRetryBWLJW6A != coroutineSingletons) {
                        if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) == null) {
                        }
                    }
                    return coroutineSingletons;
                default:
                    byte b9 = this.label;
                    if (b9 == 0) {
                        ResultKt.throwOnFailure(obj);
                        YouTube youTube = YouTube.INSTANCE;
                        this.label = (byte) 1;
                        objM1023newReleaseAlbumsIoAF18A = youTube.m1023newReleaseAlbumsIoAF18A(this);
                        if (objM1023newReleaseAlbumsIoAF18A != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b9 != 1) {
                        if (b9 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.this$0;
                        linkedHashMap = (LinkedHashMap) this.L$3;
                        list3 = (List) this.L$0;
                        newReleaseViewModel = (NewReleaseViewModel) this.L$1;
                        obj6 = this.L$2;
                        ResultKt.throwOnFailure(obj);
                        linkedHashMap2 = linkedHashMap3;
                        objFirst = obj;
                        int i7 = 0;
                        for (Artist artist : (List) objFirst) {
                            int i8 = i + 1;
                            Integer num = new Integer(i);
                            ArtistEntity artistEntity = artist.artist;
                            linkedHashMap.put(num, artistEntity.id);
                            if (artistEntity.bookmarkedAt != null) {
                                linkedHashMap2.put(new Integer(i7), artistEntity.id);
                                i7++;
                            }
                            i = i8;
                        }
                        StateFlowImpl stateFlowImpl = newReleaseViewModel._newReleaseAlbums;
                        List listFilterExplicit = HexFormatKt.filterExplicit(CollectionsKt.sortedWith(list3, new LrcLib$getAllLyrics$$inlined$sortedByDescending$1(linkedHashMap2, linkedHashMap, b2)), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(newReleaseViewModel.context), PreferenceKeysKt.HideExplicitKey, Boolean.FALSE)).booleanValue());
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, listFilterExplicit);
                        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj6);
                        if (thM1866exceptionOrNullimpl != null) {
                            return unit;
                        }
                        thM1866exceptionOrNullimpl.printStackTrace();
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1023newReleaseAlbumsIoAF18A = ((Result) obj).value;
                    obj6 = objM1023newReleaseAlbumsIoAF18A;
                    MusicDatabase musicDatabase5 = (MusicDatabase) this.$priority;
                    newReleaseViewModel = (NewReleaseViewModel) obj7;
                    if (!(obj6 instanceof Result.Failure)) {
                        list3 = (List) obj6;
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap2 = new LinkedHashMap();
                        Flow flowAllArtistsByPlayTime = musicDatabase5.$$delegate_0.allArtistsByPlayTime();
                        this.L$2 = obj6;
                        this.L$1 = newReleaseViewModel;
                        this.L$0 = list3;
                        this.L$3 = linkedHashMap;
                        this.this$0 = linkedHashMap2;
                        this.label = (byte) 2;
                        objFirst = StateFlowKt.first(flowAllArtistsByPlayTime, this);
                        break;
                    }
                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj6);
                    if (thM1866exceptionOrNullimpl != null) {
                    }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutatePriority mutatePriority, MutatorMutex mutatorMutex, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 0;
            this.$priority = mutatePriority;
            this.this$0 = mutatorMutex;
            this.$block = function1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ContentResolver contentResolver, Uri uri, WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1, BufferedChannel bufferedChannel, Context context, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 1;
            this.L$0 = contentResolver;
            this.L$3 = uri;
            this.this$0 = windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1;
            this.$priority = bufferedChannel;
            this.$block = context;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MusicDatabase musicDatabase, PlaylistEntity playlistEntity, Function1 function1, Function0 function0, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 4;
            this.L$0 = musicDatabase;
            this.L$3 = playlistEntity;
            this.$block = function1;
            this.this$0 = function0;
            this.$priority = mutableState;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MusicDatabase musicDatabase, NewReleaseViewModel newReleaseViewModel, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 6;
            this.$priority = musicDatabase;
            this.$block = newReleaseViewModel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$block = obj;
        }
    }
}
