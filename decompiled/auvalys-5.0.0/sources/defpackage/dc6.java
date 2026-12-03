package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dc6 extends x2 {
    public final Object[] X;
    public final Object[] Y;
    public final int Z;
    public final int h0;

    public dc6(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.X = objArr;
        this.Y = objArr2;
        this.Z = i;
        this.h0 = i2;
        if (!(a() > 32)) {
            qt6.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] j(Object[] objArr, int i, int i2, Object obj, o4 o4Var) {
        int iP = sp8.p(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iP == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            rt.y0(iP + 1, iP, 31, objArr, objArrCopyOf);
            o4Var.b = objArr[31];
            objArrCopyOf[iP] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iP];
        obj2.getClass();
        objArrCopyOf2[iP] = j((Object[]) obj2, i3, i2, obj, o4Var);
        while (true) {
            iP++;
            if (iP >= 32 || objArrCopyOf2[iP] == null) {
                break;
            }
            Object obj3 = objArr[iP];
            obj3.getClass();
            objArrCopyOf2[iP] = j((Object[]) obj3, i3, 0, o4Var.b, o4Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] l(Object[] objArr, int i, int i2, o4 o4Var) {
        Object[] objArrL;
        int iP = sp8.p(i2, i);
        if (i == 5) {
            o4Var.b = objArr[iP];
            objArrL = null;
        } else {
            Object obj = objArr[iP];
            obj.getClass();
            objArrL = l((Object[]) obj, i - 5, i2, o4Var);
        }
        if (objArrL == null && iP == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iP] = objArrL;
        return objArrCopyOf;
    }

    public static Object[] r(int i, int i2, Object obj, Object[] objArr) {
        int iP = sp8.p(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iP] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iP];
        obj2.getClass();
        objArrCopyOf[iP] = r(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.Z;
    }

    @Override // defpackage.x2
    public final x2 b(int i, Object obj) {
        int i2 = this.Z;
        w22.m(i, i2);
        if (i == i2) {
            return c(obj);
        }
        int iQ = q();
        Object[] objArr = this.X;
        if (i >= iQ) {
            return k(i - iQ, obj, objArr);
        }
        o4 o4Var = new o4(null, (byte) 3);
        return k(0, o4Var.b, j(objArr, this.h0, i, obj, o4Var));
    }

    @Override // defpackage.x2
    public final x2 c(Object obj) {
        int iQ = q();
        int i = this.Z;
        int i2 = i - iQ;
        Object[] objArr = this.X;
        Object[] objArr2 = this.Y;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new dc6(objArr, objArrCopyOf, i + 1, this.h0);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return m(objArr, objArr2, objArr3);
    }

    @Override // defpackage.x2
    public final ec6 f() {
        return new ec6(this, this.X, this.Y, this.h0);
    }

    @Override // defpackage.x2
    public final x2 g(w2 w2Var) {
        ec6 ec6Var = new ec6(this, this.X, this.Y, this.h0);
        ec6Var.z(w2Var);
        return ec6Var.c();
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        w22.l(i, a());
        if (q() <= i) {
            objArr = this.Y;
        } else {
            Object[] objArr2 = this.X;
            for (int i2 = this.h0; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[sp8.p(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.x2
    public final x2 h(int i) {
        w22.l(i, a());
        int iQ = q();
        int i2 = this.h0;
        Object[] objArr = this.X;
        return i >= iQ ? p(objArr, iQ, i2, i - iQ) : p(o(objArr, i2, i, new o4(this.Y[0], (byte) 3)), iQ, i2, 0);
    }

    @Override // defpackage.x2
    public final x2 i(int i, Object obj) {
        int i2 = this.Z;
        w22.l(i, i2);
        int iQ = q();
        Object[] objArr = this.X;
        Object[] objArr2 = this.Y;
        int i3 = this.h0;
        if (iQ > i) {
            return new dc6(r(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new dc6(objArr, objArrCopyOf, i2, i3);
    }

    public final dc6 k(int i, Object obj, Object[] objArr) {
        int iQ = q();
        int i2 = this.Z;
        int i3 = i2 - iQ;
        Object[] objArr2 = this.Y;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            rt.y0(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new dc6(objArr, objArrCopyOf, i2 + 1, this.h0);
        }
        Object obj2 = objArr2[31];
        rt.y0(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m(objArr, objArrCopyOf, objArr3);
    }

    @Override // defpackage.x1, java.util.List
    public final ListIterator listIterator(int i) {
        w22.m(i, this.Z);
        return new fc6(i, this.Z, (this.h0 / 5) + 1, this.X, this.Y);
    }

    public final dc6 m(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.Z;
        int i2 = i >> 5;
        int i3 = this.h0;
        if (i2 <= (1 << i3)) {
            return new dc6(n(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new dc6(n(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] n(int i, Object[] objArr, Object[] objArr2) {
        int iP = sp8.p(a() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iP] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iP] = n(i - 5, (Object[]) objArrCopyOf[iP], objArr2);
        return objArrCopyOf;
    }

    public final Object[] o(Object[] objArr, int i, int i2, o4 o4Var) {
        int iP = sp8.p(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iP == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            rt.y0(iP, iP + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = o4Var.b;
            o4Var.b = objArr[iP];
            return objArrCopyOf;
        }
        int iP2 = objArr[31] == null ? sp8.p(q() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iP + 1;
        if (i4 <= iP2) {
            while (true) {
                Object obj = objArrCopyOf2[iP2];
                obj.getClass();
                objArrCopyOf2[iP2] = o((Object[]) obj, i3, 0, o4Var);
                if (iP2 == i4) {
                    break;
                }
                iP2--;
            }
        }
        Object obj2 = objArrCopyOf2[iP];
        obj2.getClass();
        objArrCopyOf2[iP] = o((Object[]) obj2, i3, i2, o4Var);
        return objArrCopyOf2;
    }

    public final x2 p(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.Z - i;
        if (i4 != 1) {
            Object[] objArr2 = this.Y;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                rt.y0(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new dc6(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new y78(objArr);
        }
        o4 o4Var = new o4(null, (byte) 3);
        Object[] objArrL = l(objArr, i2, i - 1, o4Var);
        objArrL.getClass();
        Object obj = o4Var.b;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrL[1] != null) {
            return new dc6(objArrL, objArr3, i, i2);
        }
        Object obj2 = objArrL[0];
        obj2.getClass();
        return new dc6((Object[]) obj2, objArr3, i, i2 - 5);
    }

    public final int q() {
        return (this.Z - 1) & (-32);
    }
}
