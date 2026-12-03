package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a65 implements Map, Serializable, r44 {
    public static final a65 r0;
    public Object[] X;
    public Object[] Y;
    public int[] Z;
    public int[] h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public b65 n0;
    public c65 o0;
    public b65 p0;
    public boolean q0;

    static {
        a65 a65Var = new a65(0);
        a65Var.q0 = true;
        r0 = a65Var;
    }

    public a65(int i) {
        if (i < 0) {
            qi0.n("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.X = objArr;
        this.Y = null;
        this.Z = iArr;
        this.h0 = new int[iHighestOneBit];
        this.i0 = 2;
        this.j0 = 0;
        this.k0 = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.i0 * 2;
            int length = this.h0.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.h0;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.j0;
                    Object[] objArr = this.X;
                    if (i5 < objArr.length) {
                        int i6 = i5 + 1;
                        this.j0 = i6;
                        objArr[i5] = obj;
                        this.Z[i5] = i;
                        iArr[i] = i6;
                        this.m0++;
                        this.l0++;
                        if (i3 > this.i0) {
                            this.i0 = i3;
                        }
                        return i5;
                    }
                    f(1);
                } else {
                    if (tt3.o0(this.X[i4 - 1], obj)) {
                        return -i4;
                    }
                    i3++;
                    if (i3 > i2) {
                        j(this.h0.length * 2);
                        break;
                    }
                    i = i == 0 ? this.h0.length - 1 : i - 1;
                }
            }
        }
    }

    public final a65 b() {
        c();
        this.q0 = true;
        if (this.m0 > 0) {
            return this;
        }
        a65 a65Var = r0;
        a65Var.getClass();
        return a65Var;
    }

    public final void c() {
        if (this.q0) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.j0 - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.Z;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.h0[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        s22.f0(this.X, 0, this.j0);
        Object[] objArr = this.Y;
        if (objArr != null) {
            s22.f0(objArr, 0, this.j0);
        }
        this.m0 = 0;
        this.j0 = 0;
        this.l0++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.Y;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.j0;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.Z;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.X;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.h0[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        s22.f0(this.X, i3, i);
        if (objArr != null) {
            s22.f0(objArr, i3, this.j0);
        }
        this.j0 = i3;
    }

    public final boolean e(Collection collection) {
        boolean zO0;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zO0 = false;
                    } else {
                        Object[] objArr = this.Y;
                        objArr.getClass();
                        zO0 = tt3.o0(objArr[iG], entry.getValue());
                    }
                    if (!zO0) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        b65 b65Var = this.p0;
        if (b65Var != null) {
            return b65Var;
        }
        b65 b65Var2 = new b65(this, (byte) 0);
        this.p0 = b65Var2;
        return b65Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.m0 == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.X;
        int length = objArr.length;
        int i2 = this.j0;
        int i3 = length - i2;
        int i4 = i2 - this.m0;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.X = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.Y;
            this.Y = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.Z = Arrays.copyOf(this.Z, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.h0.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.i0;
        while (true) {
            int i3 = this.h0[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (tt3.o0(this.X[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.h0.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.Y;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.j0;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.Z[i] >= 0) {
                Object[] objArr = this.Y;
                objArr.getClass();
                if (tt3.o0(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        x55 x55Var = new x55(this, (byte) 0);
        int i = 0;
        while (x55Var.hasNext()) {
            int i2 = x55Var.X;
            a65 a65Var = (a65) x55Var.h0;
            if (i2 >= a65Var.j0) {
                ju1.p();
                return 0;
            }
            x55Var.X = i2 + 1;
            x55Var.Y = i2;
            Object obj = a65Var.X[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = a65Var.Y;
            objArr.getClass();
            Object obj2 = objArr[x55Var.Y];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            x55Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.k0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.m0 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3[r0] = r6;
        r5.Z[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i) {
        this.l0++;
        int i2 = 0;
        if (this.j0 > this.m0) {
            d(false);
        }
        this.h0 = new int[i];
        this.k0 = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.j0) {
            int i3 = i2 + 1;
            int i4 = i(this.X[i2]);
            int i5 = this.i0;
            while (true) {
                int[] iArr = this.h0;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    qi0.p("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
        }
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.X;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.Y;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.Z[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.h0.length - 1 : length - 1;
                int[] iArr2 = this.h0;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.i0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.X[i3]) - length;
                    iArr = this.h0;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.Z[i3] = i5;
        }
        this.Z[i] = -1;
        this.m0--;
        this.l0++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b65 b65Var = this.n0;
        if (b65Var != null) {
            return b65Var;
        }
        b65 b65Var2 = new b65(this, (byte) 1);
        this.n0 = b65Var2;
        return b65Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.Y;
        if (objArr == null) {
            int length = this.X.length;
            if (length < 0) {
                qi0.n("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.Y = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.Y;
            if (objArr == null) {
                int length = this.X.length;
                if (length < 0) {
                    qi0.n("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.Y = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!tt3.o0(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.Y;
        objArr.getClass();
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.m0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.m0 * 3) + 2);
        sb.append("{");
        int i = 0;
        x55 x55Var = new x55(this, (byte) 0);
        while (x55Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = x55Var.X;
            a65 a65Var = (a65) x55Var.h0;
            if (i2 >= a65Var.j0) {
                ju1.p();
                return null;
            }
            x55Var.X = i2 + 1;
            x55Var.Y = i2;
            Object obj = a65Var.X[i2];
            if (obj == a65Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = a65Var.Y;
            objArr.getClass();
            Object obj2 = objArr[x55Var.Y];
            if (obj2 == a65Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            x55Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        c65 c65Var = this.o0;
        if (c65Var != null) {
            return c65Var;
        }
        c65 c65Var2 = new c65(this, (byte) 0);
        this.o0 = c65Var2;
        return c65Var2;
    }

    public a65() {
        this(8);
    }
}
