package io.ktor.util.cio;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.CharsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.Utf8Kt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljava/io/File;", "", "start", "endInclusive", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", "readChannel", "(Ljava/io/File;JJLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/channels/SeekableByteChannel;", "Lio/ktor/utils/io/WriterScope;", "writerScope", "", "writeToScope", "(Ljava/nio/channels/SeekableByteChannel;Lio/ktor/utils/io/WriterScope;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "(Ljava/io/File;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteWriteChannel;", "ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileChannelsKt {

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt$writeChannel$1", f = "FileChannels.kt", l = {111}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.util.cio.FileChannelsKt$writeChannel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ File $this_writeChannel;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(File file, Continuation continuation) {
            super(2, continuation);
            this.$this_writeChannel = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_writeChannel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation continuation) {
            return ((AnonymousClass1) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Closeable closeable;
            RandomAccessFile randomAccessFile;
            ReaderScope readerScope = (ReaderScope) this.L$0;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.$this_writeChannel, "rw");
                try {
                    ByteReadChannel channel = readerScope.getChannel();
                    FileChannel channel2 = randomAccessFile2.getChannel();
                    channel2.getClass();
                    this.L$0 = null;
                    this.L$1 = randomAccessFile2;
                    this.L$2 = randomAccessFile2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objCopyTo$default = ByteReadChannelOperations_jvmKt.copyTo$default(channel, channel2, 0L, this, 2, null);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objCopyTo$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    randomAccessFile = randomAccessFile2;
                    obj = objCopyTo$default;
                    closeable = randomAccessFile;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = randomAccessFile2;
                    throw th;
                }
            } else {
                if (i != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                randomAccessFile = (RandomAccessFile) this.L$2;
                closeable = (Closeable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CharsKt.closeFinally(closeable, th);
                        throw th4;
                    }
                }
            }
            randomAccessFile.setLength(((Number) obj).longValue());
            CharsKt.closeFinally(closeable, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt", f = "FileChannels.kt", l = {149, 185}, m = "writeToScope", v = 1)
    /* renamed from: io.ktor.util.cio.FileChannelsKt$writeToScope$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03281 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C03281(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileChannelsKt.writeToScope(null, null, 0L, 0L, this);
        }
    }

    public static final ByteReadChannel readChannel(File file, long j, long j2, CoroutineContext coroutineContext) {
        file.getClass();
        coroutineContext.getClass();
        long length = file.length();
        byte b = 0;
        SynchronizedLazyImpl synchronizedLazyImpl = new SynchronizedLazyImpl(new FileChannelsKt$$ExternalSyntheticLambda0(file, b));
        WriterJob writerJobWriter = ByteWriteChannelOperationsKt.writer((CoroutineScope) AwaitKt.CoroutineScope(coroutineContext), new CoroutineName("file-reader").plus(coroutineContext), false, (Function2) new FileChannelsKt$readChannel$writer$1(j, j2, length, synchronizedLazyImpl, null));
        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter, new FileChannelsKt$$ExternalSyntheticLambda1(synchronizedLazyImpl, file, b));
        return writerJobWriter.getChannel();
    }

    public static ByteReadChannel readChannel$default(File file, long j, long j2, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = -1;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            coroutineContext = DefaultIoScheduler.INSTANCE;
        }
        return readChannel(file, j3, j4, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessFile readChannel$lambda$0(File file) {
        return new RandomAccessFile(file, "r");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readChannel$lambda$1(Lazy lazy, File file, Throwable th) {
        if (lazy.isInitialized()) {
            try {
                ((RandomAccessFile) lazy.getValue()).close();
            } catch (Throwable unused) {
            }
        }
        return Unit.INSTANCE;
    }

    public static final ByteWriteChannel writeChannel(File file, CoroutineContext coroutineContext) {
        file.getClass();
        coroutineContext.getClass();
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, new CoroutineName("file-writer").plus(coroutineContext), true, (Function2) new AnonymousClass1(file, null)).getChannel();
    }

    public static ByteWriteChannel writeChannel$default(File file, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            coroutineContext = DefaultIoScheduler.INSTANCE;
        }
        return writeChannel(file, coroutineContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x013e -> B:44:0x0143). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0239 -> B:78:0x023c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeToScope(SeekableByteChannel seekableByteChannel, WriterScope writerScope, long j, long j2, Continuation continuation) throws IOException {
        C03281 c03281;
        Object obj;
        SeekableByteChannel seekableByteChannel2;
        String str;
        String str2;
        Ref$BooleanRef ref$BooleanRef;
        C03281 c032812;
        Ref$LongRef ref$LongRef;
        ByteWriteChannel byteWriteChannel;
        int i;
        long j3;
        C03281 c032813;
        ByteWriteChannel channel;
        Ref$BooleanRef ref$BooleanRef2;
        int i2;
        long j4;
        int i3;
        ByteBuffer byteBuffer;
        long j5 = j;
        if (continuation instanceof C03281) {
            c03281 = (C03281) continuation;
            int i4 = c03281.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03281.label = i4 - Integer.MIN_VALUE;
            } else {
                c03281 = new C03281(continuation);
            }
        }
        Object obj2 = c03281.result;
        int i5 = c03281.label;
        String str3 = ". Should be in 0..";
        String str4 = "Invalid number of bytes written: ";
        int i6 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i5 == 0) {
            obj = null;
            ResultKt.throwOnFailure(obj2);
            if (j5 > 0) {
                seekableByteChannel2 = seekableByteChannel;
                seekableByteChannel2.position(j5);
            } else {
                seekableByteChannel2 = seekableByteChannel;
            }
            if (j2 == -1) {
                c032813 = c03281;
                channel = writerScope.getChannel();
                ref$BooleanRef2 = new Ref$BooleanRef();
                i2 = 0;
                j4 = j2;
                if (!ref$BooleanRef2.element) {
                }
                return Unit.INSTANCE;
            }
            str = ". Should be in 0..";
            str2 = "Invalid number of bytes written: ";
            Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            ref$LongRef2.element = j5;
            ByteWriteChannel channel2 = writerScope.getChannel();
            ref$BooleanRef = new Ref$BooleanRef();
            c032812 = c03281;
            ref$LongRef = ref$LongRef2;
            byteWriteChannel = channel2;
            i = 0;
            j3 = j2;
            if (!ref$BooleanRef.element) {
            }
            return Unit.INSTANCE;
        }
        if (i5 == 1) {
            int i7 = c03281.I$0;
            long j6 = c03281.J$1;
            long j7 = c03281.J$0;
            Ref$BooleanRef ref$BooleanRef3 = (Ref$BooleanRef) c03281.L$3;
            channel = (ByteWriteChannel) c03281.L$2;
            SeekableByteChannel seekableByteChannel3 = (SeekableByteChannel) c03281.L$0;
            ResultKt.throwOnFailure(obj2);
            String str5 = ". Should be in 0..";
            String str6 = "Invalid number of bytes written: ";
            seekableByteChannel2 = seekableByteChannel3;
            i2 = i7;
            ref$BooleanRef2 = ref$BooleanRef3;
            c032813 = c03281;
            j4 = j6;
            j5 = j7;
            str4 = str6;
            str3 = str5;
            i6 = 1;
            obj = null;
            if (!ref$BooleanRef2.element) {
                Buffer buffer = channel.getWriteBuffer().getBuffer();
                Segment segmentWritableSegment = buffer.writableSegment(i6);
                int i8 = i6;
                byte[] bArr = segmentWritableSegment.data;
                int i9 = segmentWritableSegment.limit;
                str5 = str3;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i9, bArr.length - i9);
                byteBufferWrap.getClass();
                ref$BooleanRef2.element = (seekableByteChannel2.read(byteBufferWrap) != -1 ? i8 : 0) ^ 1;
                int iPosition = byteBufferWrap.position() - i9;
                if (iPosition == i8) {
                    segmentWritableSegment.limit += iPosition;
                    str6 = str4;
                    buffer.sizeMut += iPosition;
                } else {
                    str6 = str4;
                    if (iPosition < 0 || iPosition > segmentWritableSegment.getRemainingCapacity()) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m(IntIntPair$$ExternalSyntheticOutline0.m2m(iPosition, str6, str5), segmentWritableSegment.getRemainingCapacity());
                        return null;
                    }
                    if (iPosition != 0) {
                        segmentWritableSegment.limit += iPosition;
                        buffer.sizeMut += iPosition;
                    } else if (Utf8Kt.isEmpty(segmentWritableSegment)) {
                        buffer.recycleTail();
                    }
                }
                c032813.L$0 = seekableByteChannel2;
                c032813.L$1 = obj;
                c032813.L$2 = channel;
                c032813.L$3 = ref$BooleanRef2;
                c032813.J$0 = j5;
                c032813.J$1 = j4;
                c032813.I$0 = i2;
                c032813.label = 1;
                if (channel.flush(c032813) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str4 = str6;
                str3 = str5;
                i6 = 1;
                obj = null;
                if (!ref$BooleanRef2.element) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i5 != 2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i10 = c03281.I$0;
        long j8 = c03281.J$1;
        long j9 = c03281.J$0;
        Ref$BooleanRef ref$BooleanRef4 = (Ref$BooleanRef) c03281.L$4;
        byteWriteChannel = (ByteWriteChannel) c03281.L$3;
        Ref$LongRef ref$LongRef3 = (Ref$LongRef) c03281.L$2;
        SeekableByteChannel seekableByteChannel4 = (SeekableByteChannel) c03281.L$0;
        ResultKt.throwOnFailure(obj2);
        c032812 = c03281;
        seekableByteChannel2 = seekableByteChannel4;
        String str7 = ". Should be in 0..";
        String str8 = "Invalid number of bytes written: ";
        j3 = j8;
        i = i10;
        ref$BooleanRef = ref$BooleanRef4;
        j5 = j9;
        CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
        ref$LongRef = ref$LongRef3;
        coroutineSingletons = coroutineSingletons2;
        str = str7;
        str2 = str8;
        if (!ref$BooleanRef.element) {
            Buffer buffer2 = byteWriteChannel.getWriteBuffer().getBuffer();
            Segment segmentWritableSegment2 = buffer2.writableSegment(1);
            byte[] bArr2 = segmentWritableSegment2.data;
            str7 = str;
            int i11 = segmentWritableSegment2.limit;
            str8 = str2;
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2, i11, bArr2.length - i11);
            byteBufferWrap2.getClass();
            CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
            long j10 = (j3 - ref$LongRef.element) + 1;
            int i12 = i;
            if (j10 < byteBufferWrap2.remaining()) {
                int iLimit = byteBufferWrap2.limit();
                byteBufferWrap2.limit(byteBufferWrap2.position() + ((int) j10));
                i3 = seekableByteChannel2.read(byteBufferWrap2);
                byteBufferWrap2.limit(iLimit);
            } else {
                i3 = seekableByteChannel2.read(byteBufferWrap2);
            }
            if (i3 > 0) {
                byteBuffer = byteBufferWrap2;
                ref$LongRef.element += i3;
            } else {
                byteBuffer = byteBufferWrap2;
            }
            ref$BooleanRef.element = !(i3 != -1 && ref$LongRef.element <= j3);
            int iPosition2 = byteBuffer.position() - i11;
            if (iPosition2 == 1) {
                segmentWritableSegment2.limit += iPosition2;
                buffer2.sizeMut += iPosition2;
            } else {
                if (iPosition2 < 0 || iPosition2 > segmentWritableSegment2.getRemainingCapacity()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m(IntIntPair$$ExternalSyntheticOutline0.m2m(iPosition2, str8, str7), segmentWritableSegment2.getRemainingCapacity());
                    return null;
                }
                if (iPosition2 != 0) {
                    segmentWritableSegment2.limit += iPosition2;
                    buffer2.sizeMut += iPosition2;
                } else if (Utf8Kt.isEmpty(segmentWritableSegment2)) {
                    buffer2.recycleTail();
                }
            }
            c032812.L$0 = seekableByteChannel2;
            c032812.L$1 = null;
            c032812.L$2 = ref$LongRef;
            c032812.L$3 = byteWriteChannel;
            c032812.L$4 = ref$BooleanRef;
            c032812.J$0 = j5;
            c032812.J$1 = j3;
            i = i12;
            c032812.I$0 = i;
            c032812.label = 2;
            coroutineSingletons2 = coroutineSingletons3;
            if (byteWriteChannel.flush(c032812) == coroutineSingletons2) {
                return coroutineSingletons2;
            }
            coroutineSingletons = coroutineSingletons2;
            str = str7;
            str2 = str8;
            if (!ref$BooleanRef.element) {
            }
        }
        return Unit.INSTANCE;
    }
}
