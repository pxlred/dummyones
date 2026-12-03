package defpackage;

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class z48 {
    public int[] X = l80.o;
    public Object[] Y = l80.q;
    public int Z;

    public final int a(Object obj) {
        int i = this.Z * 2;
        Object[] objArr = this.Y;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.Z;
        if (i2 == 0) {
            return -1;
        }
        int iX = l80.x(i2, i, this.X);
        if (iX < 0 || tt3.o0(obj, this.Y[iX << 1])) {
            return iX;
        }
        int i3 = iX + 1;
        while (i3 < i2 && this.X[i3] == i) {
            if (tt3.o0(obj, this.Y[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iX - 1; i4 >= 0 && this.X[i4] == i; i4--) {
            if (tt3.o0(obj, this.Y[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        int i = this.Z;
        if (i > 0) {
            this.X = l80.o;
            this.Y = l80.q;
            i = 0;
            this.Z = 0;
        }
        if (i <= 0) {
            return;
        }
        qi0.i();
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.Z;
        if (i == 0) {
            return -1;
        }
        int iX = l80.x(i, 0, this.X);
        if (iX < 0 || this.Y[iX << 1] == null) {
            return iX;
        }
        int i2 = iX + 1;
        while (i2 < i && this.X[i2] == 0) {
            if (this.Y[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iX - 1; i3 >= 0 && this.X[i3] == 0; i3--) {
            if (this.Y[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.Z) {
            z = true;
        }
        if (z) {
            return this.Y[i << 1];
        }
        qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof z48) {
                int i = this.Z;
                if (i != ((z48) obj).Z) {
                    return false;
                }
                z48 z48Var = (z48) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objE = e(i2);
                    Object objH = h(i2);
                    Object obj2 = z48Var.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !z48Var.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.Z != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.Z;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objE2 = e(i4);
                Object objH2 = h(i4);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.Z)) {
            qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.Y;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.X;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                rt.x0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.Y;
                rt.y0(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.Y;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.X = Arrays.copyOf(iArr, i7);
            this.Y = Arrays.copyOf(this.Y, i7 << 1);
            if (i2 != this.Z) {
                qi0.i();
                return null;
            }
            if (i > 0) {
                rt.x0(0, 0, i, iArr, this.X);
                rt.y0(0, 0, i3, objArr, this.Y);
            }
            if (i < i4) {
                int i8 = i + 1;
                rt.x0(i, i8, i2, iArr, this.X);
                rt.y0(i3, i8 << 1, i2 << 1, objArr, this.Y);
            }
        }
        if (i2 == this.Z) {
            this.Z = i4;
            return obj;
        }
        qi0.i();
        return null;
    }

    public final Object g(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.Z) {
            z = true;
        }
        if (!z) {
            qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.Y;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.Y[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.Y[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        boolean z = false;
        if (i >= 0 && i < this.Z) {
            z = true;
        }
        if (z) {
            return this.Y[(i << 1) + 1];
        }
        qi0.n(u06.k(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final int hashCode() {
        int[] iArr = this.X;
        Object[] objArr = this.Y;
        int i = this.Z;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.Z <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.Z;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i2 = (iB << 1) + 1;
            Object[] objArr = this.Y;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iB;
        int[] iArr = this.X;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.X = Arrays.copyOf(iArr, i4);
            this.Y = Arrays.copyOf(this.Y, i4 << 1);
            if (i != this.Z) {
                qi0.i();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.X;
            int i5 = i3 + 1;
            rt.x0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.Y;
            rt.y0(i5 << 1, i3 << 1, this.Z << 1, objArr2, objArr2);
        }
        int i6 = this.Z;
        if (i == i6) {
            int[] iArr3 = this.X;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.Y;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.Z = i6 + 1;
                return null;
            }
        }
        qi0.i();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !tt3.o0(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !tt3.o0(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }

    public final int size() {
        return this.Z;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.Z * 28);
        sb.append('{');
        int i = this.Z;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objE = e(i2);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }
}
