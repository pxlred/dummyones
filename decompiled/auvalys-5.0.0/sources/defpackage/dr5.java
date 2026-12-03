package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dr5 implements RandomAccess {
    public Object[] X;
    public jq5 Y;
    public int Z = 0;

    public dr5(Object[] objArr) {
        this.X = objArr;
    }

    public final void a(int i, Object obj) {
        int i2 = this.Z + 1;
        if (this.X.length < i2) {
            m(i2);
        }
        Object[] objArr = this.X;
        int i3 = this.Z;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.Z++;
    }

    public final void b(Object obj) {
        int i = this.Z + 1;
        if (this.X.length < i) {
            m(i);
        }
        Object[] objArr = this.X;
        int i2 = this.Z;
        objArr[i2] = obj;
        this.Z = i2 + 1;
    }

    public final void c(int i, dr5 dr5Var) {
        int i2 = dr5Var.Z;
        if (i2 == 0) {
            return;
        }
        int i3 = this.Z + i2;
        if (this.X.length < i3) {
            m(i3);
        }
        Object[] objArr = this.X;
        int i4 = this.Z;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(dr5Var.X, 0, objArr, i, i2);
        this.Z += i2;
    }

    public final void d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.Z + size;
        if (this.X.length < i2) {
            m(i2);
        }
        Object[] objArr = this.X;
        int i3 = this.Z;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.Z += size;
    }

    public final boolean e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.Z + size;
        if (this.X.length < i3) {
            m(i3);
        }
        Object[] objArr = this.X;
        int i4 = this.Z;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                r55.l0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.Z += size;
        return true;
    }

    public final List f() {
        jq5 jq5Var = this.Y;
        if (jq5Var != null) {
            return jq5Var;
        }
        jq5 jq5Var2 = new jq5(this, (byte) 1);
        this.Y = jq5Var2;
        return jq5Var2;
    }

    public final void g() {
        Object[] objArr = this.X;
        int i = this.Z;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.Z = 0;
    }

    public final boolean h(Object obj) {
        int i = this.Z - 1;
        if (i >= 0) {
            for (int i2 = 0; !tt3.o0(this.X[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.X;
        int i = this.Z;
        for (int i2 = 0; i2 < i; i2++) {
            if (tt3.o0(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return false;
        }
        k(i);
        return true;
    }

    public final Object k(int i) {
        Object[] objArr = this.X;
        Object obj = objArr[i];
        int i2 = this.Z;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.Z - 1;
        this.Z = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void l(int i, int i2) {
        if (i2 > i) {
            int i3 = this.Z;
            if (i2 < i3) {
                Object[] objArr = this.X;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.Z;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.X[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.Z = i5;
        }
    }

    public final void m(int i) {
        Object[] objArr = this.X;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.X = objArr2;
    }
}
