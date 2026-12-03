package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectListKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.collection.MultiValueMap;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.ui.platform.WeakCache;
import androidx.emoji2.text.EmojiProcessor;
import coil3.ImageLoader$Builder;
import com.metrolist.music.ui.screens.YouTubeBrowseScreenKt$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Okio__OkioKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements Function3 {
    public /* synthetic */ MonotonicFrameClock L$0;
    public List L$1;
    public List L$2;
    public List L$3;
    public MutableScatterSet L$4;
    public MutableScatterSet L$5;
    public MutableScatterSet L$6;
    public Set L$7;
    public MutableScatterSet L$8;
    public byte label;
    public final /* synthetic */ Recomposer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(Recomposer recomposer, Continuation continuation) {
        super(3, continuation);
        this.this$0 = recomposer;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void invokeSuspend$clearRecompositionState(Recomposer recomposer, List list, List list2, List list3, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2, MutableScatterSet mutableScatterSet3, MutableScatterSet mutableScatterSet4) {
        char c;
        long j;
        long j2;
        synchronized (recomposer.stateLock) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    CompositionImpl compositionImpl = (CompositionImpl) list3.get(i);
                    compositionImpl.abandonChanges();
                    recomposer.recordFailedCompositionLocked(compositionImpl);
                }
                list3.clear();
                Object[] objArr = mutableScatterSet.elements;
                long[] jArr = mutableScatterSet.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i2];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j3 & 255) < 128) {
                                    CompositionImpl compositionImpl2 = (CompositionImpl) objArr[(i2 << 3) + i4];
                                    compositionImpl2.abandonChanges();
                                    recomposer.recordFailedCompositionLocked(compositionImpl2);
                                }
                                j3 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 == length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                mutableScatterSet.clear();
                Object[] objArr2 = mutableScatterSet2.elements;
                long[] jArr2 = mutableScatterSet2.metadata;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr2[i5];
                        if ((((~j4) << c) & j4 & j2) != j2) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & j) < 128) {
                                    ((CompositionImpl) objArr2[(i5 << 3) + i7]).changesApplied();
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            } else if (i5 == length2) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                mutableScatterSet2.clear();
                mutableScatterSet3.clear();
                Object[] objArr3 = mutableScatterSet4.elements;
                long[] jArr3 = mutableScatterSet4.metadata;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j5 = jArr3[i8];
                        if ((((~j5) << c) & j5 & j2) != j2) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j5 & j) < 128) {
                                    CompositionImpl compositionImpl3 = (CompositionImpl) objArr3[(i8 << 3) + i10];
                                    compositionImpl3.abandonChanges();
                                    recomposer.recordFailedCompositionLocked(compositionImpl3);
                                }
                                j5 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            } else if (i8 == length3) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                mutableScatterSet4.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void invokeSuspend$fillToInsert(List list, Recomposer recomposer) {
        list.clear();
        synchronized (recomposer.stateLock) {
            try {
                ArrayList arrayList = recomposer.movableContentAwaitingInsert;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((MovableContentStateReference) arrayList.get(i));
                }
                recomposer.movableContentAwaitingInsert.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, (Continuation) obj3);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = (MonotonicFrameClock) obj2;
        recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0126 -> B:44:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01de -> B:12:0x0093). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MonotonicFrameClock monotonicFrameClock;
        MutableScatterSet mutableScatterSet;
        MutableScatterSet mutableScatterSet2;
        List list;
        Set set;
        List list2;
        MutableScatterSet mutableScatterSet3;
        List list3;
        MutableScatterSet mutableScatterSet4;
        List list4;
        MutableScatterSet mutableScatterSet5;
        List list5;
        MutableScatterSet mutableScatterSet6;
        Recomposer recomposer;
        Recomposer recomposer2;
        Object result;
        CancellableContinuationImpl cancellableContinuationImpl;
        CoroutineSingletons coroutineSingletons;
        MonotonicFrameClock monotonicFrameClock2;
        MutableObjectList mutableObjectList;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b = this.label;
        byte b2 = 2;
        byte b3 = 1;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            monotonicFrameClock = this.L$0;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            MutableScatterSet mutableScatterSet7 = ScatterSetKt.EmptyScatterSet;
            mutableScatterSet = new MutableScatterSet();
            MutableScatterSet mutableScatterSet8 = new MutableScatterSet();
            MutableScatterSet mutableScatterSet9 = new MutableScatterSet();
            ScatterSetWrapper scatterSetWrapper = new ScatterSetWrapper(mutableScatterSet9);
            mutableScatterSet2 = new MutableScatterSet();
            list = arrayList;
            set = scatterSetWrapper;
            list2 = arrayList2;
            mutableScatterSet3 = mutableScatterSet9;
            list3 = arrayList3;
            mutableScatterSet4 = mutableScatterSet8;
            recomposer2 = this.this$0;
            StateFlowImpl stateFlowImpl = Recomposer._runningRecomposers;
            synchronized (recomposer2.stateLock) {
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                MutableScatterSet mutableScatterSet10 = this.L$8;
                set = this.L$7;
                mutableScatterSet3 = this.L$6;
                mutableScatterSet4 = this.L$5;
                mutableScatterSet = this.L$4;
                list3 = this.L$3;
                list2 = this.L$2;
                list = this.L$1;
                MonotonicFrameClock monotonicFrameClock3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableScatterSet2 = mutableScatterSet10;
                monotonicFrameClock = monotonicFrameClock3;
                Recomposer recomposer3 = this.this$0;
                StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
                synchronized (recomposer3.stateLock) {
                    try {
                        MutableScatterMap mutableScatterMap = recomposer3.movableContentRemoved;
                        if (mutableScatterMap._size != 0) {
                            MutableObjectList mutableObjectListM392valuesimpl = MultiValueMap.m392valuesimpl(mutableScatterMap);
                            recomposer3.movableContentRemoved.clear();
                            WeakCache weakCache = recomposer3.movableContentNestedStatesAvailable;
                            ((MutableScatterMap) weakCache.values).clear();
                            ((MutableScatterMap) weakCache.referenceQueue).clear();
                            recomposer3.movableContentNestedExtractionsPending.clear();
                            mutableObjectList = new MutableObjectList(mutableObjectListM392valuesimpl._size);
                            Object[] objArr = mutableObjectListM392valuesimpl.content;
                            coroutineSingletons = coroutineSingletons2;
                            int i = 0;
                            for (int i2 = mutableObjectListM392valuesimpl._size; i < i2; i2 = i2) {
                                int i3 = i;
                                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) objArr[i];
                                mutableObjectList.add(new Pair(movableContentStateReference, recomposer3.movableContentStatesAvailable.get(movableContentStateReference)));
                                i = i3 + 1;
                                monotonicFrameClock = monotonicFrameClock;
                            }
                            monotonicFrameClock2 = monotonicFrameClock;
                            recomposer3.movableContentStatesAvailable.clear();
                        } else {
                            coroutineSingletons = coroutineSingletons2;
                            monotonicFrameClock2 = monotonicFrameClock;
                            mutableObjectList = ObjectListKt.EmptyObjectList;
                            mutableObjectList.getClass();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Object[] objArr2 = mutableObjectList.content;
                int i4 = mutableObjectList._size;
                for (int i5 = 0; i5 < i4; i5++) {
                    Pair pair = (Pair) objArr2[i5];
                }
                EmojiProcessor emojiProcessor = this.this$0.nextFrameEndCallbackQueue;
                ((AtomicInt) emojiProcessor.mSpanFactory).set(0);
                ((ImageLoader$Builder) emojiProcessor.mMetadataRepo).flushAndDispatchAwaiters(new TextKt$$ExternalSyntheticLambda0((byte) 27));
                coroutineSingletons2 = coroutineSingletons;
                monotonicFrameClock = monotonicFrameClock2;
                b2 = 2;
                b3 = 1;
                recomposer2 = this.this$0;
                StateFlowImpl stateFlowImpl3 = Recomposer._runningRecomposers;
                synchronized (recomposer2.stateLock) {
                }
                Recomposer recomposer4 = this.this$0;
                this.L$0 = monotonicFrameClock;
                this.L$1 = list;
                this.L$2 = list2;
                this.L$3 = list3;
                this.L$4 = mutableScatterSet;
                this.L$5 = mutableScatterSet4;
                this.L$6 = mutableScatterSet3;
                this.L$7 = set;
                this.L$8 = mutableScatterSet2;
                this.label = b3;
                if (recomposer4.getHasSchedulingWork()) {
                    result = Unit.INSTANCE;
                } else {
                    CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(b3, Okio__OkioKt.intercepted(this));
                    cancellableContinuationImpl2.initCancellability();
                    synchronized (recomposer4.stateLock) {
                        if (recomposer4.getHasSchedulingWork()) {
                            cancellableContinuationImpl = cancellableContinuationImpl2;
                        } else {
                            recomposer4.workContinuation = cancellableContinuationImpl2;
                            cancellableContinuationImpl = null;
                        }
                    }
                    if (cancellableContinuationImpl != null) {
                        cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                    }
                    result = cancellableContinuationImpl2.getResult();
                    if (result != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        result = Unit.INSTANCE;
                    }
                }
                if (result != coroutineSingletons2) {
                    List list6 = list;
                    mutableScatterSet5 = mutableScatterSet;
                    mutableScatterSet6 = mutableScatterSet2;
                    list4 = list3;
                    list5 = list6;
                    Set set2 = set;
                    MutableScatterSet mutableScatterSet11 = mutableScatterSet4;
                    MutableScatterSet mutableScatterSet12 = mutableScatterSet3;
                    recomposer = this.this$0;
                    StateFlowImpl stateFlowImpl4 = Recomposer._runningRecomposers;
                    if (recomposer.recordComposerModifications()) {
                        List list7 = list4;
                        mutableScatterSet2 = mutableScatterSet6;
                        mutableScatterSet = mutableScatterSet5;
                        list = list5;
                        list3 = list7;
                        mutableScatterSet3 = mutableScatterSet12;
                        mutableScatterSet4 = mutableScatterSet11;
                        set = set2;
                        recomposer2 = this.this$0;
                        StateFlowImpl stateFlowImpl32 = Recomposer._runningRecomposers;
                        synchronized (recomposer2.stateLock) {
                        }
                    } else {
                        YouTubeBrowseScreenKt$$ExternalSyntheticLambda1 youTubeBrowseScreenKt$$ExternalSyntheticLambda1 = new YouTubeBrowseScreenKt$$ExternalSyntheticLambda1(this.this$0, mutableScatterSet12, mutableScatterSet6, list5, list2, mutableScatterSet5, list4, mutableScatterSet11, set2);
                        this.L$0 = monotonicFrameClock;
                        this.L$1 = list5;
                        this.L$2 = list2;
                        this.L$3 = list4;
                        this.L$4 = mutableScatterSet5;
                        this.L$5 = mutableScatterSet11;
                        this.L$6 = mutableScatterSet12;
                        this.L$7 = set2;
                        this.L$8 = mutableScatterSet6;
                        this.label = b2;
                        if (monotonicFrameClock.withFrameNanos(youTubeBrowseScreenKt$$ExternalSyntheticLambda1, this) != coroutineSingletons2) {
                            List list8 = list4;
                            mutableScatterSet2 = mutableScatterSet6;
                            mutableScatterSet = mutableScatterSet5;
                            list = list5;
                            list3 = list8;
                            mutableScatterSet3 = mutableScatterSet12;
                            mutableScatterSet4 = mutableScatterSet11;
                            set = set2;
                            Recomposer recomposer32 = this.this$0;
                            StateFlowImpl stateFlowImpl22 = Recomposer._runningRecomposers;
                            synchronized (recomposer32.stateLock) {
                            }
                        }
                    }
                }
                return coroutineSingletons2;
            }
            MutableScatterSet mutableScatterSet13 = this.L$8;
            set = this.L$7;
            mutableScatterSet3 = this.L$6;
            mutableScatterSet4 = this.L$5;
            MutableScatterSet mutableScatterSet14 = this.L$4;
            List list9 = this.L$3;
            list2 = this.L$2;
            List list10 = this.L$1;
            MonotonicFrameClock monotonicFrameClock4 = this.L$0;
            ResultKt.throwOnFailure(obj);
            mutableScatterSet6 = mutableScatterSet13;
            monotonicFrameClock = monotonicFrameClock4;
            list4 = list9;
            list5 = list10;
            mutableScatterSet5 = mutableScatterSet14;
            Set set22 = set;
            MutableScatterSet mutableScatterSet112 = mutableScatterSet4;
            MutableScatterSet mutableScatterSet122 = mutableScatterSet3;
            recomposer = this.this$0;
            StateFlowImpl stateFlowImpl42 = Recomposer._runningRecomposers;
            if (recomposer.recordComposerModifications()) {
            }
        }
    }
}
