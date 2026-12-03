package androidx.compose.runtime.snapshots;

import androidx.activity.OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.GapComposer$derivedStateObserver$1;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.ui.ComposedModifierKt$$ExternalSyntheticLambda0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.google.common.math.IntMath;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SnapshotStateObserver {
    public OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0 applyUnsubscribe;
    public ObservedScopeMap currentMap;
    public final Function1 onChangedExecutor;
    public boolean sendingNotifications;
    public final AtomicReference pendingChanges = new AtomicReference(null);
    public final ComposerKt$$ExternalSyntheticLambda0 applyObserver = new ComposerKt$$ExternalSyntheticLambda0(24, this);
    public final TextKt$$ExternalSyntheticLambda2 readObserver = new TextKt$$ExternalSyntheticLambda2(17, this);
    public final MutableVector observedScopeMaps = new MutableVector(new ObservedScopeMap[16]);
    public final Object observedScopeMapsLock = new Object();
    public long currentMapThreadId = -1;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ObservedScopeMap {
        public final MutableScatterMap _dependencyToDerivedStates;
        public final MutableScatterSet _invalidated;
        public final MutableScatterMap _recordedDerivedStateValues;
        public MutableScatterMap _scopeToValues;
        public MutableVector _statesToReread;
        public MutableScatterMap _valueToScopes;
        public Object currentScope;
        public MutableObjectIntMap currentScopeReads;
        public int currentToken = -1;
        public final MutableScatterMap dependencyToDerivedStates;
        public int deriveStateScopeCount;
        public final GapComposer$derivedStateObserver$1 derivedStateObserver;
        public final MutableScatterSet invalidated;
        public final Function1 onChanged;
        public boolean readingDerivedStates;
        public final MutableScatterMap recordedDerivedStateValues;

        public ObservedScopeMap(Function1 function1) {
            this.onChanged = function1;
            MutableScatterSet mutableScatterSet = this._invalidated;
            if (mutableScatterSet == null) {
                mutableScatterSet = new MutableScatterSet();
                this._invalidated = mutableScatterSet;
            }
            this.invalidated = mutableScatterSet;
            this.derivedStateObserver = new GapComposer$derivedStateObserver$1((byte) 1, this);
            MutableScatterMap mutableScatterMapM899constructorimpl$default = this._dependencyToDerivedStates;
            if (mutableScatterMapM899constructorimpl$default == null) {
                mutableScatterMapM899constructorimpl$default = IntMath.m899constructorimpl$default();
                this._dependencyToDerivedStates = mutableScatterMapM899constructorimpl$default;
            }
            this.dependencyToDerivedStates = mutableScatterMapM899constructorimpl$default;
            MutableScatterMap mutableScatterMap = this._recordedDerivedStateValues;
            if (mutableScatterMap == null) {
                mutableScatterMap = new MutableScatterMap();
                this._recordedDerivedStateValues = mutableScatterMap;
            }
            this.recordedDerivedStateValues = mutableScatterMap;
        }

        public final MutableScatterMap getScopeToValues() {
            MutableScatterMap mutableScatterMap = this._scopeToValues;
            if (mutableScatterMap != null) {
                return mutableScatterMap;
            }
            MutableScatterMap mutableScatterMap2 = new MutableScatterMap();
            this._scopeToValues = mutableScatterMap2;
            return mutableScatterMap2;
        }

        public final MutableVector getStatesToReread() {
            MutableVector mutableVector = this._statesToReread;
            if (mutableVector != null) {
                return mutableVector;
            }
            MutableVector mutableVector2 = new MutableVector(new DerivedSnapshotState[16]);
            this._statesToReread = mutableVector2;
            return mutableVector2;
        }

        /* renamed from: getValueToScopes-afanTW4, reason: not valid java name */
        public final MutableScatterMap m394getValueToScopesafanTW4() {
            MutableScatterMap mutableScatterMap = this._valueToScopes;
            if (mutableScatterMap != null) {
                return mutableScatterMap;
            }
            MutableScatterMap mutableScatterMapM899constructorimpl$default = IntMath.m899constructorimpl$default();
            this._valueToScopes = mutableScatterMapM899constructorimpl$default;
            return mutableScatterMapM899constructorimpl$default;
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0234 A[PHI: r21
          0x0234: PHI (r21v25 boolean) = (r21v24 boolean), (r21v26 boolean) binds: [B:93:0x020c, B:101:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:130:0x02bb A[PHI: r21
          0x02bb: PHI (r21v18 boolean) = (r21v17 boolean), (r21v19 boolean) binds: [B:121:0x0292, B:129:0x02b9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:246:0x050c A[EDGE_INSN: B:244:0x0505->B:246:0x050c BREAK  A[LOOP:20: B:230:0x04cb->B:243:0x0502], PHI: r2
          0x050c: PHI (r2v9 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v13 boolean) binds: [B:224:0x04b6, B:228:0x04c7, B:244:0x0505] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:250:0x0518  */
        /* JADX WARN: Removed duplicated region for block: B:259:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:274:0x0575 A[PHI: r0
          0x0575: PHI (r0v8 boolean) = (r0v7 boolean), (r0v9 boolean) binds: [B:265:0x054d, B:273:0x0573] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean recordInvalidation(Set set) {
            char c;
            long j;
            boolean z;
            Iterator it;
            int i;
            Object obj;
            boolean z2;
            Object[] objArr;
            long[] jArr;
            Iterator it2;
            MutableScatterMap mutableScatterMap;
            int i2;
            Object[] objArr2;
            long j2;
            long[] jArr2;
            boolean z3;
            int i3;
            long[] jArr3;
            NeverEqualPolicy neverEqualPolicy;
            Object[] objArr3;
            MutableScatterMap mutableScatterMap2;
            int i4;
            long[] jArr4;
            NeverEqualPolicy neverEqualPolicy2;
            Object[] objArr4;
            MutableScatterMap mutableScatterMap3;
            int i5;
            int i6;
            long j3;
            int i7;
            int i8;
            Object[] objArr5;
            int i9;
            int i10;
            int i11;
            long j4;
            Object[] objArr6;
            int i12;
            int i13;
            long[] jArr5;
            long[] jArr6;
            NeverEqualPolicy neverEqualPolicy3 = NeverEqualPolicy.INSTANCE$3;
            MutableScatterMap mutableScatterMapM394getValueToScopesafanTW4 = m394getValueToScopesafanTW4();
            boolean z4 = set instanceof ScatterSetWrapper;
            MutableScatterMap mutableScatterMap4 = this.dependencyToDerivedStates;
            MutableScatterMap mutableScatterMap5 = this.recordedDerivedStateValues;
            MutableScatterSet mutableScatterSet = this.invalidated;
            if (z4) {
                MutableScatterSet mutableScatterSet2 = ((ScatterSetWrapper) set).set;
                Object[] objArr7 = mutableScatterSet2.elements;
                long[] jArr7 = mutableScatterSet2.metadata;
                int length = jArr7.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    c = 7;
                    z = false;
                    j = -9187201950435737472L;
                    while (true) {
                        long j5 = jArr7[i14];
                        int i15 = 8;
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j5 & 255) < 128) {
                                    Object obj2 = objArr7[(i14 << 3) + i17];
                                    if (obj2 instanceof StateObjectImpl) {
                                        jArr4 = jArr7;
                                        if (!((StateObjectImpl) obj2).m395isReadInh_f27i8$runtime(2)) {
                                        }
                                        j5 = j3 >> 8;
                                        i17 = i8 + 1;
                                        jArr7 = jArr4;
                                        i15 = 8;
                                        neverEqualPolicy3 = neverEqualPolicy2;
                                        mutableScatterMap4 = mutableScatterMap3;
                                        objArr7 = objArr4;
                                        length = i5;
                                        i14 = i6;
                                        i16 = i7;
                                    } else {
                                        jArr4 = jArr7;
                                    }
                                    if (this.readingDerivedStates || !mutableScatterMap4.containsKey(obj2)) {
                                        neverEqualPolicy2 = neverEqualPolicy3;
                                        objArr4 = objArr7;
                                        mutableScatterMap3 = mutableScatterMap4;
                                        i5 = length;
                                        i6 = i14;
                                        j3 = j5;
                                        i7 = i16;
                                        i8 = i17;
                                    } else {
                                        this.readingDerivedStates = true;
                                        try {
                                            Object obj3 = mutableScatterMap4.get(obj2);
                                            if (obj3 != null) {
                                                if (obj3 instanceof MutableScatterSet) {
                                                    MutableScatterSet mutableScatterSet3 = (MutableScatterSet) obj3;
                                                    Object[] objArr8 = mutableScatterSet3.elements;
                                                    long[] jArr8 = mutableScatterSet3.metadata;
                                                    neverEqualPolicy2 = neverEqualPolicy3;
                                                    int length2 = jArr8.length - 2;
                                                    if (length2 >= 0) {
                                                        j3 = j5;
                                                        int i18 = 0;
                                                        Object[] objArr9 = objArr8;
                                                        while (true) {
                                                            long j6 = jArr8[i18];
                                                            objArr4 = objArr7;
                                                            mutableScatterMap3 = mutableScatterMap4;
                                                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                                int i20 = 0;
                                                                while (i20 < i19) {
                                                                    if ((j6 & 255) < 128) {
                                                                        i9 = i20;
                                                                        DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) objArr9[(i18 << 3) + i20];
                                                                        derivedSnapshotState.getClass();
                                                                        j4 = j6;
                                                                        Object obj4 = mutableScatterMap5.get(derivedSnapshotState);
                                                                        NeverEqualPolicy neverEqualPolicy4 = derivedSnapshotState.policy;
                                                                        if (neverEqualPolicy4 == null) {
                                                                            neverEqualPolicy4 = neverEqualPolicy2;
                                                                        }
                                                                        objArr6 = objArr9;
                                                                        if (neverEqualPolicy4.equivalent(derivedSnapshotState.getCurrentRecord().result, obj4)) {
                                                                            i10 = length;
                                                                            i11 = i14;
                                                                            i12 = i16;
                                                                            i13 = i17;
                                                                            getStatesToReread().add(derivedSnapshotState);
                                                                        } else {
                                                                            Object obj5 = mutableScatterMapM394getValueToScopesafanTW4.get(derivedSnapshotState);
                                                                            if (obj5 != null) {
                                                                                if (obj5 instanceof MutableScatterSet) {
                                                                                    MutableScatterSet mutableScatterSet4 = (MutableScatterSet) obj5;
                                                                                    Object[] objArr10 = mutableScatterSet4.elements;
                                                                                    long[] jArr9 = mutableScatterSet4.metadata;
                                                                                    int length3 = jArr9.length - 2;
                                                                                    if (length3 >= 0) {
                                                                                        i10 = length;
                                                                                        i11 = i14;
                                                                                        int i21 = 0;
                                                                                        while (true) {
                                                                                            long j7 = jArr9[i21];
                                                                                            i12 = i16;
                                                                                            i13 = i17;
                                                                                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                                int i22 = 8 - ((~(i21 - length3)) >>> 31);
                                                                                                int i23 = 0;
                                                                                                while (i23 < i22) {
                                                                                                    if ((j7 & 255) < 128) {
                                                                                                        jArr6 = jArr9;
                                                                                                        mutableScatterSet.add(objArr10[(i21 << 3) + i23]);
                                                                                                        z = true;
                                                                                                    } else {
                                                                                                        jArr6 = jArr9;
                                                                                                    }
                                                                                                    j7 >>= i15;
                                                                                                    i23++;
                                                                                                    jArr9 = jArr6;
                                                                                                }
                                                                                                jArr5 = jArr9;
                                                                                                if (i22 != i15) {
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                jArr5 = jArr9;
                                                                                            }
                                                                                            if (i21 == length3) {
                                                                                                break;
                                                                                            }
                                                                                            i21++;
                                                                                            i16 = i12;
                                                                                            i17 = i13;
                                                                                            jArr9 = jArr5;
                                                                                            i15 = 8;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    i10 = length;
                                                                                    i11 = i14;
                                                                                    i12 = i16;
                                                                                    i13 = i17;
                                                                                    mutableScatterSet.add(obj5);
                                                                                    z = true;
                                                                                }
                                                                            }
                                                                            i10 = length;
                                                                            i11 = i14;
                                                                        }
                                                                        j6 = j4 >> 8;
                                                                        i15 = 8;
                                                                        i20 = i9 + 1;
                                                                        objArr9 = objArr6;
                                                                        length = i10;
                                                                        i14 = i11;
                                                                        i16 = i12;
                                                                        i17 = i13;
                                                                    } else {
                                                                        i9 = i20;
                                                                        i10 = length;
                                                                        i11 = i14;
                                                                        j4 = j6;
                                                                        objArr6 = objArr9;
                                                                    }
                                                                    i12 = i16;
                                                                    i13 = i17;
                                                                    j6 = j4 >> 8;
                                                                    i15 = 8;
                                                                    i20 = i9 + 1;
                                                                    objArr9 = objArr6;
                                                                    length = i10;
                                                                    i14 = i11;
                                                                    i16 = i12;
                                                                    i17 = i13;
                                                                }
                                                                i5 = length;
                                                                i6 = i14;
                                                                objArr5 = objArr9;
                                                                i7 = i16;
                                                                i8 = i17;
                                                                if (i19 != i15) {
                                                                    break;
                                                                }
                                                            } else {
                                                                i5 = length;
                                                                i6 = i14;
                                                                objArr5 = objArr9;
                                                                i7 = i16;
                                                                i8 = i17;
                                                            }
                                                            if (i18 == length2) {
                                                                break;
                                                            }
                                                            i18++;
                                                            mutableScatterMap4 = mutableScatterMap3;
                                                            objArr7 = objArr4;
                                                            objArr9 = objArr5;
                                                            length = i5;
                                                            i14 = i6;
                                                            i16 = i7;
                                                            i17 = i8;
                                                            i15 = 8;
                                                        }
                                                    }
                                                } else {
                                                    neverEqualPolicy2 = neverEqualPolicy3;
                                                    objArr4 = objArr7;
                                                    mutableScatterMap3 = mutableScatterMap4;
                                                    i5 = length;
                                                    i6 = i14;
                                                    j3 = j5;
                                                    i7 = i16;
                                                    i8 = i17;
                                                    DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) obj3;
                                                    Object obj6 = mutableScatterMap5.get(derivedSnapshotState2);
                                                    NeverEqualPolicy neverEqualPolicy5 = derivedSnapshotState2.policy;
                                                    if (neverEqualPolicy5 == null) {
                                                        neverEqualPolicy5 = neverEqualPolicy2;
                                                    }
                                                    if (neverEqualPolicy5.equivalent(derivedSnapshotState2.getCurrentRecord().result, obj6)) {
                                                        getStatesToReread().add(derivedSnapshotState2);
                                                    } else {
                                                        Object obj7 = mutableScatterMapM394getValueToScopesafanTW4.get(derivedSnapshotState2);
                                                        if (obj7 != null) {
                                                            if (obj7 instanceof MutableScatterSet) {
                                                                MutableScatterSet mutableScatterSet5 = (MutableScatterSet) obj7;
                                                                Object[] objArr11 = mutableScatterSet5.elements;
                                                                long[] jArr10 = mutableScatterSet5.metadata;
                                                                int length4 = jArr10.length - 2;
                                                                if (length4 >= 0) {
                                                                    int i24 = 0;
                                                                    while (true) {
                                                                        long j8 = jArr10[i24];
                                                                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                            int i25 = 8 - ((~(i24 - length4)) >>> 31);
                                                                            for (int i26 = 0; i26 < i25; i26++) {
                                                                                if ((j8 & 255) < 128) {
                                                                                    mutableScatterSet.add(objArr11[(i24 << 3) + i26]);
                                                                                    z = true;
                                                                                }
                                                                                j8 >>= 8;
                                                                            }
                                                                            if (i25 != 8) {
                                                                                break;
                                                                            }
                                                                            if (i24 == length4) {
                                                                                break;
                                                                            }
                                                                            i24++;
                                                                        }
                                                                        j5 = j3 >> 8;
                                                                        i17 = i8 + 1;
                                                                        jArr7 = jArr4;
                                                                        i15 = 8;
                                                                        neverEqualPolicy3 = neverEqualPolicy2;
                                                                        mutableScatterMap4 = mutableScatterMap3;
                                                                        objArr7 = objArr4;
                                                                        length = i5;
                                                                        i14 = i6;
                                                                        i16 = i7;
                                                                    }
                                                                }
                                                            } else {
                                                                mutableScatterSet.add(obj7);
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                }
                                                this.readingDerivedStates = false;
                                            } else {
                                                neverEqualPolicy2 = neverEqualPolicy3;
                                            }
                                            objArr4 = objArr7;
                                            mutableScatterMap3 = mutableScatterMap4;
                                            i5 = length;
                                            i6 = i14;
                                            j3 = j5;
                                            i7 = i16;
                                            i8 = i17;
                                            this.readingDerivedStates = false;
                                        } finally {
                                        }
                                    }
                                    Object obj8 = mutableScatterMapM394getValueToScopesafanTW4.get(obj2);
                                    if (obj8 != null) {
                                        if (obj8 instanceof MutableScatterSet) {
                                            MutableScatterSet mutableScatterSet6 = (MutableScatterSet) obj8;
                                            Object[] objArr12 = mutableScatterSet6.elements;
                                            long[] jArr11 = mutableScatterSet6.metadata;
                                            int length5 = jArr11.length - 2;
                                            if (length5 >= 0) {
                                                int i27 = 0;
                                                while (true) {
                                                    long j9 = jArr11[i27];
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i28 = 8 - ((~(i27 - length5)) >>> 31);
                                                        long j10 = j9;
                                                        for (int i29 = 0; i29 < i28; i29++) {
                                                            if ((j10 & 255) < 128) {
                                                                mutableScatterSet.add(objArr12[(i27 << 3) + i29]);
                                                                z = true;
                                                            }
                                                            j10 >>= 8;
                                                        }
                                                        if (i28 != 8) {
                                                            break;
                                                        }
                                                        if (i27 == length5) {
                                                            break;
                                                        }
                                                        i27++;
                                                    }
                                                }
                                            }
                                        } else {
                                            mutableScatterSet.add(obj8);
                                            z = true;
                                        }
                                    }
                                    j5 = j3 >> 8;
                                    i17 = i8 + 1;
                                    jArr7 = jArr4;
                                    i15 = 8;
                                    neverEqualPolicy3 = neverEqualPolicy2;
                                    mutableScatterMap4 = mutableScatterMap3;
                                    objArr7 = objArr4;
                                    length = i5;
                                    i14 = i6;
                                    i16 = i7;
                                } else {
                                    jArr4 = jArr7;
                                }
                                neverEqualPolicy2 = neverEqualPolicy3;
                                objArr4 = objArr7;
                                mutableScatterMap3 = mutableScatterMap4;
                                i5 = length;
                                i6 = i14;
                                j3 = j5;
                                i7 = i16;
                                i8 = i17;
                                j5 = j3 >> 8;
                                i17 = i8 + 1;
                                jArr7 = jArr4;
                                i15 = 8;
                                neverEqualPolicy3 = neverEqualPolicy2;
                                mutableScatterMap4 = mutableScatterMap3;
                                objArr7 = objArr4;
                                length = i5;
                                i14 = i6;
                                i16 = i7;
                            }
                            jArr3 = jArr7;
                            neverEqualPolicy = neverEqualPolicy3;
                            objArr3 = objArr7;
                            mutableScatterMap2 = mutableScatterMap4;
                            int i30 = length;
                            int i31 = i14;
                            if (i16 != i15) {
                                break;
                            }
                            length = i30;
                            i4 = i31;
                        } else {
                            jArr3 = jArr7;
                            neverEqualPolicy = neverEqualPolicy3;
                            objArr3 = objArr7;
                            mutableScatterMap2 = mutableScatterMap4;
                            i4 = i14;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i14 = i4 + 1;
                        jArr7 = jArr3;
                        neverEqualPolicy3 = neverEqualPolicy;
                        mutableScatterMap4 = mutableScatterMap2;
                        objArr7 = objArr3;
                    }
                } else {
                    c = 7;
                    j = -9187201950435737472L;
                    z = false;
                }
            } else {
                MutableScatterMap mutableScatterMap6 = mutableScatterMap4;
                c = 7;
                j = -9187201950435737472L;
                Iterator it3 = set.iterator();
                boolean z5 = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if ((next instanceof StateObjectImpl) && !((StateObjectImpl) next).m395isReadInh_f27i8$runtime(2)) {
                        it = it3;
                    } else if (this.readingDerivedStates) {
                        it = it3;
                        i = 0;
                        boolean z6 = z5;
                        obj = mutableScatterMapM394getValueToScopesafanTW4.get(next);
                        if (obj != null) {
                        }
                        z5 = z6;
                    } else {
                        MutableScatterMap mutableScatterMap7 = mutableScatterMap6;
                        if (mutableScatterMap7.containsKey(next)) {
                            this.readingDerivedStates = true;
                            try {
                                Object obj9 = mutableScatterMap7.get(next);
                                if (obj9 == null) {
                                    it = it3;
                                    mutableScatterMap6 = mutableScatterMap7;
                                    i = 0;
                                    this.readingDerivedStates = false;
                                    boolean z62 = z5;
                                    obj = mutableScatterMapM394getValueToScopesafanTW4.get(next);
                                    if (obj != null) {
                                        if (obj instanceof MutableScatterSet) {
                                            MutableScatterSet mutableScatterSet7 = (MutableScatterSet) obj;
                                            Object[] objArr13 = mutableScatterSet7.elements;
                                            long[] jArr12 = mutableScatterSet7.metadata;
                                            int length6 = jArr12.length - 2;
                                            if (length6 >= 0) {
                                                int i32 = i;
                                                while (true) {
                                                    long j11 = jArr12[i32];
                                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i33 = 8 - ((~(i32 - length6)) >>> 31);
                                                        long j12 = j11;
                                                        for (int i34 = i; i34 < i33; i34++) {
                                                            if ((j12 & 255) < 128) {
                                                                mutableScatterSet.add(objArr13[(i32 << 3) + i34]);
                                                                z62 = true;
                                                            }
                                                            j12 >>= 8;
                                                        }
                                                        if (i33 != 8) {
                                                            break;
                                                        }
                                                        if (i32 == length6) {
                                                            break;
                                                        }
                                                        i32++;
                                                    }
                                                }
                                            }
                                        } else {
                                            mutableScatterSet.add(obj);
                                            z62 = true;
                                        }
                                    }
                                    z5 = z62;
                                } else {
                                    if (obj9 instanceof MutableScatterSet) {
                                        MutableScatterSet mutableScatterSet8 = (MutableScatterSet) obj9;
                                        Object[] objArr14 = mutableScatterSet8.elements;
                                        long[] jArr13 = mutableScatterSet8.metadata;
                                        int length7 = jArr13.length - 2;
                                        if (length7 >= 0) {
                                            boolean z7 = z5;
                                            int i35 = 0;
                                            while (true) {
                                                long j13 = jArr13[i35];
                                                long[] jArr14 = jArr13;
                                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                    int i37 = 0;
                                                    while (i37 < i36) {
                                                        if ((j13 & 255) < 128) {
                                                            it2 = it3;
                                                            DerivedSnapshotState derivedSnapshotState3 = (DerivedSnapshotState) objArr14[(i35 << 3) + i37];
                                                            derivedSnapshotState3.getClass();
                                                            mutableScatterMap = mutableScatterMap7;
                                                            Object obj10 = mutableScatterMap5.get(derivedSnapshotState3);
                                                            i2 = i37;
                                                            NeverEqualPolicy neverEqualPolicy6 = derivedSnapshotState3.policy;
                                                            if (neverEqualPolicy6 == null) {
                                                                neverEqualPolicy6 = neverEqualPolicy3;
                                                            }
                                                            objArr2 = objArr14;
                                                            if (neverEqualPolicy6.equivalent(derivedSnapshotState3.getCurrentRecord().result, obj10)) {
                                                                j2 = j13;
                                                                jArr2 = jArr14;
                                                                getStatesToReread().add(derivedSnapshotState3);
                                                            } else {
                                                                Object obj11 = mutableScatterMapM394getValueToScopesafanTW4.get(derivedSnapshotState3);
                                                                if (obj11 != null) {
                                                                    if (obj11 instanceof MutableScatterSet) {
                                                                        MutableScatterSet mutableScatterSet9 = (MutableScatterSet) obj11;
                                                                        Object[] objArr15 = mutableScatterSet9.elements;
                                                                        long[] jArr15 = mutableScatterSet9.metadata;
                                                                        int length8 = jArr15.length - 2;
                                                                        j2 = j13;
                                                                        if (length8 >= 0) {
                                                                            int i38 = 0;
                                                                            boolean z8 = z7;
                                                                            while (true) {
                                                                                long j14 = jArr15[i38];
                                                                                boolean z9 = z8;
                                                                                jArr2 = jArr14;
                                                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int i39 = 8 - ((~(i38 - length8)) >>> 31);
                                                                                    long j15 = j14;
                                                                                    for (int i40 = 0; i40 < i39; i40++) {
                                                                                        if ((j15 & 255) < 128) {
                                                                                            mutableScatterSet.add(objArr15[(i38 << 3) + i40]);
                                                                                            z9 = true;
                                                                                        }
                                                                                        j15 >>= 8;
                                                                                    }
                                                                                    if (i39 != 8) {
                                                                                        z3 = z9;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                z8 = z9;
                                                                                if (i38 == length8) {
                                                                                    z7 = z8;
                                                                                    break;
                                                                                }
                                                                                i38++;
                                                                                jArr14 = jArr2;
                                                                            }
                                                                        }
                                                                        z3 = z7;
                                                                    } else {
                                                                        j2 = j13;
                                                                        jArr2 = jArr14;
                                                                        mutableScatterSet.add(obj11);
                                                                        z3 = true;
                                                                    }
                                                                    z7 = z3;
                                                                } else {
                                                                    j2 = j13;
                                                                }
                                                                jArr2 = jArr14;
                                                                z3 = z7;
                                                                z7 = z3;
                                                            }
                                                        } else {
                                                            it2 = it3;
                                                            mutableScatterMap = mutableScatterMap7;
                                                            i2 = i37;
                                                            objArr2 = objArr14;
                                                            j2 = j13;
                                                            jArr2 = jArr14;
                                                        }
                                                        j13 = j2 >> 8;
                                                        i37 = i2 + 1;
                                                        it3 = it2;
                                                        objArr14 = objArr2;
                                                        mutableScatterMap7 = mutableScatterMap;
                                                        jArr14 = jArr2;
                                                    }
                                                    it = it3;
                                                    mutableScatterMap6 = mutableScatterMap7;
                                                    objArr = objArr14;
                                                    jArr = jArr14;
                                                    if (i36 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    it = it3;
                                                    mutableScatterMap6 = mutableScatterMap7;
                                                    objArr = objArr14;
                                                    jArr = jArr14;
                                                }
                                                if (i35 == length7) {
                                                    break;
                                                }
                                                i35++;
                                                it3 = it;
                                                objArr14 = objArr;
                                                mutableScatterMap7 = mutableScatterMap6;
                                                jArr13 = jArr;
                                            }
                                            z5 = z7;
                                        }
                                    } else {
                                        it = it3;
                                        mutableScatterMap6 = mutableScatterMap7;
                                        DerivedSnapshotState derivedSnapshotState4 = (DerivedSnapshotState) obj9;
                                        Object obj12 = mutableScatterMap5.get(derivedSnapshotState4);
                                        NeverEqualPolicy neverEqualPolicy7 = derivedSnapshotState4.policy;
                                        if (neverEqualPolicy7 == null) {
                                            neverEqualPolicy7 = neverEqualPolicy3;
                                        }
                                        if (neverEqualPolicy7.equivalent(derivedSnapshotState4.getCurrentRecord().result, obj12)) {
                                            getStatesToReread().add(derivedSnapshotState4);
                                        } else {
                                            Object obj13 = mutableScatterMapM394getValueToScopesafanTW4.get(derivedSnapshotState4);
                                            if (obj13 == null) {
                                                z2 = z5;
                                                z5 = z2;
                                            } else {
                                                if (obj13 instanceof MutableScatterSet) {
                                                    MutableScatterSet mutableScatterSet10 = (MutableScatterSet) obj13;
                                                    Object[] objArr16 = mutableScatterSet10.elements;
                                                    long[] jArr16 = mutableScatterSet10.metadata;
                                                    int length9 = jArr16.length - 2;
                                                    if (length9 >= 0) {
                                                        boolean z10 = z5;
                                                        int i41 = 0;
                                                        while (true) {
                                                            long j16 = jArr16[i41];
                                                            if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i42 = 8 - ((~(i41 - length9)) >>> 31);
                                                                long j17 = j16;
                                                                for (int i43 = 0; i43 < i42; i43++) {
                                                                    if ((j17 & 255) < 128) {
                                                                        mutableScatterSet.add(objArr16[(i41 << 3) + i43]);
                                                                        z10 = true;
                                                                    }
                                                                    j17 >>= 8;
                                                                }
                                                                if (i42 != 8) {
                                                                    z2 = z10;
                                                                    break;
                                                                }
                                                            }
                                                            if (i41 == length9) {
                                                                z5 = z10;
                                                                break;
                                                            }
                                                            i41++;
                                                        }
                                                        z2 = z5;
                                                    }
                                                } else {
                                                    mutableScatterSet.add(obj13);
                                                    z2 = true;
                                                }
                                                z5 = z2;
                                            }
                                        }
                                    }
                                    i = 0;
                                    this.readingDerivedStates = false;
                                    boolean z622 = z5;
                                    obj = mutableScatterMapM394getValueToScopesafanTW4.get(next);
                                    if (obj != null) {
                                    }
                                    z5 = z622;
                                }
                            } finally {
                            }
                        } else {
                            mutableScatterMap6 = mutableScatterMap7;
                            it = it3;
                            i = 0;
                            boolean z6222 = z5;
                            obj = mutableScatterMapM394getValueToScopesafanTW4.get(next);
                            if (obj != null) {
                            }
                            z5 = z6222;
                        }
                    }
                    it3 = it;
                }
                z = z5;
            }
            if (!this.readingDerivedStates && getStatesToReread().size != 0) {
                MutableVector statesToReread = getStatesToReread();
                Object[] objArr17 = statesToReread.content;
                int i44 = statesToReread.size;
                for (int i45 = 0; i45 < i44; i45++) {
                    DerivedSnapshotState derivedSnapshotState5 = (DerivedSnapshotState) objArr17[i45];
                    MutableScatterMap scopeToValues = getScopeToValues();
                    int iHashCode = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
                    Object obj14 = m394getValueToScopesafanTW4().get(derivedSnapshotState5);
                    if (obj14 != null) {
                        if (obj14 instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet11 = (MutableScatterSet) obj14;
                            Object[] objArr18 = mutableScatterSet11.elements;
                            long[] jArr17 = mutableScatterSet11.metadata;
                            int length10 = jArr17.length - 2;
                            if (length10 >= 0) {
                                while (true) {
                                    long j18 = jArr17[i3];
                                    if ((((~j18) << c) & j18 & j) != j) {
                                        int i46 = 8 - ((~(i3 - length10)) >>> 31);
                                        long j19 = j18;
                                        for (int i47 = 0; i47 < i46; i47++) {
                                            if ((j19 & 255) < 128) {
                                                Object obj15 = objArr18[(i3 << 3) + i47];
                                                MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) scopeToValues.get(obj15);
                                                if (mutableObjectIntMap == null) {
                                                    mutableObjectIntMap = new MutableObjectIntMap();
                                                    scopeToValues.set(obj15, mutableObjectIntMap);
                                                }
                                                recordRead(derivedSnapshotState5, iHashCode, obj15, mutableObjectIntMap);
                                            }
                                            j19 >>= 8;
                                        }
                                        if (i46 == 8) {
                                            break;
                                        }
                                    }
                                    i3 = i3 != length10 ? i3 + 1 : 0;
                                }
                            }
                        } else {
                            MutableObjectIntMap mutableObjectIntMap2 = (MutableObjectIntMap) scopeToValues.get(obj14);
                            if (mutableObjectIntMap2 == null) {
                                mutableObjectIntMap2 = new MutableObjectIntMap();
                                scopeToValues.set(obj14, mutableObjectIntMap2);
                            }
                            recordRead(derivedSnapshotState5, iHashCode, obj14, mutableObjectIntMap2);
                        }
                    }
                }
                getStatesToReread().clear();
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void recordRead(Object obj, int i, Object obj2, MutableObjectIntMap mutableObjectIntMap) {
            int i2;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int iFindIndex = mutableObjectIntMap.findIndex(obj);
            if (iFindIndex < 0) {
                iFindIndex = ~iFindIndex;
                i2 = -1;
            } else {
                i2 = mutableObjectIntMap.values[iFindIndex];
            }
            mutableObjectIntMap.keys[iFindIndex] = obj;
            mutableObjectIntMap.values[iFindIndex] = i;
            if ((obj instanceof DerivedSnapshotState) && i2 != i) {
                DerivedSnapshotState.ResultRecord currentRecord = ((DerivedSnapshotState) obj).getCurrentRecord();
                this.recordedDerivedStateValues.set(obj, currentRecord.result);
                MutableObjectIntMap mutableObjectIntMap2 = currentRecord.dependencies;
                MutableScatterMap mutableScatterMap = this.dependencyToDerivedStates;
                IntMath.m903removeScopeimpl(mutableScatterMap, obj);
                Object[] objArr = mutableObjectIntMap2.keys;
                long[] jArr = mutableObjectIntMap2.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    StateObject stateObject = (StateObject) objArr[(i3 << 3) + i5];
                                    if (stateObject instanceof StateObjectImpl) {
                                        ((StateObjectImpl) stateObject).m396recordReadInh_f27i8$runtime(2);
                                    }
                                    IntMath.m897addimpl(mutableScatterMap, stateObject, obj);
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 == length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
            if (i2 == -1) {
                if (obj instanceof StateObjectImpl) {
                    ((StateObjectImpl) obj).m396recordReadInh_f27i8$runtime(2);
                }
                IntMath.m897addimpl(m394getValueToScopesafanTW4(), obj, obj2);
            }
        }

        public final void removeObservation(Object obj, Object obj2) {
            IntMath.m902removeimpl(m394getValueToScopesafanTW4(), obj2, obj);
            if (!(obj2 instanceof DerivedSnapshotState) || m394getValueToScopesafanTW4().containsKey(obj2)) {
                return;
            }
            IntMath.m903removeScopeimpl(this.dependencyToDerivedStates, obj2);
            this.recordedDerivedStateValues.remove(obj2);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void removeScopeIf(ComposedModifierKt$$ExternalSyntheticLambda0 composedModifierKt$$ExternalSyntheticLambda0) {
            long[] jArr;
            long[] jArr2;
            long j;
            char c;
            long j2;
            int i;
            long j3;
            MutableScatterMap scopeToValues = getScopeToValues();
            long[] jArr3 = scopeToValues.metadata;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j4 = jArr3[i2];
                char c2 = 7;
                long j5 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j4 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = scopeToValues.keys[i6];
                            c = c2;
                            MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) scopeToValues.values[i6];
                            j2 = j5;
                            Boolean bool = (Boolean) composedModifierKt$$ExternalSyntheticLambda0.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = mutableObjectIntMap.keys;
                                int[] iArr = mutableObjectIntMap.values;
                                long[] jArr4 = mutableObjectIntMap.metadata;
                                int i7 = i3;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j = j4;
                                    int i8 = 0;
                                    while (true) {
                                        long j6 = jArr4[i8];
                                        long[] jArr5 = jArr4;
                                        if ((((~j6) << c) & j6 & j2) != j2) {
                                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j6 & 255) < 128) {
                                                    int i11 = (i8 << 3) + i10;
                                                    j3 = j6;
                                                    Object obj2 = objArr[i11];
                                                    int i12 = iArr[i11];
                                                    removeObservation(obj, obj2);
                                                } else {
                                                    j3 = j6;
                                                }
                                                i10++;
                                                j6 = j3 >> i7;
                                            }
                                            if (i9 != i7) {
                                                break;
                                            }
                                        }
                                        if (i8 == length2) {
                                            break;
                                        }
                                        i8++;
                                        jArr4 = jArr5;
                                        i7 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j = j4;
                                }
                                if (bool.booleanValue()) {
                                    scopeToValues.removeValueAt(i6);
                                }
                                i = 8;
                            }
                        } else {
                            jArr2 = jArr3;
                            j = j4;
                            c = c2;
                            j2 = j5;
                            i = i3;
                        }
                        i5++;
                        i3 = i;
                        j4 = j >> i;
                        c2 = c;
                        j5 = j2;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i4 != i3) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i2 == length) {
                    return;
                }
                i2++;
                jArr3 = jArr;
            }
        }
    }

    public SnapshotStateObserver(Function1 function1) {
        this.onChangedExecutor = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void clear(Object obj) {
        int i;
        int i2;
        synchronized (this.observedScopeMapsLock) {
            try {
                MutableVector mutableVector = this.observedScopeMaps;
                int i3 = mutableVector.size;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    Object[] objArr = mutableVector.content;
                    if (i4 < i3) {
                        ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i4];
                        MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) observedScopeMap.getScopeToValues().remove(obj);
                        if (mutableObjectIntMap == null) {
                            i = i4;
                        } else {
                            Object[] objArr2 = mutableObjectIntMap.keys;
                            int[] iArr = mutableObjectIntMap.values;
                            long[] jArr = mutableObjectIntMap.metadata;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j = jArr[i6];
                                    i = i4;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                                        int i8 = 0;
                                        while (i8 < i7) {
                                            if ((j & 255) < 128) {
                                                int i9 = (i6 << 3) + i8;
                                                i2 = i8;
                                                Object obj2 = objArr2[i9];
                                                int i10 = iArr[i9];
                                                observedScopeMap.removeObservation(obj, obj2);
                                            } else {
                                                i2 = i8;
                                            }
                                            j >>= 8;
                                            i8 = i2 + 1;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 == length) {
                                            break;
                                        }
                                        i6++;
                                        i4 = i;
                                    }
                                }
                            }
                        }
                        if (!(observedScopeMap.getScopeToValues()._size != 0)) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr3 = mutableVector.content;
                            objArr3[i - i5] = objArr3[i];
                        }
                        i4 = i + 1;
                    } else {
                        int i11 = i3 - i5;
                        Arrays.fill(objArr, i11, i3, (Object) null);
                        mutableVector.size = i11;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean drainChanges() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.observedScopeMapsLock) {
            z = this.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.pendingChanges;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List listSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ComposerKt.composeRuntimeError("Unexpected notification");
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                        return false;
                    }
                    List list2 = (List) obj;
                    Set set3 = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        listSubList = list2.get(1);
                    } else if (list2.size() > 2) {
                        listSubList = list2.subList(1, list2.size());
                    }
                    set2 = set3;
                    list = listSubList;
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.observedScopeMapsLock) {
                MutableVector mutableVector = this.observedScopeMaps;
                Object[] objArr = mutableVector.content;
                int i = mutableVector.size;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ObservedScopeMap) objArr[i2]).recordInvalidation(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void observeReads(Object obj, Function1 function1, Function0 function0) {
        MutableVector mutableVector;
        Object obj2;
        ObservedScopeMap observedScopeMap;
        boolean z;
        ObservedScopeMap observedScopeMap2;
        long j;
        long j2;
        ObservedScopeMap observedScopeMap3;
        Snapshot transparentObserverMutableSnapshot;
        long j3;
        MutableObjectIntMap mutableObjectIntMap;
        int i;
        long j4;
        MutableObjectIntMap mutableObjectIntMap2;
        long jCurrentThreadId = Expect_jvmKt.currentThreadId();
        synchronized (this.observedScopeMapsLock) {
            mutableVector = this.observedScopeMaps;
            Object[] objArr = mutableVector.content;
            int i2 = mutableVector.size;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((ObservedScopeMap) obj2).onChanged == function1) {
                    break;
                } else {
                    i3++;
                }
            }
            observedScopeMap = (ObservedScopeMap) obj2;
            z = true;
            if (observedScopeMap == null) {
                function1.getClass();
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
                observedScopeMap = new ObservedScopeMap(function1);
                mutableVector.add(observedScopeMap);
            }
            observedScopeMap2 = this.currentMap;
            j = this.currentMapThreadId;
        }
        long j5 = mutableVector;
        if (j != -1) {
            j5 = mutableVector;
            if (j != jCurrentThreadId) {
                String name = Thread.currentThread().getName();
                StringBuilder sbM = Fragment$5$$ExternalSyntheticOutline0.m(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbM.append(jCurrentThreadId);
                sbM.append(", name=");
                sbM.append(name);
                sbM.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                PreconditionsKt.throwIllegalArgumentException(sbM.toString());
                j5 = sbM;
            }
        }
        try {
            synchronized (this.observedScopeMapsLock) {
                try {
                    this.currentMap = observedScopeMap;
                    this.currentMapThreadId = jCurrentThreadId;
                } catch (Throwable th) {
                    th = th;
                    j2 = j5;
                }
            }
            TextKt$$ExternalSyntheticLambda2 textKt$$ExternalSyntheticLambda2 = this.readObserver;
            Object obj3 = observedScopeMap.currentScope;
            MutableObjectIntMap mutableObjectIntMap3 = observedScopeMap.currentScopeReads;
            int i4 = observedScopeMap.currentToken;
            observedScopeMap.currentScope = obj;
            observedScopeMap.currentScopeReads = (MutableObjectIntMap) observedScopeMap.getScopeToValues().get(obj);
            if (observedScopeMap.currentToken == -1) {
                observedScopeMap.currentToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            }
            GapComposer$derivedStateObserver$1 gapComposer$derivedStateObserver$1 = observedScopeMap.derivedStateObserver;
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt__DerivedStateKt.derivedStateObservers();
            try {
                mutableVectorDerivedStateObservers.add(gapComposer$derivedStateObserver$1);
                if (textKt$$ExternalSyntheticLambda2 == null) {
                    function0.invoke();
                    observedScopeMap3 = observedScopeMap;
                } else {
                    Snapshot snapshot = (Snapshot) SnapshotKt.threadSnapshot.get();
                    if (snapshot instanceof TransparentObserverMutableSnapshot) {
                        observedScopeMap3 = observedScopeMap;
                        if (((TransparentObserverMutableSnapshot) snapshot).threadId == Expect_jvmKt.currentThreadId()) {
                            Function1 function12 = ((TransparentObserverMutableSnapshot) snapshot).readObserver;
                            Function1 function13 = ((TransparentObserverMutableSnapshot) snapshot).writeObserver;
                            try {
                                ((TransparentObserverMutableSnapshot) snapshot).readObserver = SnapshotKt.mergedReadObserver(textKt$$ExternalSyntheticLambda2, function12, true);
                                ((TransparentObserverMutableSnapshot) snapshot).writeObserver = function13;
                                function0.invoke();
                                ((TransparentObserverMutableSnapshot) snapshot).readObserver = function12;
                                ((TransparentObserverMutableSnapshot) snapshot).writeObserver = function13;
                            } catch (Throwable th2) {
                                ((TransparentObserverMutableSnapshot) snapshot).readObserver = function12;
                                ((TransparentObserverMutableSnapshot) snapshot).writeObserver = function13;
                                throw th2;
                            }
                        }
                    } else {
                        observedScopeMap3 = observedScopeMap;
                    }
                    if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                        transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, textKt$$ExternalSyntheticLambda2, null, true, false);
                    } else {
                        transparentObserverMutableSnapshot = snapshot.takeNestedSnapshot(textKt$$ExternalSyntheticLambda2);
                    }
                    try {
                        Snapshot snapshotMakeCurrent = transparentObserverMutableSnapshot.makeCurrent();
                        try {
                            function0.invoke();
                            Snapshot.restoreCurrent(snapshotMakeCurrent);
                            transparentObserverMutableSnapshot.dispose();
                        } catch (Throwable th3) {
                            try {
                                Snapshot.restoreCurrent(snapshotMakeCurrent);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    transparentObserverMutableSnapshot.dispose();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                ObservedScopeMap observedScopeMap4 = observedScopeMap3;
                Object obj4 = observedScopeMap4.currentScope;
                obj4.getClass();
                int i5 = observedScopeMap4.currentToken;
                MutableObjectIntMap mutableObjectIntMap4 = observedScopeMap4.currentScopeReads;
                if (mutableObjectIntMap4 != null) {
                    try {
                        long[] jArr = mutableObjectIntMap4.metadata;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j6 = jArr[i6];
                                boolean z2 = z;
                                MutableObjectIntMap mutableObjectIntMap5 = mutableObjectIntMap4;
                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j6 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j6;
                                            mutableObjectIntMap2 = mutableObjectIntMap5;
                                            Object obj5 = mutableObjectIntMap2.keys[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = mutableObjectIntMap2.values[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    observedScopeMap4.removeObservation(obj4, obj5);
                                                }
                                                if (z3) {
                                                    mutableObjectIntMap2.removeValueAt(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.observedScopeMapsLock) {
                                                    this.currentMap = observedScopeMap2;
                                                    this.currentMapThreadId = j2;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j6;
                                            mutableObjectIntMap2 = mutableObjectIntMap5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j7 = j3;
                                        mutableObjectIntMap5 = mutableObjectIntMap2;
                                        j6 = j4 >> 8;
                                        j = j7;
                                    }
                                    mutableObjectIntMap = mutableObjectIntMap5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    mutableObjectIntMap = mutableObjectIntMap5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                mutableObjectIntMap4 = mutableObjectIntMap;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.observedScopeMapsLock) {
                        }
                    }
                }
                observedScopeMap4.currentScope = obj3;
                observedScopeMap4.currentScopeReads = mutableObjectIntMap3;
                observedScopeMap4.currentToken = i4;
                synchronized (this.observedScopeMapsLock) {
                    this.currentMap = observedScopeMap2;
                    this.currentMapThreadId = j3;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void start() {
        ComposerKt$$ExternalSyntheticLambda0 composerKt$$ExternalSyntheticLambda0 = this.applyObserver;
        SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
        synchronized (SnapshotKt.lock) {
            SnapshotKt.applyObservers = CollectionsKt.plus(composerKt$$ExternalSyntheticLambda0, SnapshotKt.applyObservers);
        }
        this.applyUnsubscribe = new OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0((byte) 3, (Object) composerKt$$ExternalSyntheticLambda0);
    }

    public final void clear() {
        synchronized (this.observedScopeMapsLock) {
            MutableVector mutableVector = this.observedScopeMaps;
            Object[] objArr = mutableVector.content;
            int i = mutableVector.size;
            for (int i2 = 0; i2 < i; i2++) {
                ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i2];
                observedScopeMap.m394getValueToScopesafanTW4().clear();
                observedScopeMap.getScopeToValues().clear();
                observedScopeMap.dependencyToDerivedStates.clear();
                observedScopeMap.recordedDerivedStateValues.clear();
            }
        }
    }
}
