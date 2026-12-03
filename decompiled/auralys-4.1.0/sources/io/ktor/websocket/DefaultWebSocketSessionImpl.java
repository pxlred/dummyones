package io.ktor.websocket;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import io.ktor.http.ContentType;
import io.ktor.util.cio.ChannelIOException;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.Frame;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.io.Sink;
import kotlinx.io.Utf8Kt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import org.slf4j.Logger;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\"\u0010\u0017J&\u0010'\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u0019J\"\u00101\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0082@¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b5\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020#078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010>\u001a\u00020=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020/0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020/0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010DR\u001e\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020/0I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020/0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u001e\u0010R\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR$\u0010W\u001a\u00020)2\u0006\u0010S\u001a\u00020)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010+\"\u0004\bU\u0010VR$\u0010\\\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010^\u001a\u0004\b_\u0010Y\"\u0004\b`\u0010[R*\u0010\u0006\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010^\u001a\u0004\ba\u0010Y\"\u0004\bb\u0010[R\"\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "raw", "", "pingIntervalMillis", "timeoutMillis", "Lio/ktor/websocket/ChannelConfig;", "incomingFramesConfig", "outgoingFramesConfig", "<init>", "(Lio/ktor/websocket/WebSocketSession;JJLio/ktor/websocket/ChannelConfig;Lio/ktor/websocket/ChannelConfig;)V", "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "", "start", "(Ljava/util/List;)V", "", ContentType.Message.TYPE, "goingAway", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "terminate", "()V", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/websocket/Frame$Ping;", "ponger", "Lkotlinx/coroutines/Job;", "runIncomingProcessor", "(Lkotlinx/coroutines/channels/SendChannel;)Lkotlinx/coroutines/Job;", "runOutgoingProcessor", "()Lkotlinx/coroutines/Job;", "outgoingProcessorLoop", "Lio/ktor/websocket/CloseReason;", "reason", "", "exception", "sendCloseSequence", "(Lio/ktor/websocket/CloseReason;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tryClose", "()Z", "runOrCancelPinger", "Lkotlinx/io/Sink;", "packet", "Lio/ktor/websocket/Frame;", "frame", "checkMaxFrameSize", "(Lkotlinx/io/Sink;Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processIncomingExtensions", "(Lio/ktor/websocket/Frame;)Lio/ktor/websocket/Frame;", "processOutgoingExtensions", "Lio/ktor/websocket/WebSocketSession;", "Lkotlinx/coroutines/CompletableDeferred;", "closeReasonRef", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableJob;", "context", "Lkotlinx/coroutines/CompletableJob;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/channels/Channel;", "filtered", "Lkotlinx/coroutines/channels/Channel;", "outgoingToBeProcessed", "", "_extensions", "Ljava/util/List;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getIncoming", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "getOutgoing", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "getExtensions", "()Ljava/util/List;", "extensions", "value", "getMasking", "setMasking", "(Z)V", "masking", "getMaxFrameSize", "()J", "setMaxFrameSize", "(J)V", "maxFrameSize", "newValue", "J", "getPingIntervalMillis", "setPingIntervalMillis", "getTimeoutMillis", "setTimeoutMillis", "Lkotlinx/coroutines/Deferred;", "closeReason", "Lkotlinx/coroutines/Deferred;", "getCloseReason", "()Lkotlinx/coroutines/Deferred;", "Companion", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    private final List<WebSocketExtension<?>> _extensions;
    private final Deferred closeReason;
    private final CompletableDeferred closeReasonRef;
    private volatile /* synthetic */ int closed;
    private final CompletableJob context;
    private final CoroutineContext coroutineContext;
    private final Channel filtered;
    private final Channel outgoingToBeProcessed;
    private long pingIntervalMillis;
    volatile /* synthetic */ Object pinger;
    private final WebSocketSession raw;
    private volatile /* synthetic */ int started;
    private long timeoutMillis;
    private static final Frame.Pong EmptyPong = new Frame.Pong(new byte[0], NonDisposableHandle.INSTANCE);
    static final /* synthetic */ AtomicReferenceFieldUpdater pinger$FU = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
    private static final /* synthetic */ AtomicIntegerFieldUpdater started$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {414}, m = "checkMaxFrameSize", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.checkMaxFrameSize(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {338, 342, 352}, m = "outgoingProcessorLoop", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", l = {460, 256, 311, 262, 264, 267, 282, 297, 311, 311, 311, 311}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03701 extends SuspendLambda implements Function2 {
        final /* synthetic */ SendChannel $ponger;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03701(SendChannel sendChannel, Continuation continuation) {
            super(2, continuation);
            this.$ponger = sendChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C03701 c03701 = DefaultWebSocketSessionImpl.this.new C03701(this.$ponger, continuation);
            c03701.L$0 = obj;
            return c03701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:81:0x0354, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close(r5, r8, r33) == r3) goto L204;
         */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x014e: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:30:0x014c */
        /* JADX WARN: Removed duplicated region for block: B:119:0x044d A[Catch: all -> 0x03b5, TRY_ENTER, TryCatch #16 {all -> 0x03b5, blocks: (B:96:0x0391, B:108:0x03d2, B:110:0x03e0, B:113:0x040d, B:119:0x044d, B:121:0x0451, B:122:0x0453, B:124:0x0457, B:125:0x045d), top: B:227:0x0391 }] */
        /* JADX WARN: Removed duplicated region for block: B:127:0x047a A[Catch: all -> 0x0584, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0584, blocks: (B:117:0x0447, B:127:0x047a, B:143:0x0534), top: B:209:0x0447 }] */
        /* JADX WARN: Removed duplicated region for block: B:160:0x0594  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x060b  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x061b  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x06a2  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x06b2  */
        /* JADX WARN: Removed duplicated region for block: B:204:0x06df A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:223:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x025d  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x025f  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0318  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0328  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x03c4 -> B:150:0x0568). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0470 -> B:151:0x0577). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x055f -> B:149:0x0562). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Unit unit;
            Ref$ObjectRef ref$ObjectRef;
            Ref$ObjectRef ref$ObjectRef2;
            Ref$BooleanRef ref$BooleanRef;
            ReceiveChannel incoming;
            Throwable th;
            Sink sink;
            Sink sink2;
            Ref$ObjectRef ref$ObjectRefM5m;
            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
            SendChannel sendChannel;
            ChannelIterator it;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            ChannelIterator channelIterator;
            SendChannel sendChannel2;
            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl2;
            Ref$ObjectRef ref$ObjectRef3;
            Object objHasNext;
            int i6;
            int i7;
            int i8;
            Ref$ObjectRef ref$ObjectRef4;
            int i9;
            ChannelIterator channelIterator2;
            SendChannel sendChannel3;
            Ref$ObjectRef ref$ObjectRef5;
            Ref$ObjectRef ref$ObjectRef6;
            String str;
            Frame frame;
            ChannelIterator channelIterator3;
            SendChannel sendChannel4;
            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl3;
            int i10;
            int i11;
            int i12;
            Ref$ObjectRef ref$ObjectRef7;
            Ref$BooleanRef ref$BooleanRef2;
            Ref$ObjectRef ref$ObjectRef8;
            int i13;
            int i14;
            Sink sink3;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
            SendChannel sendChannel5;
            Ref$ObjectRef ref$ObjectRef9;
            SendChannel sendChannel6;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator2;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator3;
            Unit unit2 = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            String str2 = "Connection was closed without close frame";
            try {
                try {
                    try {
                        switch (this.label) {
                            case 0:
                                ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(obj);
                                ref$ObjectRef = new Ref$ObjectRef();
                                ref$BooleanRef = new Ref$BooleanRef();
                                try {
                                    incoming = DefaultWebSocketSessionImpl.this.raw.getIncoming();
                                    defaultWebSocketSessionImpl = DefaultWebSocketSessionImpl.this;
                                    sendChannel = this.$ponger;
                                    it = incoming.iterator();
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                    this.L$0 = coroutineScope;
                                    this.L$1 = ref$ObjectRefM5m;
                                    this.L$2 = ref$ObjectRef;
                                    this.L$3 = ref$BooleanRef;
                                    this.L$4 = null;
                                    this.L$5 = defaultWebSocketSessionImpl;
                                    this.L$6 = sendChannel;
                                    this.L$7 = incoming;
                                    this.L$8 = null;
                                    this.L$9 = it;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.I$0 = i;
                                    this.I$1 = i2;
                                    this.I$2 = i3;
                                    this.label = 1;
                                    bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                    objHasNext = bufferedChannelIterator3.hasNext(this);
                                } catch (ClosedSendChannelException unused) {
                                    unit = unit2;
                                    this.$ponger.close(null);
                                    sink2 = (Sink) ref$ObjectRef.element;
                                    if (sink2 != null) {
                                        sink2.close();
                                    }
                                    DefaultWebSocketSessionImpl.this.filtered.close(null);
                                    if (ref$BooleanRef.element) {
                                        return unit;
                                    }
                                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl4 = DefaultWebSocketSessionImpl.this;
                                    CloseReason closeReason = new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, str2);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.label = 10;
                                    return WebSocketSessionKt.close(defaultWebSocketSessionImpl4, closeReason, this) == coroutineSingletons ? coroutineSingletons : unit;
                                } catch (Throwable th2) {
                                    th = th2;
                                    unit = unit2;
                                    try {
                                        this.$ponger.close(null);
                                        DefaultWebSocketSessionImpl.this.filtered.close(th);
                                        this.$ponger.close(null);
                                        sink = (Sink) ref$ObjectRef.element;
                                        if (sink != null) {
                                            sink.close();
                                        }
                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                        if (ref$BooleanRef.element) {
                                            return unit;
                                        }
                                        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl5 = DefaultWebSocketSessionImpl.this;
                                        CloseReason closeReason2 = new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, str2);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.label = 11;
                                        if (WebSocketSessionKt.close(defaultWebSocketSessionImpl5, closeReason2, this) != coroutineSingletons) {
                                            return unit;
                                        }
                                    } catch (Throwable th3) {
                                        this.$ponger.close(null);
                                        Sink sink4 = (Sink) ref$ObjectRef.element;
                                        if (sink4 != null) {
                                            sink4.close();
                                        }
                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                        if (ref$BooleanRef.element) {
                                            throw th3;
                                        }
                                        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl6 = DefaultWebSocketSessionImpl.this;
                                        CloseReason closeReason3 = new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, str2);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = th3;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.label = 12;
                                        if (WebSocketSessionKt.close(defaultWebSocketSessionImpl6, closeReason3, this) != coroutineSingletons) {
                                            throw th3;
                                        }
                                    }
                                }
                                if (objHasNext == coroutineSingletons) {
                                    int i15 = i3;
                                    ref$ObjectRef3 = ref$ObjectRefM5m;
                                    i4 = i15;
                                    int i16 = i;
                                    defaultWebSocketSessionImpl2 = defaultWebSocketSessionImpl;
                                    i5 = i16;
                                    sendChannel2 = sendChannel;
                                    channelIterator = bufferedChannelIterator3;
                                    if (((Boolean) objHasNext).booleanValue()) {
                                        unit = unit2;
                                        String str3 = str2;
                                        try {
                                            incoming.cancel((CancellationException) null);
                                            this.$ponger.close(null);
                                            Sink sink5 = (Sink) ref$ObjectRef.element;
                                            if (sink5 != null) {
                                                sink5.close();
                                            }
                                            DefaultWebSocketSessionImpl.this.filtered.close(null);
                                            if (ref$BooleanRef.element) {
                                                return unit;
                                            }
                                            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl7 = DefaultWebSocketSessionImpl.this;
                                            CloseReason closeReason4 = new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, str3);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.label = 9;
                                            if (WebSocketSessionKt.close(defaultWebSocketSessionImpl7, closeReason4, this) != coroutineSingletons) {
                                                return unit;
                                            }
                                        } catch (ClosedSendChannelException unused2) {
                                            str2 = str3;
                                            this.$ponger.close(null);
                                            sink2 = (Sink) ref$ObjectRef.element;
                                            if (sink2 != null) {
                                            }
                                            DefaultWebSocketSessionImpl.this.filtered.close(null);
                                            if (ref$BooleanRef.element) {
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str2 = str3;
                                            this.$ponger.close(null);
                                            DefaultWebSocketSessionImpl.this.filtered.close(th);
                                            this.$ponger.close(null);
                                            sink = (Sink) ref$ObjectRef.element;
                                            if (sink != null) {
                                            }
                                            DefaultWebSocketSessionImpl.this.filtered.close(null);
                                            if (ref$BooleanRef.element) {
                                            }
                                        }
                                    } else {
                                        try {
                                            try {
                                                Frame frame2 = (Frame) bufferedChannelIterator.next();
                                                Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                                                if (LoggerJvmKt.isTraceEnabled(logger)) {
                                                    sendChannel5 = sendChannel2;
                                                    StringBuilder sb = new StringBuilder();
                                                    ref$ObjectRef9 = ref$ObjectRef3;
                                                    sb.append("WebSocketSession(");
                                                    sb.append(coroutineScope);
                                                    sb.append(") receiving frame ");
                                                    sb.append(frame2);
                                                    logger.trace(sb.toString());
                                                } else {
                                                    sendChannel5 = sendChannel2;
                                                    ref$ObjectRef9 = ref$ObjectRef3;
                                                }
                                                if (!(frame2 instanceof Frame.Close)) {
                                                    if (frame2 instanceof Frame.Pong) {
                                                        SendChannel sendChannel7 = (SendChannel) defaultWebSocketSessionImpl2.pinger;
                                                        if (sendChannel7 != null) {
                                                            try {
                                                                try {
                                                                    this.L$0 = coroutineScope;
                                                                    ref$ObjectRef6 = ref$ObjectRef9;
                                                                    this.L$1 = ref$ObjectRef6;
                                                                    this.L$2 = ref$ObjectRef;
                                                                    this.L$3 = ref$BooleanRef;
                                                                    this.L$4 = null;
                                                                    this.L$5 = defaultWebSocketSessionImpl2;
                                                                    sendChannel6 = sendChannel5;
                                                                    this.L$6 = sendChannel6;
                                                                    this.L$7 = incoming;
                                                                    this.L$8 = null;
                                                                    bufferedChannelIterator2 = bufferedChannelIterator;
                                                                    this.L$9 = bufferedChannelIterator2;
                                                                    this.L$10 = null;
                                                                    this.L$11 = null;
                                                                    this.I$0 = i5;
                                                                    this.I$1 = i2;
                                                                    this.I$2 = i4;
                                                                    this.I$3 = 0;
                                                                    this.label = 4;
                                                                    if (sendChannel7.send(frame2, this) == coroutineSingletons) {
                                                                    }
                                                                    sendChannel3 = sendChannel6;
                                                                    channelIterator2 = bufferedChannelIterator2;
                                                                    i2 = i2;
                                                                    ref$ObjectRef = ref$ObjectRef;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    th = th;
                                                                    str2 = str;
                                                                    throw th;
                                                                }
                                                                str = str2;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                th = th;
                                                                throw th;
                                                            }
                                                            unit = unit2;
                                                        } else {
                                                            SendChannel sendChannel8 = sendChannel5;
                                                            ref$ObjectRef6 = ref$ObjectRef9;
                                                            unit = unit2;
                                                            str = str2;
                                                            sendChannel3 = sendChannel8;
                                                            channelIterator2 = bufferedChannelIterator;
                                                        }
                                                    } else {
                                                        sendChannel6 = sendChannel5;
                                                        ref$ObjectRef6 = ref$ObjectRef9;
                                                        unit = unit2;
                                                        str = str2;
                                                        bufferedChannelIterator2 = bufferedChannelIterator;
                                                        if (frame2 instanceof Frame.Ping) {
                                                            this.L$0 = coroutineScope;
                                                            this.L$1 = ref$ObjectRef6;
                                                            this.L$2 = ref$ObjectRef;
                                                            this.L$3 = ref$BooleanRef;
                                                            this.L$4 = null;
                                                            this.L$5 = defaultWebSocketSessionImpl2;
                                                            this.L$6 = sendChannel6;
                                                            this.L$7 = incoming;
                                                            this.L$8 = null;
                                                            this.L$9 = bufferedChannelIterator2;
                                                            this.L$10 = null;
                                                            this.L$11 = null;
                                                            this.I$0 = i5;
                                                            this.I$1 = i2;
                                                            this.I$2 = i4;
                                                            this.I$3 = 0;
                                                            this.label = 5;
                                                            if (sendChannel6.send(frame2, this) == coroutineSingletons) {
                                                            }
                                                            sendChannel3 = sendChannel6;
                                                            channelIterator2 = bufferedChannelIterator2;
                                                            i2 = i2;
                                                            ref$ObjectRef = ref$ObjectRef;
                                                        } else {
                                                            Sink sink6 = (Sink) ref$ObjectRef.element;
                                                            this.L$0 = coroutineScope;
                                                            this.L$1 = ref$ObjectRef6;
                                                            this.L$2 = ref$ObjectRef;
                                                            this.L$3 = ref$BooleanRef;
                                                            this.L$4 = null;
                                                            this.L$5 = defaultWebSocketSessionImpl2;
                                                            this.L$6 = sendChannel6;
                                                            this.L$7 = incoming;
                                                            this.L$8 = null;
                                                            this.L$9 = bufferedChannelIterator2;
                                                            this.L$10 = null;
                                                            this.L$11 = frame2;
                                                            this.I$0 = i5;
                                                            this.I$1 = i2;
                                                            this.I$2 = i4;
                                                            this.I$3 = 0;
                                                            this.label = 6;
                                                            if (defaultWebSocketSessionImpl2.checkMaxFrameSize(sink6, frame2, this) != coroutineSingletons) {
                                                                defaultWebSocketSessionImpl3 = defaultWebSocketSessionImpl2;
                                                                frame = frame2;
                                                                i11 = i5;
                                                                i12 = i2;
                                                                ref$ObjectRef7 = ref$ObjectRef6;
                                                                channelIterator3 = bufferedChannelIterator2;
                                                                sendChannel4 = sendChannel6;
                                                                i10 = 0;
                                                                try {
                                                                    if (!frame.getFin()) {
                                                                        if (ref$ObjectRef7.element == null) {
                                                                            ref$ObjectRef7.element = frame;
                                                                        }
                                                                        Object objBytePacketBuilder = ref$ObjectRef.element;
                                                                        if (objBytePacketBuilder == null) {
                                                                            objBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
                                                                            ref$ObjectRef.element = objBytePacketBuilder;
                                                                        }
                                                                        BytePacketBuilderKt.writeFully$default((Sink) objBytePacketBuilder, frame.getData(), 0, 0, 6, null);
                                                                        ChannelIterator channelIterator4 = channelIterator3;
                                                                        i2 = i12;
                                                                        it = channelIterator4;
                                                                        i = i11;
                                                                        sendChannel = sendChannel4;
                                                                        i3 = i4;
                                                                        ref$ObjectRefM5m = ref$ObjectRef7;
                                                                        defaultWebSocketSessionImpl = defaultWebSocketSessionImpl3;
                                                                    } else if (ref$ObjectRef7.element == null) {
                                                                        try {
                                                                            try {
                                                                                Channel channel = defaultWebSocketSessionImpl3.filtered;
                                                                                Frame frameProcessIncomingExtensions = defaultWebSocketSessionImpl3.processIncomingExtensions(frame);
                                                                                this.L$0 = coroutineScope;
                                                                                this.L$1 = ref$ObjectRef7;
                                                                                this.L$2 = ref$ObjectRef;
                                                                                this.L$3 = ref$BooleanRef;
                                                                                this.L$4 = null;
                                                                                this.L$5 = defaultWebSocketSessionImpl3;
                                                                                this.L$6 = sendChannel4;
                                                                                this.L$7 = incoming;
                                                                                this.L$8 = null;
                                                                                this.L$9 = channelIterator3;
                                                                                this.L$10 = null;
                                                                                this.L$11 = null;
                                                                                this.I$0 = i11;
                                                                                this.I$1 = i12;
                                                                                this.I$2 = i4;
                                                                                this.I$3 = i10;
                                                                                this.label = 7;
                                                                                if (channel.send(frameProcessIncomingExtensions, this) != coroutineSingletons) {
                                                                                    SendChannel sendChannel9 = sendChannel4;
                                                                                    ref$BooleanRef = ref$BooleanRef2;
                                                                                    Ref$ObjectRef ref$ObjectRef10 = ref$ObjectRef;
                                                                                    int i17 = i12;
                                                                                    it = channelIterator3;
                                                                                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl8 = defaultWebSocketSessionImpl3;
                                                                                    Ref$ObjectRef ref$ObjectRef11 = ref$ObjectRef7;
                                                                                    sendChannel = sendChannel9;
                                                                                    i = i11;
                                                                                    defaultWebSocketSessionImpl = defaultWebSocketSessionImpl8;
                                                                                    i2 = i17;
                                                                                    ref$ObjectRef = ref$ObjectRef10;
                                                                                    i3 = i4;
                                                                                    ref$ObjectRefM5m = ref$ObjectRef11;
                                                                                }
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                str2 = str;
                                                                                ref$BooleanRef = ref$BooleanRef2;
                                                                                try {
                                                                                    throw th;
                                                                                } catch (Throwable th8) {
                                                                                    try {
                                                                                        CharsKt.cancelConsumed(incoming, th);
                                                                                        throw th8;
                                                                                    } catch (ClosedSendChannelException unused3) {
                                                                                        this.$ponger.close(null);
                                                                                        sink2 = (Sink) ref$ObjectRef.element;
                                                                                        if (sink2 != null) {
                                                                                        }
                                                                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                                                                        if (ref$BooleanRef.element) {
                                                                                        }
                                                                                    } catch (Throwable th9) {
                                                                                        th = th9;
                                                                                        this.$ponger.close(null);
                                                                                        DefaultWebSocketSessionImpl.this.filtered.close(th);
                                                                                        this.$ponger.close(null);
                                                                                        sink = (Sink) ref$ObjectRef.element;
                                                                                        if (sink != null) {
                                                                                        }
                                                                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                                                                        if (ref$BooleanRef.element) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            ref$BooleanRef2 = ref$BooleanRef;
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                            th = th;
                                                                            str2 = str;
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                                                                            try {
                                                                                Object obj2 = ref$ObjectRef.element;
                                                                                obj2.getClass();
                                                                                BytePacketBuilderKt.writeFully$default((Sink) obj2, frame.getData(), 0, 0, 6, null);
                                                                                Frame frameByType = Frame.INSTANCE.byType(true, ((Frame) ref$ObjectRef7.element).getFrameType(), Utf8Kt.readByteArray(BytePacketBuilderKt.build((Sink) ref$ObjectRef.element)), ((Frame) ref$ObjectRef7.element).getRsv1(), ((Frame) ref$ObjectRef7.element).getRsv2(), ((Frame) ref$ObjectRef7.element).getRsv3());
                                                                                ref$ObjectRef7.element = null;
                                                                                Channel channel2 = defaultWebSocketSessionImpl3.filtered;
                                                                                Frame frameProcessIncomingExtensions2 = defaultWebSocketSessionImpl3.processIncomingExtensions(frameByType);
                                                                                this.L$0 = coroutineScope;
                                                                                this.L$1 = ref$ObjectRef7;
                                                                                this.L$2 = ref$ObjectRef;
                                                                                ref$BooleanRef = ref$BooleanRef3;
                                                                                this.L$3 = ref$BooleanRef;
                                                                                this.L$4 = null;
                                                                                this.L$5 = defaultWebSocketSessionImpl3;
                                                                                this.L$6 = sendChannel4;
                                                                                this.L$7 = incoming;
                                                                                this.L$8 = null;
                                                                                this.L$9 = channelIterator3;
                                                                                this.L$10 = null;
                                                                                this.L$11 = null;
                                                                                this.L$12 = null;
                                                                                this.I$0 = i11;
                                                                                this.I$1 = i12;
                                                                                this.I$2 = i4;
                                                                                this.I$3 = i10;
                                                                                this.label = 8;
                                                                                if (channel2.send(frameProcessIncomingExtensions2, this) != coroutineSingletons) {
                                                                                    i13 = i11;
                                                                                    ref$ObjectRef = ref$ObjectRef8;
                                                                                    channelIterator2 = channelIterator3;
                                                                                    i2 = i12;
                                                                                    sendChannel3 = sendChannel4;
                                                                                    ref$ObjectRef6 = ref$ObjectRef7;
                                                                                    i5 = i13;
                                                                                    defaultWebSocketSessionImpl2 = defaultWebSocketSessionImpl3;
                                                                                }
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                ref$BooleanRef = ref$BooleanRef3;
                                                                                th = th;
                                                                                str2 = str;
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                            str2 = str;
                                                                            ref$ObjectRef = ref$ObjectRef8;
                                                                            throw th;
                                                                        }
                                                                        ref$ObjectRef8 = ref$ObjectRef;
                                                                    }
                                                                    unit2 = unit;
                                                                    str2 = str;
                                                                    this.L$0 = coroutineScope;
                                                                    this.L$1 = ref$ObjectRefM5m;
                                                                    this.L$2 = ref$ObjectRef;
                                                                    this.L$3 = ref$BooleanRef;
                                                                    this.L$4 = null;
                                                                    this.L$5 = defaultWebSocketSessionImpl;
                                                                    this.L$6 = sendChannel;
                                                                    this.L$7 = incoming;
                                                                    this.L$8 = null;
                                                                    this.L$9 = it;
                                                                    this.L$10 = null;
                                                                    this.L$11 = null;
                                                                    this.L$12 = null;
                                                                    this.I$0 = i;
                                                                    this.I$1 = i2;
                                                                    this.I$2 = i3;
                                                                    this.label = 1;
                                                                    bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                                                    objHasNext = bufferedChannelIterator3.hasNext(this);
                                                                    if (objHasNext == coroutineSingletons) {
                                                                    }
                                                                } catch (Throwable th13) {
                                                                    th = th13;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Ref$ObjectRef ref$ObjectRef12 = ref$ObjectRef6;
                                                    i3 = i4;
                                                    ref$ObjectRefM5m = ref$ObjectRef12;
                                                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl9 = defaultWebSocketSessionImpl2;
                                                    i = i5;
                                                    defaultWebSocketSessionImpl = defaultWebSocketSessionImpl9;
                                                    SendChannel sendChannel10 = sendChannel3;
                                                    it = channelIterator2;
                                                    sendChannel = sendChannel10;
                                                    unit2 = unit;
                                                    str2 = str;
                                                    this.L$0 = coroutineScope;
                                                    this.L$1 = ref$ObjectRefM5m;
                                                    this.L$2 = ref$ObjectRef;
                                                    this.L$3 = ref$BooleanRef;
                                                    this.L$4 = null;
                                                    this.L$5 = defaultWebSocketSessionImpl;
                                                    this.L$6 = sendChannel;
                                                    this.L$7 = incoming;
                                                    this.L$8 = null;
                                                    this.L$9 = it;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$12 = null;
                                                    this.I$0 = i;
                                                    this.I$1 = i2;
                                                    this.I$2 = i3;
                                                    this.label = 1;
                                                    bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                                    objHasNext = bufferedChannelIterator3.hasNext(this);
                                                    if (objHasNext == coroutineSingletons) {
                                                    }
                                                } else {
                                                    if (defaultWebSocketSessionImpl2.getOutgoing().isClosedForSend()) {
                                                        i14 = 0;
                                                        ref$BooleanRef.element = true;
                                                        incoming.cancel((CancellationException) null);
                                                        this.$ponger.close(null);
                                                        sink3 = (Sink) ref$ObjectRef.element;
                                                        if (sink3 != null) {
                                                        }
                                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                                        if (!ref$BooleanRef.element) {
                                                        }
                                                        return unit2;
                                                    }
                                                    SendChannel outgoing = defaultWebSocketSessionImpl2.getOutgoing();
                                                    CloseReason reason = FrameCommonKt.readReason((Frame.Close) frame2);
                                                    if (reason == null) {
                                                        reason = DefaultWebSocketSessionKt.NORMAL_CLOSE;
                                                    }
                                                    Frame.Close close = new Frame.Close(reason);
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.L$2 = ref$ObjectRef;
                                                    this.L$3 = ref$BooleanRef;
                                                    this.L$4 = null;
                                                    this.L$5 = incoming;
                                                    this.L$6 = null;
                                                    this.L$7 = null;
                                                    this.L$8 = null;
                                                    this.L$9 = null;
                                                    this.I$0 = i5;
                                                    this.I$1 = i2;
                                                    this.I$2 = i4;
                                                    this.I$3 = 0;
                                                    this.label = 2;
                                                    if (outgoing.send(close, this) != coroutineSingletons) {
                                                        i7 = i4;
                                                        ref$ObjectRef4 = ref$ObjectRef;
                                                        i8 = i2;
                                                        i6 = 0;
                                                        i2 = i8;
                                                        i4 = i7;
                                                        i14 = i6;
                                                        ref$ObjectRef = ref$ObjectRef4;
                                                        ref$BooleanRef.element = true;
                                                        incoming.cancel((CancellationException) null);
                                                        this.$ponger.close(null);
                                                        sink3 = (Sink) ref$ObjectRef.element;
                                                        if (sink3 != null) {
                                                            sink3.close();
                                                        }
                                                        DefaultWebSocketSessionImpl.this.filtered.close(null);
                                                        if (!ref$BooleanRef.element) {
                                                            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl10 = DefaultWebSocketSessionImpl.this;
                                                            CloseReason closeReason5 = new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, str2);
                                                            this.L$0 = null;
                                                            this.L$1 = null;
                                                            this.L$2 = null;
                                                            this.L$3 = null;
                                                            this.L$4 = null;
                                                            this.L$5 = null;
                                                            this.L$6 = null;
                                                            this.L$7 = null;
                                                            this.L$8 = null;
                                                            this.L$9 = unit2;
                                                            this.I$0 = i5;
                                                            this.I$1 = i2;
                                                            this.I$2 = i4;
                                                            this.I$3 = i14;
                                                            this.label = 3;
                                                            break;
                                                        }
                                                        return unit2;
                                                    }
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                unit = unit2;
                                            }
                                            bufferedChannelIterator = (BufferedChannel.BufferedChannelIterator) channelIterator;
                                        } catch (Throwable th15) {
                                            th = th15;
                                            unit = unit2;
                                            str = str2;
                                        }
                                    }
                                }
                            case 1:
                                i4 = this.I$2;
                                int i18 = this.I$1;
                                i5 = this.I$0;
                                channelIterator = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                sendChannel2 = (SendChannel) this.L$6;
                                defaultWebSocketSessionImpl2 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                Ref$ObjectRef ref$ObjectRef13 = (Ref$ObjectRef) this.L$2;
                                ref$ObjectRef3 = (Ref$ObjectRef) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                i2 = i18;
                                ref$ObjectRef = ref$ObjectRef13;
                                objHasNext = obj;
                                if (((Boolean) objHasNext).booleanValue()) {
                                }
                            case 2:
                                i6 = this.I$3;
                                i7 = this.I$2;
                                i8 = this.I$1;
                                i5 = this.I$0;
                                incoming = (ReceiveChannel) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                ref$ObjectRef4 = (Ref$ObjectRef) this.L$2;
                                ResultKt.throwOnFailure(obj);
                                i2 = i8;
                                i4 = i7;
                                i14 = i6;
                                ref$ObjectRef = ref$ObjectRef4;
                                ref$BooleanRef.element = true;
                                incoming.cancel((CancellationException) null);
                                this.$ponger.close(null);
                                sink3 = (Sink) ref$ObjectRef.element;
                                if (sink3 != null) {
                                }
                                DefaultWebSocketSessionImpl.this.filtered.close(null);
                                if (!ref$BooleanRef.element) {
                                }
                                return unit2;
                            case 3:
                                Unit unit3 = (Unit) this.L$9;
                                ResultKt.throwOnFailure(obj);
                                return unit3;
                            case 4:
                                i4 = this.I$2;
                                i9 = this.I$1;
                                i5 = this.I$0;
                                channelIterator2 = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                sendChannel3 = (SendChannel) this.L$6;
                                defaultWebSocketSessionImpl2 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                ref$ObjectRef5 = (Ref$ObjectRef) this.L$2;
                                ref$ObjectRef6 = (Ref$ObjectRef) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                unit = unit2;
                                str = "Connection was closed without close frame";
                                Ref$ObjectRef ref$ObjectRef14 = ref$ObjectRef5;
                                i2 = i9;
                                ref$ObjectRef = ref$ObjectRef14;
                                Ref$ObjectRef ref$ObjectRef122 = ref$ObjectRef6;
                                i3 = i4;
                                ref$ObjectRefM5m = ref$ObjectRef122;
                                DefaultWebSocketSessionImpl defaultWebSocketSessionImpl92 = defaultWebSocketSessionImpl2;
                                i = i5;
                                defaultWebSocketSessionImpl = defaultWebSocketSessionImpl92;
                                SendChannel sendChannel102 = sendChannel3;
                                it = channelIterator2;
                                sendChannel = sendChannel102;
                                unit2 = unit;
                                str2 = str;
                                this.L$0 = coroutineScope;
                                this.L$1 = ref$ObjectRefM5m;
                                this.L$2 = ref$ObjectRef;
                                this.L$3 = ref$BooleanRef;
                                this.L$4 = null;
                                this.L$5 = defaultWebSocketSessionImpl;
                                this.L$6 = sendChannel;
                                this.L$7 = incoming;
                                this.L$8 = null;
                                this.L$9 = it;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i;
                                this.I$1 = i2;
                                this.I$2 = i3;
                                this.label = 1;
                                bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                objHasNext = bufferedChannelIterator3.hasNext(this);
                                if (objHasNext == coroutineSingletons) {
                                }
                                break;
                            case 5:
                                i4 = this.I$2;
                                i9 = this.I$1;
                                i5 = this.I$0;
                                channelIterator2 = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                sendChannel3 = (SendChannel) this.L$6;
                                defaultWebSocketSessionImpl2 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                ref$ObjectRef5 = (Ref$ObjectRef) this.L$2;
                                ref$ObjectRef6 = (Ref$ObjectRef) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                unit = unit2;
                                str = "Connection was closed without close frame";
                                Ref$ObjectRef ref$ObjectRef142 = ref$ObjectRef5;
                                i2 = i9;
                                ref$ObjectRef = ref$ObjectRef142;
                                Ref$ObjectRef ref$ObjectRef1222 = ref$ObjectRef6;
                                i3 = i4;
                                ref$ObjectRefM5m = ref$ObjectRef1222;
                                DefaultWebSocketSessionImpl defaultWebSocketSessionImpl922 = defaultWebSocketSessionImpl2;
                                i = i5;
                                defaultWebSocketSessionImpl = defaultWebSocketSessionImpl922;
                                SendChannel sendChannel1022 = sendChannel3;
                                it = channelIterator2;
                                sendChannel = sendChannel1022;
                                unit2 = unit;
                                str2 = str;
                                this.L$0 = coroutineScope;
                                this.L$1 = ref$ObjectRefM5m;
                                this.L$2 = ref$ObjectRef;
                                this.L$3 = ref$BooleanRef;
                                this.L$4 = null;
                                this.L$5 = defaultWebSocketSessionImpl;
                                this.L$6 = sendChannel;
                                this.L$7 = incoming;
                                this.L$8 = null;
                                this.L$9 = it;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i;
                                this.I$1 = i2;
                                this.I$2 = i3;
                                this.label = 1;
                                bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                objHasNext = bufferedChannelIterator3.hasNext(this);
                                if (objHasNext == coroutineSingletons) {
                                }
                                break;
                            case 6:
                                int i19 = this.I$3;
                                int i20 = this.I$2;
                                int i21 = this.I$1;
                                int i22 = this.I$0;
                                frame = (Frame) this.L$11;
                                channelIterator3 = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                sendChannel4 = (SendChannel) this.L$6;
                                defaultWebSocketSessionImpl3 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                Ref$ObjectRef ref$ObjectRef15 = (Ref$ObjectRef) this.L$2;
                                Ref$ObjectRef ref$ObjectRef16 = (Ref$ObjectRef) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                unit = unit2;
                                i10 = i19;
                                str = "Connection was closed without close frame";
                                i11 = i22;
                                i12 = i21;
                                ref$ObjectRef7 = ref$ObjectRef16;
                                i4 = i20;
                                ref$ObjectRef = ref$ObjectRef15;
                                if (!frame.getFin()) {
                                }
                                unit2 = unit;
                                str2 = str;
                                this.L$0 = coroutineScope;
                                this.L$1 = ref$ObjectRefM5m;
                                this.L$2 = ref$ObjectRef;
                                this.L$3 = ref$BooleanRef;
                                this.L$4 = null;
                                this.L$5 = defaultWebSocketSessionImpl;
                                this.L$6 = sendChannel;
                                this.L$7 = incoming;
                                this.L$8 = null;
                                this.L$9 = it;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i;
                                this.I$1 = i2;
                                this.I$2 = i3;
                                this.label = 1;
                                bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                objHasNext = bufferedChannelIterator3.hasNext(this);
                                if (objHasNext == coroutineSingletons) {
                                }
                                break;
                            case 7:
                                int i23 = this.I$2;
                                int i24 = this.I$1;
                                int i25 = this.I$0;
                                it = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                SendChannel sendChannel11 = (SendChannel) this.L$6;
                                DefaultWebSocketSessionImpl defaultWebSocketSessionImpl11 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                Ref$ObjectRef ref$ObjectRef17 = (Ref$ObjectRef) this.L$2;
                                Ref$ObjectRef ref$ObjectRef18 = (Ref$ObjectRef) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    unit = unit2;
                                    str = "Connection was closed without close frame";
                                    sendChannel = sendChannel11;
                                    i = i25;
                                    defaultWebSocketSessionImpl = defaultWebSocketSessionImpl11;
                                    i2 = i24;
                                    ref$ObjectRef = ref$ObjectRef17;
                                    i3 = i23;
                                    ref$ObjectRefM5m = ref$ObjectRef18;
                                    unit2 = unit;
                                    str2 = str;
                                    this.L$0 = coroutineScope;
                                    this.L$1 = ref$ObjectRefM5m;
                                    this.L$2 = ref$ObjectRef;
                                    this.L$3 = ref$BooleanRef;
                                    this.L$4 = null;
                                    this.L$5 = defaultWebSocketSessionImpl;
                                    this.L$6 = sendChannel;
                                    this.L$7 = incoming;
                                    this.L$8 = null;
                                    this.L$9 = it;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.I$0 = i;
                                    this.I$1 = i2;
                                    this.I$2 = i3;
                                    this.label = 1;
                                    bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                    objHasNext = bufferedChannelIterator3.hasNext(this);
                                    if (objHasNext == coroutineSingletons) {
                                    }
                                } catch (Throwable th16) {
                                    th = th16;
                                    unit = unit2;
                                    ref$ObjectRef = ref$ObjectRef17;
                                    th = th;
                                    throw th;
                                }
                                break;
                            case 8:
                                i4 = this.I$2;
                                i12 = this.I$1;
                                i13 = this.I$0;
                                channelIterator3 = (ChannelIterator) this.L$9;
                                incoming = (ReceiveChannel) this.L$7;
                                sendChannel4 = (SendChannel) this.L$6;
                                defaultWebSocketSessionImpl3 = (DefaultWebSocketSessionImpl) this.L$5;
                                ref$BooleanRef = (Ref$BooleanRef) this.L$3;
                                ref$ObjectRef = (Ref$ObjectRef) this.L$2;
                                ref$ObjectRef7 = (Ref$ObjectRef) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                unit = unit2;
                                str = "Connection was closed without close frame";
                                channelIterator2 = channelIterator3;
                                i2 = i12;
                                sendChannel3 = sendChannel4;
                                ref$ObjectRef6 = ref$ObjectRef7;
                                i5 = i13;
                                defaultWebSocketSessionImpl2 = defaultWebSocketSessionImpl3;
                                Ref$ObjectRef ref$ObjectRef12222 = ref$ObjectRef6;
                                i3 = i4;
                                ref$ObjectRefM5m = ref$ObjectRef12222;
                                DefaultWebSocketSessionImpl defaultWebSocketSessionImpl9222 = defaultWebSocketSessionImpl2;
                                i = i5;
                                defaultWebSocketSessionImpl = defaultWebSocketSessionImpl9222;
                                SendChannel sendChannel10222 = sendChannel3;
                                it = channelIterator2;
                                sendChannel = sendChannel10222;
                                unit2 = unit;
                                str2 = str;
                                this.L$0 = coroutineScope;
                                this.L$1 = ref$ObjectRefM5m;
                                this.L$2 = ref$ObjectRef;
                                this.L$3 = ref$BooleanRef;
                                this.L$4 = null;
                                this.L$5 = defaultWebSocketSessionImpl;
                                this.L$6 = sendChannel;
                                this.L$7 = incoming;
                                this.L$8 = null;
                                this.L$9 = it;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i;
                                this.I$1 = i2;
                                this.I$2 = i3;
                                this.label = 1;
                                bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                objHasNext = bufferedChannelIterator3.hasNext(this);
                                if (objHasNext == coroutineSingletons) {
                                }
                                break;
                            case 9:
                                ResultKt.throwOnFailure(obj);
                                return unit2;
                            case 10:
                            case 11:
                                ResultKt.throwOnFailure(obj);
                                return unit2;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                Throwable th17 = (Throwable) this.L$4;
                                ResultKt.throwOnFailure(obj);
                                throw th17;
                            default:
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    } catch (Throwable th18) {
                        th = th18;
                        unit = unit2;
                    }
                } catch (Throwable th19) {
                    th = th19;
                    unit = unit2;
                    ref$ObjectRef = ref$ObjectRef2;
                }
            } catch (Throwable th20) {
                th = th20;
                unit = unit2;
                ref$ObjectRef = null;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", f = "DefaultWebSocketSession.kt", l = {321, 333, 333, 333, 325, 333, 333, 329, 333, 333}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03711 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public C03711(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DefaultWebSocketSessionImpl.this.new C03711(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0165 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0166 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v0, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v16, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1] */
        /* JADX WARN: Type inference failed for: r11v18, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r11v2, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v28, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r11v3 */
        /* JADX WARN: Type inference failed for: r11v30, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v35 */
        /* JADX WARN: Type inference failed for: r11v36 */
        /* JADX WARN: Type inference failed for: r11v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            C03711 c03711;
            Throwable th;
            WebSocketSession webSocketSession;
            ?? r11;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            try {
                try {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        c03711 = this;
                        th = th;
                        DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                        webSocketSession = DefaultWebSocketSessionImpl.this.raw;
                        c03711.L$0 = th;
                        c03711.label = 10;
                        if (WebSocketSessionKt.close$default(webSocketSession, null, c03711, 1, null) != coroutineSingletons) {
                        }
                    }
                } catch (ChannelIOException unused) {
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession2 = DefaultWebSocketSessionImpl.this.raw;
                    this.label = 7;
                    if (WebSocketSessionKt.close$default(webSocketSession2, null, this, 1, null) == coroutineSingletons) {
                    }
                } catch (CancellationException unused2) {
                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = DefaultWebSocketSessionImpl.this;
                    CloseReason closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
                    this.L$0 = null;
                    this.label = 5;
                    c03711 = this;
                    try {
                        if (DefaultWebSocketSessionImpl.sendCloseSequence$default(defaultWebSocketSessionImpl, closeReason, null, c03711, 2, null) != coroutineSingletons) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                        webSocketSession = DefaultWebSocketSessionImpl.this.raw;
                        c03711.L$0 = th;
                        c03711.label = 10;
                        if (WebSocketSessionKt.close$default(webSocketSession, null, c03711, 1, null) != coroutineSingletons) {
                            throw th;
                        }
                    }
                } catch (ClosedReceiveChannelException unused3) {
                    C03711 c037112 = this;
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession3 = DefaultWebSocketSessionImpl.this.raw;
                    c037112.label = 4;
                    if (WebSocketSessionKt.close$default(webSocketSession3, null, c037112, 1, null) == coroutineSingletons) {
                    }
                } catch (ClosedSendChannelException unused4) {
                    C03711 c037113 = this;
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession4 = DefaultWebSocketSessionImpl.this.raw;
                    c037113.label = 3;
                    if (WebSocketSessionKt.close$default(webSocketSession4, null, c037113, 1, null) == coroutineSingletons) {
                    }
                } catch (Throwable th4) {
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel(AwaitKt.CancellationException("Failed to send frame", th4));
                    WebSocketSession webSocketSession5 = DefaultWebSocketSessionImpl.this.raw;
                    this.L$0 = null;
                    this.label = 8;
                    Object objCloseExceptionally = WebSocketSessionKt.closeExceptionally(webSocketSession5, th4, this);
                    r11 = this;
                    if (objCloseExceptionally != coroutineSingletons) {
                    }
                }
            } catch (Throwable th5) {
                c03711 = this;
                th = th5;
                DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                webSocketSession = DefaultWebSocketSessionImpl.this.raw;
                c03711.L$0 = th;
                c03711.label = 10;
                if (WebSocketSessionKt.close$default(webSocketSession, null, c03711, 1, null) != coroutineSingletons) {
                }
            }
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl2 = DefaultWebSocketSessionImpl.this;
                    this.label = 1;
                    if (defaultWebSocketSessionImpl2.outgoingProcessorLoop(this) != coroutineSingletons) {
                        DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                        WebSocketSession webSocketSession6 = DefaultWebSocketSessionImpl.this.raw;
                        this.label = 2;
                        this = WebSocketSessionKt.close$default(webSocketSession6, null, this, 1, null);
                        if (this != coroutineSingletons) {
                            return unit;
                        }
                    }
                    return coroutineSingletons;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession62 = DefaultWebSocketSessionImpl.this.raw;
                    this.label = 2;
                    this = WebSocketSessionKt.close$default(webSocketSession62, null, this, 1, null);
                    if (this != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    break;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    return unit;
                case 3:
                case 4:
                case 6:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return unit;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    c03711 = this;
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession7 = DefaultWebSocketSessionImpl.this.raw;
                    c03711.L$0 = null;
                    c03711.label = 6;
                    if (WebSocketSessionKt.close$default(webSocketSession7, null, c03711, 1, null) == coroutineSingletons) {
                    }
                    break;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    this = this;
                    DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel((CancellationException) null);
                    WebSocketSession webSocketSession8 = DefaultWebSocketSessionImpl.this.raw;
                    r11.L$0 = null;
                    r11.L$1 = unit;
                    r11.label = 9;
                    if (WebSocketSessionKt.close$default(webSocketSession8, null, r11, 1, null) == coroutineSingletons) {
                    }
                    break;
                case 9:
                    Unit unit2 = (Unit) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    return unit2;
                case 10:
                    Throwable th6 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th6;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {367}, m = "sendCloseSequence", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03721(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.sendCloseSequence(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$start$2", f = "DefaultWebSocketSession.kt", l = {214, 215}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$start$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Job $incomingJob;
        final /* synthetic */ Job $outgoingJob;
        int label;
        final /* synthetic */ DefaultWebSocketSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Job job, Job job2, DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
            super(2, continuation);
            this.$incomingJob = job;
            this.$outgoingJob = job2;
            this.this$0 = defaultWebSocketSessionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$incomingJob, this.$outgoingJob, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        
            if (r6.join(r5) == r4) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.$incomingJob;
                this.label = 1;
                if (job.join(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i != 1) {
                if (i != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ((JobSupport) this.this$0.context).cancel(null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Job job2 = this.$outgoingJob;
            this.label = 2;
        }
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, long j2, ChannelConfig channelConfig, ChannelConfig channelConfig2) {
        webSocketSession.getClass();
        channelConfig.getClass();
        channelConfig2.getClass();
        this.raw = webSocketSession;
        this.pinger = null;
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = AwaitKt.CompletableDeferred$default();
        this.closeReasonRef = completableDeferredImplCompletableDeferred$default;
        JobImpl jobImplJob$default = AwaitKt.Job$default();
        this.context = jobImplJob$default;
        this.coroutineContext = webSocketSession.getCoroutineContext().minusKey(Job.Key.$$INSTANCE).plus(jobImplJob$default).plus(new CoroutineName("ws-default"));
        Channel.Factory factory = Channel.Factory;
        this.filtered = WebSocketChannelsConfigKt.from(factory, channelConfig);
        this.outgoingToBeProcessed = WebSocketChannelsConfigKt.from(factory, channelConfig2);
        this.closed = 0;
        this._extensions = new ArrayList();
        this.started = 0;
        this.pingIntervalMillis = j;
        this.timeoutMillis = j2;
        this.closeReason = completableDeferredImplCompletableDeferred$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkMaxFrameSize(Sink sink, Frame frame, Continuation continuation) throws FrameTooBigException {
        AnonymousClass1 anonymousClass1;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int length = frame.getData().length + (sink != null ? BytePacketBuilderKt.getSize(sink) : 0);
            if (length <= getMaxFrameSize()) {
                return Unit.INSTANCE;
            }
            if (sink != null) {
                sink.close();
            }
            CloseReason.Codes codes = CloseReason.Codes.TOO_BIG;
            StringBuilder sbM2m = IntIntPair$$ExternalSyntheticOutline0.m2m(length, "Frame is too big: ", ". Max size is ");
            sbM2m.append(getMaxFrameSize());
            CloseReason closeReason = new CloseReason(codes, sbM2m.toString());
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.I$0 = length;
            anonymousClass1.label = 1;
            Object objClose = WebSocketSessionKt.close(this, closeReason, anonymousClass1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objClose == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = length;
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        throw new FrameTooBigException(i, null, 2, null);
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b9, code lost:
    
        if (sendCloseSequence$default(r13, r8, null, r10, 2, null) == r6) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[PHI: r0 r1 r13 r14
      0x0053: PHI (r0v3 io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1) = 
      (r0v7 io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1)
      (r0v2 io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1)
     binds: [B:22:0x006d, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r1v1 java.lang.Object) = (r1v18 java.lang.Object), (r1v19 java.lang.Object) binds: [B:22:0x006d, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r13v2 'this' io.ktor.websocket.DefaultWebSocketSessionImpl) = 
      (r13v9 'this' io.ktor.websocket.DefaultWebSocketSessionImpl)
      (r13v0 'this' io.ktor.websocket.DefaultWebSocketSessionImpl A[IMMUTABLE_TYPE, THIS])
     binds: [B:22:0x006d, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r14v4 java.lang.Object) = (r14v13 java.lang.Object), (r14v1 java.lang.Object) binds: [B:22:0x006d, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00de -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object outgoingProcessorLoop(Continuation continuation) {
        C03691 c03691;
        ChannelIterator it;
        Object obj;
        if (continuation instanceof C03691) {
            c03691 = (C03691) continuation;
            int i = c03691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03691.label = i - Integer.MIN_VALUE;
            } else {
                c03691 = new C03691(continuation);
            }
        }
        Object objHasNext = c03691.result;
        int i2 = c03691.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objHasNext);
            it = this.outgoingToBeProcessed.iterator();
            c03691.L$0 = it;
            c03691.L$1 = null;
            c03691.L$2 = null;
            c03691.label = 1;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator = (BufferedChannel.BufferedChannelIterator) it;
            objHasNext = bufferedChannelIterator.hasNext(c03691);
            obj = bufferedChannelIterator;
            if (objHasNext != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            Object obj2 = (ChannelIterator) c03691.L$0;
            ResultKt.throwOnFailure(objHasNext);
            obj = obj2;
            C03691 c036912 = c03691;
            if (((Boolean) objHasNext).booleanValue()) {
            }
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            ResultKt.throwOnFailure(objHasNext);
            return Unit.INSTANCE;
        }
        if (i2 != 3) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ChannelIterator channelIterator = (ChannelIterator) c03691.L$0;
        ResultKt.throwOnFailure(objHasNext);
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = this;
        ChannelIterator channelIterator2 = channelIterator;
        it = channelIterator2;
        this = defaultWebSocketSessionImpl;
        c03691.L$0 = it;
        c03691.L$1 = null;
        c03691.L$2 = null;
        c03691.label = 1;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = (BufferedChannel.BufferedChannelIterator) it;
        objHasNext = bufferedChannelIterator2.hasNext(c03691);
        obj = bufferedChannelIterator2;
        if (objHasNext != coroutineSingletons) {
            C03691 c0369122 = c03691;
            if (((Boolean) objHasNext).booleanValue()) {
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) obj;
                Frame frameProcessOutgoingExtensions = (Frame) bufferedChannelIterator3.next();
                Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Sending " + frameProcessOutgoingExtensions + " from session " + this);
                }
                if (frameProcessOutgoingExtensions instanceof Frame.Close) {
                    CloseReason reason = FrameCommonKt.readReason((Frame.Close) frameProcessOutgoingExtensions);
                    c0369122.L$0 = null;
                    c0369122.label = 2;
                } else {
                    defaultWebSocketSessionImpl = this;
                    if ((frameProcessOutgoingExtensions instanceof Frame.Text) || (frameProcessOutgoingExtensions instanceof Frame.Binary)) {
                        frameProcessOutgoingExtensions = defaultWebSocketSessionImpl.processOutgoingExtensions(frameProcessOutgoingExtensions);
                    }
                    SendChannel outgoing = defaultWebSocketSessionImpl.raw.getOutgoing();
                    c0369122.L$0 = bufferedChannelIterator3;
                    c0369122.L$1 = null;
                    c0369122.L$2 = null;
                    c0369122.label = 3;
                    if (outgoing.send(frameProcessOutgoingExtensions, c0369122) != coroutineSingletons) {
                        c03691 = c0369122;
                        channelIterator2 = bufferedChannelIterator3;
                        it = channelIterator2;
                        this = defaultWebSocketSessionImpl;
                        c03691.L$0 = it;
                        c03691.L$1 = null;
                        c03691.L$2 = null;
                        c03691.label = 1;
                        BufferedChannel.BufferedChannelIterator bufferedChannelIterator22 = (BufferedChannel.BufferedChannelIterator) it;
                        objHasNext = bufferedChannelIterator22.hasNext(c03691);
                        obj = bufferedChannelIterator22;
                        if (objHasNext != coroutineSingletons) {
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame processIncomingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    private final Frame processOutgoingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }

    private final Job runIncomingProcessor(SendChannel ponger) {
        return AwaitKt.launch$default(this, DefaultWebSocketSessionKt.IncomingProcessorCoroutineName.plus(Dispatchers.Unconfined), null, new C03701(ponger, null), 2);
    }

    private final void runOrCancelPinger() {
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
        SendChannel sendChannelPinger;
        long pingIntervalMillis = getPingIntervalMillis();
        if (this.closed == 0 && pingIntervalMillis > 0) {
            defaultWebSocketSessionImpl = this;
            sendChannelPinger = PingPongKt.pinger(defaultWebSocketSessionImpl, this.raw.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null));
        } else {
            defaultWebSocketSessionImpl = this;
            sendChannelPinger = null;
        }
        SendChannel sendChannel = (SendChannel) pinger$FU.getAndSet(defaultWebSocketSessionImpl, sendChannelPinger);
        if (sendChannel != null) {
            sendChannel.close(null);
        }
        if (sendChannelPinger != null) {
            sendChannelPinger.mo1712trySendJP2dKIU(EmptyPong);
        }
        if (defaultWebSocketSessionImpl.closed == 0 || sendChannelPinger == null) {
            return;
        }
        defaultWebSocketSessionImpl.runOrCancelPinger();
    }

    private final Job runOutgoingProcessor() {
        return AwaitKt.launch(this, DefaultWebSocketSessionKt.OutgoingProcessorCoroutineName.plus(Dispatchers.Unconfined), CoroutineStart.UNDISPATCHED, new C03711(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendCloseSequence(CloseReason closeReason, Throwable th, Continuation continuation) {
        C03721 c03721;
        if (continuation instanceof C03721) {
            c03721 = (C03721) continuation;
            int i = c03721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03721.label = i - Integer.MIN_VALUE;
            } else {
                c03721 = new C03721(continuation);
            }
        }
        Object obj = c03721.result;
        int i2 = c03721.label;
        Unit unit = Unit.INSTANCE;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (tryClose()) {
                    Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        logger.trace("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + th);
                    }
                    ((JobImpl) this.context).complete$1();
                    if (closeReason == null) {
                        closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
                    }
                    runOrCancelPinger();
                    if (closeReason.getCode() != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                        SendChannel outgoing = this.raw.getOutgoing();
                        Frame.Close close = new Frame.Close(closeReason);
                        c03721.L$0 = null;
                        c03721.L$1 = th;
                        c03721.L$2 = closeReason;
                        c03721.label = 1;
                        Object objSend = outgoing.send(close, c03721);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objSend == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return unit;
            }
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeReason = (CloseReason) c03721.L$2;
            th = (Throwable) c03721.L$1;
            ResultKt.throwOnFailure(obj);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            return unit;
        } finally {
            ((CompletableDeferredImpl) this.closeReasonRef).makeCompleting$kotlinx_coroutines_core(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
        }
    }

    public static /* synthetic */ Object sendCloseSequence$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.sendCloseSequence(closeReason, th, continuation);
    }

    private final boolean tryClose() {
        return closed$FU.compareAndSet(this, 0, 1);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation continuation) {
        Object objFlush = this.raw.flush(continuation);
        return objFlush == CoroutineSingletons.COROUTINE_SUSPENDED ? objFlush : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public Deferred getCloseReason() {
        return this.closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return this._extensions;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public ReceiveChannel getIncoming() {
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.raw.getMasking();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public SendChannel getOutgoing() {
        return this.outgoingToBeProcessed;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    public final Object goingAway(String str, Continuation continuation) {
        Object objSendCloseSequence$default = sendCloseSequence$default(this, new CloseReason(CloseReason.Codes.GOING_AWAY, str), null, continuation, 2, null);
        return objSendCloseSequence$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objSendCloseSequence$default : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public /* bridge */ Object send(Frame frame, Continuation continuation) {
        return super.send(frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.raw.setMasking(z);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.raw.setMaxFrameSize(j);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        this.pingIntervalMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> negotiatedExtensions) {
        List<? extends WebSocketExtension<?>> list;
        negotiatedExtensions.getClass();
        if (!started$FU.compareAndSet(this, 0, 1)) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("WebSocket session ", this, " is already started.");
            return;
        }
        Logger logger = DefaultWebSocketSessionKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            StringBuilder sb = new StringBuilder("Starting default WebSocketSession(");
            sb.append(this);
            sb.append(") with negotiated extensions: ");
            list = negotiatedExtensions;
            sb.append(CollectionsKt.joinToString$default(list, null, null, null, null, 63));
            logger.trace(sb.toString());
        } else {
            list = negotiatedExtensions;
        }
        this._extensions.addAll(list);
        runOrCancelPinger();
        AwaitKt.launch$default(this, null, null, new AnonymousClass2(runIncomingProcessor(PingPongKt.ponger(this, getOutgoing())), runOutgoingProcessor(), this, null), 3);
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Deprecated
    public void terminate() {
        ((JobSupport) this.context).cancel(null);
        AwaitKt.cancel(this.raw, (CancellationException) null);
    }
}
