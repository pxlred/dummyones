package androidx.compose.runtime.snapshots;

import androidx.collection.MutableLongList;
import androidx.compose.ui.draw.DrawResult;
import dagger.hilt.EntryPoints;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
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
public final class SnapshotIdSet implements Iterable, KMappedMarker {
    public static final SnapshotIdSet EMPTY = new SnapshotIdSet(0, 0, 0, null);
    public final long[] belowBound;
    public final long lowerBound;
    public final long lowerSet;
    public final long upperSet;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public int I$0;
        public int I$1;
        public /* synthetic */ Object L$0;
        public long[] L$1;
        public byte label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:26:0x0093). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope;
            long[] jArr;
            int length;
            int i;
            SequenceScope sequenceScope2;
            int i2;
            SequenceScope sequenceScope3;
            int i3;
            SnapshotIdSet snapshotIdSet = SnapshotIdSet.this;
            long j = snapshotIdSet.upperSet;
            long j2 = snapshotIdSet.lowerBound;
            long j3 = snapshotIdSet.lowerSet;
            byte b = this.label;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                sequenceScope = (SequenceScope) this.L$0;
                jArr = snapshotIdSet.belowBound;
                if (jArr != null) {
                    length = jArr.length;
                    i = 0;
                }
                if (j3 != 0) {
                    sequenceScope2 = sequenceScope;
                    i2 = 0;
                    if (i2 >= 64) {
                    }
                }
                if (j != 0) {
                }
                return Unit.INSTANCE;
            }
            if (b == 1) {
                length = this.I$1;
                int i4 = this.I$0;
                jArr = this.L$1;
                sequenceScope = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = i4 + 1;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i5 = this.I$0;
                    sequenceScope3 = (SequenceScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i5 + 1;
                    if (i3 < 64) {
                        if (((1 << i3) & j) != 0) {
                            Long l = new Long(j2 + i3 + 64);
                            this.L$0 = sequenceScope3;
                            this.L$1 = null;
                            this.I$0 = i3;
                            this.label = (byte) 3;
                            sequenceScope3.yield(l, this);
                            return coroutineSingletons;
                        }
                        i5 = i3;
                        i3 = i5 + 1;
                        if (i3 < 64) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                i2 = this.I$0;
                sequenceScope2 = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                i2++;
                if (i2 >= 64) {
                    sequenceScope = sequenceScope2;
                    if (j != 0) {
                        sequenceScope3 = sequenceScope;
                        i3 = 0;
                        if (i3 < 64) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                if ((j3 & (1 << i2)) != 0) {
                    Long l2 = new Long(j2 + i2);
                    this.L$0 = sequenceScope2;
                    this.L$1 = null;
                    this.I$0 = i2;
                    this.label = (byte) 2;
                    sequenceScope2.yield(l2, this);
                    return coroutineSingletons;
                }
                i2++;
                if (i2 >= 64) {
                }
            }
            if (i < length) {
                Long l3 = new Long(jArr[i]);
                this.L$0 = sequenceScope;
                this.L$1 = jArr;
                this.I$0 = i;
                this.I$1 = length;
                this.label = (byte) 1;
                sequenceScope.yield(l3, this);
                return coroutineSingletons;
            }
            if (j3 != 0) {
            }
            if (j != 0) {
            }
            return Unit.INSTANCE;
        }
    }

    public SnapshotIdSet(long j, long j2, long j3, long[] jArr) {
        this.upperSet = j;
        this.lowerSet = j2;
        this.lowerBound = j3;
        this.belowBound = jArr;
    }

    public final SnapshotIdSet andNot(SnapshotIdSet snapshotIdSet) {
        long[] jArr;
        SnapshotIdSet snapshotIdSetClear = this;
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (snapshotIdSet == snapshotIdSet2) {
            return snapshotIdSetClear;
        }
        if (snapshotIdSetClear == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        long j = snapshotIdSet.lowerBound;
        long j2 = snapshotIdSet.lowerBound;
        long[] jArr2 = snapshotIdSet.belowBound;
        long j3 = snapshotIdSet.lowerSet;
        long j4 = snapshotIdSet.upperSet;
        long j5 = snapshotIdSetClear.lowerBound;
        if (j == j5 && jArr2 == (jArr = snapshotIdSetClear.belowBound)) {
            return new SnapshotIdSet(snapshotIdSetClear.upperSet & (~j4), snapshotIdSetClear.lowerSet & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                snapshotIdSetClear = snapshotIdSetClear.clear(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(i + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(i2 + j2 + 64);
                }
            }
        }
        return snapshotIdSetClear;
    }

    public final SnapshotIdSet clear(long j) {
        long[] jArr;
        int iBinarySearch;
        long[] jArr2;
        long j2 = j - this.lowerBound;
        if (Intrinsics.compare(j2, 0L) >= 0 && Intrinsics.compare(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.lowerSet;
            if ((j4 & j3) != 0) {
                return new SnapshotIdSet(this.upperSet, j4 & (~j3), this.lowerBound, this.belowBound);
            }
        } else if (Intrinsics.compare(j2, 64L) >= 0 && Intrinsics.compare(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.upperSet;
            if ((j6 & j5) != 0) {
                return new SnapshotIdSet(j6 & (~j5), this.lowerSet, this.lowerBound, this.belowBound);
            }
        } else if (Intrinsics.compare(j2, 0L) < 0 && (jArr = this.belowBound) != null && (iBinarySearch = SnapshotId_jvmKt.binarySearch(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iBinarySearch > 0) {
                    ArraysKt.copyInto(jArr, jArr3, 0, 0, iBinarySearch);
                }
                if (iBinarySearch < i) {
                    ArraysKt.copyInto(jArr, jArr3, iBinarySearch, iBinarySearch + 1, length);
                }
                jArr2 = jArr3;
            }
            return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, jArr2);
        }
        return this;
    }

    public final boolean get(long j) {
        long[] jArr;
        long j2 = j - this.lowerBound;
        return (Intrinsics.compare(j2, 0L) < 0 || Intrinsics.compare(j2, 64L) >= 0) ? (Intrinsics.compare(j2, 64L) < 0 || Intrinsics.compare(j2, 128L) >= 0) ? Intrinsics.compare(j2, 0L) <= 0 && (jArr = this.belowBound) != null && SnapshotId_jvmKt.binarySearch(jArr, j) >= 0 : ((1 << (((int) j2) + (-64))) & this.upperSet) != 0 : ((1 << ((int) j2)) & this.lowerSet) != 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return EntryPoints.iterator(new AnonymousClass1(null));
    }

    public final SnapshotIdSet or(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2;
        long[] jArr;
        SnapshotIdSet snapshotIdSet3 = this;
        SnapshotIdSet snapshotIdSet4 = EMPTY;
        if (snapshotIdSet == snapshotIdSet4) {
            return snapshotIdSet3;
        }
        if (snapshotIdSet3 == snapshotIdSet4) {
            return snapshotIdSet;
        }
        long j = snapshotIdSet.lowerBound;
        long j2 = snapshotIdSet.lowerBound;
        long[] jArr2 = snapshotIdSet.belowBound;
        long j3 = snapshotIdSet.lowerSet;
        long j4 = snapshotIdSet.upperSet;
        long j5 = snapshotIdSet3.lowerBound;
        long j6 = snapshotIdSet3.lowerSet;
        long j7 = snapshotIdSet3.upperSet;
        if (j == j5 && jArr2 == (jArr = snapshotIdSet3.belowBound)) {
            return new SnapshotIdSet(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = snapshotIdSet3.belowBound;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    snapshotIdSet3 = snapshotIdSet3.set(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        snapshotIdSet3 = snapshotIdSet3.set(i2 + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        snapshotIdSet3 = snapshotIdSet3.set(i + j2 + 64);
                    }
                    i++;
                }
            }
            return snapshotIdSet3;
        }
        if (jArr3 != null) {
            snapshotIdSet2 = snapshotIdSet;
            for (long j9 : jArr3) {
                snapshotIdSet2 = snapshotIdSet2.set(j9);
            }
        } else {
            snapshotIdSet2 = snapshotIdSet;
        }
        long j10 = snapshotIdSet3.lowerBound;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(i3 + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(i + j10 + 64);
                }
                i++;
            }
        }
        return snapshotIdSet2;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SnapshotIdSet set(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        long j5 = this.lowerBound;
        long j6 = j - j5;
        long j7 = 0;
        int iCompare = Intrinsics.compare(j6, 0L);
        long j8 = this.lowerSet;
        if (iCompare < 0 || Intrinsics.compare(j6, 64L) >= 0) {
            int iCompare2 = Intrinsics.compare(j6, 64L);
            long j9 = this.upperSet;
            int i2 = 64;
            if (iCompare2 < 0 || Intrinsics.compare(j6, 128L) >= 0) {
                int iCompare3 = Intrinsics.compare(j6, 128L);
                long[] jArr3 = this.belowBound;
                if (iCompare3 < 0) {
                    if (jArr3 == null) {
                        return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, new long[]{j});
                    }
                    int iBinarySearch = SnapshotId_jvmKt.binarySearch(jArr3, j);
                    if (iBinarySearch < 0) {
                        int i3 = -(iBinarySearch + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        ArraysKt.copyInto(jArr3, jArr4, 0, 0, i3);
                        ArraysKt.copyInto(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, jArr4);
                    }
                } else if (!get(j)) {
                    long j10 = ((j + 1) / 64) * 64;
                    if (Intrinsics.compare(j10, 0L) < 0) {
                        j10 = 9223372036854775680L;
                    }
                    long j11 = j9;
                    DrawResult drawResult = null;
                    while (true) {
                        if (Intrinsics.compare(j5, j10) >= 0) {
                            j2 = j5;
                            j3 = j8;
                            break;
                        }
                        if (j8 != j7) {
                            if (drawResult == null) {
                                drawResult = new DrawResult(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j8 & (1 << i4)) != j7) {
                                    j4 = j7;
                                    ((MutableLongList) drawResult.block).add(i4 + j5);
                                } else {
                                    j4 = j7;
                                }
                                i4++;
                                j7 = j4;
                            }
                        } else {
                            i = i2;
                        }
                        long j12 = j7;
                        if (j11 == j12) {
                            j2 = j10;
                            j3 = j12;
                            break;
                        }
                        j5 += 64;
                        j7 = j12;
                        j8 = j11;
                        i2 = i;
                        j11 = j7;
                    }
                    if (drawResult == null) {
                        jArr = jArr3;
                    } else {
                        MutableLongList mutableLongList = (MutableLongList) drawResult.block;
                        int i5 = mutableLongList._size;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = mutableLongList.content;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 != null) {
                            jArr = jArr2;
                        }
                    }
                    return new SnapshotIdSet(j11, j3, j2, jArr).set(j);
                }
            } else {
                long j13 = 1 << (((int) j6) - 64);
                if ((j9 & j13) == 0) {
                    return new SnapshotIdSet(j9 | j13, this.lowerSet, this.lowerBound, this.belowBound);
                }
            }
        } else {
            long j14 = 1 << ((int) j6);
            if ((j8 & j14) == 0) {
                return new SnapshotIdSet(this.upperSet, j8 | j14, this.lowerBound, this.belowBound);
            }
        }
        return this;
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}
