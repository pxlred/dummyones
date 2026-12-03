package io.ktor.client.plugins.sse;

import io.ktor.sse.ServerSentEvent;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lio/ktor/sse/ServerSentEvent;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$1", f = "DefaultClientSSESession.kt", l = {56, 62, 66}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class DefaultClientSSESession$_incoming$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$1(DefaultClientSSESession defaultClientSSESession, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultClientSSESession$_incoming$1 defaultClientSSESession$_incoming$1 = new DefaultClientSSESession$_incoming$1(this.this$0, continuation);
        defaultClientSSESession$_incoming$1.L$0 = obj;
        return defaultClientSSESession$_incoming$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((DefaultClientSSESession$_incoming$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (kotlinx.coroutines.AwaitKt.isActive(r7.this$0.getCoroutineContext()) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
    
        if (r8.doReconnection(r7) == r6) goto L38;
     */
    /* JADX WARN: Path cross not found for [B:31:0x007a, B:15:0x0036], limit reached: 37 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0068 -> B:15:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0078 -> B:15:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x008d -> B:15:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a4 -> B:13:0x002a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServerSentEvent serverSentEvent;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        int i = this.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                serverSentEvent = (ServerSentEvent) obj;
                if (serverSentEvent != null) {
                }
                return coroutineSingletons;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                if (!AwaitKt.isActive(this.this$0.getCoroutineContext())) {
                    DefaultClientSSESession defaultClientSSESession = this.this$0;
                    ByteReadChannel byteReadChannel = defaultClientSSESession.input;
                    this.L$0 = flowCollector;
                    this.L$1 = null;
                    this.label = 1;
                    obj = defaultClientSSESession.tryParseEvent(byteReadChannel, this);
                    if (obj != coroutineSingletons) {
                        serverSentEvent = (ServerSentEvent) obj;
                        if (serverSentEvent != null) {
                            if ((!this.this$0.isCommentsEvent(serverSentEvent) || this.this$0.showCommentEvents) && (!this.this$0.isRetryEvent(serverSentEvent) || this.this$0.showRetryEvents)) {
                                this.this$0.bodyBuffer.appendEvent(serverSentEvent);
                                this.L$0 = flowCollector;
                                this.L$1 = null;
                                this.label = 2;
                                if (flowCollector.emit(serverSentEvent, this) != coroutineSingletons) {
                                }
                            }
                            if (!AwaitKt.isActive(this.this$0.getCoroutineContext())) {
                                if (this.this$0.needToReconnect) {
                                    DefaultClientSSESession defaultClientSSESession2 = this.this$0;
                                    this.L$0 = flowCollector;
                                    this.L$1 = null;
                                    this.label = 3;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        ResultKt.throwOnFailure(obj);
    }
}
