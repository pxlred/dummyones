package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tc1 extends AbstractMap implements Serializable {
    public static final Object n0 = new Object();
    public transient Object X;
    public transient int[] Y;
    public transient Object[] Z;
    public transient Object[] h0;
    public transient int i0;
    public transient int j0;
    public transient rc1 k0;
    public transient rc1 l0;
    public transient r2 m0;

    public static tc1 a() {
        tc1 tc1Var = new tc1();
        tc1Var.i0 = i52.o(3, 1);
        return tc1Var;
    }

    public static tc1 b(int i) {
        tc1 tc1Var = new tc1();
        w02.z("Expected size must be >= 0", i >= 0);
        tc1Var.i0 = i52.o(i, 1);
        return tc1Var;
    }

    public final Map c() {
        Object obj = this.X;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.i0 += 32;
        Map mapC = c();
        if (mapC != null) {
            this.i0 = i52.o(size(), 3);
            mapC.clear();
            this.X = null;
            this.j0 = 0;
            return;
        }
        Arrays.fill(j(), 0, this.j0, (Object) null);
        Arrays.fill(k(), 0, this.j0, (Object) null);
        Object obj = this.X;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(i(), 0, this.j0, 0);
        this.j0 = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapC = c();
        return mapC != null ? mapC.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsValue(obj);
        }
        for (int i = 0; i < this.j0; i++) {
            if (n62.v(obj, k()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.i0 & 31)) - 1;
    }

    public final int e(Object obj) {
        if (g()) {
            return -1;
        }
        int iB0 = kz7.B0(obj);
        int iD = d();
        Object obj2 = this.X;
        Objects.requireNonNull(obj2);
        int iZ0 = s38.Z0(iB0 & iD, obj2);
        if (iZ0 == 0) {
            return -1;
        }
        int i = ~iD;
        int i2 = iB0 & i;
        do {
            int i3 = iZ0 - 1;
            int i4 = i()[i3];
            if ((i4 & i) == i2 && n62.v(obj, j()[i3])) {
                return i3;
            }
            iZ0 = i4 & iD;
        } while (iZ0 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        rc1 rc1Var = this.l0;
        if (rc1Var != null) {
            return rc1Var;
        }
        rc1 rc1Var2 = new rc1(this, (byte) 0);
        this.l0 = rc1Var2;
        return rc1Var2;
    }

    public final void f(int i, int i2) {
        Object obj = this.X;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        Object[] objArrJ = j();
        Object[] objArrK = k();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrJ[i] = null;
            objArrK[i] = null;
            iArrI[i] = 0;
            return;
        }
        Object obj2 = objArrJ[i3];
        objArrJ[i] = obj2;
        objArrK[i] = objArrK[i3];
        objArrJ[i3] = null;
        objArrK[i3] = null;
        iArrI[i] = iArrI[i3];
        iArrI[i3] = 0;
        int iB0 = kz7.B0(obj2) & i2;
        int iZ0 = s38.Z0(iB0, obj);
        if (iZ0 == size) {
            s38.a1(iB0, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iZ0 - 1;
            int i5 = iArrI[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrI[i4] = s38.M0(i5, i + 1, i2);
                return;
            }
            iZ0 = i6;
        }
    }

    public final boolean g() {
        return this.X == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        return k()[iE];
    }

    public final Object h(Object obj) {
        if (!g()) {
            int iD = d();
            Object obj2 = this.X;
            Objects.requireNonNull(obj2);
            int iW0 = s38.W0(obj, null, iD, obj2, i(), j(), null);
            if (iW0 != -1) {
                Object obj3 = k()[iW0];
                f(iW0, iD);
                this.j0--;
                this.i0 += 32;
                return obj3;
            }
        }
        return n0;
    }

    public final int[] i() {
        int[] iArr = this.Y;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.Z;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] k() {
        Object[] objArr = this.h0;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        rc1 rc1Var = this.k0;
        if (rc1Var != null) {
            return rc1Var;
        }
        rc1 rc1Var2 = new rc1(this, (byte) 1);
        this.k0 = rc1Var2;
        return rc1Var2;
    }

    public final int l(int i, int i2, int i3, int i4) {
        Object objY0 = s38.y0(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            s38.a1(i3 & i5, i4 + 1, objY0);
        }
        Object obj = this.X;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        for (int i6 = 0; i6 <= i; i6++) {
            int iZ0 = s38.Z0(i6, obj);
            while (iZ0 != 0) {
                int i7 = iZ0 - 1;
                int i8 = iArrI[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iZ02 = s38.Z0(i10, objY0);
                s38.a1(i10, iZ0, objY0);
                iArrI[i7] = s38.M0(i9, iZ02, i5);
                iZ0 = i8 & i;
            }
        }
        this.X = objY0;
        this.i0 = s38.M0(this.i0, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f1 -> B:34:0x00d9). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 1;
        if (g()) {
            w02.K("Arrays already allocated", g());
            int i3 = this.i0;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > ((int) (1.0d * iHighestOneBit)) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.X = s38.y0(iMax2);
            this.i0 = s38.M0(this.i0, 32 - Integer.numberOfLeadingZeros(iMax2 - 1), 31);
            this.Y = new int[i3];
            this.Z = new Object[i3];
            this.h0 = new Object[i3];
        }
        Map mapC = c();
        if (mapC != null) {
            return mapC.put(obj, obj2);
        }
        int[] iArrI = i();
        Object[] objArrJ = j();
        Object[] objArrK = k();
        int i4 = this.j0;
        int i5 = i4 + 1;
        int iB0 = kz7.B0(obj);
        int iD = d();
        int i6 = iB0 & iD;
        Object obj3 = this.X;
        Objects.requireNonNull(obj3);
        int iZ0 = s38.Z0(i6, obj3);
        if (iZ0 == 0) {
            if (i5 > iD) {
                iD = l(iD, s38.N0(iD), iB0, i4);
            } else {
                Object obj4 = this.X;
                Objects.requireNonNull(obj4);
                s38.a1(i6, i5, obj4);
            }
            i = 1;
        } else {
            int i7 = ~iD;
            int i8 = iB0 & i7;
            int i9 = 0;
            while (true) {
                int i10 = iZ0 - i2;
                int i11 = iArrI[i10];
                i = i2;
                if ((i11 & i7) == i8 && n62.v(obj, objArrJ[i10])) {
                    Object obj5 = objArrK[i10];
                    objArrK[i10] = obj2;
                    return obj5;
                }
                int i12 = i11 & iD;
                int i13 = i9 + 1;
                if (i12 != 0) {
                    iZ0 = i12;
                    i9 = i13;
                    i2 = i;
                } else {
                    if (i13 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(d() + 1, 1.0f);
                        int i14 = isEmpty() ? -1 : 0;
                        while (i14 >= 0) {
                            linkedHashMap.put(j()[i14], k()[i14]);
                            i14++;
                            if (i14 >= this.j0) {
                                while (i14 >= 0) {
                                }
                            }
                        }
                        this.X = linkedHashMap;
                        this.Y = null;
                        this.Z = null;
                        this.h0 = null;
                        this.i0 += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i5 > iD) {
                        iD = l(iD, s38.N0(iD), iB0, i4);
                    } else {
                        iArrI[i10] = s38.M0(i11, i5, iD);
                    }
                }
            }
        }
        int length = i().length;
        if (i5 > length) {
            int i15 = i;
            int iMin = Math.min(1073741823, (Math.max(i15, length >>> 1) + length) | i15);
            if (iMin != length) {
                this.Y = Arrays.copyOf(i(), iMin);
                this.Z = Arrays.copyOf(j(), iMin);
                this.h0 = Arrays.copyOf(k(), iMin);
            }
        }
        i()[i4] = s38.M0(iB0, 0, iD);
        j()[i4] = obj;
        k()[i4] = obj2;
        this.j0 = i5;
        this.i0 += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.remove(obj);
        }
        Object objH = h(obj);
        if (objH == n0) {
            return null;
        }
        return objH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapC = c();
        return mapC != null ? mapC.size() : this.j0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        r2 r2Var = this.m0;
        if (r2Var != null) {
            return r2Var;
        }
        r2 r2Var2 = new r2(this, (byte) 2);
        this.m0 = r2Var2;
        return r2Var2;
    }
}
