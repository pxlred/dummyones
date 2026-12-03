package io.ktor.utils.io.jvm.javaio;

import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.Utf8Kt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a&\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/io/OutputStream;", "out", "", "limit", "copyTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/io/OutputStream;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WritingKt {

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.jvm.javaio.WritingKt", f = "Writing.kt", l = {25}, m = "copyTo", v = 1)
    /* renamed from: io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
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
            return WritingKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005a -> B:26:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0070 -> B:25:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, OutputStream outputStream, long j, Continuation continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        AnonymousClass1 anonymousClass12;
        long j2;
        long j3;
        ByteReadChannel byteReadChannel2;
        OutputStream outputStream2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        Object obj2 = null;
        long j4 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j < 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) Format$$ExternalSyntheticOutline0.m(j, "Limit shouldn't be negative: "));
                return null;
            }
            anonymousClass12 = anonymousClass1;
            j2 = 0;
            j3 = j;
            byteReadChannel2 = byteReadChannel;
            outputStream2 = outputStream;
            if (byteReadChannel2.isClosedForRead()) {
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j5 = anonymousClass1.J$1;
            long j6 = anonymousClass1.J$0;
            OutputStream outputStream3 = (OutputStream) anonymousClass1.L$1;
            ByteReadChannel byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            OutputStream outputStream4 = outputStream3;
            anonymousClass12 = anonymousClass1;
            j3 = j6;
            j2 = j5;
            outputStream2 = outputStream4;
            byteReadChannel2 = byteReadChannel3;
            j2 += byteReadChannel2.getReadBuffer().getBuffer().sizeMut;
            Buffer buffer = byteReadChannel2.getReadBuffer().getBuffer();
            long j7 = buffer.sizeMut;
            outputStream2.getClass();
            Utf8Kt.checkOffsetAndCount(buffer.sizeMut, 0L, j7);
            long j8 = j7;
            while (j8 > j4) {
                if (buffer.exhausted()) {
                    Object obj3 = obj2;
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Buffer is empty");
                    return obj3;
                }
                Segment segment = buffer.head;
                segment.getClass();
                byte[] bArr = segment.data;
                Object obj4 = obj2;
                int i3 = segment.pos;
                int iMin = (int) Math.min(j8, segment.limit - i3);
                outputStream2.write(bArr, i3, iMin);
                if (iMin != 0) {
                    if (iMin < 0) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned negative read bytes count");
                        return obj4;
                    }
                    if (iMin > segment.getSize()) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Returned too many bytes");
                        return obj4;
                    }
                    buffer.skip(iMin);
                }
                j8 -= iMin;
                obj2 = obj4;
                j4 = 0;
            }
            if (byteReadChannel2.isClosedForRead()) {
                return new Long(j2);
            }
            if (byteReadChannel2.getReadBuffer().exhausted()) {
                anonymousClass12.L$0 = byteReadChannel2;
                anonymousClass12.L$1 = outputStream2;
                anonymousClass12.J$0 = j3;
                anonymousClass12.J$1 = j2;
                anonymousClass12.label = 1;
                Object objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel2, 0, anonymousClass12, 1, obj2);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objAwaitContent$default == coroutineSingletons) {
                    return coroutineSingletons;
                }
                byteReadChannel3 = byteReadChannel2;
                AnonymousClass1 anonymousClass13 = anonymousClass12;
                outputStream3 = outputStream2;
                j5 = j2;
                j6 = j3;
                anonymousClass1 = anonymousClass13;
                OutputStream outputStream42 = outputStream3;
                anonymousClass12 = anonymousClass1;
                j3 = j6;
                j2 = j5;
                outputStream2 = outputStream42;
                byteReadChannel2 = byteReadChannel3;
            }
            j2 += byteReadChannel2.getReadBuffer().getBuffer().sizeMut;
            Buffer buffer2 = byteReadChannel2.getReadBuffer().getBuffer();
            long j72 = buffer2.sizeMut;
            outputStream2.getClass();
            Utf8Kt.checkOffsetAndCount(buffer2.sizeMut, 0L, j72);
            long j82 = j72;
            while (j82 > j4) {
            }
            if (byteReadChannel2.isClosedForRead()) {
            }
        }
    }

    public static /* synthetic */ Object copyTo$default(ByteReadChannel byteReadChannel, OutputStream outputStream, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyTo(byteReadChannel, outputStream, j, continuation);
    }
}
