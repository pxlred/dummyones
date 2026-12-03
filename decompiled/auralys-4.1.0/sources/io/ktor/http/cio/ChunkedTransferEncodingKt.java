package io.ktor.http.cio;

import com.yalantis.ucrop.UCrop;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.core.StringsKt__StringsKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.Source;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a \u0010\u0005\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0005\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\f*\u00020\u0001H\u0082@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0010\u0010\u000f\u001a!\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017\u001a \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0016\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a,\u0010 \u001a\u00020\u001d*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010%\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010&\"\u0014\u0010(\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010&\"\u0014\u0010)\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010&\"\u0014\u0010+\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010-\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.*\n\u00100\"\u00020\u00032\u00020\u0003*\n\u00101\"\u00020\u00142\u00020\u0014¨\u00062"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/WriterJob;", "Lio/ktor/http/cio/DecoderJob;", "decodeChunked", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/utils/io/WriterJob;", "", "contentLength", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;J)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skipCrLf", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseChunkSize", "output", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/http/cio/EncoderJob;", "encodeChunked", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ReaderJob;", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rethrowCloseCause", "(Lio/ktor/utils/io/ByteReadChannel;)V", "", "memory", "", "startIndex", "endIndex", "writeChunk", "(Lio/ktor/utils/io/ByteWriteChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_CHUNK_SIZE_LENGTH", "I", "", "CR", "B", "LF", "SEMICOLON", "QUOTE", "", "CrLfShort", "S", "CrLf", "[B", "LastChunkBytes", "DecoderJob", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ChunkedTransferEncodingKt {
    private static final byte CR = 13;
    private static final short CrLfShort = 3338;
    private static final byte LF = 10;
    private static final int MAX_CHUNK_SIZE_LENGTH = 128;
    private static final byte QUOTE = 34;
    private static final byte SEMICOLON = 59;
    private static final byte[] CrLf = StringsKt__StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null);
    private static final byte[] LastChunkBytes = StringsKt__StringsKt.toByteArray$default("0\r\n\r\n", null, 1, null);

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", f = "ChunkedTransferEncoding.kt", l = {47}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ByteReadChannel $input;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, Continuation continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            WriterScope writerScope = (WriterScope) this.L$0;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ByteReadChannel byteReadChannel = this.$input;
                ByteWriteChannel channel = writerScope.getChannel();
                this.L$0 = null;
                this.label = 1;
                Object objDecodeChunked = ChunkedTransferEncodingKt.decodeChunked(byteReadChannel, channel, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objDecodeChunked == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {62, 63, 65, UCrop.REQUEST_CROP, 70, 71, 78, 78}, m = "decodeChunked", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.decodeChunked((ByteReadChannel) null, (ByteWriteChannel) null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1", f = "ChunkedTransferEncoding.kt", l = {189}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03041 extends SuspendLambda implements Function2 {
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03041(ByteWriteChannel byteWriteChannel, Continuation continuation) {
            super(2, continuation);
            this.$output = byteWriteChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C03041 c03041 = new C03041(this.$output, continuation);
            c03041.L$0 = obj;
            return c03041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation continuation) {
            return ((C03041) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ReaderScope readerScope = (ReaderScope) this.L$0;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ByteWriteChannel byteWriteChannel = this.$output;
                ByteReadChannel channel = readerScope.getChannel();
                this.L$0 = null;
                this.label = 1;
                Object objEncodeChunked = ChunkedTransferEncodingKt.encodeChunked(byteWriteChannel, channel, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objEncodeChunked == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {242, 202, 207, 213, 213}, m = "encodeChunked", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2, reason: invalid class name and case insensitive filesystem */
    public static final class C03052 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C03052(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.encodeChunked(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {135}, m = "parseChunkSize", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$parseChunkSize$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03061 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.parseChunkSize(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {83, 84}, m = "skipCrLf", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03071(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.skipCrLf(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {231, 232, 234, 235, 236}, m = "writeChunk", v = 1)
    /* renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$writeChunk$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03081 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03081(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.writeChunk(null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x012d, code lost:
    
        if (r1.flush(r0) != r5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0142, code lost:
    
        if (r1.flushAndClose(r0) != r5) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0054, B:39:0x00c2, B:41:0x00ca, B:44:0x00db, B:46:0x00e5, B:49:0x00f8, B:53:0x010c, B:56:0x011e, B:20:0x0068, B:23:0x0079, B:26:0x0089, B:29:0x0099, B:32:0x00a8), top: B:76:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0054, B:39:0x00c2, B:41:0x00ca, B:44:0x00db, B:46:0x00e5, B:49:0x00f8, B:53:0x010c, B:56:0x011e, B:20:0x0068, B:23:0x0079, B:26:0x0089, B:29:0x0099, B:32:0x00a8), top: B:76:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f8 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0054, B:39:0x00c2, B:41:0x00ca, B:44:0x00db, B:46:0x00e5, B:49:0x00f8, B:53:0x010c, B:56:0x011e, B:20:0x0068, B:23:0x0079, B:26:0x0089, B:29:0x0099, B:32:0x00a8), top: B:76:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e A[Catch: all -> 0x0059, PHI: r1 r6 r8 r9
      0x011e: PHI (r1v13 io.ktor.utils.io.ByteWriteChannel) = (r1v11 io.ktor.utils.io.ByteWriteChannel), (r1v14 io.ktor.utils.io.ByteWriteChannel) binds: [B:20:0x0068, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r6v8 long) = (r6v6 long), (r6v9 long) binds: [B:20:0x0068, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r8v4 io.ktor.utils.io.ByteReadChannel) = (r8v3 io.ktor.utils.io.ByteReadChannel), (r8v5 io.ktor.utils.io.ByteReadChannel) binds: [B:20:0x0068, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r9v17 long) = (r9v14 long), (r9v18 long) binds: [B:20:0x0068, B:54:0x011b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0054, B:39:0x00c2, B:41:0x00ca, B:44:0x00db, B:46:0x00e5, B:49:0x00f8, B:53:0x010c, B:56:0x011e, B:20:0x0068, B:23:0x0079, B:26:0x0089, B:29:0x0099, B:32:0x00a8), top: B:76:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135 A[PHI: r1 r6
      0x0135: PHI (r1v12 io.ktor.utils.io.ByteWriteChannel) = 
      (r1v7 io.ktor.utils.io.ByteWriteChannel)
      (r1v15 io.ktor.utils.io.ByteWriteChannel)
      (r1v16 io.ktor.utils.io.ByteWriteChannel)
     binds: [B:26:0x0089, B:47:0x00f4, B:40:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r6v7 long) = (r6v4 long), (r6v10 long), (r6v11 long) binds: [B:26:0x0089, B:47:0x00f4, B:40:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x012d -> B:59:0x0130). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object decodeChunked(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        long j;
        ByteWriteChannel byteWriteChannel2;
        long j2;
        ByteReadChannel byteReadChannel2;
        long jLongValue;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object chunkSize = anonymousClass2.result;
        ?? r1 = anonymousClass2.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (r1) {
                case 0:
                    ResultKt.throwOnFailure(chunkSize);
                    j = 0;
                    try {
                        anonymousClass2.L$0 = byteReadChannel;
                        anonymousClass2.L$1 = byteWriteChannel;
                        anonymousClass2.J$0 = j;
                        anonymousClass2.label = 1;
                        chunkSize = ByteReadChannelOperationsKt.exhausted(byteReadChannel, anonymousClass2);
                        if (chunkSize != coroutineSingletons) {
                            byteWriteChannel2 = byteWriteChannel;
                            if (((Boolean) chunkSize).booleanValue()) {
                                anonymousClass2.L$0 = byteReadChannel;
                                anonymousClass2.L$1 = byteWriteChannel2;
                                anonymousClass2.J$0 = j;
                                anonymousClass2.label = 2;
                                chunkSize = parseChunkSize(byteReadChannel, anonymousClass2);
                                if (chunkSize != coroutineSingletons) {
                                    jLongValue = ((Number) chunkSize).longValue();
                                    if (jLongValue == 0) {
                                        anonymousClass2.L$0 = byteReadChannel;
                                        anonymousClass2.L$1 = byteWriteChannel2;
                                        anonymousClass2.J$0 = j;
                                        anonymousClass2.J$1 = jLongValue;
                                        anonymousClass2.label = 4;
                                        if (ByteReadChannelOperationsKt.copyTo(byteReadChannel, byteWriteChannel2, jLongValue, anonymousClass2) != coroutineSingletons) {
                                            byteReadChannel2 = byteReadChannel;
                                            j2 = jLongValue;
                                            anonymousClass2.L$0 = byteReadChannel2;
                                            anonymousClass2.L$1 = byteWriteChannel2;
                                            anonymousClass2.J$0 = j;
                                            anonymousClass2.J$1 = j2;
                                            anonymousClass2.label = 5;
                                            if (skipCrLf(byteReadChannel2, anonymousClass2) == coroutineSingletons) {
                                                anonymousClass2.L$0 = byteReadChannel2;
                                                anonymousClass2.L$1 = byteWriteChannel2;
                                                anonymousClass2.J$0 = j;
                                                anonymousClass2.J$1 = j2;
                                                anonymousClass2.label = 6;
                                                break;
                                            }
                                        }
                                    } else {
                                        anonymousClass2.L$0 = null;
                                        anonymousClass2.L$1 = byteWriteChannel2;
                                        anonymousClass2.J$0 = j;
                                        anonymousClass2.J$1 = jLongValue;
                                        anonymousClass2.label = 3;
                                        if (skipCrLf(byteReadChannel, anonymousClass2) != coroutineSingletons) {
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.J$0 = j;
                                            anonymousClass2.label = 7;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        th = th;
                        r1 = byteWriteChannel;
                        try {
                            ByteWriteChannelOperationsKt.close(r1, th);
                            throw th;
                        } catch (Throwable th2) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = th2;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.label = 8;
                            if (r1.flushAndClose(anonymousClass2) != coroutineSingletons) {
                                throw th2;
                            }
                        }
                    }
                case 1:
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    byteReadChannel = (ByteReadChannel) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(chunkSize);
                    if (((Boolean) chunkSize).booleanValue()) {
                    }
                    return coroutineSingletons;
                case 2:
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    byteReadChannel = (ByteReadChannel) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(chunkSize);
                    jLongValue = ((Number) chunkSize).longValue();
                    if (jLongValue == 0) {
                    }
                    return coroutineSingletons;
                case 3:
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    ResultKt.throwOnFailure(chunkSize);
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.J$0 = j;
                    anonymousClass2.label = 7;
                    break;
                case 4:
                    j2 = anonymousClass2.J$1;
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(chunkSize);
                    anonymousClass2.L$0 = byteReadChannel2;
                    anonymousClass2.L$1 = byteWriteChannel2;
                    anonymousClass2.J$0 = j;
                    anonymousClass2.J$1 = j2;
                    anonymousClass2.label = 5;
                    if (skipCrLf(byteReadChannel2, anonymousClass2) == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                case 5:
                    j2 = anonymousClass2.J$1;
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(chunkSize);
                    anonymousClass2.L$0 = byteReadChannel2;
                    anonymousClass2.L$1 = byteWriteChannel2;
                    anonymousClass2.J$0 = j;
                    anonymousClass2.J$1 = j2;
                    anonymousClass2.label = 6;
                    break;
                case 6:
                    j2 = anonymousClass2.J$1;
                    j = anonymousClass2.J$0;
                    byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                    byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(chunkSize);
                    j += j2;
                    byteWriteChannel = byteWriteChannel2;
                    byteReadChannel = byteReadChannel2;
                    anonymousClass2.L$0 = byteReadChannel;
                    anonymousClass2.L$1 = byteWriteChannel;
                    anonymousClass2.J$0 = j;
                    anonymousClass2.label = 1;
                    chunkSize = ByteReadChannelOperationsKt.exhausted(byteReadChannel, anonymousClass2);
                    if (chunkSize != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                case 7:
                    ResultKt.throwOnFailure(chunkSize);
                    return Unit.INSTANCE;
                case 8:
                    Throwable th3 = (Throwable) anonymousClass2.L$2;
                    ResultKt.throwOnFailure(chunkSize);
                    throw th3;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        if (r1.getReadBuffer().exhausted() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
    
        r2.L$0 = r14;
        r2.L$1 = r1;
        r2.L$2 = r1;
        r2.L$3 = null;
        r2.L$4 = null;
        r2.L$5 = null;
        r2.L$6 = null;
        r2.L$7 = null;
        r2.L$8 = null;
        r2.L$9 = null;
        r2.L$10 = null;
        r2.I$0 = 0;
        r2.label = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.awaitContent$default(r1, 0, r2, r7, null) != r10) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
    
        r11 = r1;
        r12 = r11;
        r1 = r2;
        r2 = 0;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0105, code lost:
    
        r12 = r1;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b5, code lost:
    
        rethrowCloseCause(r1);
        r15 = io.ktor.http.cio.ChunkedTransferEncodingKt.LastChunkBytes;
        r2.L$0 = r14;
        r2.L$1 = r1;
        r2.L$2 = null;
        r2.L$3 = null;
        r2.L$4 = null;
        r2.L$5 = null;
        r2.L$6 = null;
        r2.L$7 = null;
        r2.L$8 = null;
        r2.L$9 = null;
        r2.L$10 = null;
        r2.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d2, code lost:
    
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01e0, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r14, r15, 0, 0, r18, 6, null) != r10) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e3, code lost:
    
        r5 = r14;
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f0, code lost:
    
        if (r5.flush(r1) == r10) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f7, code lost:
    
        r2 = r1;
        r5 = r14;
        r1 = r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b5 A[EDGE_INSN: B:120:0x01b5->B:81:0x01b5 BREAK  A[LOOP:0: B:113:0x00bc->B:123:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d A[Catch: all -> 0x01a8, TryCatch #3 {all -> 0x01a8, blocks: (B:50:0x0107, B:52:0x010d, B:54:0x0120, B:56:0x012d, B:58:0x013a, B:78:0x01aa, B:79:0x01b1), top: B:109:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x012d -> B:117:0x0175). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016a -> B:62:0x0171). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01b2 -> B:113:0x00bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object encodeChunked(ByteWriteChannel byteWriteChannel, ByteReadChannel byteReadChannel, Continuation continuation) throws Throwable {
        C03052 c03052;
        ByteWriteChannel byteWriteChannel2;
        C03052 c030522;
        ByteReadChannel byteReadChannel2;
        Throwable th;
        ByteReadChannel byteReadChannel3;
        ByteWriteChannel byteWriteChannel3;
        ByteReadChannel byteReadChannel4;
        int i;
        Ref$IntRef ref$IntRef;
        Buffer buffer;
        Segment segment;
        if (continuation instanceof C03052) {
            c03052 = (C03052) continuation;
            int i2 = c03052.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03052.label = i2 - Integer.MIN_VALUE;
            } else {
                c03052 = new C03052(continuation);
            }
        }
        Object objWriteChunk = c03052.result;
        int i3 = c03052.label;
        int i4 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 != 0) {
            if (i3 == 1) {
                int i5 = c03052.I$0;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) c03052.L$2;
                byteReadChannel4 = (ByteReadChannel) c03052.L$1;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) c03052.L$0;
                try {
                    ResultKt.throwOnFailure(objWriteChunk);
                    i = i5;
                    byteWriteChannel2 = byteWriteChannel4;
                    c030522 = c03052;
                    byteReadChannel2 = byteReadChannel5;
                    if (byteReadChannel2.isClosedForRead()) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteReadChannel3 = byteReadChannel4;
                    byteWriteChannel3 = byteWriteChannel4;
                }
            } else if (i3 == 2) {
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) c03052.L$8;
                Segment segment2 = (Segment) c03052.L$6;
                Buffer buffer2 = (Buffer) c03052.L$5;
                Ref$IntRef ref$IntRef3 = (Ref$IntRef) c03052.L$3;
                ByteReadChannel byteReadChannel6 = (ByteReadChannel) c03052.L$1;
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) c03052.L$0;
                try {
                    ResultKt.throwOnFailure(objWriteChunk);
                    segment = segment2;
                    ref$IntRef = ref$IntRef2;
                    c030522 = c03052;
                    buffer = buffer2;
                } catch (Throwable th3) {
                    th = th3;
                    byteReadChannel3 = byteReadChannel6;
                    byteWriteChannel3 = byteWriteChannel5;
                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                    byteReadChannel3.cancel(th);
                    throw th;
                }
                try {
                    try {
                        ref$IntRef.element = ((Number) objWriteChunk).intValue();
                        int i6 = ref$IntRef3.element;
                        if (i6 != 0) {
                            if (i6 < 0) {
                                throw new IllegalStateException("Returned negative read bytes count");
                            }
                            if (i6 > segment.getSize()) {
                                throw new IllegalStateException("Returned too many bytes");
                            }
                            buffer.skip(i6);
                        }
                        byteReadChannel2 = byteReadChannel6;
                        byteWriteChannel2 = byteWriteChannel5;
                        i4 = 1;
                        while (true) {
                            try {
                                if (byteReadChannel2.isClosedForRead()) {
                                    break;
                                }
                                try {
                                    if (!byteReadChannel2.isClosedForRead()) {
                                        break;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    C03052 c030523 = c030522;
                                    byteReadChannel3 = byteReadChannel2;
                                    c03052 = c030523;
                                    byteWriteChannel3 = byteWriteChannel2;
                                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                                    byteReadChannel3.cancel(th);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                C03052 c030524 = c030522;
                            }
                        }
                        if (byteReadChannel2.isClosedForRead()) {
                            ref$IntRef = new Ref$IntRef();
                            buffer = byteReadChannel2.getReadBuffer().getBuffer();
                            if (buffer.exhausted()) {
                                throw new IllegalArgumentException("Buffer is empty");
                            }
                            Segment segment3 = buffer.head;
                            segment3.getClass();
                            byte[] bArr = segment3.data;
                            int i7 = segment3.pos;
                            int i8 = segment3.limit;
                            if (i8 != i7) {
                                c030522.L$0 = byteWriteChannel2;
                                c030522.L$1 = byteReadChannel4;
                                c030522.L$2 = null;
                                c030522.L$3 = ref$IntRef;
                                c030522.L$4 = null;
                                c030522.L$5 = buffer;
                                c030522.L$6 = segment3;
                                c030522.L$7 = null;
                                c030522.L$8 = ref$IntRef;
                                c030522.L$9 = null;
                                c030522.L$10 = null;
                                c030522.I$0 = i;
                                c030522.I$1 = 0;
                                c030522.I$2 = i8;
                                c030522.I$3 = i7;
                                c030522.I$4 = 0;
                                c030522.I$5 = i8;
                                c030522.I$6 = i7;
                                c030522.I$7 = 0;
                                c030522.label = 2;
                                objWriteChunk = writeChunk(byteWriteChannel2, bArr, i7, i8, c030522);
                                if (objWriteChunk != coroutineSingletons) {
                                    byteWriteChannel5 = byteWriteChannel2;
                                    byteReadChannel6 = byteReadChannel4;
                                    buffer2 = buffer;
                                    c03052 = c030522;
                                    ref$IntRef2 = ref$IntRef;
                                    segment2 = segment3;
                                    ref$IntRef3 = ref$IntRef2;
                                    segment = segment2;
                                    ref$IntRef = ref$IntRef2;
                                    c030522 = c03052;
                                    buffer = buffer2;
                                    ref$IntRef.element = ((Number) objWriteChunk).intValue();
                                    int i62 = ref$IntRef3.element;
                                    if (i62 != 0) {
                                    }
                                    byteReadChannel2 = byteReadChannel6;
                                    byteWriteChannel2 = byteWriteChannel5;
                                    i4 = 1;
                                    while (true) {
                                        if (byteReadChannel2.isClosedForRead()) {
                                        }
                                    }
                                    if (byteReadChannel2.isClosedForRead()) {
                                    }
                                }
                                return coroutineSingletons;
                            }
                            objWriteChunk = new Integer(0);
                            segment = segment3;
                            byteWriteChannel5 = byteWriteChannel2;
                            ref$IntRef3 = ref$IntRef;
                            byteReadChannel6 = byteReadChannel4;
                            ref$IntRef.element = ((Number) objWriteChunk).intValue();
                            int i622 = ref$IntRef3.element;
                            if (i622 != 0) {
                            }
                            byteReadChannel2 = byteReadChannel6;
                            byteWriteChannel2 = byteWriteChannel5;
                            i4 = 1;
                            while (true) {
                                if (byteReadChannel2.isClosedForRead()) {
                                }
                            }
                            if (byteReadChannel2.isClosedForRead()) {
                                byteReadChannel2 = byteReadChannel4;
                                while (true) {
                                    if (byteReadChannel2.isClosedForRead()) {
                                    }
                                }
                                if (byteReadChannel2.isClosedForRead()) {
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        c03052 = c030522;
                        byteReadChannel3 = byteReadChannel4;
                        byteWriteChannel3 = byteWriteChannel2;
                        ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                        byteReadChannel3.cancel(th);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    c03052 = c030522;
                    byteReadChannel3 = byteReadChannel6;
                    byteWriteChannel3 = byteWriteChannel5;
                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                    byteReadChannel3.cancel(th);
                    throw th;
                }
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ResultKt.throwOnFailure(objWriteChunk);
                        return Unit.INSTANCE;
                    }
                    if (i3 != 5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th8 = (Throwable) c03052.L$2;
                    ResultKt.throwOnFailure(objWriteChunk);
                    throw th8;
                }
                byteReadChannel3 = (ByteReadChannel) c03052.L$1;
                byteWriteChannel3 = (ByteWriteChannel) c03052.L$0;
                try {
                    ResultKt.throwOnFailure(objWriteChunk);
                    c03052.L$0 = null;
                    c03052.L$1 = null;
                    c03052.label = 4;
                } catch (Throwable th9) {
                    th = th9;
                }
            }
            try {
                ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                byteReadChannel3.cancel(th);
                throw th;
            } catch (Throwable th10) {
                c03052.L$0 = null;
                c03052.L$1 = null;
                c03052.L$2 = th10;
                c03052.L$3 = null;
                c03052.L$4 = null;
                c03052.L$5 = null;
                c03052.L$6 = null;
                c03052.L$7 = null;
                c03052.L$8 = null;
                c03052.L$9 = null;
                c03052.L$10 = null;
                c03052.label = 5;
                if (byteWriteChannel3.flush(c03052) != coroutineSingletons) {
                    throw th10;
                }
            }
        } else {
            ResultKt.throwOnFailure(objWriteChunk);
            byteWriteChannel2 = byteWriteChannel;
            c030522 = c03052;
            byteReadChannel2 = byteReadChannel;
            while (true) {
                if (byteReadChannel2.isClosedForRead()) {
                }
            }
            if (byteReadChannel2.isClosedForRead()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Path cross not found for [B:31:0x0095, B:32:0x0097], limit reached: 78 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f A[PHI: r9 r10 r11
      0x009f: PHI (r9v7 int) = (r9v2 int), (r9v3 int), (r9v2 int) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r10v7 int) = (r10v2 int), (r10v4 int), (r10v2 int) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r11v7 long) = (r11v2 long), (r11v4 long), (r11v2 long) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[PHI: r9 r10 r11
      0x00a1: PHI (r9v5 int) = (r9v2 int), (r9v3 int), (r9v2 int) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r10v5 int) = (r10v2 int), (r10v4 int), (r10v2 int) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r11v5 long) = (r11v2 long), (r11v4 long), (r11v2 long) binds: [B:61:0x00d9, B:72:0x00fe, B:34:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008c -> B:29:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parseChunkSize(ByteReadChannel byteReadChannel, Continuation continuation) throws IOException {
        C03061 c03061;
        Source readBuffer;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        ByteReadChannel byteReadChannel2;
        if (continuation instanceof C03061) {
            c03061 = (C03061) continuation;
            int i5 = c03061.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c03061.label = i5 - Integer.MIN_VALUE;
            } else {
                c03061 = new C03061(continuation);
            }
        }
        Object obj = c03061.result;
        int i6 = c03061.label;
        Object obj2 = null;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            readBuffer = byteReadChannel.getReadBuffer();
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            j = 0;
            byteReadChannel2 = byteReadChannel;
            int i7 = i + 1;
            if (i >= MAX_CHUNK_SIZE_LENGTH) {
            }
        } else {
            if (i6 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c03061.I$3;
            i2 = c03061.I$2;
            i3 = c03061.I$1;
            i4 = c03061.I$0;
            j = c03061.J$0;
            readBuffer = (Source) c03061.L$1;
            ByteReadChannel byteReadChannel3 = (ByteReadChannel) c03061.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                byteReadChannel2 = byteReadChannel3;
                byte b = readBuffer.readByte();
                if (i3 != 0 || b == 34) {
                    Object obj3 = obj2;
                    if (b != 13) {
                        if (b == 10) {
                            if (i2 == 0) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Illegal newline character in chunk size");
                                return obj3;
                            }
                            if (i >= 3) {
                                return new Long(j);
                            }
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Empty chunk size");
                            return obj3;
                        }
                        if (b == 34) {
                            i3 = i3 == 0 ? 1 : 0;
                        } else if (b != 59) {
                            if (i4 == 0) {
                                int i8 = b & 255;
                                long j2 = i8 < 255 ? CharsKt.getHexTable()[i8] : -1L;
                                if (j2 == -1) {
                                    kotlin.text.CharsKt.checkRadix(16);
                                    String string = Integer.toString(i8, 16);
                                    string.getClass();
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Invalid chunk size character: 0x".concat(string));
                                    return obj3;
                                }
                                if (((-1152921504606846976L) & j) != 0) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Chunk size overflow");
                                    return obj3;
                                }
                                j = (j << 4) | j2;
                            } else {
                                i2 = b == 13 ? 1 : 0;
                            }
                        } else {
                            if (i == 1) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Empty chunk size");
                                return obj3;
                            }
                            i4 = 1;
                        }
                        if (b == 13) {
                        }
                    } else if (b == 13) {
                    }
                    obj2 = obj3;
                }
                int i72 = i + 1;
                if (i >= MAX_CHUNK_SIZE_LENGTH) {
                    Object obj4 = obj2;
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Chunk size limit exceeded");
                    return obj4;
                }
                if (readBuffer.exhausted()) {
                    c03061.L$0 = byteReadChannel2;
                    c03061.L$1 = readBuffer;
                    c03061.J$0 = j;
                    c03061.I$0 = i4;
                    c03061.I$1 = i3;
                    c03061.I$2 = i2;
                    c03061.I$3 = i72;
                    c03061.label = 1;
                    Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel2, 0, c03061, 1, obj2);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitContent$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    byteReadChannel3 = byteReadChannel2;
                    obj = objAwaitContent$default;
                    i = i72;
                    if (!((Boolean) obj).booleanValue()) {
                        throw new EOFException();
                    }
                } else {
                    i = i72;
                    byte b2 = readBuffer.readByte();
                    if (i3 != 0) {
                    }
                    Object obj32 = obj2;
                    if (b2 != 13) {
                    }
                    obj2 = obj32;
                    int i722 = i + 1;
                    if (i >= MAX_CHUNK_SIZE_LENGTH) {
                    }
                }
            }
        }
    }

    private static final void rethrowCloseCause(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable closedCause = byteReadChannel instanceof ByteChannel ? ((ByteChannel) byteReadChannel).getClosedCause() : null;
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r7 == r5) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object skipCrLf(ByteReadChannel byteReadChannel, Continuation continuation) throws IOException {
        C03071 c03071;
        if (continuation instanceof C03071) {
            c03071 = (C03071) continuation;
            int i = c03071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03071.label = i - Integer.MIN_VALUE;
            } else {
                c03071 = new C03071(continuation);
            }
        }
        Object obj = c03071.result;
        int i2 = c03071.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03071.L$0 = byteReadChannel;
            c03071.label = 1;
            obj = ByteReadChannelOperationsKt.readByte(byteReadChannel, c03071);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (((Number) obj).byteValue() == 10) {
                return Unit.INSTANCE;
            }
            _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Expected LF");
            return null;
        }
        byteReadChannel = (ByteReadChannel) c03071.L$0;
        ResultKt.throwOnFailure(obj);
        if (((Number) obj).byteValue() != 13) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Expected CR");
            return null;
        }
        c03071.L$0 = null;
        c03071.label = 2;
        obj = ByteReadChannelOperationsKt.readByte(byteReadChannel, c03071);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0114, code lost:
    
        if (r4.flush(r9) != r14) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9 A[PHI: r0 r1 r2 r4
      0x00e9: PHI (r0v4 int) = (r0v3 int), (r0v10 int) binds: [B:31:0x00e6, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r1v4 int) = (r1v3 int), (r1v11 int) binds: [B:31:0x00e6, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r2v4 int) = (r2v3 int), (r2v9 int) binds: [B:31:0x00e6, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r4v8 io.ktor.utils.io.ByteWriteChannel) = (r4v7 io.ktor.utils.io.ByteWriteChannel), (r4v19 io.ktor.utils.io.ByteWriteChannel) binds: [B:31:0x00e6, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeChunk(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation continuation) {
        C03081 c03081;
        int i3;
        byte[] bArr2;
        ByteWriteChannel byteWriteChannel2;
        int i4;
        byte[] bArr3;
        int i5;
        int i6;
        byte[] bArr4;
        ByteWriteChannel byteWriteChannel3;
        ByteWriteChannel byteWriteChannel4;
        ByteWriteChannel byteWriteChannel5 = byteWriteChannel;
        int i7 = i;
        int i8 = i2;
        if (continuation instanceof C03081) {
            c03081 = (C03081) continuation;
            int i9 = c03081.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c03081.label = i9 - Integer.MIN_VALUE;
            } else {
                c03081 = new C03081(continuation);
            }
        }
        C03081 c030812 = c03081;
        Object obj = c030812.result;
        int i10 = c030812.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            i3 = i8 - i7;
            c030812.L$0 = byteWriteChannel5;
            bArr2 = bArr;
            c030812.L$1 = bArr2;
            c030812.I$0 = i7;
            c030812.I$1 = i8;
            c030812.I$2 = i3;
            c030812.label = 1;
            if (CharsKt.writeIntHex(byteWriteChannel5, i3, c030812) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            int i11 = c030812.I$2;
            int i12 = c030812.I$1;
            int i13 = c030812.I$0;
            bArr2 = (byte[]) c030812.L$1;
            ByteWriteChannel byteWriteChannel6 = (ByteWriteChannel) c030812.L$0;
            ResultKt.throwOnFailure(obj);
            i8 = i12;
            i7 = i13;
            i3 = i11;
            byteWriteChannel5 = byteWriteChannel6;
        } else {
            if (i10 == 2) {
                i4 = c030812.I$2;
                i6 = c030812.I$1;
                i5 = c030812.I$0;
                byte[] bArr5 = (byte[]) c030812.L$1;
                ByteWriteChannel byteWriteChannel7 = (ByteWriteChannel) c030812.L$0;
                ResultKt.throwOnFailure(obj);
                bArr3 = bArr5;
                byteWriteChannel2 = byteWriteChannel7;
                c030812.L$0 = byteWriteChannel2;
                c030812.L$1 = null;
                c030812.I$0 = i5;
                c030812.I$1 = i6;
                c030812.I$2 = i4;
                c030812.label = 3;
                if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel2, bArr3, i5, i6, c030812) != coroutineSingletons) {
                    bArr4 = CrLf;
                    c030812.L$0 = byteWriteChannel2;
                    c030812.L$1 = null;
                    c030812.I$0 = i5;
                    c030812.I$1 = i6;
                    c030812.I$2 = i4;
                    c030812.label = 4;
                    byteWriteChannel3 = byteWriteChannel2;
                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr4, 0, 0, c030812, 6, null) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i10 == 3) {
                i4 = c030812.I$2;
                i6 = c030812.I$1;
                i5 = c030812.I$0;
                byteWriteChannel2 = (ByteWriteChannel) c030812.L$0;
                ResultKt.throwOnFailure(obj);
                bArr4 = CrLf;
                c030812.L$0 = byteWriteChannel2;
                c030812.L$1 = null;
                c030812.I$0 = i5;
                c030812.I$1 = i6;
                c030812.I$2 = i4;
                c030812.label = 4;
                byteWriteChannel3 = byteWriteChannel2;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr4, 0, 0, c030812, 6, null) != coroutineSingletons) {
                    byteWriteChannel4 = byteWriteChannel3;
                    c030812.L$0 = null;
                    c030812.L$1 = null;
                    c030812.I$0 = i5;
                    c030812.I$1 = i6;
                    c030812.I$2 = i4;
                    c030812.label = 5;
                }
                return coroutineSingletons;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = c030812.I$2;
                ResultKt.throwOnFailure(obj);
                return new Integer(i4);
            }
            i4 = c030812.I$2;
            i6 = c030812.I$1;
            i5 = c030812.I$0;
            byteWriteChannel4 = (ByteWriteChannel) c030812.L$0;
            ResultKt.throwOnFailure(obj);
            c030812.L$0 = null;
            c030812.L$1 = null;
            c030812.I$0 = i5;
            c030812.I$1 = i6;
            c030812.I$2 = i4;
            c030812.label = 5;
        }
        c030812.L$0 = byteWriteChannel5;
        c030812.L$1 = bArr2;
        c030812.I$0 = i7;
        c030812.I$1 = i8;
        c030812.I$2 = i3;
        c030812.label = 2;
        if (ByteWriteChannelOperationsKt.writeShort(byteWriteChannel5, CrLfShort, c030812) != coroutineSingletons) {
            byte[] bArr6 = bArr2;
            byteWriteChannel2 = byteWriteChannel5;
            i4 = i3;
            bArr3 = bArr6;
            int i14 = i8;
            i5 = i7;
            i6 = i14;
            c030812.L$0 = byteWriteChannel2;
            c030812.L$1 = null;
            c030812.I$0 = i5;
            c030812.I$1 = i6;
            c030812.I$2 = i4;
            c030812.label = 3;
            if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel2, bArr3, i5, i6, c030812) != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, long j) {
        coroutineScope.getClass();
        byteReadChannel.getClass();
        return ByteWriteChannelOperationsKt.writer$default(coroutineScope, coroutineScope.getCoroutineContext(), false, (Function2) new AnonymousClass1(byteReadChannel, null), 2, (Object) null);
    }

    @Deprecated
    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel) {
        coroutineScope.getClass();
        byteReadChannel.getClass();
        return decodeChunked(coroutineScope, byteReadChannel, -1L);
    }

    public static final ReaderJob encodeChunked(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext) {
        byteWriteChannel.getClass();
        coroutineContext.getClass();
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2) new C03041(byteWriteChannel, null));
    }
}
