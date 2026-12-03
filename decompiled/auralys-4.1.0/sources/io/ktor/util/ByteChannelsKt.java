package io.ktor.util;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.pool.ByteArrayPoolKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Buffer;
import kotlinx.io.RealSource;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Pair;", "split", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;", "Lio/ktor/utils/io/ByteWriteChannel;", "first", "second", "", "copyToBoth", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteWriteChannel;)V", "", "CHUNK_BUFFER_SIZE", "J", "ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ByteChannelsKt {
    private static final long CHUNK_BUFFER_SIZE = 4096;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", l = {64, 66, 67, 81, 82, 81, 82, 81, 82}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.util.ByteChannelsKt$copyToBoth$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ByteWriteChannel $first;
        final /* synthetic */ ByteWriteChannel $second;
        final /* synthetic */ ByteReadChannel $this_copyToBoth;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation continuation) {
            super(2, continuation);
            this.$this_copyToBoth = byteReadChannel;
            this.$first = byteWriteChannel;
            this.$second = byteWriteChannel2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_copyToBoth, this.$first, this.$second, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
        
            if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writePacket(r3, r10, r9) != r2) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x012e, code lost:
        
            if (r10.flushAndClose(r9) != r2) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x015b, code lost:
        
            if (r10.flushAndClose(r9) == r2) goto L75;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[Catch: all -> 0x0078, TryCatch #3 {all -> 0x0078, blocks: (B:44:0x00fb, B:26:0x007e, B:28:0x0086, B:30:0x008e, B:32:0x0096, B:35:0x00af, B:49:0x0103, B:50:0x0106, B:51:0x0107, B:59:0x0131, B:21:0x0074, B:36:0x00b8, B:43:0x00f2, B:47:0x0101), top: B:84:0x0005, inners: #0, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d7 A[Catch: all -> 0x0049, PHI: r0 r3 r4 r5 r7 r10
          0x00d7: PHI (r0v14 io.ktor.utils.io.ByteReadChannel) = (r0v10 io.ktor.utils.io.ByteReadChannel), (r0v15 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE]
          0x00d7: PHI (r3v6 io.ktor.utils.io.ByteWriteChannel) = (r3v3 io.ktor.utils.io.ByteWriteChannel), (r3v7 io.ktor.utils.io.ByteWriteChannel) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE]
          0x00d7: PHI (r4v6 io.ktor.utils.io.ByteWriteChannel) = (r4v3 io.ktor.utils.io.ByteWriteChannel), (r4v7 io.ktor.utils.io.ByteWriteChannel) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE]
          0x00d7: PHI (r5v7 java.lang.AutoCloseable) = (r5v3 java.lang.AutoCloseable), (r5v9 java.lang.AutoCloseable) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE]
          0x00d7: PHI (r7v3 int) = (r7v2 int), (r7v4 int) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE]
          0x00d7: PHI (r10v12 kotlinx.io.Buffer) = (r10v8 kotlinx.io.Buffer), (r10v17 kotlinx.io.Buffer) binds: [B:18:0x0065, B:38:0x00d3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x0049, blocks: (B:12:0x0044, B:37:0x00bb, B:40:0x00d7), top: B:85:0x0044 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0131 A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:44:0x00fb, B:26:0x007e, B:28:0x0086, B:30:0x008e, B:32:0x0096, B:35:0x00af, B:49:0x0103, B:50:0x0106, B:51:0x0107, B:59:0x0131, B:21:0x0074, B:36:0x00b8, B:43:0x00f2, B:47:0x0101), top: B:84:0x0005, inners: #0, #2 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ee -> B:44:0x00fb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f2 -> B:44:0x00fb). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ByteReadChannel byteReadChannel;
            ByteWriteChannel byteWriteChannel;
            ByteWriteChannel byteWriteChannel2;
            AutoCloseable autoCloseable;
            Buffer buffer;
            int i;
            RealSource realSourcePeek;
            Throwable closedCause;
            int i2 = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            try {
            } catch (Throwable th) {
                try {
                    ByteWriteChannelOperationsKt.close(this.$first, th);
                    ByteWriteChannelOperationsKt.close(this.$second, th);
                    ByteWriteChannel byteWriteChannel3 = this.$first;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    if (byteWriteChannel3.flushAndClose(this) != coroutineSingletons) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ByteWriteChannel byteWriteChannel4 = this.$first;
                    this.L$0 = th;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 8;
                    if (byteWriteChannel4.flushAndClose(this) != coroutineSingletons) {
                    }
                }
            }
            switch (i2) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$this_copyToBoth.isClosedForRead() && (!this.$first.isClosedForWrite() || !this.$second.isClosedForWrite())) {
                        ByteReadChannel byteReadChannel2 = this.$this_copyToBoth;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 1;
                        obj = ByteReadChannelOperationsKt.readBuffer(byteReadChannel2, ByteChannelsKt.CHUNK_BUFFER_SIZE, this);
                        if (obj != coroutineSingletons) {
                            autoCloseable = (AutoCloseable) obj;
                            byteWriteChannel2 = this.$first;
                            byteWriteChannel = this.$second;
                            byteReadChannel = this.$this_copyToBoth;
                            buffer = (Buffer) autoCloseable;
                            realSourcePeek = buffer.peek();
                            this.L$0 = autoCloseable;
                            this.L$1 = byteWriteChannel2;
                            this.L$2 = byteWriteChannel;
                            this.L$3 = byteReadChannel;
                            this.L$4 = buffer;
                            i = 0;
                            this.I$0 = 0;
                            this.label = 2;
                            if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel2, realSourcePeek, this) == coroutineSingletons) {
                                RealSource realSourcePeek2 = buffer.peek();
                                this.L$0 = autoCloseable;
                                this.L$1 = byteWriteChannel2;
                                this.L$2 = byteWriteChannel;
                                this.L$3 = byteReadChannel;
                                this.L$4 = null;
                                this.I$0 = i;
                                this.label = 3;
                                break;
                            }
                        }
                    } else {
                        closedCause = this.$this_copyToBoth.getClosedCause();
                        if (closedCause == null) {
                            throw closedCause;
                        }
                        ByteWriteChannel byteWriteChannel5 = this.$first;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (byteWriteChannel5.flushAndClose(this) != coroutineSingletons) {
                            ByteWriteChannel byteWriteChannel6 = this.$second;
                            this.label = 5;
                            break;
                        }
                    }
                    return coroutineSingletons;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    autoCloseable = (AutoCloseable) obj;
                    byteWriteChannel2 = this.$first;
                    byteWriteChannel = this.$second;
                    byteReadChannel = this.$this_copyToBoth;
                    buffer = (Buffer) autoCloseable;
                    realSourcePeek = buffer.peek();
                    this.L$0 = autoCloseable;
                    this.L$1 = byteWriteChannel2;
                    this.L$2 = byteWriteChannel;
                    this.L$3 = byteReadChannel;
                    this.L$4 = buffer;
                    i = 0;
                    this.I$0 = 0;
                    this.label = 2;
                    if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel2, realSourcePeek, this) == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                case 2:
                    int i3 = this.I$0;
                    Buffer buffer2 = (Buffer) this.L$4;
                    ByteReadChannel byteReadChannel3 = (ByteReadChannel) this.L$3;
                    ByteWriteChannel byteWriteChannel7 = (ByteWriteChannel) this.L$2;
                    ByteWriteChannel byteWriteChannel8 = (ByteWriteChannel) this.L$1;
                    AutoCloseable autoCloseable2 = (AutoCloseable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        buffer = buffer2;
                        byteWriteChannel = byteWriteChannel7;
                        autoCloseable = autoCloseable2;
                        i = i3;
                        byteReadChannel = byteReadChannel3;
                        byteWriteChannel2 = byteWriteChannel8;
                    } catch (Throwable th3) {
                        th = th3;
                        byteReadChannel = byteReadChannel3;
                        byteWriteChannel = byteWriteChannel7;
                        byteWriteChannel2 = byteWriteChannel8;
                        autoCloseable = autoCloseable2;
                        try {
                            byteReadChannel.cancel(th);
                            ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
                            ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
                            StringsKt__IndentKt.closeFinally(autoCloseable, null);
                            if (this.$this_copyToBoth.isClosedForRead()) {
                            }
                            closedCause = this.$this_copyToBoth.getClosedCause();
                            if (closedCause == null) {
                            }
                        } finally {
                        }
                    }
                    RealSource realSourcePeek22 = buffer.peek();
                    this.L$0 = autoCloseable;
                    this.L$1 = byteWriteChannel2;
                    this.L$2 = byteWriteChannel;
                    this.L$3 = byteReadChannel;
                    this.L$4 = null;
                    this.I$0 = i;
                    this.label = 3;
                    break;
                case 3:
                    byteReadChannel = (ByteReadChannel) this.L$3;
                    byteWriteChannel = (ByteWriteChannel) this.L$2;
                    byteWriteChannel2 = (ByteWriteChannel) this.L$1;
                    autoCloseable = (AutoCloseable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        byteReadChannel.cancel(th);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
                        StringsKt__IndentKt.closeFinally(autoCloseable, null);
                        if (this.$this_copyToBoth.isClosedForRead()) {
                        }
                        closedCause = this.$this_copyToBoth.getClosedCause();
                        if (closedCause == null) {
                        }
                    }
                    StringsKt__IndentKt.closeFinally(autoCloseable, null);
                    if (this.$this_copyToBoth.isClosedForRead()) {
                        break;
                    }
                    closedCause = this.$this_copyToBoth.getClosedCause();
                    if (closedCause == null) {
                    }
                    break;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    ByteWriteChannel byteWriteChannel62 = this.$second;
                    this.label = 5;
                    break;
                case 5:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    ByteWriteChannel byteWriteChannel9 = this.$second;
                    this.label = 7;
                    break;
                case 8:
                    Throwable th5 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    th = th5;
                    ByteWriteChannel byteWriteChannel10 = this.$second;
                    this.L$0 = th;
                    this.label = 9;
                    if (byteWriteChannel10.flushAndClose(this) != coroutineSingletons) {
                        throw th;
                    }
                    return coroutineSingletons;
                case 9:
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
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1", f = "ByteChannels.kt", l = {27, 32}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.util.ByteChannelsKt$split$1, reason: invalid class name and case insensitive filesystem */
    public static final class C03211 extends SuspendLambda implements Function2 {
        final /* synthetic */ ByteChannel $first;
        final /* synthetic */ ByteChannel $second;
        final /* synthetic */ ByteReadChannel $this_split;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$1", f = "ByteChannels.kt", l = {30}, m = "invokeSuspend", v = 1)
        /* renamed from: io.ktor.util.ByteChannelsKt$split$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00141 extends SuspendLambda implements Function2 {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ ByteChannel $first;
            final /* synthetic */ int $read;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00141(ByteChannel byteChannel, byte[] bArr, int i, Continuation continuation) {
                super(2, continuation);
                this.$first = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00141(this.$first, this.$buffer, this.$read, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C00141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ByteChannel byteChannel = this.$first;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    Object objWriteFully = ByteWriteChannelOperationsKt.writeFully(byteChannel, bArr, 0, i2, this);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objWriteFully == coroutineSingletons) {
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
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$2", f = "ByteChannels.kt", l = {31}, m = "invokeSuspend", v = 1)
        /* renamed from: io.ktor.util.ByteChannelsKt$split$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ int $read;
            final /* synthetic */ ByteChannel $second;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ByteChannel byteChannel, byte[] bArr, int i, Continuation continuation) {
                super(2, continuation);
                this.$second = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$second, this.$buffer, this.$read, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ByteChannel byteChannel = this.$second;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    Object objWriteFully = ByteWriteChannelOperationsKt.writeFully(byteChannel, bArr, 0, i2, this);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objWriteFully == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03211(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation continuation) {
            super(2, continuation);
            this.$this_split = byteReadChannel;
            this.$first = byteChannel;
            this.$second = byteChannel2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C03211 c03211 = new C03211(this.$this_split, this.$first, this.$second, continuation);
            c03211.L$0 = obj;
            return c03211;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
        
            if (kotlinx.coroutines.AwaitKt.awaitAll(r14, r10) == r5) goto L31;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[Catch: all -> 0x009f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x009f, blocks: (B:17:0x003f, B:20:0x0049), top: B:60:0x003f }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {all -> 0x0096, blocks: (B:22:0x0054, B:25:0x005b, B:27:0x0063, B:29:0x0081, B:41:0x00a2, B:45:0x00bb), top: B:55:0x0054 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {all -> 0x0096, blocks: (B:22:0x0054, B:25:0x005b, B:27:0x0063, B:29:0x0081, B:41:0x00a2, B:45:0x00bb), top: B:55:0x0054 }] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0094 -> B:60:0x003f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C03211 c03211;
            byte[] bArrBorrow;
            ?? r1;
            int iIntValue;
            boolean zIsClosedForRead;
            ByteReadChannel byteReadChannel;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            int i = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bArrBorrow = ByteArrayPoolKt.getByteArrayPool().borrow();
                zIsClosedForRead = this.$this_split.isClosedForRead();
                byteReadChannel = this.$this_split;
                if (zIsClosedForRead) {
                }
                th = th;
                th = th;
                r1 = bArrBorrow;
                c03211.$this_split.cancel(th);
                c03211.$first.cancel(th);
                c03211.$second.cancel(th);
                ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                c03211.$first.close();
                c03211.$second.close();
                return Unit.INSTANCE;
            }
            try {
            } catch (Throwable th2) {
                th = th2;
                c03211 = this;
                r1 = i;
            }
            if (i == 1) {
                byte[] bArr = (byte[]) this.L$1;
                ResultKt.throwOnFailure(obj);
                c03211 = this;
                bArrBorrow = bArr;
                iIntValue = ((Number) obj).intValue();
                if (iIntValue > 0) {
                }
                this = c03211;
                zIsClosedForRead = this.$this_split.isClosedForRead();
                byteReadChannel = this.$this_split;
                if (zIsClosedForRead) {
                }
                th = th;
                th = th;
                r1 = bArrBorrow;
                c03211.$this_split.cancel(th);
                c03211.$first.cancel(th);
                c03211.$second.cancel(th);
                ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                c03211.$first.close();
                c03211.$second.close();
                return Unit.INSTANCE;
            }
            if (i != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte[] bArr2 = (byte[]) this.L$1;
            ResultKt.throwOnFailure(obj);
            c03211 = this;
            bArrBorrow = bArr2;
            this = c03211;
            try {
                zIsClosedForRead = this.$this_split.isClosedForRead();
                byteReadChannel = this.$this_split;
            } catch (Throwable th3) {
                th = th3;
                c03211 = this;
            }
            try {
                if (zIsClosedForRead) {
                    try {
                        this.L$0 = coroutineScope;
                        this.L$1 = bArrBorrow;
                        this.label = 1;
                        obj = ByteReadChannelOperationsKt.readAvailable$default(byteReadChannel, bArrBorrow, 0, 0, c03211, 6, null);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    c03211 = this;
                    if (obj != coroutineSingletons) {
                        iIntValue = ((Number) obj).intValue();
                        if (iIntValue > 0) {
                            try {
                                List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Deferred[]{AwaitKt.async$default(coroutineScope, null, new C00141(c03211.$first, bArrBorrow, iIntValue, null), 3), AwaitKt.async$default(coroutineScope, null, new AnonymousClass2(c03211.$second, bArrBorrow, iIntValue, null), 3)});
                                c03211.L$0 = coroutineScope;
                                c03211.L$1 = bArrBorrow;
                                c03211.I$0 = iIntValue;
                                c03211.label = 2;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        this = c03211;
                        zIsClosedForRead = this.$this_split.isClosedForRead();
                        byteReadChannel = this.$this_split;
                        if (zIsClosedForRead) {
                            c03211 = this;
                            Throwable closedCause = byteReadChannel.getClosedCause();
                            if (closedCause != null) {
                                throw closedCause;
                            }
                            ByteArrayPoolKt.getByteArrayPool().recycle(bArrBorrow);
                            c03211.$first.close();
                            c03211.$second.close();
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutineSingletons;
                }
                c03211.$this_split.cancel(th);
                c03211.$first.cancel(th);
                c03211.$second.cancel(th);
                ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                c03211.$first.close();
                c03211.$second.close();
                return Unit.INSTANCE;
            } catch (Throwable th6) {
                ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                c03211.$first.close();
                c03211.$second.close();
                throw th6;
            }
            th = th4;
            th = th;
            r1 = bArrBorrow;
        }
    }

    public static final void copyToBoth(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2) {
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        byteWriteChannel2.getClass();
        AwaitKt.launch$default(GlobalScope.INSTANCE, Dispatchers.Default, null, new AnonymousClass1(byteReadChannel, byteWriteChannel, byteWriteChannel2, null), 2).invokeOnCompletion(new ByteChannelsKt$$ExternalSyntheticLambda0(byteWriteChannel, byteWriteChannel2, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyToBoth$lambda$0(ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Throwable th) throws Throwable {
        Unit unit = Unit.INSTANCE;
        if (th == null) {
            return unit;
        }
        ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
        ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
        return unit;
    }

    public static final Pair split(ByteReadChannel byteReadChannel, CoroutineScope coroutineScope) {
        byteReadChannel.getClass();
        coroutineScope.getClass();
        ByteChannel byteChannel = new ByteChannel(true);
        ByteChannel byteChannel2 = new ByteChannel(true);
        AwaitKt.launch$default(coroutineScope, null, null, new C03211(byteReadChannel, byteChannel, byteChannel2, null), 3).invokeOnCompletion(new ByteChannelsKt$$ExternalSyntheticLambda0(byteChannel, byteChannel2, (byte) 4));
        return new Pair(byteChannel, byteChannel2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit split$lambda$0(ByteChannel byteChannel, ByteChannel byteChannel2, Throwable th) {
        Unit unit = Unit.INSTANCE;
        if (th == null) {
            return unit;
        }
        byteChannel.cancel(th);
        byteChannel2.cancel(th);
        return unit;
    }
}
