package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.internal.Lock;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import androidx.emoji2.text.EmojiProcessor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DerivedSnapshotState extends StateObjectImpl implements State {
    public final Function0 calculation;
    public ResultRecord first = new ResultRecord(SnapshotKt.currentSnapshot().getSnapshotId());
    public final NeverEqualPolicy policy;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ResultRecord extends StateRecord {
        public static final Object Unset = new Object();
        public MutableObjectIntMap dependencies;
        public Object result;
        public int resultHash;
        public long validSnapshotId;
        public int validSnapshotWriteCount;

        public ResultRecord(long j) {
            super(j);
            MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
            mutableObjectIntMap.getClass();
            this.dependencies = mutableObjectIntMap;
            this.result = Unset;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            stateRecord.getClass();
            ResultRecord resultRecord = (ResultRecord) stateRecord;
            this.dependencies = resultRecord.dependencies;
            this.result = resultRecord.result;
            this.resultHash = resultRecord.resultHash;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isValid(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            boolean z;
            boolean z2;
            Object obj = SnapshotKt.lock;
            synchronized (obj) {
                z = true;
                if (this.validSnapshotId == snapshot.getSnapshotId()) {
                    z2 = this.validSnapshotWriteCount != snapshot.getWriteCount$runtime();
                }
            }
            if (this.result == Unset || (z2 && this.resultHash != readableHash(derivedSnapshotState, snapshot))) {
                z = false;
            }
            if (!z || !z2) {
                return z;
            }
            synchronized (obj) {
                this.validSnapshotId = snapshot.getSnapshotId();
                this.validSnapshotWriteCount = snapshot.getWriteCount$runtime();
            }
            return z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[PHI: r11
          0x00d8: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.runtime.DerivedSnapshotState$ResultRecord] */
        /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.snapshots.StateRecord] */
        /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.snapshots.StateRecord, java.lang.Object] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int readableHash(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            MutableObjectIntMap mutableObjectIntMap;
            int iIdentityHashCode;
            long[] jArr;
            int i;
            Object[] objArr;
            long[] jArr2;
            int i2;
            Object[] objArr2;
            long j;
            long j2;
            int i3;
            ?? Current;
            synchronized (SnapshotKt.lock) {
                mutableObjectIntMap = this.dependencies;
            }
            int i4 = 7;
            if (mutableObjectIntMap._size == 0) {
                return 7;
            }
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt__DerivedStateKt.derivedStateObservers();
            Object[] objArr3 = mutableVectorDerivedStateObservers.content;
            int i5 = mutableVectorDerivedStateObservers.size;
            boolean z = false;
            for (int i6 = 0; i6 < i5; i6++) {
                ((GapComposer$derivedStateObserver$1) objArr3[i6]).start();
            }
            try {
                Object[] objArr4 = mutableObjectIntMap.keys;
                int[] iArr = mutableObjectIntMap.values;
                long[] jArr3 = mutableObjectIntMap.metadata;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    iIdentityHashCode = 7;
                    int i7 = 0;
                    while (true) {
                        long j3 = jArr3[i7];
                        long j4 = -9187201950435737472L;
                        if ((((~j3) << i4) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            i = i4;
                            int i10 = z ? 1 : 0;
                            while (i10 < i9) {
                                if ((j3 & 255) < 128) {
                                    int i11 = (i7 << 3) + i10;
                                    j2 = j4;
                                    StateObject stateObject = (StateObject) objArr4[i11];
                                    int i12 = i8;
                                    if (iArr[i11] != 1) {
                                        jArr2 = jArr3;
                                        i2 = i10;
                                        objArr2 = objArr4;
                                        j = j3;
                                    } else {
                                        if (stateObject instanceof DerivedSnapshotState) {
                                            DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) stateObject;
                                            Current = derivedSnapshotState2.currentRecord((ResultRecord) SnapshotKt.current(derivedSnapshotState2.first, snapshot), snapshot, z, derivedSnapshotState2.calculation);
                                            MutableObjectIntMap mutableObjectIntMap2 = Current.dependencies;
                                            Object[] objArr5 = mutableObjectIntMap2.keys;
                                            long[] jArr4 = mutableObjectIntMap2.metadata;
                                            int length2 = jArr4.length - 2;
                                            jArr2 = jArr3;
                                            i2 = i10;
                                            objArr2 = objArr4;
                                            if (length2 >= 0) {
                                                int i13 = 0;
                                                while (true) {
                                                    long j5 = jArr4[i13];
                                                    j = j3;
                                                    int iIdentityHashCode2 = iIdentityHashCode;
                                                    if ((((~j5) << i) & j5 & j2) != j2) {
                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                        for (int i15 = 0; i15 < i14; i15++) {
                                                            if ((j5 & 255) < 128) {
                                                                iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((StateObject) objArr5[(i13 << 3) + i15]);
                                                            }
                                                            j5 >>= i12;
                                                        }
                                                        if (i14 != i12) {
                                                            iIdentityHashCode = iIdentityHashCode2;
                                                            break;
                                                        }
                                                        iIdentityHashCode = iIdentityHashCode2;
                                                        if (i13 == length2) {
                                                            break;
                                                        }
                                                        i13++;
                                                        j3 = j;
                                                        i12 = 8;
                                                    }
                                                }
                                            } else {
                                                j = j3;
                                            }
                                        } else {
                                            jArr2 = jArr3;
                                            i2 = i10;
                                            objArr2 = objArr4;
                                            j = j3;
                                            Current = SnapshotKt.current(stateObject.getFirstStateRecord(), snapshot);
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(Current)) * 31) + Long.hashCode(Current.snapshotId);
                                    }
                                    i3 = 8;
                                } else {
                                    jArr2 = jArr3;
                                    i2 = i10;
                                    objArr2 = objArr4;
                                    j = j3;
                                    j2 = j4;
                                    i3 = i8;
                                }
                                j3 = j >> i3;
                                i8 = i3;
                                j4 = j2;
                                objArr4 = objArr2;
                                z = false;
                                i10 = i2 + 1;
                                jArr3 = jArr2;
                            }
                            jArr = jArr3;
                            objArr = objArr4;
                            if (i9 != i8) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                            i = i4;
                            objArr = objArr4;
                        }
                        if (i7 == length) {
                            i4 = iIdentityHashCode;
                            break;
                        }
                        i7++;
                        i4 = i;
                        jArr3 = jArr;
                        objArr4 = objArr;
                        z = false;
                    }
                }
                iIdentityHashCode = i4;
                Object[] objArr6 = mutableVectorDerivedStateObservers.content;
                int i16 = mutableVectorDerivedStateObservers.size;
                for (int i17 = 0; i17 < i16; i17++) {
                    ((GapComposer$derivedStateObserver$1) objArr6[i17]).done();
                }
                return iIdentityHashCode;
            } catch (Throwable th) {
                Object[] objArr7 = mutableVectorDerivedStateObservers.content;
                int i18 = mutableVectorDerivedStateObservers.size;
                for (int i19 = 0; i19 < i18; i19++) {
                    ((GapComposer$derivedStateObserver$1) objArr7[i19]).done();
                }
                throw th;
            }
        }
    }

    public DerivedSnapshotState(Function0 function0, NeverEqualPolicy neverEqualPolicy) {
        this.calculation = function0;
        this.policy = neverEqualPolicy;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ResultRecord currentRecord(ResultRecord resultRecord, Snapshot snapshot, boolean z, Function0 function0) {
        MutableVector mutableVectorDerivedStateObservers;
        ResultRecord resultRecord2;
        NeverEqualPolicy neverEqualPolicy;
        int i;
        if (resultRecord.isValid(this, snapshot)) {
            if (z) {
                mutableVectorDerivedStateObservers = SnapshotStateKt__DerivedStateKt.derivedStateObservers();
                Object[] objArr = mutableVectorDerivedStateObservers.content;
                int i2 = mutableVectorDerivedStateObservers.size;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((GapComposer$derivedStateObserver$1) objArr[i3]).start();
                }
                try {
                    MutableObjectIntMap mutableObjectIntMap = resultRecord.dependencies;
                    EmojiProcessor emojiProcessor = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                    IntRef intRef = (IntRef) emojiProcessor.get();
                    if (intRef == null) {
                        intRef = new IntRef();
                        emojiProcessor.set(intRef);
                    }
                    int i4 = intRef.element;
                    Object[] objArr2 = mutableObjectIntMap.keys;
                    int[] iArr = mutableObjectIntMap.values;
                    long[] jArr = mutableObjectIntMap.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        StateObject stateObject = (StateObject) objArr2[i9];
                                        i = i6;
                                        intRef.element = i4 + iArr[i9];
                                        Function1 readObserver = snapshot.getReadObserver();
                                        if (readObserver != null) {
                                            readObserver.invoke(stateObject);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 == length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    intRef.element = i4;
                    Object[] objArr3 = mutableVectorDerivedStateObservers.content;
                    int i10 = mutableVectorDerivedStateObservers.size;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((GapComposer$derivedStateObserver$1) objArr3[i11]).done();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return resultRecord;
        }
        MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap();
        EmojiProcessor emojiProcessor2 = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        IntRef intRef2 = (IntRef) emojiProcessor2.get();
        if (intRef2 == null) {
            intRef2 = new IntRef();
            emojiProcessor2.set(intRef2);
        }
        IntRef intRef3 = intRef2;
        int i12 = intRef3.element;
        mutableVectorDerivedStateObservers = SnapshotStateKt__DerivedStateKt.derivedStateObservers();
        Object[] objArr4 = mutableVectorDerivedStateObservers.content;
        int i13 = mutableVectorDerivedStateObservers.size;
        for (int i14 = 0; i14 < i13; i14++) {
            ((GapComposer$derivedStateObserver$1) objArr4[i14]).start();
        }
        try {
            intRef3.element = i12 + 1;
            Object objObserve = Lock.observe(new DerivedSnapshotState$$ExternalSyntheticLambda0((byte) 0, i12, this, intRef3, mutableObjectIntMap2), function0);
            intRef3.element = i12;
            Object[] objArr5 = mutableVectorDerivedStateObservers.content;
            int i15 = mutableVectorDerivedStateObservers.size;
            for (int i16 = 0; i16 < i15; i16++) {
                ((GapComposer$derivedStateObserver$1) objArr5[i16]).done();
            }
            Object obj = SnapshotKt.lock;
            synchronized (obj) {
                try {
                    Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                    Object obj2 = resultRecord.result;
                    if (obj2 == ResultRecord.Unset || (neverEqualPolicy = this.policy) == null || !neverEqualPolicy.equivalent(objObserve, obj2)) {
                        ResultRecord resultRecord3 = this.first;
                        synchronized (obj) {
                            StateRecord stateRecordNewOverwritableRecordLocked = SnapshotKt.newOverwritableRecordLocked(resultRecord3, this);
                            stateRecordNewOverwritableRecordLocked.assign(resultRecord3);
                            stateRecordNewOverwritableRecordLocked.snapshotId = snapshotCurrentSnapshot.getSnapshotId();
                            resultRecord2 = (ResultRecord) stateRecordNewOverwritableRecordLocked;
                            resultRecord2.dependencies = mutableObjectIntMap2;
                            resultRecord2.resultHash = resultRecord2.readableHash(this, snapshotCurrentSnapshot);
                            resultRecord2.result = objObserve;
                        }
                        return resultRecord2;
                    }
                    resultRecord.dependencies = mutableObjectIntMap2;
                    resultRecord.resultHash = resultRecord.readableHash(this, snapshotCurrentSnapshot);
                    resultRecord2 = resultRecord;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            IntRef intRef4 = (IntRef) SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel.get();
            if (intRef4 == null || intRef4.element != 0) {
                return resultRecord2;
            }
            SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime();
            synchronized (obj) {
                Snapshot snapshotCurrentSnapshot2 = SnapshotKt.currentSnapshot();
                resultRecord2.validSnapshotId = snapshotCurrentSnapshot2.getSnapshotId();
                resultRecord2.validSnapshotWriteCount = snapshotCurrentSnapshot2.getWriteCount$runtime();
                return resultRecord2;
            }
        } finally {
            Object[] objArr6 = mutableVectorDerivedStateObservers.content;
            int i17 = mutableVectorDerivedStateObservers.size;
            for (int i18 = 0; i18 < i17; i18++) {
                ((GapComposer$derivedStateObserver$1) objArr6[i18]).done();
            }
        }
    }

    public final ResultRecord getCurrentRecord() {
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, snapshotCurrentSnapshot), snapshotCurrentSnapshot, false, this.calculation);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        Function1 readObserver = SnapshotKt.currentSnapshot().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, snapshotCurrentSnapshot), snapshotCurrentSnapshot, true, this.calculation).result;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.first = (ResultRecord) stateRecord;
    }

    public final String toString() {
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.current(this.first, this);
        return "DerivedState(value=" + (resultRecord.isValid(this, SnapshotKt.currentSnapshot()) ? String.valueOf(resultRecord.result) : "<Not calculated>") + ")@" + hashCode();
    }
}
