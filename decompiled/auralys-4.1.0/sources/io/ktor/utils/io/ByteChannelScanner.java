package io.ktor.utils.io;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import io.ktor.websocket.ControlFramesKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.Utf8Kt;
import kotlinx.io.bytestring.ByteString;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010!R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lio/ktor/utils/io/ByteChannelScanner;", "", "Lio/ktor/utils/io/ByteReadChannel;", "channel", "Lkotlinx/io/bytestring/ByteString;", "matchString", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "", "limit", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteWriteChannel;J)V", "", "ignoreMissing", "findNext$ktor_io", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findNext", "", "buildPartialMatchTable", "()[I", "", "advanceToNextPotentialMatch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFullMatch", "extra", "checkBounds", "(J)V", "", "toSingleLineString", "(Lkotlinx/io/bytestring/ByteString;)Ljava/lang/String;", "Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/io/bytestring/ByteString;", "Lio/ktor/utils/io/ByteWriteChannel;", "J", "Lkotlinx/io/Source;", "input", "Lkotlinx/io/Source;", "partialMatchTable", "[I", "Lkotlinx/io/Buffer;", "partialMatchBuffer", "Lkotlinx/io/Buffer;", "bytesRead", "", "matchIndex", "I", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ByteChannelScanner {
    private long bytesRead;
    private final ByteReadChannel channel;
    private final Source input;
    private final long limit;
    private int matchIndex;
    private final ByteString matchString;
    private final Buffer partialMatchBuffer;
    private final int[] partialMatchTable;
    private final ByteWriteChannel writeChannel;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteChannelScanner", f = "ByteChannelScanner.kt", l = {99, 105, 111}, m = "advanceToNextPotentialMatch", v = 1)
    /* renamed from: io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannelScanner.this.advanceToNextPotentialMatch(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteChannelScanner", f = "ByteChannelScanner.kt", l = {ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE, 143}, m = "checkFullMatch", v = 1)
    /* renamed from: io.ktor.utils.io.ByteChannelScanner$checkFullMatch$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03331 extends ContinuationImpl {
        byte B$0;
        int I$0;
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C03331(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannelScanner.this.checkFullMatch(this);
        }
    }

    public ByteChannelScanner(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j) {
        byteReadChannel.getClass();
        byteString.getClass();
        byteWriteChannel.getClass();
        this.channel = byteReadChannel;
        this.matchString = byteString;
        this.writeChannel = byteWriteChannel;
        this.limit = j;
        if (byteString.data.length <= 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Empty match string not permitted for scanning");
            throw null;
        }
        this.input = byteReadChannel.getReadBuffer();
        this.partialMatchTable = buildPartialMatchTable();
        this.partialMatchBuffer = new Buffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r1 == r10) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009b -> B:19:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object advanceToNextPotentialMatch(Continuation continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAwaitContent$default = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objAwaitContent$default);
                if (((Boolean) objAwaitContent$default).booleanValue()) {
                    long jIndexOf$default = Utf8Kt.indexOf$default(this.input, this.matchString.get(0), 0L, 6);
                    if (jIndexOf$default == -1) {
                        Source source = this.input;
                        source.getClass();
                        checkBounds(((Buffer) source).sizeMut);
                        this.bytesRead += ((Buffer) this.input).transferTo(this.writeChannel.getWriteBuffer());
                        ByteWriteChannel byteWriteChannel = this.writeChannel;
                        anonymousClass1.J$0 = jIndexOf$default;
                        anonymousClass1.label = 2;
                        if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, anonymousClass1) != coroutineSingletons) {
                            if (!this.input.exhausted()) {
                                ByteReadChannel byteReadChannel = this.channel;
                                anonymousClass1.label = 1;
                                objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, anonymousClass1, 1, null);
                            }
                        }
                    } else {
                        checkBounds(jIndexOf$default);
                        long j = this.bytesRead;
                        Source source2 = this.input;
                        Sink writeBuffer = this.writeChannel.getWriteBuffer();
                        writeBuffer.getClass();
                        this.bytesRead = source2.readAtMostTo((Buffer) writeBuffer, jIndexOf$default) + j;
                        ByteWriteChannel byteWriteChannel2 = this.writeChannel;
                        anonymousClass1.J$0 = jIndexOf$default;
                        anonymousClass1.label = 3;
                        if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel2, anonymousClass1) == coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                return unit;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objAwaitContent$default);
                    return unit;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        ResultKt.throwOnFailure(objAwaitContent$default);
        if (!this.input.exhausted()) {
        }
        return coroutineSingletons;
    }

    private final int[] buildPartialMatchTable() {
        byte[] bArr = this.matchString.data;
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            while (i > 0 && this.matchString.get(i2) != this.matchString.get(i)) {
                i = iArr[i - 1];
            }
            if (this.matchString.get(i2) == this.matchString.get(i)) {
                i++;
            }
            iArr[i2] = i;
        }
        return iArr;
    }

    private final void checkBounds(long extra) throws IOException {
        if (this.bytesRead + extra <= this.limit) {
            return;
        }
        StringBuilder sb = new StringBuilder("Limit of ");
        sb.append(this.limit);
        sb.append(" bytes exceeded while searching for \"");
        _UtilJvmKt$$ExternalSyntheticLambda0.m$3(Format$$ExternalSyntheticOutline0.m(sb, toSingleLineString(this.matchString), '\"'));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r13 == r5) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeByte(r12.writeChannel, r13, r0) != r5) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:27:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004a -> B:22:0x004e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkFullMatch(Continuation continuation) throws IOException {
        C03331 c03331;
        int i;
        int i2;
        long j;
        int i3;
        if (continuation instanceof C03331) {
            c03331 = (C03331) continuation;
            int i4 = c03331.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03331.label = i4 - Integer.MIN_VALUE;
            } else {
                c03331 = new C03331(continuation);
            }
        }
        Object objAwaitContent$default = c03331.result;
        int i5 = c03331.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (this.input.exhausted()) {
            }
            return coroutineSingletons;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objAwaitContent$default);
            this.bytesRead++;
            return Boolean.FALSE;
        }
        ResultKt.throwOnFailure(objAwaitContent$default);
        if (!((Boolean) objAwaitContent$default).booleanValue()) {
            return Boolean.FALSE;
        }
        byte b = this.input.readByte();
        int i6 = this.matchIndex;
        if (i6 > 0 && b != this.matchString.get(i6)) {
            i = this.matchIndex;
            while (true) {
                i2 = this.matchIndex;
                if (i2 <= 0 || b == this.matchString.get(i2)) {
                    break;
                }
                this.matchIndex = this.partialMatchTable[this.matchIndex - 1];
            }
            j = i - this.matchIndex;
            checkBounds(j);
            long j2 = this.bytesRead;
            Buffer buffer = this.partialMatchBuffer;
            Sink writeBuffer = this.writeChannel.getWriteBuffer();
            writeBuffer.getClass();
            this.bytesRead = buffer.readAtMostTo((Buffer) writeBuffer, j) + j2;
            i3 = this.matchIndex;
            if (i3 == 0 && b != this.matchString.get(i3)) {
                c03331.B$0 = b;
                c03331.I$0 = i;
                c03331.J$0 = j;
                c03331.label = 2;
            }
        }
        int i7 = this.matchIndex + 1;
        this.matchIndex = i7;
        if (i7 != this.matchString.data.length) {
            return Boolean.TRUE;
        }
        this.partialMatchBuffer.writeByte(b);
        if (this.input.exhausted()) {
            byte b2 = this.input.readByte();
            int i62 = this.matchIndex;
            if (i62 > 0) {
                i = this.matchIndex;
                while (true) {
                    i2 = this.matchIndex;
                    if (i2 <= 0) {
                        break;
                    }
                    break;
                    break;
                    this.matchIndex = this.partialMatchTable[this.matchIndex - 1];
                }
                j = i - this.matchIndex;
                checkBounds(j);
                long j22 = this.bytesRead;
                Buffer buffer2 = this.partialMatchBuffer;
                Sink writeBuffer2 = this.writeChannel.getWriteBuffer();
                writeBuffer2.getClass();
                this.bytesRead = buffer2.readAtMostTo((Buffer) writeBuffer2, j) + j22;
                i3 = this.matchIndex;
                if (i3 == 0) {
                    c03331.B$0 = b2;
                    c03331.I$0 = i;
                    c03331.J$0 = j;
                    c03331.label = 2;
                }
            }
            int i72 = this.matchIndex + 1;
            this.matchIndex = i72;
            if (i72 != this.matchString.data.length) {
            }
        } else {
            ByteReadChannel byteReadChannel = this.channel;
            c03331.label = 1;
            objAwaitContent$default = ByteReadChannel.awaitContent$default(byteReadChannel, 0, c03331, 1, null);
        }
        return coroutineSingletons;
    }

    public static /* synthetic */ Object findNext$ktor_io$default(ByteChannelScanner byteChannelScanner, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return byteChannelScanner.findNext$ktor_io(z, continuation);
    }

    private final String toSingleLineString(ByteString byteString) {
        byteString.getClass();
        return StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.decodeToString(byteString.data), "\n", "\\n", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r12.flush(r0) == r7) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (r12 != r7) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0 A[PHI: r11
      0x00b0: PHI (r11v2 boolean) = (r11v3 boolean), (r11v6 boolean) binds: [B:27:0x006e, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c3 -> B:43:0x00c6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findNext$ktor_io(boolean z, Continuation continuation) throws IOException {
        ByteChannelScanner$findNext$1 byteChannelScanner$findNext$1;
        if (continuation instanceof ByteChannelScanner$findNext$1) {
            byteChannelScanner$findNext$1 = (ByteChannelScanner$findNext$1) continuation;
            int i = byteChannelScanner$findNext$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteChannelScanner$findNext$1.label = i - Integer.MIN_VALUE;
            } else {
                byteChannelScanner$findNext$1 = new ByteChannelScanner$findNext$1(this, continuation);
            }
        }
        Object objCheckFullMatch = byteChannelScanner$findNext$1.result;
        int i2 = byteChannelScanner$findNext$1.label;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCheckFullMatch);
            this.bytesRead = 0L;
            if (!this.input.exhausted()) {
            }
            return obj;
        }
        if (i2 == 1) {
            z = byteChannelScanner$findNext$1.Z$0;
            ResultKt.throwOnFailure(objCheckFullMatch);
            if (!((Boolean) objCheckFullMatch).booleanValue()) {
            }
            return obj;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    ResultKt.throwOnFailure(objCheckFullMatch);
                    return new Long(this.bytesRead);
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = byteChannelScanner$findNext$1.Z$0;
            ResultKt.throwOnFailure(objCheckFullMatch);
            if (((Boolean) objCheckFullMatch).booleanValue()) {
                return new Long(this.bytesRead);
            }
            if (!this.input.exhausted()) {
                ByteReadChannel byteReadChannel = this.channel;
                byteChannelScanner$findNext$1.Z$0 = z;
                byteChannelScanner$findNext$1.label = 1;
                objCheckFullMatch = ByteReadChannel.awaitContent$default(byteReadChannel, 0, byteChannelScanner$findNext$1, 1, null);
                if (objCheckFullMatch != obj) {
                    if (!((Boolean) objCheckFullMatch).booleanValue()) {
                        byteChannelScanner$findNext$1.Z$0 = z;
                        byteChannelScanner$findNext$1.label = 2;
                        if (advanceToNextPotentialMatch(byteChannelScanner$findNext$1) != obj) {
                            byteChannelScanner$findNext$1.Z$0 = z;
                            byteChannelScanner$findNext$1.label = 3;
                            objCheckFullMatch = checkFullMatch(byteChannelScanner$findNext$1);
                        }
                    } else {
                        if (!z) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$3(IntIntPair$$ExternalSyntheticOutline0.m(new StringBuilder("Expected \""), toSingleLineString(this.matchString), "\" but encountered end of input"));
                            return null;
                        }
                        this.bytesRead = this.partialMatchBuffer.transferTo(this.writeChannel.getWriteBuffer()) + this.bytesRead;
                        ByteWriteChannel byteWriteChannel = this.writeChannel;
                        byteChannelScanner$findNext$1.Z$0 = z;
                        byteChannelScanner$findNext$1.label = 4;
                    }
                }
            }
            return obj;
        }
        z = byteChannelScanner$findNext$1.Z$0;
        ResultKt.throwOnFailure(objCheckFullMatch);
        byteChannelScanner$findNext$1.Z$0 = z;
        byteChannelScanner$findNext$1.label = 3;
        objCheckFullMatch = checkFullMatch(byteChannelScanner$findNext$1);
    }

    public /* synthetic */ ByteChannelScanner(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteReadChannel, byteString, byteWriteChannel, (i & 8) != 0 ? Long.MAX_VALUE : j);
    }
}
