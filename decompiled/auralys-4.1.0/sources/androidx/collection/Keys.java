package androidx.collection;

import androidx.compose.runtime.collection.ScatterSetWrapper;
import dagger.hilt.EntryPoints;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Keys implements Set, KMappedMarker {
    public final /* synthetic */ byte $r8$classId;
    public final MutableScatterMap parent;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.collection.Keys$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public long[] L$2;
        public boolean label;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.this$0;
            switch (b) {
                case 0:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1((Keys) obj2, continuation, (byte) 0);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                case 1:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1((Keys) obj2, continuation, (byte) 1);
                    anonymousClass12.L$0 = obj;
                    return anonymousClass12;
                case 2:
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1((Values) obj2, continuation, (byte) 2);
                    anonymousClass13.L$0 = obj;
                    return anonymousClass13;
                default:
                    AnonymousClass1 anonymousClass14 = new AnonymousClass1((ScatterSetWrapper) obj2, continuation, (byte) 3);
                    anonymousClass14.L$0 = obj;
                    return anonymousClass14;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            SequenceScope sequenceScope = (SequenceScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(unit);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0192  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01a6  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01d9  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0237  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x024a  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0278  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x027b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006c -> B:22:0x00ab). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x006e -> B:15:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:19:0x00a1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ff -> B:43:0x013f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0101 -> B:36:0x0112). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0118 -> B:40:0x0136). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0190 -> B:64:0x01e0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0192 -> B:57:0x01a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01aa -> B:61:0x01d6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0237 -> B:80:0x0248). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x024e -> B:72:0x020e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0278 -> B:89:0x0279). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope;
            Object[] objArr;
            long[] jArr;
            int length;
            int i;
            long j;
            SequenceScope sequenceScope2;
            Keys keys;
            long[] jArr2;
            int length2;
            int i2;
            long j2;
            SequenceScope sequenceScope3;
            Object[] objArr2;
            long[] jArr3;
            int length3;
            int i3;
            long j3;
            long j4;
            char c;
            long j5;
            SequenceScope sequenceScope4;
            Object[] objArr3;
            long[] jArr4;
            int length4;
            int i4;
            long j6;
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Object obj2 = this.this$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i5 = 1;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        sequenceScope = (SequenceScope) this.L$0;
                        MutableScatterMap mutableScatterMap = ((Keys) obj2).parent;
                        objArr = mutableScatterMap.keys;
                        jArr = mutableScatterMap.metadata;
                        length = jArr.length - 2;
                        if (length >= 0) {
                            i = 0;
                            j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            }
                        }
                    } else if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        int i6 = this.I$3;
                        int i7 = this.I$2;
                        long j7 = this.J$0;
                        i = this.I$1;
                        int i8 = this.I$0;
                        long[] jArr5 = this.L$2;
                        Object[] objArr4 = (Object[]) this.L$1;
                        SequenceScope sequenceScope5 = (SequenceScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j7 >>= 8;
                        i6++;
                        if (i6 < i7) {
                            if (i7 == 8) {
                                length = i8;
                                jArr = jArr5;
                                objArr = objArr4;
                                sequenceScope = sequenceScope5;
                                if (i == length) {
                                    i++;
                                    j = jArr[i];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        sequenceScope5 = sequenceScope;
                                        i6 = 0;
                                        jArr5 = jArr;
                                        i8 = length;
                                        i7 = 8 - ((~(i - length)) >>> 31);
                                        objArr4 = objArr;
                                        j7 = j;
                                        if (i6 < i7) {
                                            if ((j7 & 255) < 128) {
                                                Object obj3 = objArr4[(i << 3) + i6];
                                                this.L$0 = sequenceScope5;
                                                this.L$1 = objArr4;
                                                this.L$2 = jArr5;
                                                this.I$0 = i8;
                                                this.I$1 = i;
                                                this.J$0 = j7;
                                                this.I$2 = i7;
                                                this.I$3 = i6;
                                                this.label = true;
                                                sequenceScope5.yield(obj3, this);
                                                break;
                                            }
                                            j7 >>= 8;
                                            i6++;
                                            if (i6 < i7) {
                                            }
                                        }
                                    } else if (i == length) {
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        sequenceScope2 = (SequenceScope) this.L$0;
                        keys = (Keys) obj2;
                        jArr2 = keys.parent.metadata;
                        length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            i2 = 0;
                            j2 = jArr2[i2];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            }
                            if (i2 != length2) {
                            }
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        int i9 = this.I$3;
                        int i10 = this.I$2;
                        long j8 = this.J$0;
                        int i11 = this.I$1;
                        int i12 = this.I$0;
                        long[] jArr6 = this.L$2;
                        Keys keys2 = (Keys) this.L$1;
                        SequenceScope sequenceScope6 = (SequenceScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j8 >>= 8;
                        i9 += i5;
                        if (i9 < i10) {
                            if (i10 == 8) {
                                i2 = i11;
                                length2 = i12;
                                jArr2 = jArr6;
                                keys = keys2;
                                sequenceScope2 = sequenceScope6;
                                if (i2 != length2) {
                                    i2++;
                                    i5 = 1;
                                    j2 = jArr2[i2];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        sequenceScope6 = sequenceScope2;
                                        i9 = 0;
                                        jArr6 = jArr2;
                                        i10 = 8 - ((~(i2 - length2)) >>> 31);
                                        keys2 = keys;
                                        i12 = length2;
                                        i11 = i2;
                                        j8 = j2;
                                        if (i9 < i10) {
                                            if ((j8 & 255) < 128) {
                                                int i13 = (i11 << 3) + i9;
                                                MutableScatterMap mutableScatterMap2 = keys2.parent;
                                                MapEntry mapEntry = new MapEntry(mutableScatterMap2.keys[i13], mutableScatterMap2.values[i13], (byte) 0);
                                                this.L$0 = sequenceScope6;
                                                this.L$1 = keys2;
                                                this.L$2 = jArr6;
                                                this.I$0 = i12;
                                                this.I$1 = i11;
                                                this.J$0 = j8;
                                                this.I$2 = i10;
                                                this.I$3 = i9;
                                                this.label = true;
                                                sequenceScope6.yield(mapEntry, this);
                                                break;
                                            }
                                            j8 >>= 8;
                                            i9 += i5;
                                            if (i9 < i10) {
                                            }
                                        }
                                    }
                                    if (i2 != length2) {
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 2:
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        sequenceScope3 = (SequenceScope) this.L$0;
                        MutableScatterMap mutableScatterMap3 = (MutableScatterMap) ((Values) obj2).parent;
                        objArr2 = mutableScatterMap3.values;
                        jArr3 = mutableScatterMap3.metadata;
                        length3 = jArr3.length - 2;
                        if (length3 >= 0) {
                            i3 = 0;
                            j3 = jArr3[i3];
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            }
                            if (i3 != length3) {
                            }
                        }
                    } else if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        int i14 = this.I$3;
                        int i15 = this.I$2;
                        long j9 = this.J$0;
                        i3 = this.I$1;
                        int i16 = this.I$0;
                        long[] jArr7 = this.L$2;
                        Object[] objArr5 = (Object[]) this.L$1;
                        SequenceScope sequenceScope7 = (SequenceScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j9 >>= 8;
                        i14++;
                        if (i14 < i15) {
                            if (i15 == 8) {
                                length3 = i16;
                                jArr3 = jArr7;
                                objArr2 = objArr5;
                                sequenceScope3 = sequenceScope7;
                                if (i3 != length3) {
                                    i3++;
                                    j3 = jArr3[i3];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        sequenceScope7 = sequenceScope3;
                                        i14 = 0;
                                        jArr7 = jArr3;
                                        i16 = length3;
                                        i15 = 8 - ((~(i3 - length3)) >>> 31);
                                        objArr5 = objArr2;
                                        j9 = j3;
                                        if (i14 < i15) {
                                            if ((j9 & 255) < 128) {
                                                Object obj4 = objArr5[(i3 << 3) + i14];
                                                this.L$0 = sequenceScope7;
                                                this.L$1 = objArr5;
                                                this.L$2 = jArr7;
                                                this.I$0 = i16;
                                                this.I$1 = i3;
                                                this.J$0 = j9;
                                                this.I$2 = i15;
                                                this.I$3 = i14;
                                                this.label = true;
                                                sequenceScope7.yield(obj4, this);
                                                break;
                                            }
                                            j9 >>= 8;
                                            i14++;
                                            if (i14 < i15) {
                                            }
                                        }
                                    }
                                    if (i3 != length3) {
                                    }
                                }
                            }
                        }
                    }
                    break;
                default:
                    boolean z4 = this.label;
                    if (!z4) {
                        j4 = 255;
                        c = 7;
                        j5 = -9187201950435737472L;
                        ResultKt.throwOnFailure(obj);
                        sequenceScope4 = (SequenceScope) this.L$0;
                        MutableScatterSet mutableScatterSet = ((ScatterSetWrapper) obj2).set;
                        objArr3 = mutableScatterSet.elements;
                        jArr4 = mutableScatterSet.metadata;
                        length4 = jArr4.length - 2;
                        if (length4 >= 0) {
                            i4 = 0;
                            j6 = jArr4[i4];
                            if ((((~j6) << c) & j6 & j5) != j5) {
                            }
                            if (i4 != length4) {
                            }
                        }
                    } else if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        int i17 = this.I$3;
                        int i18 = this.I$2;
                        j6 = this.J$0;
                        int i19 = this.I$1;
                        j4 = 255;
                        int i20 = this.I$0;
                        long[] jArr8 = this.L$2;
                        c = 7;
                        Object[] objArr6 = (Object[]) this.L$1;
                        j5 = -9187201950435737472L;
                        SequenceScope sequenceScope8 = (SequenceScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j6 >>= 8;
                        i17++;
                        if (i17 < i18) {
                            if (i18 == 8) {
                                jArr4 = jArr8;
                                sequenceScope4 = sequenceScope8;
                                length4 = i20;
                                objArr3 = objArr6;
                                i4 = i19;
                                if (i4 != length4) {
                                    i4++;
                                    j6 = jArr4[i4];
                                    if ((((~j6) << c) & j6 & j5) != j5) {
                                        int i21 = 8 - ((~(i4 - length4)) >>> 31);
                                        int i22 = length4;
                                        jArr8 = jArr4;
                                        i18 = i21;
                                        i19 = i4;
                                        objArr6 = objArr3;
                                        i20 = i22;
                                        sequenceScope8 = sequenceScope4;
                                        i17 = 0;
                                        if (i17 < i18) {
                                            if ((j6 & j4) < 128) {
                                                Object obj5 = objArr6[(i19 << 3) + i17];
                                                this.L$0 = sequenceScope8;
                                                this.L$1 = objArr6;
                                                this.L$2 = jArr8;
                                                this.I$0 = i20;
                                                this.I$1 = i19;
                                                this.J$0 = j6;
                                                this.I$2 = i18;
                                                this.I$3 = i17;
                                                this.label = true;
                                                sequenceScope8.yield(obj5, this);
                                                break;
                                            }
                                            j6 >>= 8;
                                            i17++;
                                            if (i17 < i18) {
                                            }
                                        }
                                    }
                                    if (i4 != length4) {
                                    }
                                }
                            }
                        }
                    }
                    break;
            }
            return null;
        }
    }

    public /* synthetic */ Keys(MutableScatterMap mutableScatterMap, byte b) {
        this.$r8$classId = b;
        this.parent = mutableScatterMap;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.$r8$classId;
        MutableScatterMap mutableScatterMap = this.parent;
        switch (b) {
            case 0:
                return mutableScatterMap.containsKey(obj);
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.areEqual(mutableScatterMap.get(entry.getKey()), entry.getValue());
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.$r8$classId;
        MutableScatterMap mutableScatterMap = this.parent;
        collection.getClass();
        switch (b) {
            case 0:
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!mutableScatterMap.containsKey(it.next())) {
                            break;
                        }
                    }
                }
                break;
            default:
                Collection<Map.Entry> collection3 = collection;
                if (!collection3.isEmpty()) {
                    for (Map.Entry entry : collection3) {
                        if (!Intrinsics.areEqual(mutableScatterMap.get(entry.getKey()), entry.getValue())) {
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        byte b = this.$r8$classId;
        MutableScatterMap mutableScatterMap = this.parent;
        switch (b) {
        }
        return mutableScatterMap.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Continuation continuation = null;
        switch (this.$r8$classId) {
            case 0:
                return EntryPoints.iterator(new AnonymousClass1(this, continuation, (byte) 0));
            default:
                return EntryPoints.iterator(new AnonymousClass1(this, continuation, (byte) 1));
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        byte b = this.$r8$classId;
        MutableScatterMap mutableScatterMap = this.parent;
        switch (b) {
        }
        return mutableScatterMap._size;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.$r8$classId) {
            case 0:
                objArr.getClass();
                break;
            default:
                objArr.getClass();
                break;
        }
        return Intrinsics.Kotlin.toArray(this, objArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.$r8$classId) {
        }
        return Intrinsics.Kotlin.toArray(this);
    }
}
