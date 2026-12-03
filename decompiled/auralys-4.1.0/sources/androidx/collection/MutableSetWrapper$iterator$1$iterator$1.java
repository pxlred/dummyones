package androidx.collection;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SubSequence;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class MutableSetWrapper$iterator$1$iterator$1 extends RestrictedSuspendLambda implements Function2 {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public /* synthetic */ Object L$0;
    public SubSequence.AnonymousClass1 L$1;
    public MutableSetWrapper L$2;
    public long[] L$3;
    public boolean label;
    public final /* synthetic */ MutableSetWrapper this$0;
    public final /* synthetic */ SubSequence.AnonymousClass1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableSetWrapper$iterator$1$iterator$1(MutableSetWrapper mutableSetWrapper, SubSequence.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mutableSetWrapper;
        this.this$1 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutableSetWrapper$iterator$1$iterator$1 mutableSetWrapper$iterator$1$iterator$1 = new MutableSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, continuation);
        mutableSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutableSetWrapper$iterator$1$iterator$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        MutableSetWrapper mutableSetWrapper;
        long[] jArr;
        int length;
        SubSequence.AnonymousClass1 anonymousClass1;
        int i;
        long j;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            mutableSetWrapper = this.this$0;
            jArr = mutableSetWrapper.parent.metadata;
            length = jArr.length - 2;
            if (length >= 0) {
                anonymousClass1 = this.this$1;
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return Unit.INSTANCE;
        }
        if (!z) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i2 = this.I$3;
        int i3 = this.I$2;
        long j2 = this.J$0;
        int i4 = this.I$1;
        int i5 = this.I$0;
        long[] jArr2 = this.L$3;
        MutableSetWrapper mutableSetWrapper2 = this.L$2;
        SubSequence.AnonymousClass1 anonymousClass12 = this.L$1;
        SequenceScope sequenceScope2 = (SequenceScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        j2 >>= 8;
        i2++;
        if (i2 < i3) {
            if (i3 == 8) {
                length = i5;
                jArr = jArr2;
                mutableSetWrapper = mutableSetWrapper2;
                sequenceScope = sequenceScope2;
                i = i4;
                anonymousClass1 = anonymousClass12;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        sequenceScope2 = sequenceScope;
                        i2 = 0;
                        mutableSetWrapper2 = mutableSetWrapper;
                        jArr2 = jArr;
                        i3 = 8 - ((~(i - length)) >>> 31);
                        anonymousClass12 = anonymousClass1;
                        i4 = i;
                        i5 = length;
                        j2 = j;
                        if (i2 < i3) {
                            if ((255 & j2) < 128) {
                                int i6 = (i4 << 3) + i2;
                                anonymousClass12.position = i6;
                                Object obj2 = mutableSetWrapper2.parent.elements[i6];
                                this.L$0 = sequenceScope2;
                                this.L$1 = anonymousClass12;
                                this.L$2 = mutableSetWrapper2;
                                this.L$3 = jArr2;
                                this.I$0 = i5;
                                this.I$1 = i4;
                                this.J$0 = j2;
                                this.I$2 = i3;
                                this.I$3 = i2;
                                this.label = true;
                                sequenceScope2.yield(obj2, this);
                                return CoroutineSingletons.COROUTINE_SUSPENDED;
                            }
                            j2 >>= 8;
                            i2++;
                            if (i2 < i3) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }
}
