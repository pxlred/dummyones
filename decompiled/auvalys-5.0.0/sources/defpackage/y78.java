package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y78 extends x2 {
    public static final y78 Y = new y78(new Object[0]);
    public final Object[] X;

    public y78(Object[] objArr) {
        this.X = objArr;
    }

    @Override // defpackage.u0
    public final int a() {
        return this.X.length;
    }

    @Override // defpackage.x2
    public final x2 b(int i, Object obj) {
        Object[] objArr = this.X;
        w22.m(i, objArr.length);
        if (i == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            rt.B0(0, i, 6, objArr, objArr2);
            rt.y0(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new y78(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        rt.y0(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new dc6(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.x2
    public final x2 c(Object obj) {
        Object[] objArr = this.X;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new y78(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new dc6(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // defpackage.x2
    public final x2 e(Collection collection) {
        Object[] objArr = this.X;
        if (collection.size() + objArr.length > 32) {
            ec6 ec6VarF = f();
            ec6VarF.addAll(collection);
            return ec6VarF.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new y78(objArrCopyOf);
    }

    @Override // defpackage.x2
    public final ec6 f() {
        return new ec6(this, null, this.X, 0);
    }

    @Override // defpackage.x2
    public final x2 g(w2 w2Var) {
        Object[] objArr = this.X;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) w2Var.b(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? Y : new y78(rt.D0(objArrCopyOf, 0, length));
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.X;
        w22.l(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.x2
    public final x2 h(int i) {
        Object[] objArr = this.X;
        w22.l(i, objArr.length);
        if (objArr.length == 1) {
            return Y;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        rt.y0(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new y78(objArrCopyOf);
    }

    @Override // defpackage.x2
    public final x2 i(int i, Object obj) {
        Object[] objArr = this.X;
        w22.l(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new y78(objArrCopyOf);
    }

    @Override // defpackage.x1, java.util.List
    public final int indexOf(Object obj) {
        return rt.Q0(this.X, obj);
    }

    @Override // defpackage.x1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.X;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.x1, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.X;
        w22.m(i, objArr.length);
        return new wf0(objArr, i, objArr.length);
    }
}
