package io.ktor.util;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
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
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Source;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\u0013\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"", "flag", "", "has", "(II)Z", "Lio/ktor/utils/io/ByteReadChannel;", "source", "gzip", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "inflate", "(Lio/ktor/utils/io/ByteReadChannel;ZLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/util/zip/Inflater;", "Lio/ktor/utils/io/ByteWriteChannel;", "channel", "Ljava/nio/ByteBuffer;", "buffer", "Ljava/util/zip/Checksum;", "checksum", "inflateTo", "(Ljava/util/zip/Inflater;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Ljava/util/zip/Checksum;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GZIP_HEADER_SIZE", "I", "Lio/ktor/util/Encoder;", "Deflate", "Lio/ktor/util/Encoder;", "getDeflate", "()Lio/ktor/util/Encoder;", "GZip", "getGZip", "Lkotlinx/coroutines/CoroutineName;", "InflateWriterCoroutineName", "Lkotlinx/coroutines/CoroutineName;", "ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EncodersJvmKt {
    private static final int GZIP_HEADER_SIZE = 10;
    private static final Encoder Deflate = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return EncodersJvmKt.inflate(source, false, coroutineContext);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }
    };
    private static final Encoder GZip = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return EncodersJvmKt.inflate$default(source, false, coroutineContext, 2, null);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            source.getClass();
            coroutineContext.getClass();
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }
    };
    private static final CoroutineName InflateWriterCoroutineName = new CoroutineName("encoder-inflate-writer");

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", l = {91, 108, 109, 119, 126, 131, 143}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.util.EncodersJvmKt$inflate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ByteReadChannel $source;
        byte B$0;
        byte B$1;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        short S$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, ByteReadChannel byteReadChannel, Continuation continuation) {
            super(2, continuation);
            this.$gzip = z;
            this.$source = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gzip, this.$source, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0185, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.discardExact(r14, r4, r18) != r8) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x02d3, code lost:
        
            if (r4 == r8) goto L93;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:102:0x02ff A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0192  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0225 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0246 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x025e A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x02ab A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x02ba A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:94:0x02d6, B:96:0x02de, B:99:0x02e5, B:100:0x02ec, B:101:0x02ed, B:89:0x02b4, B:91:0x02ba, B:102:0x02ff, B:104:0x0303, B:106:0x030b, B:108:0x032b, B:111:0x0330, B:112:0x0354, B:113:0x0355, B:114:0x035c, B:115:0x035d, B:116:0x0380, B:117:0x0381, B:121:0x039b, B:122:0x03a2, B:75:0x0258, B:77:0x025e, B:79:0x0264, B:85:0x02a6, B:66:0x021b, B:69:0x0225, B:72:0x023e, B:74:0x0246, B:86:0x02ab, B:88:0x02b1, B:123:0x03a3, B:17:0x006f, B:65:0x0211), top: B:128:0x000d }] */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0244 -> B:66:0x021b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0246 -> B:75:0x0258). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0284 -> B:83:0x028b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x02d3 -> B:94:0x02d6). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws EOFException {
            ByteBuffer byteBufferBorrow;
            ByteBuffer byteBufferBorrow2;
            Inflater inflater;
            CRC32 crc32;
            Inflater inflater2;
            ByteBuffer byteBuffer;
            Object packet;
            short shortLittleEndian;
            byte b;
            byte b2;
            ByteBuffer byteBuffer2;
            Object obj2;
            Inflater inflater3;
            short s;
            ByteBuffer byteBuffer3;
            ByteBuffer byteBuffer4;
            byte b3;
            CRC32 crc322;
            byte b4;
            ByteBuffer byteBuffer5;
            Inflater inflater4;
            ByteBuffer byteBuffer6;
            CRC32 crc323;
            Ref$IntRef ref$IntRef;
            Object available;
            ByteBuffer byteBuffer7;
            ByteBuffer byteBuffer8;
            Inflater inflater5;
            boolean zIsClosedForRead;
            Object objInflateTo;
            CRC32 crc324;
            Ref$IntRef ref$IntRef2;
            Ref$IntRef ref$IntRef3;
            int i;
            Object objInflateTo2;
            WriterScope writerScope = (WriterScope) this.L$0;
            int i2 = this.label;
            Inflater inflater6 = 1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            try {
                switch (i2) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        byteBufferBorrow = ByteBufferPoolKt.getKtorDefaultPool().borrow();
                        byteBufferBorrow2 = ByteBufferPoolKt.getKtorDefaultPool().borrow();
                        inflater = new Inflater(true);
                        crc32 = new CRC32();
                        if (this.$gzip) {
                            ByteReadChannel byteReadChannel = this.$source;
                            this.L$0 = writerScope;
                            this.L$1 = byteBufferBorrow;
                            this.L$2 = byteBufferBorrow2;
                            this.L$3 = inflater;
                            this.L$4 = crc32;
                            this.label = 1;
                            packet = ByteReadChannelOperationsKt.readPacket(byteReadChannel, 10, this);
                            if (packet != coroutineSingletons) {
                                Source source = (Source) packet;
                                shortLittleEndian = ByteReadPacketKt.readShortLittleEndian(source);
                                b = source.readByte();
                                b2 = source.readByte();
                                ByteReadPacketKt.discard$default(source, 0L, 1, null);
                                if ((b2 & 4) == 0) {
                                    ByteReadChannel byteReadChannel2 = this.$source;
                                    this.L$0 = writerScope;
                                    this.L$1 = byteBufferBorrow;
                                    this.L$2 = byteBufferBorrow2;
                                    this.L$3 = inflater;
                                    this.L$4 = crc32;
                                    this.L$5 = null;
                                    this.S$0 = shortLittleEndian;
                                    this.B$0 = b;
                                    this.B$1 = b2;
                                    this.label = 2;
                                    obj2 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, this);
                                    if (obj2 != coroutineSingletons) {
                                        ByteBuffer byteBuffer9 = byteBufferBorrow;
                                        inflater3 = inflater;
                                        s = shortLittleEndian;
                                        byteBuffer3 = byteBuffer9;
                                        byteBuffer4 = byteBufferBorrow2;
                                        b3 = b;
                                        crc322 = crc32;
                                        b4 = b2;
                                        long jShortValue = ((Number) obj2).shortValue();
                                        ByteReadChannel byteReadChannel3 = this.$source;
                                        this.L$0 = writerScope;
                                        this.L$1 = byteBuffer3;
                                        this.L$2 = byteBuffer4;
                                        this.L$3 = inflater3;
                                        this.L$4 = crc322;
                                        this.L$5 = null;
                                        this.S$0 = s;
                                        this.B$0 = b3;
                                        this.B$1 = b4;
                                        this.J$0 = jShortValue;
                                        this.label = 3;
                                        break;
                                    }
                                } else {
                                    byteBuffer2 = byteBufferBorrow2;
                                    if (shortLittleEndian == -29921) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m((Object) IntIntPair$$ExternalSyntheticOutline0.m(shortLittleEndian, "GZIP magic invalid: "));
                                        return null;
                                    }
                                    if (b != 8) {
                                        throw new IllegalStateException(("Deflater method unsupported: " + ((int) b) + '.').toString());
                                    }
                                    if (EncodersJvmKt.has(b2, 8)) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Gzip file name not supported");
                                        return null;
                                    }
                                    if (EncodersJvmKt.has(b2, 16)) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Gzip file comment not supported");
                                        return null;
                                    }
                                    if (EncodersJvmKt.has(b2, 2)) {
                                        ByteReadChannel byteReadChannel4 = this.$source;
                                        this.L$0 = writerScope;
                                        this.L$1 = byteBufferBorrow;
                                        this.L$2 = byteBuffer2;
                                        this.L$3 = inflater;
                                        this.L$4 = crc32;
                                        this.L$5 = null;
                                        this.S$0 = shortLittleEndian;
                                        this.B$0 = b;
                                        this.B$1 = b2;
                                        this.label = 4;
                                        if (ByteReadChannelOperationsKt.discardExact(byteReadChannel4, 2L, this) != coroutineSingletons) {
                                            inflater4 = inflater;
                                            byteBuffer6 = byteBufferBorrow;
                                            byteBuffer5 = byteBuffer6;
                                            byteBuffer = byteBuffer2;
                                            inflater2 = inflater4;
                                            crc323 = crc32;
                                            ref$IntRef = new Ref$IntRef();
                                            zIsClosedForRead = this.$source.isClosedForRead();
                                            ByteReadChannel byteReadChannel5 = this.$source;
                                            if (!zIsClosedForRead) {
                                                this.L$0 = writerScope;
                                                this.L$1 = byteBuffer5;
                                                this.L$2 = byteBuffer;
                                                this.L$3 = inflater2;
                                                this.L$4 = crc323;
                                                this.L$5 = ref$IntRef;
                                                this.L$6 = null;
                                                this.label = 5;
                                                available = ByteReadChannelOperations_jvmKt.readAvailable(byteReadChannel5, byteBuffer5, this);
                                                if (available == coroutineSingletons) {
                                                }
                                                if (((Number) available).intValue() > 0) {
                                                    byteBuffer5.flip();
                                                    inflater2.setInput(byteBuffer5.array(), byteBuffer5.position(), byteBuffer5.remaining());
                                                    if (!inflater2.needsInput() || inflater2.finished()) {
                                                        byteBuffer5.compact();
                                                    } else {
                                                        int i3 = ref$IntRef.element;
                                                        ByteWriteChannel channel = writerScope.getChannel();
                                                        this.L$0 = writerScope;
                                                        this.L$1 = byteBuffer5;
                                                        this.L$2 = byteBuffer;
                                                        this.L$3 = inflater2;
                                                        this.L$4 = crc323;
                                                        this.L$5 = ref$IntRef;
                                                        this.L$6 = ref$IntRef;
                                                        this.I$0 = i3;
                                                        this.label = 6;
                                                        objInflateTo = EncodersJvmKt.inflateTo(inflater2, channel, byteBuffer, crc323, this);
                                                        if (objInflateTo != coroutineSingletons) {
                                                            byteBuffer8 = byteBuffer;
                                                            byteBuffer7 = byteBuffer5;
                                                            crc324 = crc323;
                                                            inflater5 = inflater2;
                                                            ref$IntRef2 = ref$IntRef;
                                                            ref$IntRef3 = ref$IntRef2;
                                                            i = i3;
                                                            ref$IntRef2.element = i + ((Number) objInflateTo).intValue();
                                                            byteBuffer7.position(byteBuffer7.limit() - inflater5.getRemaining());
                                                            ref$IntRef = ref$IntRef3;
                                                            crc323 = crc324;
                                                            inflater2 = inflater5;
                                                            byteBuffer = byteBuffer8;
                                                            byteBuffer5 = byteBuffer7;
                                                            if (inflater2.needsInput()) {
                                                            }
                                                            byteBuffer5.compact();
                                                        }
                                                    }
                                                }
                                                zIsClosedForRead = this.$source.isClosedForRead();
                                                ByteReadChannel byteReadChannel52 = this.$source;
                                                if (!zIsClosedForRead) {
                                                    Throwable closedCause = byteReadChannel52.getClosedCause();
                                                    if (closedCause != null) {
                                                        throw closedCause;
                                                    }
                                                    byteBuffer5.flip();
                                                    if (!inflater2.finished()) {
                                                        if (this.$gzip) {
                                                            if (byteBuffer5.remaining() != 8) {
                                                                throw new IllegalStateException(("Expected 8 bytes in the trailer. Actual: " + byteBuffer5.remaining() + " $").toString());
                                                            }
                                                            byteBuffer5.order(ByteOrder.LITTLE_ENDIAN);
                                                            int i4 = byteBuffer5.getInt(byteBuffer5.position());
                                                            int i5 = byteBuffer5.getInt(byteBuffer5.position() + 4);
                                                            if (((int) crc323.getValue()) != i4) {
                                                                throw new IllegalStateException("Gzip checksum invalid.");
                                                            }
                                                            if (ref$IntRef.element != i5) {
                                                                throw new IllegalStateException(("Gzip size invalid. Expected " + i5 + ", actual " + ref$IntRef.element).toString());
                                                            }
                                                        } else if (byteBuffer5.hasRemaining()) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                        inflater2.end();
                                                        ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer5);
                                                        ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer);
                                                        return Unit.INSTANCE;
                                                    }
                                                    ByteWriteChannel channel2 = writerScope.getChannel();
                                                    this.L$0 = writerScope;
                                                    this.L$1 = byteBuffer5;
                                                    this.L$2 = byteBuffer;
                                                    this.L$3 = inflater2;
                                                    this.L$4 = crc323;
                                                    this.L$5 = ref$IntRef;
                                                    this.L$6 = null;
                                                    this.label = 7;
                                                    objInflateTo2 = EncodersJvmKt.inflateTo(inflater2, channel2, byteBuffer, crc323, this);
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        Inflater inflater7 = inflater;
                                        byteBuffer = byteBuffer2;
                                        inflater2 = inflater7;
                                        byteBuffer5 = byteBufferBorrow;
                                        crc323 = crc32;
                                        ref$IntRef = new Ref$IntRef();
                                        zIsClosedForRead = this.$source.isClosedForRead();
                                        ByteReadChannel byteReadChannel522 = this.$source;
                                        if (!zIsClosedForRead) {
                                        }
                                    }
                                }
                            }
                            return coroutineSingletons;
                        }
                        inflater2 = inflater;
                        byteBuffer = byteBufferBorrow2;
                        byteBuffer5 = byteBufferBorrow;
                        crc323 = crc32;
                        ref$IntRef = new Ref$IntRef();
                        zIsClosedForRead = this.$source.isClosedForRead();
                        ByteReadChannel byteReadChannel5222 = this.$source;
                        if (!zIsClosedForRead) {
                        }
                    case 1:
                        crc32 = (CRC32) this.L$4;
                        inflater = (Inflater) this.L$3;
                        byteBufferBorrow2 = (ByteBuffer) this.L$2;
                        byteBufferBorrow = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        packet = obj;
                        Source source2 = (Source) packet;
                        shortLittleEndian = ByteReadPacketKt.readShortLittleEndian(source2);
                        b = source2.readByte();
                        b2 = source2.readByte();
                        ByteReadPacketKt.discard$default(source2, 0L, 1, null);
                        if ((b2 & 4) == 0) {
                        }
                        break;
                    case 2:
                        b4 = this.B$1;
                        b3 = this.B$0;
                        s = this.S$0;
                        crc322 = (CRC32) this.L$4;
                        inflater3 = (Inflater) this.L$3;
                        byteBuffer4 = (ByteBuffer) this.L$2;
                        byteBuffer3 = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        long jShortValue2 = ((Number) obj2).shortValue();
                        ByteReadChannel byteReadChannel32 = this.$source;
                        this.L$0 = writerScope;
                        this.L$1 = byteBuffer3;
                        this.L$2 = byteBuffer4;
                        this.L$3 = inflater3;
                        this.L$4 = crc322;
                        this.L$5 = null;
                        this.S$0 = s;
                        this.B$0 = b3;
                        this.B$1 = b4;
                        this.J$0 = jShortValue2;
                        this.label = 3;
                        break;
                    case 3:
                        b4 = this.B$1;
                        b3 = this.B$0;
                        s = this.S$0;
                        crc322 = (CRC32) this.L$4;
                        inflater3 = (Inflater) this.L$3;
                        byteBuffer4 = (ByteBuffer) this.L$2;
                        byteBuffer3 = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        ByteBuffer byteBuffer10 = byteBuffer3;
                        shortLittleEndian = s;
                        inflater = inflater3;
                        byteBufferBorrow = byteBuffer10;
                        b2 = b4;
                        b = b3;
                        crc32 = crc322;
                        byteBuffer2 = byteBuffer4;
                        if (shortLittleEndian == -29921) {
                        }
                        break;
                    case 4:
                        crc32 = (CRC32) this.L$4;
                        inflater4 = (Inflater) this.L$3;
                        byteBuffer2 = (ByteBuffer) this.L$2;
                        byteBuffer6 = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        byteBuffer5 = byteBuffer6;
                        byteBuffer = byteBuffer2;
                        inflater2 = inflater4;
                        crc323 = crc32;
                        ref$IntRef = new Ref$IntRef();
                        zIsClosedForRead = this.$source.isClosedForRead();
                        ByteReadChannel byteReadChannel52222 = this.$source;
                        if (!zIsClosedForRead) {
                        }
                        break;
                    case 5:
                        ref$IntRef = (Ref$IntRef) this.L$5;
                        crc323 = (CRC32) this.L$4;
                        inflater2 = (Inflater) this.L$3;
                        byteBuffer = (ByteBuffer) this.L$2;
                        byteBuffer5 = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        available = obj;
                        if (((Number) available).intValue() > 0) {
                        }
                        zIsClosedForRead = this.$source.isClosedForRead();
                        ByteReadChannel byteReadChannel522222 = this.$source;
                        if (!zIsClosedForRead) {
                        }
                        break;
                    case 6:
                        i = this.I$0;
                        ref$IntRef2 = (Ref$IntRef) this.L$6;
                        ref$IntRef3 = (Ref$IntRef) this.L$5;
                        crc324 = (CRC32) this.L$4;
                        inflater5 = (Inflater) this.L$3;
                        byteBuffer8 = (ByteBuffer) this.L$2;
                        byteBuffer7 = (ByteBuffer) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objInflateTo = obj;
                            ref$IntRef2.element = i + ((Number) objInflateTo).intValue();
                            byteBuffer7.position(byteBuffer7.limit() - inflater5.getRemaining());
                            ref$IntRef = ref$IntRef3;
                            crc323 = crc324;
                            inflater2 = inflater5;
                            byteBuffer = byteBuffer8;
                            byteBuffer5 = byteBuffer7;
                            if (inflater2.needsInput()) {
                            }
                            byteBuffer5.compact();
                            zIsClosedForRead = this.$source.isClosedForRead();
                            ByteReadChannel byteReadChannel5222222 = this.$source;
                            if (!zIsClosedForRead) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            inflater6 = inflater5;
                            ByteBuffer byteBuffer11 = byteBuffer8;
                            ByteBuffer byteBuffer12 = byteBuffer7;
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                inflater6.end();
                                ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer12);
                                ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer11);
                                throw th2;
                            }
                        }
                        break;
                    case 7:
                        ref$IntRef = (Ref$IntRef) this.L$5;
                        crc323 = (CRC32) this.L$4;
                        inflater2 = (Inflater) this.L$3;
                        byteBuffer = (ByteBuffer) this.L$2;
                        byteBuffer5 = (ByteBuffer) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objInflateTo2 = obj;
                        int iIntValue = ((Number) objInflateTo2).intValue();
                        if (iIntValue == 0 && inflater2.needsInput()) {
                            throw new EOFException("Compressed input is incomplete.");
                        }
                        ref$IntRef.element += iIntValue;
                        byteBuffer5.position(byteBuffer5.limit() - inflater2.getRemaining());
                        if (!inflater2.finished()) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.EncodersJvmKt", f = "EncodersJvm.kt", l = {182}, m = "inflateTo", v = 1)
    /* renamed from: io.ktor.util.EncodersJvmKt$inflateTo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03261 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03261(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncodersJvmKt.inflateTo(null, null, null, null, this);
        }
    }

    public static final Encoder getDeflate() {
        return Deflate;
    }

    public static final Encoder getGZip() {
        return GZip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel inflate(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext) {
        return ByteWriteChannelOperationsKt.writer$default((CoroutineScope) GlobalScope.INSTANCE, coroutineContext.plus(InflateWriterCoroutineName), false, (Function2) new AnonymousClass1(z, byteReadChannel, null), 2, (Object) null).getChannel();
    }

    public static /* synthetic */ ByteReadChannel inflate$default(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return inflate(byteReadChannel, z, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object inflateTo(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Checksum checksum, Continuation continuation) throws DataFormatException {
        C03261 c03261;
        int i;
        if (continuation instanceof C03261) {
            c03261 = (C03261) continuation;
            int i2 = c03261.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03261.label = i2 - Integer.MIN_VALUE;
            } else {
                c03261 = new C03261(continuation);
            }
        }
        Object obj = c03261.result;
        int i3 = c03261.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            byteBuffer.clear();
            int iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            if (iInflate <= 0 && !inflater.needsInput() && !inflater.finished()) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Inflater made no progress.");
                return null;
            }
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.updateKeepPosition(checksum, byteBuffer);
            c03261.L$0 = null;
            c03261.L$1 = null;
            c03261.L$2 = null;
            c03261.L$3 = null;
            c03261.I$0 = iInflate;
            c03261.label = 1;
            Object objWriteFully = ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c03261);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objWriteFully == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = iInflate;
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c03261.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Integer(i);
    }
}
