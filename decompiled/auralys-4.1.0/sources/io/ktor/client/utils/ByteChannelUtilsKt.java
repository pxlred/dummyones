package io.ktor.client.utils;

import io.ktor.client.content.ProgressListener;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ByteArrayPoolKt;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "contentLength", "Lio/ktor/client/content/ProgressListener;", "listener", "observable", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Long;Lio/ktor/client/content/ProgressListener;)Lio/ktor/utils/io/ByteReadChannel;", "ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ByteChannelUtilsKt {

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.utils.ByteChannelUtilsKt$observable$1", f = "ByteChannelUtils.kt", l = {22, 24, 26, 31}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.client.utils.ByteChannelUtilsKt$observable$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Long $contentLength;
        final /* synthetic */ ProgressListener $listener;
        final /* synthetic */ ByteReadChannel $this_observable;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, ProgressListener progressListener, Long l, Continuation continuation) {
            super(2, continuation);
            this.$this_observable = byteReadChannel;
            this.$listener = progressListener;
            this.$contentLength = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_observable, this.$listener, this.$contentLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00fb A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #2 {all -> 0x019b, blocks: (B:35:0x00f5, B:37:0x00fb, B:56:0x01a2, B:60:0x01b5), top: B:75:0x00f5 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0133 A[Catch: all -> 0x009b, TryCatch #1 {all -> 0x009b, blocks: (B:41:0x012b, B:43:0x0133, B:47:0x0165, B:22:0x0090), top: B:73:0x0090 }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x019f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0187 -> B:18:0x0066). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0195 -> B:75:0x00f5). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j;
            ObjectPool byteArrayPool;
            Object obj2;
            WriterScope writerScope;
            ByteReadChannel byteReadChannel;
            byte[] bArr;
            ObjectPool objectPool;
            ProgressListener progressListener;
            Long l;
            Object obj3;
            long j2;
            int i;
            int i2;
            ObjectPool objectPool2;
            ByteReadChannel byteReadChannel2;
            ProgressListener progressListener2;
            byte[] bArr2;
            int i3;
            int i4;
            long j3;
            int i5;
            long j4;
            int i6;
            Object available$default;
            int iIntValue;
            WriterScope writerScope2 = (WriterScope) this.L$0;
            int i7 = this.label;
            int i8 = 2;
            int i9 = 1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i7 == 0) {
                j = 0;
                ResultKt.throwOnFailure(obj);
                byteArrayPool = ByteArrayPoolKt.getByteArrayPool();
                ByteReadChannel byteReadChannel3 = this.$this_observable;
                ProgressListener progressListener3 = this.$listener;
                Long l2 = this.$contentLength;
                Object objBorrow = byteArrayPool.borrow();
                try {
                    writerScope = writerScope2;
                    byteReadChannel = byteReadChannel3;
                    bArr = (byte[]) objBorrow;
                    objectPool = byteArrayPool;
                    progressListener = progressListener3;
                    l = l2;
                    obj3 = objBorrow;
                    j2 = 0;
                    i = 0;
                    i2 = 0;
                    if (byteReadChannel.isClosedForRead()) {
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    th = th;
                    obj2 = objBorrow;
                }
            } else if (i7 == 1) {
                j = 0;
                long j5 = this.J$0;
                int i10 = this.I$1;
                int i11 = this.I$0;
                byte[] bArr3 = (byte[]) this.L$6;
                Object obj4 = this.L$5;
                Long l3 = (Long) this.L$4;
                progressListener2 = (ProgressListener) this.L$3;
                ByteReadChannel byteReadChannel4 = (ByteReadChannel) this.L$2;
                objectPool2 = (ObjectPool) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    l = l3;
                    obj3 = obj4;
                    writerScope = writerScope2;
                    byteReadChannel = byteReadChannel4;
                    i = i10;
                    i6 = i11;
                    available$default = obj;
                    bArr = bArr3;
                    j2 = j5;
                    iIntValue = ((Number) available$default).intValue();
                    if (iIntValue <= 0) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj4;
                    byteArrayPool = objectPool2;
                    byteArrayPool.recycle(obj2);
                    throw th;
                }
            } else {
                if (i7 == 2) {
                    j = 0;
                    i5 = this.I$2;
                    j3 = this.J$0;
                    i4 = this.I$1;
                    i3 = this.I$0;
                    bArr2 = (byte[]) this.L$6;
                    obj3 = this.L$5;
                    Long l4 = (Long) this.L$4;
                    ProgressListener progressListener4 = (ProgressListener) this.L$3;
                    ByteReadChannel byteReadChannel5 = (ByteReadChannel) this.L$2;
                    objectPool2 = (ObjectPool) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        l = l4;
                        progressListener2 = progressListener4;
                        byteReadChannel2 = byteReadChannel5;
                        j4 = j3 + i5;
                        this.L$0 = writerScope2;
                        this.L$1 = objectPool2;
                        this.L$2 = byteReadChannel2;
                        this.L$3 = progressListener2;
                        this.L$4 = l;
                        this.L$5 = obj3;
                        this.L$6 = bArr2;
                        this.I$0 = i3;
                        this.I$1 = i4;
                        this.J$0 = j4;
                        this.I$2 = i5;
                        this.label = 3;
                        if (progressListener2.onProgress(j4, l, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    } catch (Throwable th3) {
                        th = th3;
                        obj2 = obj3;
                        byteArrayPool = objectPool2;
                        byteArrayPool.recycle(obj2);
                        throw th;
                    }
                }
                if (i7 == 3) {
                    long j6 = this.J$0;
                    int i12 = this.I$1;
                    int i13 = this.I$0;
                    byte[] bArr4 = (byte[]) this.L$6;
                    j = 0;
                    Object obj5 = this.L$5;
                    Long l5 = (Long) this.L$4;
                    progressListener2 = (ProgressListener) this.L$3;
                    ByteReadChannel byteReadChannel6 = (ByteReadChannel) this.L$2;
                    ObjectPool objectPool3 = (ObjectPool) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        writerScope = writerScope2;
                        byteReadChannel = byteReadChannel6;
                        l = l5;
                        obj3 = obj5;
                        i2 = i13;
                        ObjectPool objectPool4 = objectPool3;
                        i = i12;
                        bArr = bArr4;
                        j2 = j6;
                        try {
                            progressListener = progressListener2;
                            objectPool = objectPool4;
                            if (byteReadChannel.isClosedForRead()) {
                                this.L$0 = writerScope;
                                this.L$1 = objectPool;
                                this.L$2 = byteReadChannel;
                                this.L$3 = progressListener;
                                this.L$4 = l;
                                this.L$5 = obj3;
                                this.L$6 = bArr;
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.J$0 = j2;
                                this.label = i9;
                                ProgressListener progressListener5 = progressListener;
                                long j7 = j2;
                                available$default = ByteReadChannelOperationsKt.readAvailable$default(byteReadChannel, bArr, 0, 0, this, 6, null);
                                if (available$default != coroutineSingletons) {
                                    i6 = i2;
                                    j2 = j7;
                                    objectPool2 = objectPool;
                                    progressListener2 = progressListener5;
                                    iIntValue = ((Number) available$default).intValue();
                                    if (iIntValue <= 0) {
                                        ByteWriteChannel channel = writerScope.getChannel();
                                        this.L$0 = writerScope;
                                        this.L$1 = objectPool2;
                                        this.L$2 = byteReadChannel;
                                        this.L$3 = progressListener2;
                                        this.L$4 = l;
                                        this.L$5 = obj3;
                                        this.L$6 = bArr;
                                        this.I$0 = i6;
                                        this.I$1 = i;
                                        this.J$0 = j2;
                                        this.I$2 = iIntValue;
                                        this.label = i8;
                                        if (ByteWriteChannelOperationsKt.writeFully(channel, bArr, 0, iIntValue, this) != coroutineSingletons) {
                                            int i14 = i;
                                            byteReadChannel2 = byteReadChannel;
                                            writerScope2 = writerScope;
                                            bArr2 = bArr;
                                            i5 = iIntValue;
                                            i3 = i6;
                                            j3 = j2;
                                            i4 = i14;
                                            j4 = j3 + i5;
                                            this.L$0 = writerScope2;
                                            this.L$1 = objectPool2;
                                            this.L$2 = byteReadChannel2;
                                            this.L$3 = progressListener2;
                                            this.L$4 = l;
                                            this.L$5 = obj3;
                                            this.L$6 = bArr2;
                                            this.I$0 = i3;
                                            this.I$1 = i4;
                                            this.J$0 = j4;
                                            this.I$2 = i5;
                                            this.label = 3;
                                            if (progressListener2.onProgress(j4, l, this) != coroutineSingletons) {
                                                bArr = bArr2;
                                                writerScope = writerScope2;
                                                byteReadChannel = byteReadChannel2;
                                                i = i4;
                                                objectPool4 = objectPool2;
                                                i2 = i3;
                                                j2 = j4;
                                                progressListener = progressListener2;
                                                objectPool = objectPool4;
                                                i8 = 2;
                                                i9 = 1;
                                                if (byteReadChannel.isClosedForRead()) {
                                                    ProgressListener progressListener6 = progressListener;
                                                    long j8 = j2;
                                                    Throwable closedCause = byteReadChannel.getClosedCause();
                                                    ByteWriteChannelOperationsKt.close(writerScope.getChannel(), closedCause);
                                                    if (closedCause == null && j8 == j) {
                                                        this.L$0 = null;
                                                        this.L$1 = objectPool;
                                                        this.L$2 = obj3;
                                                        this.L$3 = null;
                                                        this.L$4 = null;
                                                        this.L$5 = null;
                                                        this.L$6 = null;
                                                        this.I$0 = i2;
                                                        this.I$1 = i;
                                                        this.J$0 = j8;
                                                        this.label = 4;
                                                        if (progressListener6.onProgress(j8, l, this) != coroutineSingletons) {
                                                            obj2 = obj3;
                                                            byteArrayPool = objectPool;
                                                            obj3 = obj2;
                                                            objectPool = byteArrayPool;
                                                        }
                                                    }
                                                    objectPool.recycle(obj3);
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                    } else {
                                        progressListener = progressListener2;
                                        objectPool = objectPool2;
                                        i9 = 1;
                                        i2 = i6;
                                        if (byteReadChannel.isClosedForRead()) {
                                        }
                                    }
                                }
                            }
                            return coroutineSingletons;
                        } catch (Throwable th4) {
                            th = th4;
                            obj2 = obj3;
                            byteArrayPool = objectPool;
                        }
                        i8 = 2;
                        i9 = 1;
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = obj5;
                        byteArrayPool = objectPool3;
                    }
                } else {
                    if (i7 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.L$2;
                    byteArrayPool = (ObjectPool) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj2;
                        objectPool = byteArrayPool;
                        objectPool.recycle(obj3);
                        return Unit.INSTANCE;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
            }
            byteArrayPool.recycle(obj2);
            throw th;
        }
    }

    public static final ByteReadChannel observable(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, Long l, ProgressListener progressListener) {
        byteReadChannel.getClass();
        coroutineContext.getClass();
        progressListener.getClass();
        return ByteWriteChannelOperationsKt.writer((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, true, (Function2) new AnonymousClass1(byteReadChannel, progressListener, l, null)).getChannel();
    }
}
