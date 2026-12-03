package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Iterator $iterator;
    public final /* synthetic */ int $size;
    public final /* synthetic */ int $step;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Iterator L$2;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator it, Continuation continuation) {
        super(2, continuation);
        this.$size = i;
        this.$step = i2;
        this.$iterator = it;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, continuation);
        slidingWindowKt$windowedIterator$1.L$0 = obj;
        return slidingWindowKt$windowedIterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SlidingWindowKt$windowedIterator$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0138 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        RingBuffer ringBuffer;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        int i6;
        RingBuffer ringBuffer2;
        boolean z;
        SequenceScope sequenceScope = (SequenceScope) this.L$0;
        byte b = this.label;
        int i7 = this.$step;
        boolean z2 = true;
        int i8 = this.$size;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            int i9 = i8 <= 1024 ? i8 : 1024;
            i = i7 - i8;
            Iterator it3 = this.$iterator;
            if (i >= 0) {
                arrayList = new ArrayList(i9);
                i4 = i9;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            } else {
                RingBuffer ringBuffer3 = new RingBuffer(0, new Object[i9]);
                i2 = i9;
                i3 = i;
                it = it3;
                ringBuffer = ringBuffer3;
                while (true) {
                    int i10 = ringBuffer.capacity;
                    Object[] objArr = ringBuffer.buffer;
                    if (it.hasNext()) {
                    }
                    z2 = z;
                }
            }
        } else if (b != 1) {
            if (b == 2) {
            } else if (b == 3) {
                i3 = this.I$1;
                i2 = this.I$0;
                it = this.L$2;
                ringBuffer = (RingBuffer) this.L$1;
                ResultKt.throwOnFailure(obj);
                ringBuffer.removeFirst(i7);
                while (true) {
                    int i102 = ringBuffer.capacity;
                    Object[] objArr2 = ringBuffer.buffer;
                    if (it.hasNext()) {
                        i6 = i2;
                        ringBuffer2 = ringBuffer;
                        break;
                    }
                    Object next = it.next();
                    z = z2;
                    if (ringBuffer.getSize() == i102) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("ring buffer is full");
                        return null;
                    }
                    int i11 = ringBuffer.startIndex;
                    int i12 = ringBuffer.size;
                    objArr2[(i11 + i12) % i102] = next;
                    ringBuffer.size = i12 + 1;
                    if (ringBuffer.getSize() == i102) {
                        if (ringBuffer.size >= i8) {
                            ArrayList arrayList2 = new ArrayList(ringBuffer);
                            this.L$0 = sequenceScope;
                            this.L$1 = ringBuffer;
                            this.L$2 = it;
                            this.I$0 = i2;
                            this.I$1 = i3;
                            this.label = (byte) 3;
                            sequenceScope.yield(arrayList2, this);
                            return coroutineSingletons;
                        }
                        int i13 = i102 + (i102 >> 1) + 1;
                        if (i13 > i8) {
                            i13 = i8;
                        }
                        ringBuffer = new RingBuffer(ringBuffer.size, ringBuffer.startIndex == 0 ? Arrays.copyOf(objArr2, i13) : ringBuffer.toArray(new Object[i13]));
                    }
                    z2 = z;
                }
            } else if (b == 4) {
                i3 = this.I$1;
                i6 = this.I$0;
                ringBuffer2 = (RingBuffer) this.L$1;
                ResultKt.throwOnFailure(obj);
                ringBuffer2.removeFirst(i7);
                if (ringBuffer2.size > i7) {
                    ArrayList arrayList3 = new ArrayList(ringBuffer2);
                    this.L$0 = sequenceScope;
                    this.L$1 = ringBuffer2;
                    this.L$2 = null;
                    this.I$0 = i6;
                    this.I$1 = i3;
                    this.label = (byte) 4;
                    sequenceScope.yield(arrayList3, this);
                    return coroutineSingletons;
                }
                if (!ringBuffer2.isEmpty()) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.I$0 = i6;
                    this.I$1 = i3;
                    this.label = (byte) 5;
                    sequenceScope.yield(ringBuffer2, this);
                    return coroutineSingletons;
                }
            } else {
                if (b != 5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            ResultKt.throwOnFailure(obj);
        } else {
            i5 = this.I$1;
            i4 = this.I$0;
            it2 = this.L$2;
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList(i8);
            i = i5;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next2);
                    if (arrayList.size() == i8) {
                        this.L$0 = sequenceScope;
                        this.L$1 = arrayList;
                        this.L$2 = it2;
                        this.I$0 = i4;
                        this.I$1 = i;
                        this.label = (byte) 1;
                        sequenceScope.yield(arrayList, this);
                        return coroutineSingletons;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.I$0 = i4;
                this.I$1 = i;
                this.label = (byte) 2;
                sequenceScope.yield(arrayList, this);
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }
}
