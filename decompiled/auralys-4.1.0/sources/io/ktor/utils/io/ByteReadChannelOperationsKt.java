package io.ktor.utils.io;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import coil3.network.HttpException;
import com.yalantis.ucrop.UCrop;
import io.ktor.utils.io.charsets.TooLongLineException;
import io.ktor.utils.io.core.BuffersKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.InputKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.io.Buffer;
import kotlinx.io.RawSink;
import kotlinx.io.Segment;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.Utf8Kt;
import kotlinx.io.bytestring.ByteString;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0000H\u0086@¢\u0006\u0004\b\t\u0010\u0003\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u0000H\u0086@¢\u0006\u0004\b\r\u0010\u0003\u001a\u0014\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0011\u0010\u0003\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0017\u0010\u0003\u001a\u001c\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\nH\u0087@¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u001c\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0017\u0010\u0019\u001a\u001c\u0010\u001c\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001c\u0010\u001e\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001e\u0010\u001d\u001a&\u0010\"\u001a\u00020\u000e*\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\"\u0010#\u001a$\u0010\u001e\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001e\u0010$\u001a\u001c\u0010&\u001a\u00020\u0004*\u00020\u00002\u0006\u0010%\u001a\u00020\nH\u0086@¢\u0006\u0004\b&\u0010\u0015\u001a\u0014\u0010(\u001a\u00020'*\u00020\u0000H\u0087@¢\u0006\u0004\b(\u0010\u0003\u001a\u001c\u0010(\u001a\u00020'*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b(\u0010\u0019\u001a0\u0010,\u001a\u00020\n*\u00020\u00002\u0006\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020\nH\u0086@¢\u0006\u0004\b,\u0010-\u001a-\u0010,\u001a\u00020\n*\u00020\u00002\u0006\u0010.\u001a\u00020\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0/¢\u0006\u0004\b,\u00101\u001aI\u0010;\u001a\u00020:*\u0002022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00012\"\u00100\u001a\u001e\b\u0001\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001308\u0012\u0006\u0012\u0004\u0018\u00010906¢\u0006\u0004\b;\u0010<\u001aE\u0010;\u001a\u00020:*\u0002022\u0006\u00104\u001a\u0002032\u0006\u0010\u001b\u001a\u00020=2\"\u00100\u001a\u001e\b\u0001\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001308\u0012\u0006\u0012\u0004\u0018\u00010906¢\u0006\u0004\b;\u0010>\u001a\u001c\u0010@\u001a\u00020'*\u00020\u00002\u0006\u0010?\u001a\u00020\nH\u0086@¢\u0006\u0004\b@\u0010\u0015\u001a\u001c\u0010B\u001a\u00020\u0013*\u00020\u00002\u0006\u0010A\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bB\u0010\u0019\u001a\u001e\u0010C\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bC\u0010\u0019\u001a \u0010E\u001a\u0004\u0018\u00010D*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0087@¢\u0006\u0004\bE\u0010\u0015\u001a*\u0010I\u001a\u00020\u0001*\u00020\u00002\n\u0010H\u001a\u00060Fj\u0002`G2\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0087@¢\u0006\u0004\bI\u0010J\u001a4\u0010I\u001a\u00020\u0001*\u00020\u00002\n\u0010H\u001a\u00060Fj\u0002`G2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010L\u001a\u00020KH\u0087@¢\u0006\u0004\bM\u0010N\u001a \u0010P\u001a\u0004\u0018\u00010D*\u00020\u00002\b\b\u0002\u0010L\u001a\u00020OH\u0086@¢\u0006\u0004\bP\u0010Q\u001a*\u0010R\u001a\u00020\u000e*\u00020\u00002\n\u0010H\u001a\u00060Fj\u0002`G2\b\b\u0002\u0010L\u001a\u00020OH\u0086@¢\u0006\u0004\bR\u0010S\u001a*\u0010T\u001a\u0004\u0018\u00010D*\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010L\u001a\u00020OH\u0086@¢\u0006\u0004\bT\u0010U\u001a4\u0010V\u001a\u00020\u000e*\u00020\u00002\n\u0010H\u001a\u00060Fj\u0002`G2\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010L\u001a\u00020OH\u0086@¢\u0006\u0004\bV\u0010W\u001a8\u0010Z\u001a\u00020\u000e*\u00020\u00002\n\u0010H\u001a\u00060Fj\u0002`G2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u00012\u0006\u0010Y\u001a\u00020\u0001H\u0082@¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010]\u001a\u00020\\2\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b]\u0010^\u001a\u0017\u0010`\u001a\u00020\\2\u0006\u0010_\u001a\u00020\u000eH\u0002¢\u0006\u0004\b`\u0010^\u001aF\u0010b\u001a\u00020\n*\u00020\u000020\b\u0004\u00100\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n08\u0012\u0006\u0012\u0004\u0018\u0001090aH\u0086H¢\u0006\u0004\bb\u0010c\u001a0\u0010f\u001a\u00020\u0013*\u00020\u00002\u0006\u0010H\u001a\u00020\u00042\b\b\u0002\u0010d\u001a\u00020\n2\b\b\u0002\u0010e\u001a\u00020\nH\u0086@¢\u0006\u0004\bf\u0010-\u001a\u0013\u0010g\u001a\u00020\u0013*\u00020\u0000H\u0007¢\u0006\u0004\bg\u0010h\u001a\u0013\u0010g\u001a\u00020\u0013*\u00020\u001aH\u0007¢\u0006\u0004\bg\u0010i\u001a\u0013\u0010g\u001a\u00020\u0013*\u00020=H\u0007¢\u0006\u0004\bg\u0010j\u001a8\u0010o\u001a\u00020\u000e*\u00020\u00002\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010n\u001a\u00020\u0001H\u0086@¢\u0006\u0004\bo\u0010p\u001a\u001c\u0010r\u001a\u00020\u0001*\u00020\u00002\u0006\u0010q\u001a\u00020kH\u0086@¢\u0006\u0004\br\u0010s\u001a\u001e\u0010t\u001a\u0004\u0018\u00010k*\u00020\u00002\u0006\u0010%\u001a\u00020\nH\u0086@¢\u0006\u0004\bt\u0010\u0015\"\u0014\u0010u\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010v\"\u0014\u0010w\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010v\"\u001b\u0010{\u001a\u00020\n*\u00020\u001a8F¢\u0006\f\u0012\u0004\bz\u0010i\u001a\u0004\bx\u0010y\"\u001b\u0010\u007f\u001a\u00020\n*\u00020\u00008F¢\u0006\f\u0012\u0004\b~\u0010h\u001a\u0004\b|\u0010}¨\u0006\u0080\u0001"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "exhausted", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toByteArray", "", "readByte", "", "readShort", "", "readInt", "", "readFloat", "", "readLong", "", "readDouble", "numberOfBytes", "", "awaitUntilReadable", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/io/Buffer;", "readBuffer", "max", "(Lio/ktor/utils/io/ByteReadChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "channel", "copyAndClose", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyTo", "Lkotlinx/io/RawSink;", "sink", "limit", "readTo", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/RawSink;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "readByteArray", "Lkotlinx/io/Source;", "readRemaining", "buffer", "offset", "length", "readAvailable", "(Lio/ktor/utils/io/ByteReadChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "Lkotlin/Function1;", "block", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function1;)I", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "autoFlush", "Lkotlin/Function2;", "Lio/ktor/utils/io/ReaderScope;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/utils/io/ReaderJob;", "reader", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ByteChannel;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "packet", "readPacket", "value", "discardExact", "discard", "", "readUTF8Line", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "readUTF8LineTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/LineEndingMode;", "lineEnding", "readUTF8LineTo-RRvyBJ8", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/LineEnding;", "readLine", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/LineEnding;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readLineTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;Lio/ktor/utils/io/LineEnding;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readLineStrict", "(Lio/ktor/utils/io/ByteReadChannel;JLio/ktor/utils/io/LineEnding;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readLineStrictTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;JLio/ktor/utils/io/LineEnding;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lenientLineEnding", "throwOnIncompleteLine", "internalReadLineTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;JZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "throwTooLongLineException", "(J)Ljava/lang/Void;", "consumed", "throwEndOfStreamException", "Lkotlin/Function4;", "read", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "end", "readFully", "rethrowCloseCauseIfNeeded", "(Lio/ktor/utils/io/ByteReadChannel;)V", "(Lio/ktor/utils/io/ByteWriteChannel;)V", "(Lio/ktor/utils/io/ByteChannel;)V", "Lkotlinx/io/bytestring/ByteString;", "matchString", "writeChannel", "ignoreMissing", "readUntil", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteWriteChannel;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "byteString", "skipIfFound", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "CR", "B", "LF", "getAvailableForWrite", "(Lio/ktor/utils/io/ByteWriteChannel;)I", "getAvailableForWrite$annotations", "availableForWrite", "getAvailableForRead", "(Lio/ktor/utils/io/ByteReadChannel;)I", "getAvailableForRead$annotations", "availableForRead", "ktor-io"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ByteReadChannelOperationsKt {
    private static final byte CR = 13;
    private static final byte LF = 10;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {91}, m = "awaitUntilReadable", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$awaitUntilReadable$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.awaitUntilReadable(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {160, 161, 170, 170}, m = "copyAndClose", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyAndClose$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03341 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03341(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyAndClose(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {182, 183, 190, 190}, m = "copyTo", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03351 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03351(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyTo(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {233, 237, 244, 244}, m = "copyTo", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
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
            return ByteReadChannelOperationsKt.copyTo(null, null, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {410}, m = "discard", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discard$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03361 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03361(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discard(null, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {402}, m = "discardExact", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discardExact$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03371 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03371(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discardExact(null, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {33}, m = "exhausted", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$exhausted$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.exhausted(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {702, 793, 803, 815, 824}, m = "internalReadLineTo", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$internalReadLineTo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03391 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C03391(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.internalReadLineTo(null, null, 0L, false, false, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {964}, m = "peek", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$peek$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03401 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03401(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.peek(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {850, 855}, m = "read", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$read$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03411 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C03411(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.read(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {279}, m = "readAvailable", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readAvailable$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03421 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readAvailable(null, null, 0, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {108}, m = "readBuffer", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03431(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {144}, m = "readBuffer", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$3, reason: invalid class name */
    public static final class AnonymousClass3 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer((ByteReadChannel) null, 0L, (Continuation) this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {44}, m = "readByte", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByte$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03441(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByte(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {252}, m = "readByteArray", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03451 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03451(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByteArray(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {86}, m = "readDouble", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readDouble$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03461 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03461(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readDouble(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {UCrop.REQUEST_CROP}, m = "readFloat", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFloat$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFloat(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {883}, m = "readFully", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03481 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03481(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFully(null, null, 0, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {58}, m = "readInt", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readInt$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03491 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readInt(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {598}, m = "readLine", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLine$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03501 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03501(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readLine(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {653}, m = "readLineStrict", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLineStrict$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03511 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03511(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readLineStrict(null, 0L, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {75}, m = "readLong", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLong$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03521(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readLong(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {385}, m = "readPacket", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03531 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03531(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readPacket(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {52}, m = "readShort", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readShort$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03541(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readShort(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {212}, m = "readTo", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readTo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03551 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03551(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readTo(null, null, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {477}, m = "readUTF8Line", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8Line$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03561 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03561(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readUTF8Line(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {570}, m = "readUTF8LineTo-RRvyBJ8", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8LineTo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C03572 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03572(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.m1837readUTF8LineToRRvyBJ8(null, null, 0, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1", f = "ByteReadChannelOperations.kt", l = {371}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03581 extends SuspendLambda implements Function1 {
        final /* synthetic */ Job $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03581(Job job, Continuation continuation) {
            super(1, continuation);
            this.$job = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C03581(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C03581) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.$job;
                this.label = 1;
                Object objJoin = job.join(this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objJoin == coroutineSingletons) {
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
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {945, 946}, m = "skipIfFound", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03591(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.skipIfFound(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {38}, m = "toByteArray", v = 1)
    /* renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$toByteArray$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.toByteArray(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitUntilReadable(ByteReadChannel byteReadChannel, int i, Continuation continuation) throws EOFException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAwaitContent = anonymousClass1.result;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwaitContent);
            anonymousClass1.L$0 = null;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, anonymousClass1);
            Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitContent == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objAwaitContent);
        }
        if (((Boolean) objAwaitContent).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new EOFException("Not enough data available");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.awaitContent$default(r11, 0, r1, 1, null) != r8) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:27:0x0083, B:29:0x0089, B:38:0x00bf, B:46:0x00db), top: B:59:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[Catch: all -> 0x00b9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:27:0x0083, B:29:0x0089, B:38:0x00bf, B:46:0x00db), top: B:59:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b6 -> B:20:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyAndClose(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) {
        C03341 c03341;
        ByteReadChannel byteReadChannel2;
        long j;
        long j2;
        C03341 c033412;
        ByteReadChannel byteReadChannel3;
        long j3;
        ByteWriteChannel byteWriteChannel2;
        if (continuation instanceof C03341) {
            c03341 = (C03341) continuation;
            int i = c03341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03341.label = i - Integer.MIN_VALUE;
            } else {
                c03341 = new C03341(continuation);
            }
        }
        Object obj = c03341.result;
        ?? r2 = c03341.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel;
                j2 = 0;
                c033412 = c03341;
                byteReadChannel3 = byteReadChannel;
                if (byteReadChannel3.isClosedForRead()) {
                }
                return coroutineSingletons;
            }
            if (r2 == 1) {
                j = c03341.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c03341.L$1;
                byteReadChannel2 = (ByteReadChannel) c03341.L$0;
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel3;
                c03341.L$0 = byteReadChannel2;
                c03341.L$1 = r2;
                c03341.J$0 = j;
                c03341.label = 2;
                byteWriteChannel2 = r2;
            } else {
                if (r2 != 2) {
                    if (r2 == 3) {
                        j3 = c03341.J$0;
                        ResultKt.throwOnFailure(obj);
                        return new Long(j3);
                    }
                    if (r2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) c03341.L$2;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                j = c03341.J$0;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) c03341.L$1;
                byteReadChannel2 = (ByteReadChannel) c03341.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel2 = byteWriteChannel4;
                long j4 = j;
                c033412 = c03341;
                byteReadChannel3 = byteReadChannel2;
                j2 = j4;
                r2 = byteWriteChannel2;
                try {
                    if (byteReadChannel3.isClosedForRead()) {
                        long jTransferTo = j2 + byteReadChannel3.getReadBuffer().transferTo(r2.getWriteBuffer());
                        c033412.L$0 = byteReadChannel3;
                        c033412.L$1 = r2;
                        c033412.J$0 = jTransferTo;
                        c033412.label = 1;
                        if (r2.flush(c033412) != coroutineSingletons) {
                            byteReadChannel2 = byteReadChannel3;
                            c03341 = c033412;
                            j = jTransferTo;
                            r2 = r2;
                            c03341.L$0 = byteReadChannel2;
                            c03341.L$1 = r2;
                            c03341.J$0 = j;
                            c03341.label = 2;
                            byteWriteChannel2 = r2;
                        }
                    } else {
                        Throwable closedCause = byteReadChannel3.getClosedCause();
                        if (closedCause != null) {
                            throw closedCause;
                        }
                        c033412.L$0 = null;
                        c033412.L$1 = null;
                        c033412.J$0 = j2;
                        c033412.label = 3;
                        if (r2.flushAndClose(c033412) != coroutineSingletons) {
                            j3 = j2;
                            return new Long(j3);
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    byteReadChannel2 = byteReadChannel3;
                    c03341 = c033412;
                    j = j2;
                    try {
                        byteReadChannel2.cancel(th);
                        ByteWriteChannelOperationsKt.close(r2, th);
                        throw th;
                    } catch (Throwable th3) {
                        c03341.L$0 = null;
                        c03341.L$1 = null;
                        c03341.L$2 = th3;
                        c03341.J$0 = j;
                        c03341.label = 4;
                        if (r2.flushAndClose(c03341) != coroutineSingletons) {
                            throw th3;
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.awaitContent$default(r1, 0, r13, r6, null) == r8) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e8, code lost:
    
        if (r0 != r8) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e8 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        ByteReadChannel byteReadChannel2;
        long j2;
        long j3;
        AnonymousClass2 anonymousClass22;
        ByteReadChannel byteReadChannel3;
        long j4;
        long j5;
        ByteWriteChannel byteWriteChannel2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        ?? r2 = anonymousClass2.label;
        int i2 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel;
                j3 = j;
                j2 = j3;
                anonymousClass22 = anonymousClass2;
                byteReadChannel3 = byteReadChannel;
                if (byteReadChannel3.isClosedForRead()) {
                }
                anonymousClass22.L$0 = null;
                anonymousClass22.L$1 = null;
                anonymousClass22.J$0 = j2;
                anonymousClass22.J$1 = j3;
                anonymousClass22.label = 3;
                if (r2.flush(anonymousClass22) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (r2 == 1) {
                j3 = anonymousClass2.J$1;
                j2 = anonymousClass2.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel3;
                long jMin = Math.min(j3, ByteReadPacketKt.getRemaining(byteReadChannel2.getReadBuffer()));
                byteReadChannel2.getReadBuffer().readTo(r2.getWriteBuffer(), jMin);
                j3 -= jMin;
                anonymousClass2.L$0 = byteReadChannel2;
                anonymousClass2.L$1 = r2;
                anonymousClass2.J$0 = j2;
                anonymousClass2.J$1 = j3;
                anonymousClass2.J$2 = jMin;
                anonymousClass2.label = 2;
                Object objFlush = r2.flush(anonymousClass2);
                byteWriteChannel2 = r2;
            } else {
                if (r2 != 2) {
                    if (r2 == 3) {
                        j4 = anonymousClass2.J$1;
                        j5 = anonymousClass2.J$0;
                        ResultKt.throwOnFailure(obj);
                        return new Long(j5 - j4);
                    }
                    if (r2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) anonymousClass2.L$2;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                j3 = anonymousClass2.J$1;
                j2 = anonymousClass2.J$0;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel2 = byteWriteChannel4;
                try {
                    ByteReadChannel byteReadChannel4 = byteReadChannel2;
                    anonymousClass22 = anonymousClass2;
                    byteReadChannel3 = byteReadChannel4;
                    if (!byteReadChannel3.isClosedForRead() || j3 <= 0) {
                        anonymousClass22.L$0 = null;
                        anonymousClass22.L$1 = null;
                        anonymousClass22.J$0 = j2;
                        anonymousClass22.J$1 = j3;
                        anonymousClass22.label = 3;
                        if (r2.flush(anonymousClass22) != coroutineSingletons) {
                            j4 = j3;
                            j5 = j2;
                            return new Long(j5 - j4);
                        }
                    } else {
                        if (byteReadChannel3.getReadBuffer().exhausted()) {
                            anonymousClass22.L$0 = byteReadChannel3;
                            anonymousClass22.L$1 = r2;
                            anonymousClass22.J$0 = j2;
                            anonymousClass22.J$1 = j3;
                            anonymousClass22.label = i2;
                        }
                        AnonymousClass2 anonymousClass23 = anonymousClass22;
                        byteReadChannel2 = byteReadChannel3;
                        anonymousClass2 = anonymousClass23;
                        r2 = r2;
                        long jMin2 = Math.min(j3, ByteReadPacketKt.getRemaining(byteReadChannel2.getReadBuffer()));
                        byteReadChannel2.getReadBuffer().readTo(r2.getWriteBuffer(), jMin2);
                        j3 -= jMin2;
                        anonymousClass2.L$0 = byteReadChannel2;
                        anonymousClass2.L$1 = r2;
                        anonymousClass2.J$0 = j2;
                        anonymousClass2.J$1 = j3;
                        anonymousClass2.J$2 = jMin2;
                        anonymousClass2.label = 2;
                        Object objFlush2 = r2.flush(anonymousClass2);
                        byteWriteChannel2 = r2;
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    AnonymousClass2 anonymousClass24 = anonymousClass22;
                    byteReadChannel2 = byteReadChannel3;
                    anonymousClass2 = anonymousClass24;
                    try {
                        byteReadChannel2.cancel(th);
                        ByteWriteChannelOperationsKt.close(r2, th);
                        throw th;
                    } catch (Throwable th3) {
                        anonymousClass2.L$0 = null;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = th3;
                        anonymousClass2.J$0 = j2;
                        anonymousClass2.J$1 = j3;
                        anonymousClass2.label = 4;
                        if (r2.flush(anonymousClass2) != coroutineSingletons) {
                            throw th3;
                        }
                    }
                }
                i2 = 1;
                r2 = byteWriteChannel2;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:26:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object discard(ByteReadChannel byteReadChannel, long j, Continuation continuation) {
        C03361 c03361;
        C03361 c033612;
        long j2;
        if (continuation instanceof C03361) {
            c03361 = (C03361) continuation;
            int i = c03361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03361.label = i - Integer.MIN_VALUE;
            } else {
                c03361 = new C03361(continuation);
            }
        }
        Object obj = c03361.result;
        int i2 = c03361.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c033612 = c03361;
            j2 = j;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = c03361.J$1;
        long j4 = c03361.J$0;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03361.L$0;
        ResultKt.throwOnFailure(obj);
        long j5 = j3;
        byteReadChannel = byteReadChannel2;
        j = j5;
        c033612 = c03361;
        j2 = j4;
        long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin);
        j -= jMin;
        if (j > 0 || byteReadChannel.isClosedForRead()) {
            return new Long(j2 - j);
        }
        if (getAvailableForRead(byteReadChannel) == 0) {
            c033612.L$0 = byteReadChannel;
            c033612.J$0 = j2;
            c033612.J$1 = j;
            c033612.label = 1;
            Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c033612, 1, null);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitContent$default == coroutineSingletons) {
                return coroutineSingletons;
            }
            byteReadChannel2 = byteReadChannel;
            j3 = j;
            j4 = j2;
            c03361 = c033612;
            long j52 = j3;
            byteReadChannel = byteReadChannel2;
            j = j52;
            c033612 = c03361;
            j2 = j4;
        }
        long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    public static /* synthetic */ Object discard$default(ByteReadChannel byteReadChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(byteReadChannel, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object discardExact(ByteReadChannel byteReadChannel, long j, Continuation continuation) throws EOFException {
        C03371 c03371;
        if (continuation instanceof C03371) {
            c03371 = (C03371) continuation;
            int i = c03371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03371.label = i - Integer.MIN_VALUE;
            } else {
                c03371 = new C03371(continuation);
            }
        }
        Object objDiscard = c03371.result;
        int i2 = c03371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDiscard);
            c03371.L$0 = null;
            c03371.J$0 = j;
            c03371.label = 1;
            objDiscard = discard(byteReadChannel, j, c03371);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objDiscard == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c03371.J$0;
            ResultKt.throwOnFailure(objDiscard);
        }
        if (((Number) objDiscard).longValue() >= j) {
            return Unit.INSTANCE;
        }
        throw new EOFException(IntIntPair$$ExternalSyntheticOutline0.m(j, "Unable to discard ", " bytes"));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object exhausted(ByteReadChannel byteReadChannel, Continuation continuation) {
        C03381 c03381;
        if (continuation instanceof C03381) {
            c03381 = (C03381) continuation;
            int i = c03381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03381.label = i - Integer.MIN_VALUE;
            } else {
                c03381 = new C03381(continuation);
            }
        }
        Object obj = c03381.result;
        int i2 = c03381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c03381.L$0 = byteReadChannel;
                c03381.label = 1;
                Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03381, 1, null);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03381.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boolean.valueOf(byteReadChannel.getReadBuffer().exhausted());
    }

    public static final int getAvailableForRead(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        return (int) byteReadChannel.getReadBuffer().getBuffer().sizeMut;
    }

    public static final int getAvailableForWrite(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return ByteChannelKt.CHANNEL_MAX_SIZE - BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x016e, code lost:
    
        r7 = r8;
        r8 = r10;
        r10 = r13;
        r6 = r14;
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0148, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.awaitContent$default(r0, 0, r2, 1, null) == r9) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a9 A[Catch: all -> 0x02c3, TRY_LEAVE, TryCatch #3 {all -> 0x02c3, blocks: (B:104:0x02a1, B:106:0x02a9, B:115:0x02cb), top: B:211:0x02a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x036f A[Catch: all -> 0x0052, TryCatch #2 {all -> 0x0052, blocks: (B:16:0x004d, B:180:0x042f, B:182:0x0437, B:188:0x0450, B:189:0x0458, B:158:0x03c3, B:161:0x03d3, B:162:0x03dd, B:139:0x0369, B:141:0x036f, B:143:0x0375, B:148:0x038c, B:153:0x039d, B:155:0x03a5, B:190:0x0459, B:191:0x0460, B:193:0x0463, B:198:0x0478, B:199:0x0480, B:200:0x0481, B:201:0x04aa), top: B:210:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03d3 A[Catch: all -> 0x0052, TryCatch #2 {all -> 0x0052, blocks: (B:16:0x004d, B:180:0x042f, B:182:0x0437, B:188:0x0450, B:189:0x0458, B:158:0x03c3, B:161:0x03d3, B:162:0x03dd, B:139:0x0369, B:141:0x036f, B:143:0x0375, B:148:0x038c, B:153:0x039d, B:155:0x03a5, B:190:0x0459, B:191:0x0460, B:193:0x0463, B:198:0x0478, B:199:0x0480, B:200:0x0481, B:201:0x04aa), top: B:210:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ec A[Catch: all -> 0x040c, TRY_LEAVE, TryCatch #7 {all -> 0x040c, blocks: (B:163:0x03de, B:165:0x03ec, B:176:0x0413), top: B:218:0x03de }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0437 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #2 {all -> 0x0052, blocks: (B:16:0x004d, B:180:0x042f, B:182:0x0437, B:188:0x0450, B:189:0x0458, B:158:0x03c3, B:161:0x03d3, B:162:0x03dd, B:139:0x0369, B:141:0x036f, B:143:0x0375, B:148:0x038c, B:153:0x039d, B:155:0x03a5, B:190:0x0459, B:191:0x0460, B:193:0x0463, B:198:0x0478, B:199:0x0480, B:200:0x0481, B:201:0x04aa), top: B:210:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0481 A[Catch: all -> 0x0052, TryCatch #2 {all -> 0x0052, blocks: (B:16:0x004d, B:180:0x042f, B:182:0x0437, B:188:0x0450, B:189:0x0458, B:158:0x03c3, B:161:0x03d3, B:162:0x03dd, B:139:0x0369, B:141:0x036f, B:143:0x0375, B:148:0x038c, B:153:0x039d, B:155:0x03a5, B:190:0x0459, B:191:0x0460, B:193:0x0463, B:198:0x0478, B:199:0x0480, B:200:0x0481, B:201:0x04aa), top: B:210:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0174 A[Catch: all -> 0x01cc, TryCatch #6 {all -> 0x01cc, blocks: (B:49:0x016e, B:51:0x0174, B:53:0x017a, B:59:0x01ae, B:73:0x01dc, B:80:0x01fa, B:88:0x0220, B:93:0x023a, B:99:0x0265, B:118:0x02ee), top: B:217:0x016e }] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0336 -> B:206:0x033d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object internalReadLineTo(ByteReadChannel byteReadChannel, Appendable appendable, long j, boolean z, boolean z2, Continuation continuation) throws Throwable {
        C03391 c03391;
        ?? r5;
        Object obj;
        Object obj2;
        Source readBuffer;
        Appendable appendable2;
        long j2;
        boolean z3;
        boolean z4;
        Ref$LongRef ref$LongRef;
        Ref$ObjectRef ref$ObjectRef;
        long j3;
        boolean z5;
        long j4;
        long j5;
        long j6;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$LongRef ref$LongRef2;
        boolean z6;
        long j7;
        long j8;
        boolean z7;
        long j9;
        boolean z8;
        Object objInternalReadLineTo$discardCrlfOrCr;
        long j10;
        long j11;
        Appendable appendable3;
        Ref$LongRef ref$LongRef3;
        long jMin;
        ByteReadChannel byteReadChannel2;
        Source source;
        ByteReadChannel byteReadChannel3;
        C03391 c033912;
        Source source2;
        ByteReadChannel byteReadChannel4;
        boolean z9;
        Appendable appendable4;
        Ref$ObjectRef ref$ObjectRef3;
        long j12;
        Ref$LongRef ref$LongRef4;
        long j13;
        byte b;
        Ref$ObjectRef ref$ObjectRef4;
        Appendable appendable5;
        int i;
        ByteReadChannel byteReadChannel5 = byteReadChannel;
        if (!(continuation instanceof C03391) || (r5 = (i = (c03391 = (C03391) continuation).label) & Integer.MIN_VALUE) == 0) {
            c03391 = new C03391(continuation);
        } else {
            c03391.label = i - Integer.MIN_VALUE;
        }
        Object objAwaitContent$default = c03391.result;
        int i2 = c03391.label;
        ?? r6 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i2 == 0) {
            obj2 = r6;
            ResultKt.throwOnFailure(objAwaitContent$default);
            readBuffer = byteReadChannel5.getReadBuffer();
            if (readBuffer.exhausted()) {
                c03391.L$0 = byteReadChannel5;
                appendable2 = appendable;
                c03391.L$1 = appendable2;
                c03391.L$2 = readBuffer;
                j2 = j;
                c03391.J$0 = j2;
                z3 = z;
                c03391.Z$0 = z3;
                z4 = z2;
                c03391.Z$1 = z4;
                c03391.label = 1;
            } else {
                appendable2 = appendable;
                j2 = j;
                z3 = z;
                z4 = z2;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    jMin = c03391.J$4;
                    long j14 = c03391.J$3;
                    long j15 = c03391.J$2;
                    obj2 = r6;
                    long j16 = c03391.J$1;
                    boolean z10 = c03391.Z$1;
                    boolean z11 = c03391.Z$0;
                    long j17 = c03391.J$0;
                    Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) c03391.L$4;
                    z8 = z10;
                    Ref$LongRef ref$LongRef5 = (Ref$LongRef) c03391.L$3;
                    Source source3 = (Source) c03391.L$2;
                    Appendable appendable6 = (Appendable) c03391.L$1;
                    ByteReadChannel byteReadChannel6 = (ByteReadChannel) c03391.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwaitContent$default);
                        z7 = z11;
                        objInternalReadLineTo$discardCrlfOrCr = objAwaitContent$default;
                        byteReadChannel2 = byteReadChannel6;
                        source = source3;
                        ref$LongRef3 = ref$LongRef5;
                        j7 = j16;
                        r5 = ref$ObjectRef5;
                        appendable3 = appendable6;
                        j9 = j17;
                        j11 = j14;
                        j10 = j15;
                        if (!((Boolean) objInternalReadLineTo$discardCrlfOrCr).booleanValue()) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = ref$ObjectRef5;
                        r6 = appendable6;
                    }
                } else if (i2 == 3) {
                    boolean z12 = c03391.Z$1;
                    z5 = c03391.Z$0;
                    long j18 = c03391.J$0;
                    Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) c03391.L$4;
                    Ref$LongRef ref$LongRef6 = (Ref$LongRef) c03391.L$3;
                    Source source4 = (Source) c03391.L$2;
                    Appendable appendable7 = (Appendable) c03391.L$1;
                    ByteReadChannel byteReadChannel7 = (ByteReadChannel) c03391.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwaitContent$default);
                        ref$ObjectRef = ref$ObjectRef6;
                        j3 = j18;
                        ref$LongRef = ref$LongRef6;
                        z4 = z12;
                        byteReadChannel5 = byteReadChannel7;
                        obj2 = r6;
                        try {
                            if (((Boolean) objAwaitContent$default).booleanValue()) {
                                boolean z13 = z4;
                                byteReadChannel4 = byteReadChannel5;
                                z9 = z13;
                                appendable4 = appendable7;
                                source2 = source4;
                                ref$ObjectRef3 = ref$ObjectRef;
                                if (ref$LongRef.element != 0 && byteReadChannel4.isClosedForRead()) {
                                    Long l = new Long(-1L);
                                    Object obj3 = ref$ObjectRef3.element;
                                    if (obj3 != null) {
                                        Buffer buffer = (Buffer) obj3;
                                        appendable4.append(Utf8Kt.commonReadUtf8(buffer, buffer.sizeMut));
                                    }
                                    return l;
                                }
                                j12 = ref$LongRef.element;
                                if (j12 > j3) {
                                    throw new IllegalStateException(("Consumed bytes exceed the limit: " + ref$LongRef.element + " > " + j3 + ". It's an implementation bug, please report it.").toString());
                                }
                                if (j12 != j3) {
                                    if (z9) {
                                        throwEndOfStreamException(j12);
                                        throw new HttpException();
                                    }
                                    Long l2 = new Long(j12);
                                    Object obj4 = ref$ObjectRef3.element;
                                    if (obj4 != null) {
                                        Buffer buffer2 = (Buffer) obj4;
                                        appendable4.append(Utf8Kt.commonReadUtf8(buffer2, buffer2.sizeMut));
                                    }
                                    return l2;
                                }
                                if (j3 == Long.MAX_VALUE) {
                                    throw new TooLongLineException("Max line length exceeded");
                                }
                                if (ByteReadPacketKt.getRemaining(source2) == 0) {
                                    c03391.L$0 = byteReadChannel4;
                                    c03391.L$1 = appendable4;
                                    c03391.L$2 = source2;
                                    c03391.L$3 = ref$LongRef;
                                    c03391.L$4 = ref$ObjectRef3;
                                    c03391.J$0 = j3;
                                    c03391.Z$0 = z5;
                                    c03391.Z$1 = z9;
                                    c03391.label = 4;
                                    objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel4, 0, c03391, 1, null);
                                    if (objAwaitContent$default == obj2) {
                                    }
                                    if (!((Boolean) objAwaitContent$default).booleanValue()) {
                                    }
                                    boolean z14 = z9;
                                    ref$LongRef4 = ref$LongRef;
                                    ByteReadChannel byteReadChannel8 = byteReadChannel4;
                                    Appendable appendable8 = appendable4;
                                    Ref$ObjectRef ref$ObjectRef7 = ref$ObjectRef3;
                                    boolean z15 = z5;
                                    j13 = j3;
                                    b = source2.getBuffer().get(0L);
                                    if (b == 10) {
                                    }
                                } else {
                                    boolean z142 = z9;
                                    ref$LongRef4 = ref$LongRef;
                                    ByteReadChannel byteReadChannel82 = byteReadChannel4;
                                    Appendable appendable82 = appendable4;
                                    Ref$ObjectRef ref$ObjectRef72 = ref$ObjectRef3;
                                    boolean z152 = z5;
                                    j13 = j3;
                                    b = source2.getBuffer().get(0L);
                                    if (b == 10) {
                                    }
                                }
                                return obj2;
                            }
                            appendable2 = appendable7;
                            readBuffer = source4;
                            try {
                                if (ref$LongRef.element < j3 || byteReadChannel5.isClosedForRead()) {
                                    boolean z16 = z5;
                                    source2 = readBuffer;
                                    boolean z17 = z4;
                                    byteReadChannel4 = byteReadChannel5;
                                    z9 = z17;
                                    appendable4 = appendable2;
                                    z5 = z16;
                                    ref$ObjectRef3 = ref$ObjectRef;
                                    if (ref$LongRef.element != 0) {
                                    }
                                    j12 = ref$LongRef.element;
                                    if (j12 > j3) {
                                    }
                                } else {
                                    long j19 = j3 - ref$LongRef.element;
                                    long jIndexOf$default = Utf8Kt.indexOf$default(readBuffer, LF, j19, 2);
                                    boolean z18 = z5;
                                    Source source5 = readBuffer;
                                    long jInternalReadLineTo$scanForSoleCr = internalReadLineTo$scanForSoleCr(source5, z18, jIndexOf$default, j19);
                                    Source source6 = source5;
                                    if (jInternalReadLineTo$scanForSoleCr >= 0) {
                                        internalReadLineTo$appendOrBuffer(ref$ObjectRef, appendable2, source6, ref$LongRef, jInternalReadLineTo$scanForSoleCr);
                                        ByteReadPacketKt.discard(source6, 1L);
                                        Long l3 = new Long(ref$LongRef.element);
                                        Object obj5 = ref$ObjectRef.element;
                                        if (obj5 != null) {
                                            Buffer buffer3 = (Buffer) obj5;
                                            appendable2.append(Utf8Kt.commonReadUtf8(buffer3, buffer3.sizeMut));
                                        }
                                        return l3;
                                    }
                                    if (jIndexOf$default == 0) {
                                        ByteReadPacketKt.discard(source6, 1L);
                                        Long l4 = new Long(ref$LongRef.element);
                                        Object obj6 = ref$ObjectRef.element;
                                        if (obj6 != null) {
                                            Buffer buffer4 = (Buffer) obj6;
                                            appendable2.append(Utf8Kt.commonReadUtf8(buffer4, buffer4.sizeMut));
                                        }
                                        return l4;
                                    }
                                    if (jIndexOf$default > 0) {
                                        long j20 = source6.getBuffer().get(jIndexOf$default - 1) == 13 ? 1L : 0L;
                                        internalReadLineTo$appendOrBuffer(ref$ObjectRef, appendable2, source6, ref$LongRef, jIndexOf$default - j20);
                                        ByteReadPacketKt.discard(source6, j20 + 1);
                                        Long l5 = new Long(ref$LongRef.element);
                                        Object obj7 = ref$ObjectRef.element;
                                        if (obj7 != null) {
                                            Buffer buffer5 = (Buffer) obj7;
                                            appendable2.append(Utf8Kt.commonReadUtf8(buffer5, buffer5.sizeMut));
                                        }
                                        return l5;
                                    }
                                    jMin = Math.min(j19, ByteReadPacketKt.getRemaining(source6));
                                    Ref$LongRef ref$LongRef7 = ref$LongRef;
                                    Object obj8 = obj2;
                                    long j21 = jMin - 1;
                                    Appendable appendable9 = appendable2;
                                    if (source6.getBuffer().get(j21) == 13) {
                                        Ref$ObjectRef ref$ObjectRef8 = ref$ObjectRef;
                                        try {
                                            internalReadLineTo$appendOrBuffer(ref$ObjectRef8, appendable9, source6, ref$LongRef7, j21);
                                            ref$LongRef3 = ref$LongRef7;
                                            c03391.L$0 = byteReadChannel5;
                                            c03391.L$1 = appendable9;
                                            c03391.L$2 = source6;
                                            c03391.L$3 = ref$LongRef3;
                                            c03391.L$4 = ref$ObjectRef;
                                            c03391.J$0 = j3;
                                            c03391.Z$0 = z18;
                                            c03391.Z$1 = z4;
                                            c03391.J$1 = j19;
                                            c03391.J$2 = jIndexOf$default;
                                            c03391.J$3 = jInternalReadLineTo$scanForSoleCr;
                                            c03391.J$4 = jMin;
                                            c03391.label = 2;
                                            objInternalReadLineTo$discardCrlfOrCr = internalReadLineTo$discardCrlfOrCr(source6, byteReadChannel5, z18, c03391);
                                            obj2 = obj8;
                                            if (objInternalReadLineTo$discardCrlfOrCr != obj2) {
                                                z8 = z4;
                                                z7 = z18;
                                                j9 = j3;
                                                j11 = jInternalReadLineTo$scanForSoleCr;
                                                r5 = ref$ObjectRef;
                                                j7 = j19;
                                                appendable3 = appendable9;
                                                byteReadChannel2 = byteReadChannel5;
                                                source = source6;
                                                j10 = jIndexOf$default;
                                                try {
                                                    if (!((Boolean) objInternalReadLineTo$discardCrlfOrCr).booleanValue()) {
                                                        Long l6 = new Long(ref$LongRef3.element);
                                                        Object obj9 = r5.element;
                                                        if (obj9 != null) {
                                                            Buffer buffer6 = (Buffer) obj9;
                                                            appendable3.append(Utf8Kt.commonReadUtf8(buffer6, buffer6.sizeMut));
                                                        }
                                                        return l6;
                                                    }
                                                    try {
                                                        byteReadChannel3 = byteReadChannel2;
                                                        c033912 = c03391;
                                                        internalReadLineTo$bufferBytes(r5, source, ref$LongRef3, 1L);
                                                        if (ref$LongRef2.element < j8 || ByteReadPacketKt.getRemaining(source6) != 0) {
                                                            z4 = z6;
                                                            ref$LongRef = ref$LongRef2;
                                                            ref$ObjectRef = ref$ObjectRef2;
                                                            readBuffer = source6;
                                                            j3 = j8;
                                                            if (ref$LongRef.element < j3) {
                                                            }
                                                            boolean z162 = z5;
                                                            source2 = readBuffer;
                                                            boolean z172 = z4;
                                                            byteReadChannel4 = byteReadChannel5;
                                                            z9 = z172;
                                                            appendable4 = appendable2;
                                                            z5 = z162;
                                                            ref$ObjectRef3 = ref$ObjectRef;
                                                            if (ref$LongRef.element != 0) {
                                                            }
                                                            j12 = ref$LongRef.element;
                                                            if (j12 > j3) {
                                                            }
                                                        } else {
                                                            c03391.L$0 = byteReadChannel5;
                                                            c03391.L$1 = appendable2;
                                                            c03391.L$2 = source6;
                                                            c03391.L$3 = ref$LongRef2;
                                                            c03391.L$4 = ref$ObjectRef2;
                                                            c03391.J$0 = j8;
                                                            c03391.Z$0 = z5;
                                                            c03391.Z$1 = z6;
                                                            c03391.J$1 = j7;
                                                            c03391.J$2 = j4;
                                                            c03391.J$3 = j5;
                                                            c03391.J$4 = j6;
                                                            c03391.label = 3;
                                                            Object objAwaitContent$default2 = ByteReadChannel.awaitContent$default(byteReadChannel5, 0, c03391, 1, null);
                                                            if (objAwaitContent$default2 != obj2) {
                                                                z4 = z6;
                                                                ref$LongRef = ref$LongRef2;
                                                                ref$ObjectRef = ref$ObjectRef2;
                                                                source4 = source6;
                                                                j3 = j8;
                                                                appendable7 = appendable2;
                                                                objAwaitContent$default = objAwaitContent$default2;
                                                                if (((Boolean) objAwaitContent$default).booleanValue()) {
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r6 = appendable2;
                                                        r5 = ref$ObjectRef2;
                                                    }
                                                    c03391 = c033912;
                                                    appendable2 = appendable3;
                                                    ref$LongRef2 = ref$LongRef3;
                                                    z6 = z8;
                                                    j6 = jMin;
                                                    z5 = z7;
                                                    j4 = j10;
                                                    source6 = source;
                                                    ref$ObjectRef2 = r5;
                                                    j8 = j9;
                                                    byteReadChannel5 = byteReadChannel3;
                                                    j5 = j11;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    r6 = appendable3;
                                                }
                                            }
                                            return obj2;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            ref$ObjectRef = ref$ObjectRef8;
                                            appendable2 = appendable9;
                                            r6 = appendable2;
                                            r5 = ref$ObjectRef;
                                            obj = r5.element;
                                            if (obj != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    appendable2 = appendable9;
                                    obj2 = obj8;
                                    internalReadLineTo$bufferBytes(ref$ObjectRef, source6, ref$LongRef7, jMin);
                                    j4 = jIndexOf$default;
                                    j6 = jMin;
                                    j5 = jInternalReadLineTo$scanForSoleCr;
                                    z5 = z18;
                                    j8 = j3;
                                    ref$ObjectRef2 = ref$ObjectRef;
                                    ref$LongRef2 = ref$LongRef7;
                                    z6 = z4;
                                    j7 = j19;
                                    if (ref$LongRef2.element < j8) {
                                        z4 = z6;
                                        ref$LongRef = ref$LongRef2;
                                        ref$ObjectRef = ref$ObjectRef2;
                                        readBuffer = source6;
                                        j3 = j8;
                                    }
                                    if (ref$LongRef.element < j3) {
                                    }
                                    boolean z1622 = z5;
                                    source2 = readBuffer;
                                    boolean z1722 = z4;
                                    byteReadChannel4 = byteReadChannel5;
                                    z9 = z1722;
                                    appendable4 = appendable2;
                                    z5 = z1622;
                                    ref$ObjectRef3 = ref$ObjectRef;
                                    if (ref$LongRef.element != 0) {
                                    }
                                    j12 = ref$LongRef.element;
                                    if (j12 > j3) {
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r6 = appendable7;
                            r5 = ref$ObjectRef;
                            obj = r5.element;
                            if (obj != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        r6 = appendable7;
                        r5 = ref$ObjectRef6;
                    }
                } else {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j13 = c03391.J$0;
                        ref$ObjectRef4 = (Ref$ObjectRef) c03391.L$4;
                        ref$LongRef4 = (Ref$LongRef) c03391.L$3;
                        appendable5 = (Appendable) c03391.L$1;
                        ResultKt.throwOnFailure(objAwaitContent$default);
                        if (((Boolean) objAwaitContent$default).booleanValue()) {
                            Long l7 = new Long(ref$LongRef4.element);
                            Object obj10 = ref$ObjectRef4.element;
                            if (obj10 != null) {
                                Buffer buffer7 = (Buffer) obj10;
                                appendable5.append(Utf8Kt.commonReadUtf8(buffer7, buffer7.sizeMut));
                            }
                            return l7;
                        }
                        throwTooLongLineException(j13);
                        throw new HttpException();
                    }
                    z9 = c03391.Z$1;
                    z5 = c03391.Z$0;
                    long j22 = c03391.J$0;
                    Ref$ObjectRef ref$ObjectRef9 = (Ref$ObjectRef) c03391.L$4;
                    Ref$LongRef ref$LongRef8 = (Ref$LongRef) c03391.L$3;
                    source2 = (Source) c03391.L$2;
                    Appendable appendable10 = (Appendable) c03391.L$1;
                    byteReadChannel4 = (ByteReadChannel) c03391.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwaitContent$default);
                        ref$LongRef = ref$LongRef8;
                        j3 = j22;
                        obj2 = r6;
                        ref$ObjectRef3 = ref$ObjectRef9;
                        appendable4 = appendable10;
                        if (!((Boolean) objAwaitContent$default).booleanValue()) {
                            throwEndOfStreamException(ref$LongRef.element);
                            throw new HttpException();
                        }
                        boolean z1422 = z9;
                        ref$LongRef4 = ref$LongRef;
                        ByteReadChannel byteReadChannel822 = byteReadChannel4;
                        Appendable appendable822 = appendable4;
                        Ref$ObjectRef ref$ObjectRef722 = ref$ObjectRef3;
                        boolean z1522 = z5;
                        j13 = j3;
                        try {
                            b = source2.getBuffer().get(0L);
                            if (b == 10) {
                                ByteReadPacketKt.discard(source2, 1L);
                                Long l8 = new Long(ref$LongRef4.element);
                                Object obj11 = ref$ObjectRef722.element;
                                if (obj11 != null) {
                                    Buffer buffer8 = (Buffer) obj11;
                                    appendable822.append(Utf8Kt.commonReadUtf8(buffer8, buffer8.sizeMut));
                                }
                                return l8;
                            }
                            if (b != 13) {
                                throwTooLongLineException(j13);
                                throw new HttpException();
                            }
                            c03391.L$0 = null;
                            c03391.L$1 = appendable822;
                            c03391.L$2 = null;
                            c03391.L$3 = ref$LongRef4;
                            c03391.L$4 = ref$ObjectRef722;
                            c03391.J$0 = j13;
                            c03391.Z$0 = z1522;
                            c03391.Z$1 = z1422;
                            c03391.label = 5;
                            objAwaitContent$default = internalReadLineTo$discardCrlfOrCr(source2, byteReadChannel822, z1522, c03391);
                            if (objAwaitContent$default != obj2) {
                                ref$ObjectRef4 = ref$ObjectRef722;
                                appendable5 = appendable822;
                                if (((Boolean) objAwaitContent$default).booleanValue()) {
                                }
                                throwTooLongLineException(j13);
                                throw new HttpException();
                            }
                            return obj2;
                        } catch (Throwable th9) {
                            th = th9;
                            r5 = ref$ObjectRef722;
                            r6 = appendable822;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        r5 = ref$ObjectRef9;
                        r6 = appendable10;
                    }
                }
                obj = r5.element;
                if (obj != null) {
                    Buffer buffer9 = (Buffer) obj;
                    r6.append(Utf8Kt.commonReadUtf8(buffer9, buffer9.sizeMut));
                }
                throw th;
            }
            obj2 = r6;
            boolean z19 = c03391.Z$1;
            boolean z20 = c03391.Z$0;
            long j23 = c03391.J$0;
            readBuffer = (Source) c03391.L$2;
            Appendable appendable11 = (Appendable) c03391.L$1;
            ByteReadChannel byteReadChannel9 = (ByteReadChannel) c03391.L$0;
            ResultKt.throwOnFailure(objAwaitContent$default);
            z3 = z20;
            j2 = j23;
            appendable2 = appendable11;
            z4 = z19;
            byteReadChannel5 = byteReadChannel9;
        }
        if (byteReadChannel5.isClosedForRead()) {
            return new Long(-1L);
        }
        ref$LongRef = new Ref$LongRef();
        ref$ObjectRef = new Ref$ObjectRef();
        j3 = j2;
        z5 = z3;
        if (ref$LongRef.element < j3) {
        }
        boolean z16222 = z5;
        source2 = readBuffer;
        boolean z17222 = z4;
        byteReadChannel4 = byteReadChannel5;
        z9 = z17222;
        appendable4 = appendable2;
        z5 = z16222;
        ref$ObjectRef3 = ref$ObjectRef;
        if (ref$LongRef.element != 0) {
        }
        j12 = ref$LongRef.element;
        if (j12 > j3) {
        }
    }

    private static final void internalReadLineTo$appendOrBuffer(Ref$ObjectRef ref$ObjectRef, Appendable appendable, Source source, Ref$LongRef ref$LongRef, long j) throws IOException {
        if (ref$ObjectRef.element != null) {
            internalReadLineTo$bufferBytes(ref$ObjectRef, source, ref$LongRef, j);
        } else if (j > 0) {
            appendable.append(Utf8Kt.readString(source, j));
            ref$LongRef.element += j;
        }
    }

    private static final void internalReadLineTo$bufferBytes(Ref$ObjectRef ref$ObjectRef, Source source, Ref$LongRef ref$LongRef, long j) throws EOFException {
        if (j > 0) {
            Object buffer = ref$ObjectRef.element;
            if (buffer == null) {
                buffer = new Buffer();
                ref$ObjectRef.element = buffer;
            }
            ((Buffer) buffer).write(source, j);
            ref$LongRef.element += j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object internalReadLineTo$discardCrlfOrCr(Source source, ByteReadChannel byteReadChannel, boolean z, Continuation continuation) {
        ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1;
        if (continuation instanceof ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) {
            byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = (ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) continuation;
            int i = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.label = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = new ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1(continuation);
            }
        }
        Object objAwaitContent = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.result;
        int i2 = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitContent);
            if (ByteReadPacketKt.getRemaining(source) < 2) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.L$0 = source;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.L$1 = null;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.Z$0 = z;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.label = 1;
                objAwaitContent = byteReadChannel.awaitContent(2, byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1);
                Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent == obj) {
                    return obj;
                }
            }
            if (source.getBuffer().get(1L) == 10) {
                ByteReadPacketKt.discard(source, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            ByteReadPacketKt.discard(source, 1L);
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.Z$0;
        source = (Source) byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.L$0;
        ResultKt.throwOnFailure(objAwaitContent);
        if (((Boolean) objAwaitContent).booleanValue()) {
            if (source.getBuffer().get(1L) == 10) {
            }
        }
        if (z) {
        }
    }

    private static final long internalReadLineTo$scanForSoleCr(Source source, boolean z, long j, long j2) {
        if (z) {
            return Utf8Kt.indexOf$default(source, CR, j == -1 ? Math.min(j2, ByteReadPacketKt.getRemaining(source) - 1) : j == 0 ? 0L : j - 1, 2);
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object peek(ByteReadChannel byteReadChannel, int i, Continuation continuation) {
        C03401 c03401;
        if (continuation instanceof C03401) {
            c03401 = (C03401) continuation;
            int i2 = c03401.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03401.label = i2 - Integer.MIN_VALUE;
            } else {
                c03401 = new C03401(continuation);
            }
        }
        Object objAwaitContent = c03401.result;
        int i3 = c03401.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwaitContent);
            if (!byteReadChannel.isClosedForRead()) {
                c03401.L$0 = byteReadChannel;
                c03401.I$0 = i;
                c03401.label = 1;
                objAwaitContent = byteReadChannel.awaitContent(i, c03401);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return null;
        }
        if (i3 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = c03401.I$0;
        byteReadChannel = (ByteReadChannel) c03401.L$0;
        ResultKt.throwOnFailure(objAwaitContent);
        if (((Boolean) objAwaitContent).booleanValue()) {
            return new ByteString(Utf8Kt.readByteArray(byteReadChannel.getReadBuffer().peek(), i));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object read(ByteReadChannel byteReadChannel, Function4 function4, Continuation continuation) {
        C03411 c03411;
        int i;
        Function4 function42;
        int i2;
        Segment segment;
        Ref$IntRef ref$IntRef;
        Buffer buffer;
        Ref$IntRef ref$IntRef2;
        int i3;
        if (continuation instanceof C03411) {
            c03411 = (C03411) continuation;
            int i4 = c03411.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03411.label = i4 - Integer.MIN_VALUE;
            } else {
                c03411 = new C03411(continuation);
            }
        }
        Object objInvoke = c03411.result;
        int i5 = c03411.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c03411.L$0 = byteReadChannel;
                c03411.L$1 = function4;
                c03411.I$0 = 0;
                c03411.label = 1;
                if (ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03411, 1, null) != coroutineSingletons) {
                    function42 = function4;
                    i2 = 0;
                }
                return coroutineSingletons;
            }
            i = 0;
            if (!byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            Buffer buffer2 = byteReadChannel.getReadBuffer().getBuffer();
            if (buffer2.exhausted()) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Buffer is empty");
                return null;
            }
            Segment segment2 = buffer2.head;
            segment2.getClass();
            byte[] bArr = segment2.data;
            int i6 = segment2.pos;
            int i7 = segment2.limit;
            Integer num = new Integer(i6);
            Integer num2 = new Integer(i7);
            c03411.L$0 = null;
            c03411.L$1 = null;
            c03411.L$2 = ref$IntRef3;
            c03411.L$3 = null;
            c03411.L$4 = buffer2;
            c03411.L$5 = segment2;
            c03411.L$6 = null;
            c03411.L$7 = ref$IntRef3;
            c03411.I$0 = i;
            c03411.I$1 = 0;
            c03411.I$2 = i7;
            c03411.I$3 = i6;
            c03411.I$4 = 0;
            c03411.label = 2;
            objInvoke = function4.invoke(bArr, num, num2, c03411);
            if (objInvoke != coroutineSingletons) {
                segment = segment2;
                ref$IntRef = ref$IntRef3;
                buffer = buffer2;
                ref$IntRef2 = ref$IntRef;
                ref$IntRef2.element = ((Number) objInvoke).intValue();
                i3 = ref$IntRef.element;
                if (i3 != 0) {
                }
                return new Integer(ref$IntRef.element);
            }
            return coroutineSingletons;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$IntRef2 = (Ref$IntRef) c03411.L$7;
            segment = (Segment) c03411.L$5;
            buffer = (Buffer) c03411.L$4;
            ref$IntRef = (Ref$IntRef) c03411.L$2;
            ResultKt.throwOnFailure(objInvoke);
            ref$IntRef2.element = ((Number) objInvoke).intValue();
            i3 = ref$IntRef.element;
            if (i3 != 0) {
                if (i3 < 0) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned negative read bytes count");
                    return null;
                }
                if (i3 > segment.getSize()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned too many bytes");
                    return null;
                }
                buffer.skip(i3);
            }
            return new Integer(ref$IntRef.element);
        }
        int i8 = c03411.I$0;
        Function4 function43 = (Function4) c03411.L$1;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03411.L$0;
        ResultKt.throwOnFailure(objInvoke);
        function42 = function43;
        i2 = i8;
        byteReadChannel = byteReadChannel2;
        Function4 function44 = function42;
        i = i2;
        function4 = function44;
        if (!byteReadChannel.isClosedForRead()) {
        }
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, Function4 function4, Continuation continuation) {
        if (!byteReadChannel.isClosedForRead()) {
            if (byteReadChannel.getReadBuffer().exhausted()) {
                ByteReadChannel.awaitContent$default(byteReadChannel, 0, continuation, 1, null);
            }
            if (!byteReadChannel.isClosedForRead()) {
                Buffer buffer = byteReadChannel.getReadBuffer().getBuffer();
                if (buffer.exhausted()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Buffer is empty");
                    return null;
                }
                Segment segment = buffer.head;
                segment.getClass();
                int iIntValue = ((Number) function4.invoke(segment.data, Integer.valueOf(segment.pos), Integer.valueOf(segment.limit), null)).intValue();
                if (iIntValue != 0) {
                    if (iIntValue < 0) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned negative read bytes count");
                        return null;
                    }
                    if (iIntValue > segment.getSize()) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned too many bytes");
                        return null;
                    }
                    buffer.skip(iIntValue);
                }
                return Integer.valueOf(iIntValue);
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation) {
        C03421 c03421;
        if (continuation instanceof C03421) {
            c03421 = (C03421) continuation;
            int i3 = c03421.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03421.label = i3 - Integer.MIN_VALUE;
            } else {
                c03421 = new C03421(continuation);
            }
        }
        Object obj = c03421.result;
        int i4 = c03421.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c03421.L$0 = byteReadChannel;
                c03421.L$1 = bArr;
                c03421.I$0 = i;
                c03421.I$1 = i2;
                c03421.label = 1;
                Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03421, 1, null);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i4 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c03421.I$1;
            i = c03421.I$0;
            bArr = (byte[]) c03421.L$1;
            byteReadChannel = (ByteReadChannel) c03421.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return byteReadChannel.isClosedForRead() ? new Integer(-1) : new Integer(InputKt.readAvailable(byteReadChannel.getReadBuffer(), bArr, i, i2));
    }

    public static /* synthetic */ Object readAvailable$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0056 -> B:26:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006c -> B:25:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, long j, Continuation continuation) throws EOFException {
        AnonymousClass3 anonymousClass3;
        Buffer buffer;
        AnonymousClass3 anonymousClass32;
        long j2;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        }
        Object obj = anonymousClass3.result;
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            buffer = new Buffer();
            anonymousClass32 = anonymousClass3;
            j2 = j;
            if (j > 0) {
            }
            return buffer;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = anonymousClass3.J$1;
        long j4 = anonymousClass3.J$0;
        Buffer buffer2 = (Buffer) anonymousClass3.L$1;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) anonymousClass3.L$0;
        ResultKt.throwOnFailure(obj);
        buffer = buffer2;
        j = j3;
        byteReadChannel = byteReadChannel2;
        long j5 = j4;
        anonymousClass32 = anonymousClass3;
        j2 = j5;
        long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        buffer.write(byteReadChannel.getReadBuffer(), jMin);
        j -= jMin;
        if (j > 0 || byteReadChannel.isClosedForRead()) {
            return buffer;
        }
        if (byteReadChannel.getReadBuffer().exhausted()) {
            anonymousClass32.L$0 = byteReadChannel;
            anonymousClass32.L$1 = buffer;
            anonymousClass32.J$0 = j2;
            anonymousClass32.J$1 = j;
            anonymousClass32.label = 1;
            Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, anonymousClass32, 1, null);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitContent$default == coroutineSingletons) {
                return coroutineSingletons;
            }
            long j6 = j2;
            anonymousClass3 = anonymousClass32;
            j4 = j6;
            byteReadChannel2 = byteReadChannel;
            j3 = j;
            buffer2 = buffer;
            buffer = buffer2;
            j = j3;
            byteReadChannel = byteReadChannel2;
            long j52 = j4;
            anonymousClass32 = anonymousClass3;
            j2 = j52;
        }
        long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        buffer.write(byteReadChannel.getReadBuffer(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return buffer;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readByte(ByteReadChannel byteReadChannel, Continuation continuation) {
        C03441 c03441;
        Source readBuffer;
        Source source;
        if (continuation instanceof C03441) {
            c03441 = (C03441) continuation;
            int i = c03441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03441.label = i - Integer.MIN_VALUE;
            } else {
                c03441 = new C03441(continuation);
            }
        }
        Object obj = c03441.result;
        int i2 = c03441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            readBuffer = byteReadChannel.getReadBuffer();
            if (readBuffer.exhausted()) {
                c03441.L$0 = null;
                c03441.L$1 = readBuffer;
                c03441.label = 1;
                Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03441, 1, null);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objAwaitContent$default;
                source = readBuffer;
            }
            return Byte.valueOf(readBuffer.readByte());
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        source = (Source) c03441.L$1;
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        readBuffer = source;
        return Byte.valueOf(readBuffer.readByte());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlinx.io.Sink] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0076 -> B:12:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readByteArray(ByteReadChannel byteReadChannel, int i, Continuation continuation) throws EOFException {
        C03451 c03451;
        int i2;
        Buffer buffer;
        Buffer buffer2;
        int i3;
        if (continuation instanceof C03451) {
            c03451 = (C03451) continuation;
            int i4 = c03451.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03451.label = i4 - Integer.MIN_VALUE;
            } else {
                c03451 = new C03451(continuation);
            }
        }
        Object obj = c03451.result;
        int i5 = c03451.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            i2 = 0;
            buffer = new Buffer();
            buffer2 = buffer;
            i3 = 0;
            if (BytePacketBuilderKt.getSize(buffer) < i) {
            }
        } else {
            if (i5 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = c03451.I$2;
            int i7 = c03451.I$1;
            int i8 = c03451.I$0;
            ?? r3 = (Sink) c03451.L$2;
            Buffer buffer3 = (Buffer) c03451.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03451.L$0;
            ResultKt.throwOnFailure(obj);
            int i9 = i6;
            byteReadChannel = byteReadChannel2;
            Buffer buffer4 = buffer3;
            Buffer buffer5 = r3;
            C03451 c034512 = c03451;
            int i10 = i7;
            i = i8;
            C03451 c034513 = c034512;
            BytePacketBuilderKt.writePacket(buffer5, (Source) obj);
            i3 = i10;
            c03451 = c034513;
            i2 = i9;
            buffer = buffer5;
            buffer2 = buffer4;
            if (BytePacketBuilderKt.getSize(buffer) < i) {
                int size = i - BytePacketBuilderKt.getSize(buffer);
                c03451.L$0 = byteReadChannel;
                c03451.L$1 = buffer2;
                c03451.L$2 = buffer;
                c03451.I$0 = i;
                c03451.I$1 = i3;
                c03451.I$2 = i2;
                c03451.label = 1;
                Object packet = readPacket(byteReadChannel, size, c03451);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (packet == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c034512 = c03451;
                i10 = i3;
                obj = packet;
                buffer4 = buffer2;
                buffer5 = buffer;
                i9 = i2;
                C03451 c0345132 = c034512;
                BytePacketBuilderKt.writePacket(buffer5, (Source) obj);
                i3 = i10;
                c03451 = c0345132;
                i2 = i9;
                buffer = buffer5;
                buffer2 = buffer4;
                if (BytePacketBuilderKt.getSize(buffer) < i) {
                    return Utf8Kt.readByteArray(buffer2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readDouble(ByteReadChannel byteReadChannel, Continuation continuation) throws EOFException {
        C03461 c03461;
        if (continuation instanceof C03461) {
            c03461 = (C03461) continuation;
            int i = c03461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03461.label = i - Integer.MIN_VALUE;
            } else {
                c03461 = new C03461(continuation);
            }
        }
        Object obj = c03461.result;
        int i2 = c03461.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03461.L$0 = byteReadChannel;
            c03461.label = 1;
            Object objAwaitUntilReadable = awaitUntilReadable(byteReadChannel, 8, c03461);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitUntilReadable == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03461.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Source readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Double(Double.longBitsToDouble(readBuffer.readLong()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFloat(ByteReadChannel byteReadChannel, Continuation continuation) throws EOFException {
        C03471 c03471;
        if (continuation instanceof C03471) {
            c03471 = (C03471) continuation;
            int i = c03471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03471.label = i - Integer.MIN_VALUE;
            } else {
                c03471 = new C03471(continuation);
            }
        }
        Object obj = c03471.result;
        int i2 = c03471.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03471.L$0 = byteReadChannel;
            c03471.label = 1;
            Object objAwaitUntilReadable = awaitUntilReadable(byteReadChannel, 4, c03471);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitUntilReadable == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03471.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Source readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Float(Float.intBitsToFloat(readBuffer.readInt()));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:30:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0072 -> B:29:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFully(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation) throws EOFException {
        C03481 c03481;
        int i3;
        int i4;
        if (continuation instanceof C03481) {
            c03481 = (C03481) continuation;
            int i5 = c03481.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c03481.label = i5 - Integer.MIN_VALUE;
            } else {
                c03481 = new C03481(continuation);
            }
        }
        Object obj = c03481.result;
        int i6 = c03481.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i2 > i && byteReadChannel.isClosedForRead()) {
                throw new EOFException("Channel is already closed");
            }
            i3 = i2;
            i4 = i;
            if (i >= i3) {
            }
        } else {
            if (i6 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = c03481.I$2;
            int i8 = c03481.I$1;
            int i9 = c03481.I$0;
            byte[] bArr2 = (byte[]) c03481.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03481.L$0;
            ResultKt.throwOnFailure(obj);
            i3 = i8;
            bArr = bArr2;
            i4 = i9;
            i = i7;
            byteReadChannel = byteReadChannel2;
            if (byteReadChannel.isClosedForRead()) {
                int iMin = Math.min(i3 - i, (int) ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer())) + i;
                Utf8Kt.readTo(byteReadChannel.getReadBuffer(), bArr, i, iMin);
                i = iMin;
                if (i >= i3) {
                    return Unit.INSTANCE;
                }
                if (byteReadChannel.getReadBuffer().exhausted()) {
                    c03481.L$0 = byteReadChannel;
                    c03481.L$1 = bArr;
                    c03481.I$0 = i4;
                    c03481.I$1 = i3;
                    c03481.I$2 = i;
                    c03481.label = 1;
                    Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03481, 1, null);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitContent$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    byteReadChannel2 = byteReadChannel;
                    i7 = i;
                    i9 = i4;
                    bArr2 = bArr;
                    i8 = i3;
                    i3 = i8;
                    bArr = bArr2;
                    i4 = i9;
                    i = i7;
                    byteReadChannel = byteReadChannel2;
                }
                if (byteReadChannel.isClosedForRead()) {
                    throw new EOFException("Channel is already closed");
                }
            }
        }
    }

    public static /* synthetic */ Object readFully$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return readFully(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readInt(ByteReadChannel byteReadChannel, Continuation continuation) throws EOFException {
        C03491 c03491;
        if (continuation instanceof C03491) {
            c03491 = (C03491) continuation;
            int i = c03491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03491.label = i - Integer.MIN_VALUE;
            } else {
                c03491 = new C03491(continuation);
            }
        }
        Object obj = c03491.result;
        int i2 = c03491.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03491.L$0 = byteReadChannel;
            c03491.label = 1;
            Object objAwaitUntilReadable = awaitUntilReadable(byteReadChannel, 4, c03491);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitUntilReadable == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03491.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Integer(byteReadChannel.getReadBuffer().readInt());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readLine(ByteReadChannel byteReadChannel, LineEnding lineEnding, Continuation continuation) {
        C03501 c03501;
        StringBuilder sb;
        if (continuation instanceof C03501) {
            c03501 = (C03501) continuation;
            int i = c03501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03501.label = i - Integer.MIN_VALUE;
            } else {
                c03501 = new C03501(continuation);
            }
        }
        Object obj = c03501.result;
        int i2 = c03501.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb2 = new StringBuilder();
            c03501.L$0 = null;
            c03501.L$1 = null;
            c03501.L$2 = sb2;
            c03501.label = 1;
            Object lineTo = readLineTo(byteReadChannel, sb2, lineEnding, c03501);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (lineTo == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = lineTo;
            sb = sb2;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) c03501.L$2;
            ResultKt.throwOnFailure(obj);
        }
        if (((Number) obj).longValue() >= 0) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readLine$default(ByteReadChannel byteReadChannel, LineEnding lineEnding, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            lineEnding = LineEnding.Default;
        }
        return readLine(byteReadChannel, lineEnding, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readLineStrict(ByteReadChannel byteReadChannel, long j, LineEnding lineEnding, Continuation continuation) {
        C03511 c03511;
        StringBuilder sb;
        if (continuation instanceof C03511) {
            c03511 = (C03511) continuation;
            int i = c03511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03511.label = i - Integer.MIN_VALUE;
            } else {
                c03511 = new C03511(continuation);
            }
        }
        C03511 c035112 = c03511;
        Object lineStrictTo = c035112.result;
        int i2 = c035112.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(lineStrictTo);
            StringBuilder sb2 = new StringBuilder();
            c035112.L$0 = null;
            c035112.L$1 = null;
            c035112.L$2 = sb2;
            c035112.J$0 = j;
            c035112.label = 1;
            lineStrictTo = readLineStrictTo(byteReadChannel, sb2, j, lineEnding, c035112);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (lineStrictTo == coroutineSingletons) {
                return coroutineSingletons;
            }
            sb = sb2;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) c035112.L$2;
            ResultKt.throwOnFailure(lineStrictTo);
        }
        if (((Number) lineStrictTo).longValue() >= 0) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readLineStrict$default(ByteReadChannel byteReadChannel, long j, LineEnding lineEnding, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        if ((i & 2) != 0) {
            lineEnding = LineEnding.Default;
        }
        return readLineStrict(byteReadChannel, j, lineEnding, continuation);
    }

    public static final Object readLineStrictTo(ByteReadChannel byteReadChannel, Appendable appendable, long j, LineEnding lineEnding, Continuation continuation) {
        if (j >= 0) {
            return internalReadLineTo(byteReadChannel, appendable, j, lineEnding == LineEnding.Lenient, true, continuation);
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m(j, "Limit (", ") should be non-negative"));
        return null;
    }

    public static /* synthetic */ Object readLineStrictTo$default(ByteReadChannel byteReadChannel, Appendable appendable, long j, LineEnding lineEnding, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            lineEnding = LineEnding.Default;
        }
        return readLineStrictTo(byteReadChannel, appendable, j2, lineEnding, continuation);
    }

    public static final Object readLineTo(ByteReadChannel byteReadChannel, Appendable appendable, LineEnding lineEnding, Continuation continuation) {
        return internalReadLineTo(byteReadChannel, appendable, Long.MAX_VALUE, lineEnding == LineEnding.Lenient, false, continuation);
    }

    public static /* synthetic */ Object readLineTo$default(ByteReadChannel byteReadChannel, Appendable appendable, LineEnding lineEnding, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            lineEnding = LineEnding.Default;
        }
        return readLineTo(byteReadChannel, appendable, lineEnding, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readLong(ByteReadChannel byteReadChannel, Continuation continuation) throws EOFException {
        C03521 c03521;
        if (continuation instanceof C03521) {
            c03521 = (C03521) continuation;
            int i = c03521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03521.label = i - Integer.MIN_VALUE;
            } else {
                c03521 = new C03521(continuation);
            }
        }
        Object obj = c03521.result;
        int i2 = c03521.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03521.L$0 = byteReadChannel;
            c03521.label = 1;
            Object objAwaitUntilReadable = awaitUntilReadable(byteReadChannel, 8, c03521);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitUntilReadable == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03521.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Long(byteReadChannel.getReadBuffer().readLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0050 -> B:24:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0064 -> B:23:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readPacket(ByteReadChannel byteReadChannel, int i, Continuation continuation) throws EOFException {
        C03531 c03531;
        int i2;
        Buffer buffer;
        if (continuation instanceof C03531) {
            c03531 = (C03531) continuation;
            int i3 = c03531.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03531.label = i3 - Integer.MIN_VALUE;
            } else {
                c03531 = new C03531(continuation);
            }
        }
        Object obj = c03531.result;
        int i4 = c03531.label;
        if (i4 != 0) {
            if (i4 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = c03531.I$0;
            buffer = (Buffer) c03531.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03531.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i5;
            byteReadChannel = byteReadChannel2;
            if (!byteReadChannel.isClosedForRead()) {
                long j = i2;
                if (ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()) > j - buffer.sizeMut) {
                    byteReadChannel.getReadBuffer().readTo(buffer, j - buffer.sizeMut);
                } else {
                    Boxing.boxLong(byteReadChannel.getReadBuffer().transferTo(buffer));
                }
                if (buffer.sizeMut < i2) {
                    if (byteReadChannel.getReadBuffer().exhausted()) {
                        c03531.L$0 = byteReadChannel;
                        c03531.L$1 = buffer;
                        c03531.I$0 = i2;
                        c03531.label = 1;
                        Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03531, 1, null);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objAwaitContent$default == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        byteReadChannel2 = byteReadChannel;
                        i5 = i2;
                        i2 = i5;
                        byteReadChannel = byteReadChannel2;
                    }
                    if (!byteReadChannel.isClosedForRead()) {
                    }
                }
            }
            if (buffer.sizeMut < i2) {
                return buffer;
            }
            throw new EOFException(IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m2m(i2, "Not enough data available, required ", " bytes but only "), buffer.sizeMut, " available"));
        }
        ResultKt.throwOnFailure(obj);
        i2 = i;
        buffer = new Buffer();
        if (buffer.sizeMut < i2) {
        }
        if (buffer.sizeMut < i2) {
        }
    }

    @Deprecated
    public static final Object readRemaining(ByteReadChannel byteReadChannel, Continuation continuation) {
        return readBuffer(byteReadChannel, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readShort(ByteReadChannel byteReadChannel, Continuation continuation) throws EOFException {
        C03541 c03541;
        if (continuation instanceof C03541) {
            c03541 = (C03541) continuation;
            int i = c03541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03541.label = i - Integer.MIN_VALUE;
            } else {
                c03541 = new C03541(continuation);
            }
        }
        Object obj = c03541.result;
        int i2 = c03541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c03541.L$0 = byteReadChannel;
            c03541.label = 1;
            Object objAwaitUntilReadable = awaitUntilReadable(byteReadChannel, 2, c03541);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objAwaitUntilReadable == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c03541.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new Short(byteReadChannel.getReadBuffer().readShort());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0054 -> B:41:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006a -> B:30:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readTo(ByteReadChannel byteReadChannel, RawSink rawSink, long j, Continuation continuation) throws Throwable {
        C03551 c03551;
        C03551 c035512;
        long j2;
        Throwable th;
        if (continuation instanceof C03551) {
            c03551 = (C03551) continuation;
            int i = c03551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03551.label = i - Integer.MIN_VALUE;
            } else {
                c03551 = new C03551(continuation);
            }
        }
        Object obj = c03551.result;
        int i2 = c03551.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c035512 = c03551;
            j2 = j;
            if (byteReadChannel.isClosedForRead()) {
            }
            rethrowCloseCauseIfNeeded(byteReadChannel);
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j3 = c03551.J$1;
        long j4 = c03551.J$0;
        RawSink rawSink2 = (RawSink) c03551.L$1;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03551.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            c035512 = c03551;
            long j5 = j3;
            rawSink = rawSink2;
            j2 = j4;
            byteReadChannel = byteReadChannel2;
            j = j5;
        } catch (Throwable th2) {
            th = th2;
            byteReadChannel2.cancel(th);
            rawSink2.close();
            throw th;
        }
        try {
            long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            byteReadChannel.getReadBuffer().readTo(rawSink, jMin);
            j -= jMin;
            rawSink.flush();
            if (!byteReadChannel.isClosedForRead() || j <= 0) {
                rethrowCloseCauseIfNeeded(byteReadChannel);
                return new Long(j2 - j);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c035512.L$0 = byteReadChannel;
                c035512.L$1 = rawSink;
                c035512.J$0 = j2;
                c035512.J$1 = j;
                c035512.label = 1;
                Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c035512, 1, null);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
                byteReadChannel2 = byteReadChannel;
                long j6 = j2;
                rawSink2 = rawSink;
                j3 = j;
                c03551 = c035512;
                j4 = j6;
                c035512 = c03551;
                long j52 = j3;
                rawSink = rawSink2;
                j2 = j4;
                byteReadChannel = byteReadChannel2;
                j = j52;
            }
            long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            byteReadChannel.getReadBuffer().readTo(rawSink, jMin2);
            j -= jMin2;
            rawSink.flush();
            if (byteReadChannel.isClosedForRead()) {
            }
            rethrowCloseCauseIfNeeded(byteReadChannel);
            return new Long(j2 - j);
        } catch (Throwable th3) {
            byteReadChannel2 = byteReadChannel;
            rawSink2 = rawSink;
            th = th3;
            byteReadChannel2.cancel(th);
            rawSink2.close();
            throw th;
        }
    }

    public static /* synthetic */ Object readTo$default(ByteReadChannel byteReadChannel, RawSink rawSink, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return readTo(byteReadChannel, rawSink, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readUTF8Line(ByteReadChannel byteReadChannel, int i, Continuation continuation) {
        C03561 c03561;
        StringBuilder sb;
        if (continuation instanceof C03561) {
            c03561 = (C03561) continuation;
            int i2 = c03561.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03561.label = i2 - Integer.MIN_VALUE;
            } else {
                c03561 = new C03561(continuation);
            }
        }
        Object obj = c03561.result;
        int i3 = c03561.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb2 = new StringBuilder();
            c03561.L$0 = null;
            c03561.L$1 = sb2;
            c03561.I$0 = i;
            c03561.label = 1;
            Object uTF8LineTo = readUTF8LineTo(byteReadChannel, sb2, i, c03561);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (uTF8LineTo == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = uTF8LineTo;
            sb = sb2;
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) c03561.L$1;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readUTF8Line$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8Line(byteReadChannel, i, continuation);
    }

    @Deprecated
    public static final Object readUTF8LineTo(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation continuation) {
        return m1837readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, LineEndingMode.INSTANCE.m1850getAnyf0jXZW8(), continuation);
    }

    public static /* synthetic */ Object readUTF8LineTo$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8LineTo(byteReadChannel, appendable, i, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Deprecated
    /* renamed from: readUTF8LineTo-RRvyBJ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1837readUTF8LineToRRvyBJ8(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation continuation) throws EOFException {
        C03572 c03572;
        if (continuation instanceof C03572) {
            c03572 = (C03572) continuation;
            int i3 = c03572.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03572.label = i3 - Integer.MIN_VALUE;
            } else {
                c03572 = new C03572(continuation);
            }
        }
        C03572 c035722 = c03572;
        Object lineStrictTo = c035722.result;
        int i4 = c035722.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(lineStrictTo);
                long j = i;
                LineEnding lineEnding = LineEndingMode.m1843containslTjpP64(i2, LineEndingMode.INSTANCE.m1851getCRf0jXZW8()) ? LineEnding.Lenient : LineEnding.Default;
                c035722.L$0 = null;
                c035722.L$1 = null;
                c035722.I$0 = i;
                c035722.I$1 = i2;
                c035722.label = 1;
                lineStrictTo = readLineStrictTo(byteReadChannel, appendable, j, lineEnding, c035722);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (lineStrictTo == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i4 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(lineStrictTo);
            }
            return Boolean.valueOf(((Number) lineStrictTo).longValue() >= 0);
        } catch (EOFException e) {
            String message = e.getMessage();
            if (message == null || !StringsKt__StringsJVMKt.startsWith(message, "Unexpected end of stream after reading", false)) {
                throw e;
            }
            return Boolean.TRUE;
        }
    }

    /* renamed from: readUTF8LineTo-RRvyBJ8$default, reason: not valid java name */
    public static /* synthetic */ Object m1838readUTF8LineToRRvyBJ8$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 4) != 0) {
            i2 = LineEndingMode.INSTANCE.m1850getAnyf0jXZW8();
        }
        return m1837readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, i2, continuation);
    }

    public static final Object readUntil(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation continuation) {
        return new ByteChannelScanner(byteReadChannel, byteString, byteWriteChannel, j).findNext$ktor_io(z, continuation);
    }

    public static /* synthetic */ Object readUntil$default(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = false;
        }
        return readUntil(byteReadChannel, byteString, byteWriteChannel, j2, z, continuation);
    }

    public static final ReaderJob reader(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ByteChannel byteChannel, Function2 function2) {
        coroutineScope.getClass();
        coroutineContext.getClass();
        byteChannel.getClass();
        function2.getClass();
        StandaloneCoroutine standaloneCoroutineLaunch$default = AwaitKt.launch$default(coroutineScope, coroutineContext, null, new ByteReadChannelOperationsKt$reader$job$1(function2, byteChannel, null), 2);
        standaloneCoroutineLaunch$default.invokeOnCompletion(new ByteChannelUtilsKt$$ExternalSyntheticLambda1(byteChannel, (byte) 1));
        return new ReaderJob(CloseHookByteWriteChannelKt.onClose(byteChannel, new C03581(standaloneCoroutineLaunch$default, null)), standaloneCoroutineLaunch$default);
    }

    public static /* synthetic */ ReaderJob reader$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return reader(coroutineScope, coroutineContext, z, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$0$0(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForRead()) {
            byteChannel.cancel(th);
        }
        return Unit.INSTANCE;
    }

    public static final void rethrowCloseCauseIfNeeded(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (discard(r6, r7, r0) == r5) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object skipIfFound(ByteReadChannel byteReadChannel, ByteString byteString, Continuation continuation) {
        C03591 c03591;
        if (continuation instanceof C03591) {
            c03591 = (C03591) continuation;
            int i = c03591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03591.label = i - Integer.MIN_VALUE;
            } else {
                c03591 = new C03591(continuation);
            }
        }
        Object objPeek = c03591.result;
        int i2 = c03591.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPeek);
            int length = byteString.data.length;
            c03591.L$0 = byteReadChannel;
            c03591.L$1 = byteString;
            c03591.label = 1;
            objPeek = peek(byteReadChannel, length, c03591);
            if (objPeek != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objPeek);
            return Boolean.TRUE;
        }
        byteString = (ByteString) c03591.L$1;
        byteReadChannel = (ByteReadChannel) c03591.L$0;
        ResultKt.throwOnFailure(objPeek);
        if (!Intrinsics.areEqual(objPeek, byteString)) {
            return Boolean.FALSE;
        }
        long length2 = byteString.data.length;
        c03591.L$0 = null;
        c03591.L$1 = null;
        c03591.label = 2;
    }

    private static final Void throwEndOfStreamException(long j) throws EOFException {
        throw new EOFException(IntIntPair$$ExternalSyntheticOutline0.m(j, "Unexpected end of stream after reading ", " bytes"));
    }

    private static final Void throwTooLongLineException(long j) throws TooLongLineException {
        throw new TooLongLineException(IntIntPair$$ExternalSyntheticOutline0.m(j, "Line exceeds limit of ", " bytes"));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, Continuation continuation) {
        C03601 c03601;
        if (continuation instanceof C03601) {
            c03601 = (C03601) continuation;
            int i = c03601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03601.label = i - Integer.MIN_VALUE;
            } else {
                c03601 = new C03601(continuation);
            }
        }
        Object buffer = c03601.result;
        int i2 = c03601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(buffer);
            c03601.L$0 = null;
            c03601.label = 1;
            buffer = readBuffer(byteReadChannel, c03601);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (buffer == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(buffer);
        }
        return BuffersKt.readBytes$default((Buffer) buffer, 0, 1, null);
    }

    @Deprecated
    public static final Object readRemaining(ByteReadChannel byteReadChannel, long j, Continuation continuation) {
        return readBuffer(byteReadChannel, j, continuation);
    }

    public static final void rethrowCloseCauseIfNeeded(ByteWriteChannel byteWriteChannel) throws Throwable {
        byteWriteChannel.getClass();
        Throwable closedCause = byteWriteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static final void rethrowCloseCauseIfNeeded(ByteChannel byteChannel) throws Throwable {
        byteChannel.getClass();
        Throwable closedCause = byteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static final ReaderJob reader(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z, Function2 function2) {
        coroutineScope.getClass();
        coroutineContext.getClass();
        function2.getClass();
        return reader(coroutineScope, coroutineContext, new ByteChannel(z), function2);
    }

    public static /* synthetic */ void getAvailableForRead$annotations(ByteReadChannel byteReadChannel) {
    }

    public static /* synthetic */ void getAvailableForWrite$annotations(ByteWriteChannel byteWriteChannel) {
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, int i, Function1 function1) {
        byteReadChannel.getClass();
        function1.getClass();
        if (i <= 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("min should be positive");
            return 0;
        }
        if (i <= 1048576) {
            if (getAvailableForRead(byteReadChannel) < i) {
                return -1;
            }
            return ((Number) function1.invoke(byteReadChannel.getReadBuffer().getBuffer())).intValue();
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m(i, "Min(", ") shouldn't be greater than 1048576"));
        return 0;
    }

    @Deprecated
    public static final Object readBuffer(ByteReadChannel byteReadChannel, int i, Continuation continuation) {
        return readBuffer(byteReadChannel, i, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004a -> B:24:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005c -> B:23:0x005e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, Continuation continuation) {
        C03431 c03431;
        Buffer buffer;
        if (continuation instanceof C03431) {
            c03431 = (C03431) continuation;
            int i = c03431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03431.label = i - Integer.MIN_VALUE;
            } else {
                c03431 = new C03431(continuation);
            }
        }
        Object obj = c03431.result;
        int i2 = c03431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            buffer = new Buffer();
            if (!byteReadChannel.isClosedForRead()) {
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Buffer buffer2 = (Buffer) c03431.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c03431.L$0;
            ResultKt.throwOnFailure(obj);
            buffer = buffer2;
            byteReadChannel = byteReadChannel2;
            buffer.transferFrom(byteReadChannel.getReadBuffer());
            if (!byteReadChannel.isClosedForRead()) {
                if (byteReadChannel.getReadBuffer().exhausted()) {
                    c03431.L$0 = byteReadChannel;
                    c03431.L$1 = buffer;
                    c03431.label = 1;
                    Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03431, 1, null);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objAwaitContent$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    byteReadChannel2 = byteReadChannel;
                    buffer2 = buffer;
                    buffer = buffer2;
                    byteReadChannel = byteReadChannel2;
                }
                buffer.transferFrom(byteReadChannel.getReadBuffer());
                if (!byteReadChannel.isClosedForRead()) {
                }
            } else {
                rethrowCloseCauseIfNeeded(byteReadChannel);
                return buffer;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.awaitContent$default(r11, 0, r1, 1, null) != r8) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #1 {all -> 0x00b9, blocks: (B:27:0x0083, B:29:0x0089), top: B:54:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b6 -> B:20:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) throws Throwable {
        C03351 c03351;
        ByteReadChannel byteReadChannel2;
        long j;
        long j2;
        C03351 c033512;
        ByteReadChannel byteReadChannel3;
        long j3;
        ByteWriteChannel byteWriteChannel2;
        if (continuation instanceof C03351) {
            c03351 = (C03351) continuation;
            int i = c03351.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03351.label = i - Integer.MIN_VALUE;
            } else {
                c03351 = new C03351(continuation);
            }
        }
        Object obj = c03351.result;
        ?? r2 = c03351.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel;
                j2 = 0;
                c033512 = c03351;
                byteReadChannel3 = byteReadChannel;
                if (byteReadChannel3.isClosedForRead()) {
                }
                return coroutineSingletons;
            }
            if (r2 == 1) {
                j = c03351.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c03351.L$1;
                byteReadChannel2 = (ByteReadChannel) c03351.L$0;
                ResultKt.throwOnFailure(obj);
                r2 = byteWriteChannel3;
                c03351.L$0 = byteReadChannel2;
                c03351.L$1 = r2;
                c03351.J$0 = j;
                c03351.label = 2;
                byteWriteChannel2 = r2;
            } else {
                if (r2 != 2) {
                    if (r2 == 3) {
                        j3 = c03351.J$0;
                        ResultKt.throwOnFailure(obj);
                        return new Long(j3);
                    }
                    if (r2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) c03351.L$2;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                j = c03351.J$0;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) c03351.L$1;
                byteReadChannel2 = (ByteReadChannel) c03351.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel2 = byteWriteChannel4;
                long j4 = j;
                c033512 = c03351;
                byteReadChannel3 = byteReadChannel2;
                j2 = j4;
                r2 = byteWriteChannel2;
                try {
                    if (byteReadChannel3.isClosedForRead()) {
                        long jTransferTo = j2 + byteReadChannel3.getReadBuffer().transferTo(r2.getWriteBuffer());
                        c033512.L$0 = byteReadChannel3;
                        c033512.L$1 = r2;
                        c033512.J$0 = jTransferTo;
                        c033512.label = 1;
                        if (r2.flush(c033512) != coroutineSingletons) {
                            byteReadChannel2 = byteReadChannel3;
                            c03351 = c033512;
                            j = jTransferTo;
                            r2 = r2;
                            c03351.L$0 = byteReadChannel2;
                            c03351.L$1 = r2;
                            c03351.J$0 = j;
                            c03351.label = 2;
                            byteWriteChannel2 = r2;
                        }
                    } else {
                        c033512.L$0 = null;
                        c033512.L$1 = null;
                        c033512.J$0 = j2;
                        c033512.label = 3;
                        if (r2.flush(c033512) != coroutineSingletons) {
                            j3 = j2;
                            return new Long(j3);
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    byteReadChannel2 = byteReadChannel3;
                    c03351 = c033512;
                    j = j2;
                    try {
                        byteReadChannel2.cancel(th);
                        ByteWriteChannelOperationsKt.close(r2, th);
                        throw th;
                    } catch (Throwable th3) {
                        c03351.L$0 = null;
                        c03351.L$1 = null;
                        c03351.L$2 = th3;
                        c03351.J$0 = j;
                        c03351.label = 4;
                        if (r2.flush(c03351) != coroutineSingletons) {
                            throw th3;
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
