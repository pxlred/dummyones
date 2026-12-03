package kotlinx.coroutines.flow;

import com.google.common.base.Joiner;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.DisposeOnCancel;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.CombineKt;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Okio__OkioKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public class SharedFlowImpl extends AbstractSharedFlow implements MutableSharedFlow, Flow, FusibleFlow {
    public Object[] buffer;
    public final int bufferCapacity;
    public int bufferSize;
    public long minCollectorIndex;
    public final BufferOverflow onBufferOverflow;
    public int queueSize;
    public final int replay;
    public long replayIndex;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Emitter implements DisposableHandle {
        public final CancellableContinuationImpl cont;
        public final SharedFlowImpl flow;
        public final long index;
        public final Object value;

        public Emitter(SharedFlowImpl sharedFlowImpl, long j, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
            this.flow = sharedFlowImpl;
            this.index = j;
            this.value = obj;
            this.cont = cancellableContinuationImpl;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            SharedFlowImpl sharedFlowImpl = this.flow;
            synchronized (sharedFlowImpl) {
                if (this.index >= sharedFlowImpl.getHead()) {
                    Object[] objArr = sharedFlowImpl.buffer;
                    objArr.getClass();
                    long j = this.index;
                    if (objArr[((int) j) & (objArr.length - 1)] == this) {
                        StateFlowKt.setBufferAt(objArr, j, StateFlowKt.NO_VALUE);
                        sharedFlowImpl.cleanupTailLocked();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public SharedFlowImpl L$0;
        public FlowCollector L$1;
        public SharedFlowSlot L$2;
        public Job L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SharedFlowImpl.collect$suspendImpl(SharedFlowImpl.this, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.replay = i;
        this.bufferCapacity = i2;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0075, B:35:0x007f, B:39:0x0092, B:42:0x0099, B:43:0x009d, B:44:0x009e, B:22:0x0047), top: B:51:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.flow.internal.AbstractSharedFlow] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlinx.coroutines.flow.SharedFlowImpl] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlinx.coroutines.flow.SharedFlowSlot] */
    /* JADX WARN: Type inference failed for: r9v8, types: [kotlinx.coroutines.flow.SharedFlowSlot] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ac -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void collect$suspendImpl(SharedFlowImpl sharedFlowImpl, FlowCollector flowCollector, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r4;
        FlowCollector flowCollector2;
        Job job;
        Job job2;
        FlowCollector flowCollector3;
        Object objTryTakeValue;
        Joiner joiner;
        CoroutineSingletons coroutineSingletons;
        SharedFlowSlot sharedFlowSlot;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = sharedFlowImpl.new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector2 = flowCollector;
                flowCollector = (SharedFlowSlot) sharedFlowImpl.allocateSlot();
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        job2 = anonymousClass1.L$3;
                        SharedFlowSlot sharedFlowSlot2 = anonymousClass1.L$2;
                        flowCollector3 = anonymousClass1.L$1;
                        SharedFlowImpl sharedFlowImpl2 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj);
                        r4 = sharedFlowImpl2;
                        flowCollector = sharedFlowSlot2;
                        do {
                            objTryTakeValue = r4.tryTakeValue(flowCollector);
                            joiner = StateFlowKt.NO_VALUE;
                            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objTryTakeValue == joiner) {
                            }
                        } while (r4.awaitValue(flowCollector, anonymousClass1) != coroutineSingletons);
                    }
                    if (i2 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return;
                    }
                    job2 = anonymousClass1.L$3;
                    SharedFlowSlot sharedFlowSlot3 = anonymousClass1.L$2;
                    flowCollector3 = anonymousClass1.L$1;
                    SharedFlowImpl sharedFlowImpl3 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    SharedFlowImpl sharedFlowImpl4 = sharedFlowImpl3;
                    SharedFlowSlot sharedFlowSlot4 = sharedFlowSlot3;
                    flowCollector2 = flowCollector3;
                    job = job2;
                    sharedFlowImpl = sharedFlowImpl4;
                    sharedFlowSlot = sharedFlowSlot4;
                    r4 = sharedFlowImpl;
                    job2 = job;
                    flowCollector3 = flowCollector2;
                    flowCollector = sharedFlowSlot;
                    do {
                        objTryTakeValue = r4.tryTakeValue(flowCollector);
                        joiner = StateFlowKt.NO_VALUE;
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objTryTakeValue == joiner) {
                            if (job2 != null && !job2.isActive()) {
                                throw job2.getCancellationException();
                            }
                            anonymousClass1.L$0 = r4;
                            anonymousClass1.L$1 = flowCollector3;
                            anonymousClass1.L$2 = flowCollector;
                            anonymousClass1.L$3 = job2;
                            anonymousClass1.label = 3;
                            sharedFlowImpl4 = r4;
                            sharedFlowSlot4 = flowCollector;
                            if (flowCollector3.emit(objTryTakeValue, anonymousClass1) == coroutineSingletons) {
                                return;
                            }
                            flowCollector2 = flowCollector3;
                            job = job2;
                            sharedFlowImpl = sharedFlowImpl4;
                            sharedFlowSlot = sharedFlowSlot4;
                            r4 = sharedFlowImpl;
                            job2 = job;
                            flowCollector3 = flowCollector2;
                            flowCollector = sharedFlowSlot;
                            objTryTakeValue = r4.tryTakeValue(flowCollector);
                            joiner = StateFlowKt.NO_VALUE;
                            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objTryTakeValue == joiner) {
                                anonymousClass1.L$0 = r4;
                                anonymousClass1.L$1 = flowCollector3;
                                anonymousClass1.L$2 = flowCollector;
                                anonymousClass1.L$3 = job2;
                                anonymousClass1.label = 2;
                            }
                        }
                    } while (r4.awaitValue(flowCollector, anonymousClass1) != coroutineSingletons);
                }
                flowCollector = anonymousClass1.L$2;
                FlowCollector flowCollector4 = anonymousClass1.L$1;
                SharedFlowImpl sharedFlowImpl5 = anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    flowCollector2 = flowCollector4;
                    sharedFlowImpl = sharedFlowImpl5;
                    flowCollector = flowCollector;
                } catch (Throwable th2) {
                    th = th2;
                    r4 = sharedFlowImpl5;
                    r4.freeSlot(flowCollector);
                    throw th;
                }
            }
            job = (Job) anonymousClass1.getContext().get(Job.Key.$$INSTANCE);
            sharedFlowSlot = flowCollector;
            r4 = sharedFlowImpl;
            job2 = job;
            flowCollector3 = flowCollector2;
            flowCollector = sharedFlowSlot;
            do {
                objTryTakeValue = r4.tryTakeValue(flowCollector);
                joiner = StateFlowKt.NO_VALUE;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objTryTakeValue == joiner) {
                }
            } while (r4.awaitValue(flowCollector, anonymousClass1) != coroutineSingletons);
        } catch (Throwable th3) {
            r4 = sharedFlowImpl;
            th = th3;
            r4.freeSlot(flowCollector);
            throw th;
        }
    }

    public final Object awaitValue(SharedFlowSlot sharedFlowSlot, AnonymousClass1 anonymousClass1) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(anonymousClass1));
        cancellableContinuationImpl.initCancellability();
        synchronized (this) {
            try {
                if (tryPeekLocked(sharedFlowSlot) < 0) {
                    sharedFlowSlot.cont = cancellableContinuationImpl;
                } else {
                    cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }

    public final void cleanupTailLocked() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            objArr.getClass();
            while (this.queueSize > 0) {
                long head = getHead();
                int i = this.bufferSize;
                int i2 = this.queueSize;
                if (objArr[((int) ((head + (i + i2)) - 1)) & (objArr.length - 1)] != StateFlowKt.NO_VALUE) {
                    return;
                }
                this.queueSize = i2 - 1;
                StateFlowKt.setBufferAt(objArr, getHead() + this.bufferSize + this.queueSize, null);
            }
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        collect$suspendImpl(this, flowCollector, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot createSlot() {
        SharedFlowSlot sharedFlowSlot = new SharedFlowSlot();
        sharedFlowSlot.index = -1L;
        return sharedFlowSlot;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final AbstractSharedFlowSlot[] createSlotArray() {
        return new SharedFlowSlot[2];
    }

    public final void dropOldestLocked() {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Object[] objArr = this.buffer;
        objArr.getClass();
        StateFlowKt.setBufferAt(objArr, getHead(), null);
        this.bufferSize--;
        long head = getHead() + 1;
        if (this.replayIndex < head) {
            this.replayIndex = head;
        }
        if (this.minCollectorIndex < head) {
            if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                        long j = sharedFlowSlot.index;
                        if (0 <= j && j < head) {
                            sharedFlowSlot.index = head;
                        }
                    }
                }
            }
            this.minCollectorIndex = head;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        SharedFlowImpl sharedFlowImpl;
        Throwable th;
        Continuation[] continuationArrFindSlotsToResumeLocked;
        Emitter emitter;
        Object result;
        CoroutineSingletons coroutineSingletons;
        if (tryEmit(obj)) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        Continuation[] continuationArrFindSlotsToResumeLocked2 = CombineKt.EMPTY_RESUMES;
        synchronized (this) {
            try {
                if (tryEmitLocked(obj)) {
                    try {
                        cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                        continuationArrFindSlotsToResumeLocked = findSlotsToResumeLocked(continuationArrFindSlotsToResumeLocked2);
                        emitter = null;
                        sharedFlowImpl = this;
                        Object[] objArr = 0;
                        if (emitter != null) {
                            cancellableContinuationImpl.invokeOnCancellationImpl(new DisposeOnCancel(objArr == true ? 1 : 0, emitter));
                        }
                        for (Continuation continuation2 : continuationArrFindSlotsToResumeLocked) {
                            if (continuation2 != null) {
                                continuation2.resumeWith(Unit.INSTANCE);
                            }
                        }
                        result = cancellableContinuationImpl.getResult();
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (result != coroutineSingletons) {
                            result = Unit.INSTANCE;
                        }
                        return result != coroutineSingletons ? result : Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        sharedFlowImpl = this;
                        throw th;
                    }
                }
                try {
                    sharedFlowImpl = this;
                    try {
                        Emitter emitter2 = new Emitter(sharedFlowImpl, getHead() + this.bufferSize + this.queueSize, obj, cancellableContinuationImpl);
                        sharedFlowImpl.enqueueLocked(emitter2);
                        sharedFlowImpl.queueSize++;
                        if (sharedFlowImpl.bufferCapacity == 0) {
                            continuationArrFindSlotsToResumeLocked2 = sharedFlowImpl.findSlotsToResumeLocked(continuationArrFindSlotsToResumeLocked2);
                        }
                        continuationArrFindSlotsToResumeLocked = continuationArrFindSlotsToResumeLocked2;
                        emitter = emitter2;
                        Object[] objArr2 = 0;
                        if (emitter != null) {
                        }
                        while (i < r9) {
                        }
                        result = cancellableContinuationImpl.getResult();
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (result != coroutineSingletons) {
                        }
                        if (result != coroutineSingletons) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    sharedFlowImpl = this;
                    th = th4;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                sharedFlowImpl = this;
            }
        }
    }

    public final void enqueueLocked(Object obj) {
        int i = this.bufferSize + this.queueSize;
        Object[] objArrGrowBuffer = this.buffer;
        if (objArrGrowBuffer == null) {
            objArrGrowBuffer = growBuffer(null, 0, 2);
        } else if (i >= objArrGrowBuffer.length) {
            objArrGrowBuffer = growBuffer(objArrGrowBuffer, i, objArrGrowBuffer.length * 2);
        }
        StateFlowKt.setBufferAt(objArrGrowBuffer, getHead() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Continuation[] findSlotsToResumeLocked(Continuation[] continuationArr) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        SharedFlowSlot sharedFlowSlot;
        CancellableContinuationImpl cancellableContinuationImpl;
        int length = continuationArr.length;
        if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
            int length2 = abstractSharedFlowSlotArr.length;
            int i = 0;
            continuationArr = continuationArr;
            while (i < length2) {
                AbstractSharedFlowSlot abstractSharedFlowSlot = abstractSharedFlowSlotArr[i];
                if (abstractSharedFlowSlot != null && (cancellableContinuationImpl = (sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot).cont) != null && tryPeekLocked(sharedFlowSlot) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        continuationArr = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                    }
                    continuationArr[length] = cancellableContinuationImpl;
                    sharedFlowSlot.cont = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow fuse(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return StateFlowKt.fuseSharedFlow(this, coroutineContext, i, bufferOverflow);
    }

    public final long getHead() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    public final Object[] growBuffer(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.buffer = objArr2;
        if (objArr != null) {
            long head = getHead();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + head;
                StateFlowKt.setBufferAt(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final boolean tryEmit(Object obj) {
        int i;
        boolean z;
        Continuation[] continuationArrFindSlotsToResumeLocked = CombineKt.EMPTY_RESUMES;
        synchronized (this) {
            if (tryEmitLocked(obj)) {
                continuationArrFindSlotsToResumeLocked = findSlotsToResumeLocked(continuationArrFindSlotsToResumeLocked);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArrFindSlotsToResumeLocked) {
            if (continuation != null) {
                continuation.resumeWith(Unit.INSTANCE);
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryEmitLocked(Object obj) {
        int i = this.nCollectors;
        int i2 = this.replay;
        if (i != 0) {
            int i3 = this.bufferSize;
            int i4 = this.bufferCapacity;
            if (i3 < i4 || this.minCollectorIndex > this.replayIndex) {
                enqueueLocked(obj);
                int i5 = this.bufferSize + 1;
                this.bufferSize = i5;
                if (i5 > i4) {
                    dropOldestLocked();
                }
                long head = getHead() + this.bufferSize;
                long j = this.replayIndex;
                if (((int) (head - j)) > i2) {
                    updateBufferLocked(1 + j, this.minCollectorIndex, getHead() + this.bufferSize, getHead() + this.bufferSize + this.queueSize);
                }
            } else {
                int iOrdinal = this.onBufferOverflow.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return false;
                    }
                }
            }
        } else if (i2 != 0) {
            enqueueLocked(obj);
            int i6 = this.bufferSize + 1;
            this.bufferSize = i6;
            if (i6 > i2) {
                dropOldestLocked();
            }
            this.minCollectorIndex = getHead() + this.bufferSize;
            return true;
        }
        return true;
    }

    public final long tryPeekLocked(SharedFlowSlot sharedFlowSlot) {
        long j = sharedFlowSlot.index;
        if (j >= getHead() + this.bufferSize && (this.bufferCapacity > 0 || j > getHead() || this.queueSize == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object tryTakeValue(SharedFlowSlot sharedFlowSlot) {
        Object obj;
        Continuation[] continuationArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = CombineKt.EMPTY_RESUMES;
        synchronized (this) {
            try {
                long jTryPeekLocked = tryPeekLocked(sharedFlowSlot);
                if (jTryPeekLocked < 0) {
                    obj = StateFlowKt.NO_VALUE;
                } else {
                    long j = sharedFlowSlot.index;
                    Object[] objArr = this.buffer;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jTryPeekLocked) & (objArr.length - 1)];
                    if (obj2 instanceof Emitter) {
                        obj2 = ((Emitter) obj2).value;
                    }
                    sharedFlowSlot.index = jTryPeekLocked + 1;
                    Object obj3 = obj2;
                    continuationArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = updateCollectorIndexLocked$kotlinx_coroutines_core(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrUpdateCollectorIndexLocked$kotlinx_coroutines_core) {
            if (continuation != null) {
                continuation.resumeWith(Unit.INSTANCE);
            }
        }
        return obj;
    }

    public final void updateBufferLocked(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long head = getHead(); head < jMin; head++) {
            Object[] objArr = this.buffer;
            objArr.getClass();
            StateFlowKt.setBufferAt(objArr, head, null);
        }
        this.replayIndex = j;
        this.minCollectorIndex = j2;
        this.bufferSize = (int) (j3 - jMin);
        this.queueSize = (int) (j4 - j3);
    }

    public final Continuation[] updateCollectorIndexLocked$kotlinx_coroutines_core(long j) {
        long j2;
        long j3;
        int i;
        long j4;
        Continuation[] continuationArr;
        Continuation[] continuationArr2;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Joiner joiner = StateFlowKt.NO_VALUE;
        Continuation[] continuationArr3 = CombineKt.EMPTY_RESUMES;
        if (j <= this.minCollectorIndex) {
            long head = getHead();
            long j5 = this.bufferSize + head;
            int i2 = this.bufferCapacity;
            if (i2 == 0 && this.queueSize > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.nCollectors != 0 && (abstractSharedFlowSlotArr = this.slots) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        long j6 = ((SharedFlowSlot) abstractSharedFlowSlot).index;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.minCollectorIndex) {
                long head2 = getHead() + this.bufferSize;
                int i4 = this.nCollectors;
                int iMin = this.queueSize;
                if (i4 > 0) {
                    j2 = 1;
                    iMin = Math.min(iMin, i2 - ((int) (head2 - j5)));
                } else {
                    j2 = 1;
                }
                long j7 = this.queueSize + head2;
                if (iMin > 0) {
                    Continuation[] continuationArr4 = new Continuation[iMin];
                    Object[] objArr = this.buffer;
                    objArr.getClass();
                    j3 = j5;
                    long j8 = head2;
                    while (true) {
                        if (head2 >= j7) {
                            continuationArr2 = continuationArr4;
                            i = i2;
                            j4 = j7;
                            break;
                        }
                        continuationArr2 = continuationArr4;
                        Object obj = objArr[((int) head2) & (objArr.length - 1)];
                        if (obj != joiner) {
                            obj.getClass();
                            Emitter emitter = (Emitter) obj;
                            i = i2;
                            int i5 = i3 + 1;
                            j4 = j7;
                            continuationArr2[i3] = emitter.cont;
                            StateFlowKt.setBufferAt(objArr, head2, joiner);
                            StateFlowKt.setBufferAt(objArr, j8, emitter.value);
                            j8 += j2;
                            if (i5 >= iMin) {
                                break;
                            }
                            i3 = i5;
                        } else {
                            i = i2;
                            j4 = j7;
                        }
                        head2 += j2;
                        continuationArr4 = continuationArr2;
                        i2 = i;
                        j7 = j4;
                    }
                    head2 = j8;
                    continuationArr = continuationArr2;
                } else {
                    j3 = j5;
                    i = i2;
                    j4 = j7;
                    continuationArr = continuationArr3;
                }
                long jMax = Math.max(this.replayIndex, Math.max(head, head2 - this.replay));
                if (i == 0 && jMax < j4) {
                    Object[] objArr2 = this.buffer;
                    objArr2.getClass();
                    if (Intrinsics.areEqual(objArr2[((int) jMax) & (objArr2.length - 1)], joiner)) {
                        head2 += j2;
                        jMax += j2;
                    }
                }
                long j9 = head2;
                updateBufferLocked(jMax, this.nCollectors == 0 ? j9 : j3, j9, j4);
                cleanupTailLocked();
                return continuationArr.length == 0 ? continuationArr : findSlotsToResumeLocked(continuationArr);
            }
        }
        return continuationArr3;
    }
}
