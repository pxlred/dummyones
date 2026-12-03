package io.ktor.network.sockets;

import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/network/sockets/Datagram;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.network.sockets.DatagramSocketImpl$receiver$1", f = "DatagramSocketImpl.kt", l = {52, 52}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class DatagramSocketImpl$receiver$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DatagramSocketImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl$receiver$1(DatagramSocketImpl datagramSocketImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DatagramSocketImpl$receiver$1 datagramSocketImpl$receiver$1 = new DatagramSocketImpl$receiver$1(this.this$0, continuation);
        datagramSocketImpl$receiver$1.L$0 = obj;
        return datagramSocketImpl$receiver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((DatagramSocketImpl$receiver$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[Catch: ClosedChannelException | IOException -> 0x0048, ClosedChannelException | IOException -> 0x0048, PHI: r1 r7
      0x003b: PHI (r1v1 kotlinx.coroutines.channels.SendChannel) = (r1v3 kotlinx.coroutines.channels.SendChannel), (r1v5 kotlinx.coroutines.channels.SendChannel) binds: [B:15:0x0038, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r7v1 java.lang.Object) = (r7v4 java.lang.Object), (r7v0 java.lang.Object) binds: [B:15:0x0038, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {ClosedChannelException | IOException -> 0x0048, blocks: (B:6:0x0011, B:14:0x0026, B:14:0x0026, B:17:0x003b, B:17:0x003b, B:11:0x001f, B:11:0x001f), top: B:22:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0045 -> B:14:0x0026). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SendChannel sendChannel;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        int i = this.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 1) {
                    sendChannel = (SendChannel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = producerScope;
                    this.L$1 = null;
                    this.label = 2;
                    if (sendChannel.send(obj, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            sendChannel = (ProducerCoroutine) producerScope;
            sendChannel.getClass();
            DatagramSocketImpl datagramSocketImpl = this.this$0;
            this.L$0 = producerScope;
            this.L$1 = sendChannel;
            this.label = 1;
            obj = datagramSocketImpl.receiveImpl(this);
            if (obj == coroutineSingletons) {
                this.L$0 = producerScope;
                this.L$1 = null;
                this.label = 2;
                if (sendChannel.send(obj, this) != coroutineSingletons) {
                    sendChannel = (ProducerCoroutine) producerScope;
                    sendChannel.getClass();
                    DatagramSocketImpl datagramSocketImpl2 = this.this$0;
                    this.L$0 = producerScope;
                    this.L$1 = sendChannel;
                    this.label = 1;
                    obj = datagramSocketImpl2.receiveImpl(this);
                    if (obj == coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        } catch (ClosedChannelException | IOException unused) {
            return Unit.INSTANCE;
        }
    }
}
