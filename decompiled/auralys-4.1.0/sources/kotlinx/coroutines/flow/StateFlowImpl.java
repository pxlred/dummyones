package kotlinx.coroutines.flow;

import _COROUTINE.ArtificialStackFramesUnsafe;
import com.google.common.base.Joiner;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.CombineKt;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Okio__OkioKt;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class StateFlowImpl extends AbstractSharedFlow implements MutableStateFlow, Flow, FusibleFlow {
    public static final /* synthetic */ long _state$volatile$FU$offset = ArtificialStackFramesUnsafe.unsafe.objectFieldOffset(StateFlowImpl.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int sequence;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: kotlinx.coroutines.flow.StateFlowImpl$collect$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public FlowCollector L$0;
        public StateFlowSlot L$1;
        public Job L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            StateFlowImpl.this.collect(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public StateFlowImpl(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x006c, code lost:
    
        if (r15 != r2) goto L28;
     */
    /* JADX WARN: Path cross not found for [B:36:0x0084, B:38:0x008a], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:38:0x008a, B:36:0x0084], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:38:0x008a, B:46:0x00a5], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:58:0x00e7, B:59:0x00e8], limit reached: 65 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006c, B:30:0x0076, B:33:0x007d, B:34:0x0081, B:36:0x0084, B:46:0x00a5, B:49:0x00b5, B:50:0x00d1, B:56:0x00e1, B:53:0x00d8, B:55:0x00de, B:38:0x008a, B:42:0x0091, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006c, B:30:0x0076, B:33:0x007d, B:34:0x0081, B:36:0x0084, B:46:0x00a5, B:49:0x00b5, B:50:0x00d1, B:56:0x00e1, B:53:0x00d8, B:55:0x00de, B:38:0x008a, B:42:0x0091, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006c, B:30:0x0076, B:33:0x007d, B:34:0x0081, B:36:0x0084, B:46:0x00a5, B:49:0x00b5, B:50:0x00d1, B:56:0x00e1, B:53:0x00d8, B:55:0x00de, B:38:0x008a, B:42:0x0091, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b4 -> B:28:0x006c). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        StateFlowSlot stateFlowSlot;
        FlowCollector flowCollector2;
        Job job;
        Object obj;
        Object andSet;
        Object objectVolatile;
        Object obj2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj3 = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj3);
                stateFlowSlot = (StateFlowSlot) allocateSlot();
            } else if (i2 == 1) {
                stateFlowSlot = anonymousClass1.L$1;
                flowCollector = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
            } else if (i2 == 2) {
                obj = anonymousClass1.L$4;
                job = anonymousClass1.L$2;
                stateFlowSlot = anonymousClass1.L$1;
                flowCollector2 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                AtomicReference atomicReference = stateFlowSlot._state;
                Joiner joiner = StateFlowKt.NONE;
                andSet = atomicReference.getAndSet(joiner);
                andSet.getClass();
                if (andSet == StateFlowKt.PENDING) {
                }
                objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _state$volatile$FU$offset);
                if (job != null) {
                }
                if (obj != null) {
                }
                if (objectVolatile != CombineKt.NULL) {
                }
                anonymousClass1.L$0 = flowCollector2;
                anonymousClass1.L$1 = stateFlowSlot;
                anonymousClass1.L$2 = job;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = objectVolatile;
                anonymousClass1.label = 2;
                if (flowCollector2.emit(obj2, anonymousClass1) != coroutineSingletons) {
                }
            } else {
                if (i2 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = anonymousClass1.L$3;
                job = anonymousClass1.L$2;
                stateFlowSlot = anonymousClass1.L$1;
                flowCollector2 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _state$volatile$FU$offset);
                if (job != null && !job.isActive()) {
                    throw job.getCancellationException();
                }
                if (obj != null || !obj.equals(objectVolatile)) {
                    obj2 = objectVolatile != CombineKt.NULL ? null : objectVolatile;
                    anonymousClass1.L$0 = flowCollector2;
                    anonymousClass1.L$1 = stateFlowSlot;
                    anonymousClass1.L$2 = job;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = objectVolatile;
                    anonymousClass1.label = 2;
                    if (flowCollector2.emit(obj2, anonymousClass1) != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objectVolatile;
                }
                AtomicReference atomicReference2 = stateFlowSlot._state;
                Joiner joiner2 = StateFlowKt.NONE;
                andSet = atomicReference2.getAndSet(joiner2);
                andSet.getClass();
                if (andSet == StateFlowKt.PENDING) {
                    anonymousClass1.L$0 = flowCollector2;
                    anonymousClass1.L$1 = stateFlowSlot;
                    anonymousClass1.L$2 = job;
                    anonymousClass1.L$3 = obj;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    Unit unit = Unit.INSTANCE;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(anonymousClass1));
                    cancellableContinuationImpl.initCancellability();
                    AtomicReference atomicReference3 = stateFlowSlot._state;
                    while (true) {
                        if (atomicReference3.compareAndSet(joiner2, cancellableContinuationImpl)) {
                            break;
                        }
                        if (atomicReference3.get() != joiner2) {
                            cancellableContinuationImpl.resumeWith(unit);
                            break;
                        }
                    }
                    Object result = cancellableContinuationImpl.getResult();
                    if (result == coroutineSingletons) {
                    }
                    if (result != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _state$volatile$FU$offset);
                if (job != null) {
                    throw job.getCancellationException();
                }
                if (obj != null) {
                }
                if (objectVolatile != CombineKt.NULL) {
                }
                anonymousClass1.L$0 = flowCollector2;
                anonymousClass1.L$1 = stateFlowSlot;
                anonymousClass1.L$2 = job;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = objectVolatile;
                anonymousClass1.label = 2;
                if (flowCollector2.emit(obj2, anonymousClass1) != coroutineSingletons) {
                }
            }
            flowCollector2 = flowCollector;
            job = (Job) anonymousClass1.getContext().get(Job.Key.$$INSTANCE);
            obj = null;
            objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _state$volatile$FU$offset);
            if (job != null) {
            }
            if (obj != null) {
            }
            if (objectVolatile != CombineKt.NULL) {
            }
            anonymousClass1.L$0 = flowCollector2;
            anonymousClass1.L$1 = stateFlowSlot;
            anonymousClass1.L$2 = job;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = objectVolatile;
            anonymousClass1.label = 2;
            if (flowCollector2.emit(obj2, anonymousClass1) != coroutineSingletons) {
            }
        } catch (Throwable th) {
            freeSlot(stateFlowSlot);
            throw th;
        }
    }

    public final boolean compareAndSet(Object obj, Object obj2) {
        Joiner joiner = CombineKt.NULL;
        if (obj == null) {
            obj = joiner;
        }
        if (obj2 == null) {
            obj2 = joiner;
        }
        return updateState(obj, obj2);
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        setValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow fuse(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? StateFlowKt.fuseSharedFlow(this, coroutineContext, i, bufferOverflow) : this;
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        Joiner joiner = CombineKt.NULL;
        Object objectVolatile = ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(this, _state$volatile$FU$offset);
        if (objectVolatile == joiner) {
            return null;
        }
        return objectVolatile;
    }

    public final void setValue(Object obj) {
        if (obj == null) {
            obj = CombineKt.NULL;
        }
        updateState(null, obj);
    }

    public final boolean updateState(Object obj, Object obj2) {
        int i;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Joiner joiner;
        synchronized (this) {
            Unsafe unsafe = ArtificialStackFramesUnsafe.unsafe;
            long j = _state$volatile$FU$offset;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !Intrinsics.areEqual(objectVolatile, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.sequence;
            if ((i2 & 1) != 0) {
                this.sequence = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.sequence = i3;
            AbstractSharedFlowSlot[] abstractSharedFlowSlotArr2 = this.slots;
            while (true) {
                StateFlowSlot[] stateFlowSlotArr = (StateFlowSlot[]) abstractSharedFlowSlotArr2;
                if (stateFlowSlotArr != null) {
                    for (StateFlowSlot stateFlowSlot : stateFlowSlotArr) {
                        if (stateFlowSlot != null) {
                            AtomicReference atomicReference = stateFlowSlot._state;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (joiner = StateFlowKt.PENDING)) {
                                    Joiner joiner2 = StateFlowKt.NONE;
                                    if (obj3 != joiner2) {
                                        while (!atomicReference.compareAndSet(obj3, joiner2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((CancellableContinuationImpl) obj3).resumeWith(Unit.INSTANCE);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, joiner)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.sequence;
                    if (i == i3) {
                        this.sequence = i3 + 1;
                        return true;
                    }
                    abstractSharedFlowSlotArr = this.slots;
                }
                abstractSharedFlowSlotArr2 = abstractSharedFlowSlotArr;
                i3 = i;
            }
        }
    }
}
