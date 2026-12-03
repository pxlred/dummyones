package io.ktor.websocket;

import io.ktor.util.cio.ChannelWriteException;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.websocket.Frame;
import io.ktor.websocket.RawWebSocketCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", f = "RawWebSocketCommon.kt", l = {64, 66, 67, 86, 86, 86, 86}, m = "invokeSuspend", v = 1)
/* loaded from: classes2.dex */
public final class RawWebSocketCommon$writerJob$1 extends SuspendLambda implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$writerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RawWebSocketCommon$writerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RawWebSocketCommon$writerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        if (r8.flushAndClose(r7) == r3) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f1, code lost:
    
        if (r8.flushAndClose(r7) != r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0121, code lost:
    
        if (r8.flushAndClose(r7) != r3) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, TRY_ENTER, TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, PHI: r8
      0x004a: PHI (r8v23 java.lang.Object) = (r8v0 java.lang.Object), (r8v28 java.lang.Object) binds: [B:17:0x0030, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, PHI: r0
      0x007e: PHI (r0v24 java.lang.Object) = (r0v15 java.lang.Object), (r0v27 java.lang.Object) binds: [B:30:0x007a, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, TRY_LEAVE, TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab A[Catch: all -> 0x0024, ChannelWriteException -> 0x0027, TRY_ENTER, TryCatch #3 {ChannelWriteException -> 0x0027, all -> 0x0024, blocks: (B:9:0x0020, B:32:0x007e, B:20:0x0037, B:23:0x004a, B:25:0x004e, B:29:0x006b, B:38:0x00ab, B:40:0x00af, B:41:0x00b5, B:42:0x00cb, B:34:0x0082, B:16:0x002c, B:17:0x0030), top: B:68:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0137  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007a -> B:32:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00af -> B:20:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0124 -> B:53:0x0124). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        ByteWriteChannel byteWriteChannel;
        int i = this.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (ChannelWriteException e) {
            this.this$0._outgoing.close(AwaitKt.CancellationException("Failed to write to WebSocket.", e));
            this.this$0._outgoing.close(AwaitKt.CancellationException("WebSocket closed.", null));
            ByteWriteChannel byteWriteChannel2 = this.this$0.output;
            this.L$0 = null;
            this.label = 5;
        } catch (Throwable th) {
            this.this$0._outgoing.close(th);
            this.this$0._outgoing.close(AwaitKt.CancellationException("WebSocket closed.", null));
            ByteWriteChannel byteWriteChannel3 = this.this$0.output;
            this.L$0 = null;
            this.label = 6;
        }
        switch (i) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Channel channel = this.this$0._outgoing;
                this.L$0 = null;
                this.label = 1;
                obj = channel.receive(this);
                if (obj != coroutineSingletons) {
                    if (obj instanceof Frame) {
                        boolean masking = this.this$0.getMasking();
                        this.L$0 = obj;
                        this.label = 2;
                        if (RawWebSocketCommonKt.writeFrame(this.this$0.output, (Frame) obj, masking, this) != coroutineSingletons) {
                            obj2 = obj;
                            byteWriteChannel = this.this$0.output;
                            this.L$0 = obj2;
                            this.label = 3;
                            if (byteWriteChannel.flush(this) == coroutineSingletons) {
                                if (!(obj2 instanceof Frame.Close)) {
                                    this.this$0._outgoing.close(null);
                                    this.this$0._outgoing.close(AwaitKt.CancellationException("WebSocket closed.", null));
                                    ByteWriteChannel byteWriteChannel4 = this.this$0.output;
                                    this.L$0 = null;
                                    this.label = 4;
                                    break;
                                } else {
                                    Channel channel2 = this.this$0._outgoing;
                                    this.L$0 = null;
                                    this.label = 1;
                                    obj = channel2.receive(this);
                                    if (obj != coroutineSingletons) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (!(obj instanceof RawWebSocketCommon.FlushRequest)) {
                            throw new IllegalArgumentException("unknown message " + obj);
                        }
                        ((RawWebSocketCommon.FlushRequest) obj).complete();
                        Channel channel22 = this.this$0._outgoing;
                        this.L$0 = null;
                        this.label = 1;
                        obj = channel22.receive(this);
                        if (obj != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                ResultKt.throwOnFailure(obj);
                if (obj instanceof Frame) {
                }
                break;
            case 2:
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel = this.this$0.output;
                this.L$0 = obj2;
                this.label = 3;
                if (byteWriteChannel.flush(this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            case 3:
                obj2 = this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (!(obj2 instanceof Frame.Close)) {
                    }
                } catch (Throwable th2) {
                    this.this$0._outgoing.close(AwaitKt.CancellationException("WebSocket closed.", null));
                    ByteWriteChannel byteWriteChannel5 = this.this$0.output;
                    this.L$0 = th2;
                    this.label = 7;
                    if (byteWriteChannel5.flushAndClose(this) != coroutineSingletons) {
                        throw th2;
                    }
                }
                return coroutineSingletons;
            case 4:
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                Object objM1903getOrNullimpl = ChannelResult.m1903getOrNullimpl(this.this$0._outgoing.mo1861tryReceivePtdJZtk());
                if (objM1903getOrNullimpl == null) {
                    if (objM1903getOrNullimpl instanceof RawWebSocketCommon.FlushRequest) {
                        ((RawWebSocketCommon.FlushRequest) objM1903getOrNullimpl).complete();
                    }
                    Object objM1903getOrNullimpl2 = ChannelResult.m1903getOrNullimpl(this.this$0._outgoing.mo1861tryReceivePtdJZtk());
                    if (objM1903getOrNullimpl2 == null) {
                        return Unit.INSTANCE;
                    }
                }
            case 7:
                Throwable th3 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                throw th3;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
