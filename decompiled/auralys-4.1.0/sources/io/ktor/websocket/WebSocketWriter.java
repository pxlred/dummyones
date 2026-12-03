package io.ktor.websocket;

import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.util.cio.ChannelWriteException;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.pool.ObjectPool;
import io.ktor.websocket.Frame;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00019B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB/\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u0016028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lio/ktor/websocket/WebSocketWriter;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "masking", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/websocket/ChannelConfig;", "queueConfig", "<init>", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;ZLio/ktor/utils/io/pool/ObjectPool;Lio/ktor/websocket/ChannelConfig;)V", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;ZLio/ktor/utils/io/pool/ObjectPool;)V", "buffer", "", "writeLoop", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drainQueueAndDiscard", "()V", "Lio/ktor/websocket/Frame;", "firstMsg", "drainQueueAndSerialize", "(Lio/ktor/websocket/Frame;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frame", "send", "(Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Z", "getMasking", "()Z", "setMasking", "(Z)V", "Lio/ktor/utils/io/pool/ObjectPool;", "getPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "Lkotlinx/coroutines/channels/Channel;", "", "queue", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/websocket/Serializer;", "serializer", "Lio/ktor/websocket/Serializer;", "Lkotlinx/coroutines/channels/SendChannel;", "getOutgoing", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "Lkotlinx/coroutines/Job;", "writeLoopJob", "Lkotlinx/coroutines/Job;", "FlushRequest", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WebSocketWriter implements CoroutineScope {
    private final CoroutineContext coroutineContext;
    private boolean masking;
    private final ObjectPool<ByteBuffer> pool;
    private final Channel queue;
    private final Serializer serializer;
    private final ByteWriteChannel writeChannel;
    private final Job writeLoopJob;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/websocket/WebSocketWriter$FlushRequest;", "", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "complete", "()Z", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CompletableJob;", "done", "Lkotlinx/coroutines/CompletableJob;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FlushRequest {
        private final CompletableJob done;

        public FlushRequest(Job job) {
            this.done = new JobImpl(job);
        }

        public final Object await(Continuation continuation) {
            Object objJoin = ((JobSupport) this.done).join(continuation);
            return objJoin == CoroutineSingletons.COROUTINE_SUSPENDED ? objJoin : Unit.INSTANCE;
        }

        public final boolean complete() {
            return ((JobImpl) this.done).makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", l = {142, 146, 160}, m = "drainQueueAndSerialize", v = 1)
    /* renamed from: io.ktor.websocket.WebSocketWriter$drainQueueAndSerialize$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.drainQueueAndSerialize(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", l = {180, 183, 188}, m = "flush", v = 1)
    /* renamed from: io.ktor.websocket.WebSocketWriter$flush$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03791 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03791(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.flush(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", l = {61, 63, 80, 80, 80, 80}, m = "writeLoop", v = 1)
    /* renamed from: io.ktor.websocket.WebSocketWriter$writeLoop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03801(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.writeLoop(null, this);
        }
    }

    public WebSocketWriter(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z, ObjectPool<ByteBuffer> objectPool, ChannelConfig channelConfig) {
        byteWriteChannel.getClass();
        coroutineContext.getClass();
        objectPool.getClass();
        channelConfig.getClass();
        this.writeChannel = byteWriteChannel;
        this.coroutineContext = coroutineContext;
        this.masking = z;
        this.pool = objectPool;
        this.queue = WebSocketChannelsConfigKt.from(Channel.Factory, channelConfig);
        this.serializer = new Serializer();
        this.writeLoopJob = AwaitKt.launch(this, new CoroutineName("ws-writer"), CoroutineStart.ATOMIC, new WebSocketWriter$writeLoopJob$1(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        throw new java.lang.IllegalArgumentException("unknown message " + r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void drainQueueAndDiscard() {
        this.queue.close(null);
        while (true) {
            try {
                Object objM1903getOrNullimpl = ChannelResult.m1903getOrNullimpl(this.queue.mo1861tryReceivePtdJZtk());
                if (objM1903getOrNullimpl != null) {
                    if (!(objM1903getOrNullimpl instanceof Frame.Close) && !(objM1903getOrNullimpl instanceof Frame.Ping) && !(objM1903getOrNullimpl instanceof Frame.Pong)) {
                        if (!(objM1903getOrNullimpl instanceof FlushRequest)) {
                            if (!(objM1903getOrNullimpl instanceof Frame.Text) && !(objM1903getOrNullimpl instanceof Frame.Binary)) {
                                break;
                            }
                        } else {
                            ((FlushRequest) objM1903getOrNullimpl).complete();
                        }
                    }
                } else {
                    return;
                }
            } catch (CancellationException unused) {
                return;
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:20:0x0081
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:73:0x015b, B:74:0x015d], limit reached: 87 */
    /* JADX WARN: Path cross not found for [B:74:0x015d, B:73:0x015b], limit reached: 87 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v13, types: [int] */
    /* JADX WARN: Type inference failed for: r12v14, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v7, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x012a -> B:71:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0130 -> B:71:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0136 -> B:71:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x014c -> B:70:0x014f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object drainQueueAndSerialize(io.ktor.websocket.Frame r12, java.nio.ByteBuffer r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.drainQueueAndSerialize(io.ktor.websocket.Frame, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fd, code lost:
    
        if (r8.flushAndClose(r0) != r4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011d, code lost:
    
        if (r8.flushAndClose(r0) != r4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0145, code lost:
    
        if (r8.flushAndClose(r0) != r4) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d A[Catch: all -> 0x0050, ChannelWriteException -> 0x0053, TryCatch #5 {ChannelWriteException -> 0x0053, all -> 0x0050, blocks: (B:15:0x0048, B:26:0x006e, B:30:0x0085, B:32:0x008d, B:34:0x0098, B:46:0x00c3, B:48:0x00c7, B:49:0x00ce, B:50:0x00e4, B:22:0x005e, B:25:0x0068), top: B:71:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5 A[PHI: r0
      0x00e5: PHI (r0v10 io.ktor.websocket.WebSocketWriter$writeLoop$1) = (r0v7 io.ktor.websocket.WebSocketWriter$writeLoop$1), (r0v15 io.ktor.websocket.WebSocketWriter$writeLoop$1) binds: [B:31:0x008b, B:40:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ab -> B:73:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c7 -> B:26:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeLoop(ByteBuffer byteBuffer, Continuation continuation) throws Throwable {
        C03801 c03801;
        ChannelIterator channelIterator;
        ByteBuffer byteBuffer2;
        C03801 c038012;
        ChannelIterator channelIterator2;
        if (continuation instanceof C03801) {
            c03801 = (C03801) continuation;
            int i = c03801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03801.label = i - Integer.MIN_VALUE;
            } else {
                c03801 = new C03801(continuation);
            }
        }
        Object obj = c03801.result;
        int i2 = c03801.label;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Throwable th) {
                this.queue.close(AwaitKt.CancellationException("WebSocket closed.", null));
                ByteWriteChannel byteWriteChannel = this.writeChannel;
                c03801.L$0 = null;
                c03801.L$1 = th;
                c03801.L$2 = null;
                c03801.label = 6;
                if (byteWriteChannel.flushAndClose(c03801) != obj2) {
                    throw th;
                }
            }
        } catch (ChannelWriteException e) {
            e = e;
        } catch (Throwable th2) {
            th = th2;
        }
        switch (i2) {
            case 0:
                ResultKt.throwOnFailure(obj);
                byteBuffer.clear();
                ChannelIterator it = this.queue.iterator();
                c03801.L$0 = byteBuffer;
                c03801.L$1 = it;
                c03801.L$2 = null;
                c03801.label = 1;
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator = (BufferedChannel.BufferedChannelIterator) it;
                Object objHasNext = bufferedChannelIterator.hasNext(c03801);
                if (objHasNext == obj2) {
                    return obj2;
                }
                byteBuffer2 = byteBuffer;
                channelIterator = bufferedChannelIterator;
                obj = objHasNext;
                if (!((Boolean) obj).booleanValue()) {
                    BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = (BufferedChannel.BufferedChannelIterator) channelIterator;
                    Object next = bufferedChannelIterator2.next();
                    if (next instanceof Frame) {
                        c03801.L$0 = byteBuffer2;
                        c03801.L$1 = bufferedChannelIterator2;
                        c03801.L$2 = null;
                        c03801.label = 2;
                        Object objDrainQueueAndSerialize = drainQueueAndSerialize((Frame) next, byteBuffer2, c03801);
                        if (objDrainQueueAndSerialize != obj2) {
                            obj = objDrainQueueAndSerialize;
                            byteBuffer = byteBuffer2;
                            c038012 = c03801;
                            channelIterator2 = bufferedChannelIterator2;
                            try {
                                if (!((Boolean) obj).booleanValue()) {
                                    c03801 = c038012;
                                    this.queue.close(AwaitKt.CancellationException("WebSocket closed.", null));
                                    ByteWriteChannel byteWriteChannel2 = this.writeChannel;
                                    c03801.L$0 = null;
                                    c03801.L$1 = null;
                                    c03801.L$2 = null;
                                    c03801.label = 3;
                                    break;
                                } else {
                                    it = channelIterator2;
                                    c03801 = c038012;
                                    c03801.L$0 = byteBuffer;
                                    c03801.L$1 = it;
                                    c03801.L$2 = null;
                                    c03801.label = 1;
                                    BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = (BufferedChannel.BufferedChannelIterator) it;
                                    Object objHasNext2 = bufferedChannelIterator3.hasNext(c03801);
                                    if (objHasNext2 == obj2) {
                                    }
                                }
                            } catch (ChannelWriteException e2) {
                                e = e2;
                                c03801 = c038012;
                                this.queue.close(AwaitKt.CancellationException("Failed to write to WebSocket.", e));
                                this.queue.close(AwaitKt.CancellationException("WebSocket closed.", null));
                                ByteWriteChannel byteWriteChannel3 = this.writeChannel;
                                c03801.L$0 = null;
                                c03801.L$1 = null;
                                c03801.L$2 = null;
                                c03801.label = 4;
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                                c03801 = c038012;
                                this.queue.close(th);
                                this.queue.close(AwaitKt.CancellationException("WebSocket closed.", null));
                                ByteWriteChannel byteWriteChannel4 = this.writeChannel;
                                c03801.L$0 = null;
                                c03801.L$1 = null;
                                c03801.L$2 = null;
                                c03801.label = 5;
                                break;
                            }
                        }
                    } else {
                        if (!(next instanceof FlushRequest)) {
                            throw new IllegalArgumentException("unknown message " + next);
                        }
                        ((FlushRequest) next).complete();
                        byteBuffer = byteBuffer2;
                        it = bufferedChannelIterator2;
                        c03801.L$0 = byteBuffer;
                        c03801.L$1 = it;
                        c03801.L$2 = null;
                        c03801.label = 1;
                        BufferedChannel.BufferedChannelIterator bufferedChannelIterator32 = (BufferedChannel.BufferedChannelIterator) it;
                        Object objHasNext22 = bufferedChannelIterator32.hasNext(c03801);
                        if (objHasNext22 == obj2) {
                        }
                    }
                } else {
                    this.queue.close(AwaitKt.CancellationException("WebSocket closed.", null));
                    ByteWriteChannel byteWriteChannel22 = this.writeChannel;
                    c03801.L$0 = null;
                    c03801.L$1 = null;
                    c03801.L$2 = null;
                    c03801.label = 3;
                }
                return obj2;
            case 1:
                channelIterator = (ChannelIterator) c03801.L$1;
                byteBuffer2 = (ByteBuffer) c03801.L$0;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
                return obj2;
            case 2:
                ChannelIterator channelIterator3 = (ChannelIterator) c03801.L$1;
                ByteBuffer byteBuffer3 = (ByteBuffer) c03801.L$0;
                ResultKt.throwOnFailure(obj);
                C03801 c038013 = c03801;
                channelIterator2 = channelIterator3;
                byteBuffer = byteBuffer3;
                c038012 = c038013;
                if (!((Boolean) obj).booleanValue()) {
                }
                break;
            case 3:
            case 4:
            case 5:
                ResultKt.throwOnFailure(obj);
                drainQueueAndDiscard();
                return Unit.INSTANCE;
            case 6:
                Throwable th4 = (Throwable) c03801.L$1;
                ResultKt.throwOnFailure(obj);
                throw th4;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
    
        if (r7.await(r0) != r6) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object flush(Continuation continuation) throws Throwable {
        C03791 c03791;
        FlushRequest flushRequest;
        int i;
        FlushRequest flushRequest2;
        FlushRequest flushRequest3;
        Job job;
        FlushRequest flushRequest4;
        if (continuation instanceof C03791) {
            c03791 = (C03791) continuation;
            int i2 = c03791.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03791.label = i2 - Integer.MIN_VALUE;
            } else {
                c03791 = new C03791(continuation);
            }
        }
        Object obj = c03791.result;
        int i3 = c03791.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            flushRequest = new FlushRequest((Job) getCoroutineContext().get(Job.Key.$$INSTANCE));
            i = 0;
            try {
                Channel channel = this.queue;
                c03791.L$0 = flushRequest;
                c03791.L$1 = flushRequest;
                c03791.I$0 = 0;
                c03791.label = 1;
                if (channel.send(flushRequest, c03791) != coroutineSingletons) {
                    flushRequest3 = flushRequest;
                }
            } catch (ClosedSendChannelException unused) {
                flushRequest2 = flushRequest;
                flushRequest2.complete();
                job = this.writeLoopJob;
                c03791.L$0 = flushRequest;
                c03791.L$1 = null;
                c03791.L$2 = null;
                c03791.I$0 = i;
                c03791.label = 2;
                if (job.join(c03791) != coroutineSingletons) {
                    flushRequest4 = flushRequest;
                    flushRequest3 = flushRequest4;
                    c03791.L$0 = null;
                    c03791.L$1 = null;
                    c03791.L$2 = null;
                    c03791.label = 3;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                th = th;
                flushRequest2 = flushRequest;
                flushRequest2.complete();
                throw th;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            i = c03791.I$0;
            flushRequest2 = (FlushRequest) c03791.L$1;
            flushRequest3 = (FlushRequest) c03791.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (ClosedSendChannelException unused2) {
                flushRequest = flushRequest3;
                flushRequest2.complete();
                job = this.writeLoopJob;
                c03791.L$0 = flushRequest;
                c03791.L$1 = null;
                c03791.L$2 = null;
                c03791.I$0 = i;
                c03791.label = 2;
                if (job.join(c03791) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                flushRequest2.complete();
                throw th;
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flushRequest4 = (FlushRequest) c03791.L$0;
            ResultKt.throwOnFailure(obj);
            flushRequest3 = flushRequest4;
        }
        c03791.L$0 = null;
        c03791.L$1 = null;
        c03791.L$2 = null;
        c03791.label = 3;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final boolean getMasking() {
        return this.masking;
    }

    public final SendChannel getOutgoing() {
        return this.queue;
    }

    public final ObjectPool<ByteBuffer> getPool() {
        return this.pool;
    }

    public final Object send(Frame frame, Continuation continuation) {
        Object objSend = this.queue.send(frame, continuation);
        return objSend == CoroutineSingletons.COROUTINE_SUSPENDED ? objSend : Unit.INSTANCE;
    }

    public final void setMasking(boolean z) {
        this.masking = z;
    }

    public /* synthetic */ WebSocketWriter(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z, ObjectPool objectPool, ChannelConfig channelConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteWriteChannel, coroutineContext, (i & 4) != 0 ? false : z, (i & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool, (i & 16) != 0 ? ChannelConfig.INSTANCE.getUNLIMITED() : channelConfig);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public /* synthetic */ WebSocketWriter(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z, ObjectPool objectPool) {
        this(byteWriteChannel, coroutineContext, z, objectPool, null, 16, null);
        byteWriteChannel.getClass();
        coroutineContext.getClass();
        objectPool.getClass();
    }
}
