package kotlinx.coroutines.flow;

import _COROUTINE.ArtificialStackFramesUnsafe;
import com.google.common.base.Joiner;
import com.metrolist.innertubex.InnerTube$executeMutation$2$1;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.valentinilk.shimmer.ShimmerModifierKt$shimmer$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.HexFormatKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.CombineKt;
import kotlinx.coroutines.selects.OnTimeout;
import kotlinx.coroutines.selects.OnTimeout$selectClause$1;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectImplementation.ClauseData;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.selects.SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements Function3 {
    public final /* synthetic */ Flow $this_debounceInternal;
    public final /* synthetic */ FlowKt__DelayKt$$ExternalSyntheticLambda0 $timeoutMillisSelector;
    public /* synthetic */ CoroutineScope L$0;
    public /* synthetic */ FlowCollector L$1;
    public ReceiveChannel L$2;
    public Ref$ObjectRef L$3;
    public Ref$LongRef L$4;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(FlowKt__DelayKt$$ExternalSyntheticLambda0 flowKt__DelayKt$$ExternalSyntheticLambda0, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.$timeoutMillisSelector = flowKt__DelayKt$$ExternalSyntheticLambda0;
        this.$this_debounceInternal = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, (Continuation) obj3);
        flowKt__DelayKt$debounceInternal$1.L$0 = (CoroutineScope) obj;
        flowKt__DelayKt$debounceInternal$1.L$1 = (FlowCollector) obj2;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0114, code lost:
    
        if (r12.complete(r19) == r8) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x001b, code lost:
    
        if (r12.doSelectSuspend(r19) == r8) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[PHI: r3 r9 r10
      0x0088: PHI (r3v3 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r3v5 kotlin.jvm.internal.Ref$ObjectRef)
      (r3v6 kotlin.jvm.internal.Ref$ObjectRef)
      (r3v6 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:29:0x0085, B:15:0x004e, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r9v2 kotlinx.coroutines.channels.ReceiveChannel) = 
      (r9v14 kotlinx.coroutines.channels.ReceiveChannel)
      (r9v15 kotlinx.coroutines.channels.ReceiveChannel)
      (r9v15 kotlinx.coroutines.channels.ReceiveChannel)
     binds: [B:29:0x0085, B:15:0x004e, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r10v1 kotlin.jvm.internal.Ref$LongRef) = 
      (r10v6 kotlin.jvm.internal.Ref$LongRef)
      (r10v8 kotlin.jvm.internal.Ref$LongRef)
      (r10v8 kotlin.jvm.internal.Ref$LongRef)
     binds: [B:29:0x0085, B:15:0x004e, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        ReceiveChannel receiveChannel;
        Ref$LongRef ref$LongRef;
        Ref$ObjectRef ref$ObjectRef2;
        ReceiveChannel receiveChannel2;
        SelectImplementation selectImplementation;
        boolean z;
        Ref$LongRef ref$LongRef2;
        Object obj2;
        CoroutineScope coroutineScope = this.L$0;
        FlowCollector flowCollector = this.L$1;
        byte b = this.label;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerCoroutine producerCoroutineProduce$default = HexFormatKt.produce$default(coroutineScope, null, new ShimmerModifierKt$shimmer$1$1(this.$this_debounceInternal, continuation, (byte) 6), 3);
            ref$ObjectRef = new Ref$ObjectRef();
            receiveChannel = producerCoroutineProduce$default;
            obj2 = ref$ObjectRef.element;
            if (obj2 == CombineKt.DONE) {
            }
        } else if (b == 1) {
            ref$LongRef2 = this.L$4;
            ref$ObjectRef = this.L$3;
            receiveChannel = this.L$2;
            ResultKt.throwOnFailure(obj);
            ref$ObjectRef.element = null;
            ref$LongRef = ref$LongRef2;
            ref$ObjectRef2 = ref$ObjectRef;
            receiveChannel2 = receiveChannel;
            selectImplementation = new SelectImplementation(getContext());
            if (ref$ObjectRef2.element != null) {
            }
            SelectClause1 onReceiveCatching = receiveChannel2.getOnReceiveCatching();
            InnerTube$feedback$2 innerTube$feedback$2 = new InnerTube$feedback$2(ref$ObjectRef2, flowCollector, continuation, (byte) 20);
            BufferedChannel bufferedChannel = (BufferedChannel) ((Dispatcher) onReceiveCatching).executorServiceOrNull;
            Dispatcher dispatcher = (Dispatcher) onReceiveCatching;
            selectImplementation.register(selectImplementation.new ClauseData(bufferedChannel, (Function3) dispatcher.readyAsyncCalls, (Function3) dispatcher.runningAsyncCalls, null, innerTube$feedback$2, (Function3) dispatcher.runningSyncCalls), z);
            this.L$0 = null;
            this.L$1 = flowCollector;
            this.L$2 = receiveChannel2;
            this.L$3 = ref$ObjectRef2;
            this.L$4 = null;
            this.label = (byte) 2;
            if (!(ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(selectImplementation, SelectImplementation.state$volatile$FU$offset) instanceof SelectImplementation.ClauseData)) {
            }
            receiveChannel = receiveChannel2;
            ref$ObjectRef = ref$ObjectRef2;
            obj2 = ref$ObjectRef.element;
            if (obj2 == CombineKt.DONE) {
            }
        } else {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = this.L$3;
            receiveChannel2 = this.L$2;
            ResultKt.throwOnFailure(obj);
            receiveChannel = receiveChannel2;
            ref$ObjectRef = ref$ObjectRef2;
            obj2 = ref$ObjectRef.element;
            if (obj2 == CombineKt.DONE) {
                ref$LongRef = new Ref$LongRef();
                if (obj2 != null) {
                    Joiner joiner = CombineKt.NULL;
                    if (obj2 == joiner) {
                        obj2 = null;
                    }
                    long jLongValue = ((Number) this.$timeoutMillisSelector.invoke(obj2)).longValue();
                    ref$LongRef.element = jLongValue;
                    if (jLongValue < 0) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Debounce timeout should not be negative");
                        return null;
                    }
                    if (jLongValue == 0) {
                        Object obj3 = ref$ObjectRef.element;
                        if (obj3 == joiner) {
                            obj3 = null;
                        }
                        this.L$0 = null;
                        this.L$1 = flowCollector;
                        this.L$2 = receiveChannel;
                        this.L$3 = ref$ObjectRef;
                        this.L$4 = ref$LongRef;
                        this.label = (byte) 1;
                        if (flowCollector.emit(obj3, this) != coroutineSingletons) {
                            ref$LongRef2 = ref$LongRef;
                            ref$ObjectRef.element = null;
                            ref$LongRef = ref$LongRef2;
                            ref$ObjectRef2 = ref$ObjectRef;
                            receiveChannel2 = receiveChannel;
                            selectImplementation = new SelectImplementation(getContext());
                            if (ref$ObjectRef2.element != null) {
                            }
                            SelectClause1 onReceiveCatching2 = receiveChannel2.getOnReceiveCatching();
                            InnerTube$feedback$2 innerTube$feedback$22 = new InnerTube$feedback$2(ref$ObjectRef2, flowCollector, continuation, (byte) 20);
                            BufferedChannel bufferedChannel2 = (BufferedChannel) ((Dispatcher) onReceiveCatching2).executorServiceOrNull;
                            Dispatcher dispatcher2 = (Dispatcher) onReceiveCatching2;
                            selectImplementation.register(selectImplementation.new ClauseData(bufferedChannel2, (Function3) dispatcher2.readyAsyncCalls, (Function3) dispatcher2.runningAsyncCalls, null, innerTube$feedback$22, (Function3) dispatcher2.runningSyncCalls), z);
                            this.L$0 = null;
                            this.L$1 = flowCollector;
                            this.L$2 = receiveChannel2;
                            this.L$3 = ref$ObjectRef2;
                            this.L$4 = null;
                            this.label = (byte) 2;
                            if (!(ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(selectImplementation, SelectImplementation.state$volatile$FU$offset) instanceof SelectImplementation.ClauseData)) {
                            }
                            receiveChannel = receiveChannel2;
                            ref$ObjectRef = ref$ObjectRef2;
                        }
                    }
                    return coroutineSingletons;
                }
                ref$ObjectRef2 = ref$ObjectRef;
                receiveChannel2 = receiveChannel;
                selectImplementation = new SelectImplementation(getContext());
                if (ref$ObjectRef2.element != null) {
                    long j = ref$LongRef.element;
                    InnerTube$executeMutation$2$1 innerTube$executeMutation$2$1 = new InnerTube$executeMutation$2$1(flowCollector, ref$ObjectRef2, continuation, (byte) 9);
                    OnTimeout onTimeout = new OnTimeout(j);
                    OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, onTimeout$selectClause$1);
                    z = false;
                    selectImplementation.register(selectImplementation.new ClauseData(onTimeout, onTimeout$selectClause$1, SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1.INSTANCE, SelectKt.PARAM_CLAUSE_0, innerTube$executeMutation$2$1, null), false);
                } else {
                    z = false;
                }
                SelectClause1 onReceiveCatching22 = receiveChannel2.getOnReceiveCatching();
                InnerTube$feedback$2 innerTube$feedback$222 = new InnerTube$feedback$2(ref$ObjectRef2, flowCollector, continuation, (byte) 20);
                BufferedChannel bufferedChannel22 = (BufferedChannel) ((Dispatcher) onReceiveCatching22).executorServiceOrNull;
                Dispatcher dispatcher22 = (Dispatcher) onReceiveCatching22;
                selectImplementation.register(selectImplementation.new ClauseData(bufferedChannel22, (Function3) dispatcher22.readyAsyncCalls, (Function3) dispatcher22.runningAsyncCalls, null, innerTube$feedback$222, (Function3) dispatcher22.runningSyncCalls), z);
                this.L$0 = null;
                this.L$1 = flowCollector;
                this.L$2 = receiveChannel2;
                this.L$3 = ref$ObjectRef2;
                this.L$4 = null;
                this.label = (byte) 2;
                if (!(ArtificialStackFramesUnsafe.unsafe.getObjectVolatile(selectImplementation, SelectImplementation.state$volatile$FU$offset) instanceof SelectImplementation.ClauseData)) {
                }
                receiveChannel = receiveChannel2;
                ref$ObjectRef = ref$ObjectRef2;
                obj2 = ref$ObjectRef.element;
                if (obj2 == CombineKt.DONE) {
                    return Unit.INSTANCE;
                }
            }
        }
    }
}
