package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ub6 implements Iterator, o44 {
    public final vf9[] X;
    public int Y;
    public boolean Z = true;

    public ub6(uf9 uf9Var, vf9[] vf9VarArr) {
        this.X = vf9VarArr;
        vf9VarArr[0].a(uf9Var.d, Integer.bitCount(uf9Var.a) * 2, 0);
        this.Y = 0;
        a();
    }

    public final void a() {
        int i = this.Y;
        vf9[] vf9VarArr = this.X;
        vf9 vf9Var = vf9VarArr[i];
        if (vf9Var.Z < vf9Var.Y) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                vf9 vf9Var2 = vf9VarArr[i];
                int i2 = vf9Var2.Z;
                Object[] objArr = vf9Var2.X;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    vf9Var2.Z = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.Y = iB;
                return;
            }
            if (i > 0) {
                vf9 vf9Var3 = vf9VarArr[i - 1];
                int i3 = vf9Var3.Z;
                int length2 = vf9Var3.X.length;
                vf9Var3.Z = i3 + 1;
            }
            vf9VarArr[i].a(uf9.e.d, 0, 0);
            i--;
        }
        this.Z = false;
    }

    public final int b(int i) {
        vf9[] vf9VarArr = this.X;
        vf9 vf9Var = vf9VarArr[i];
        int i2 = vf9Var.Z;
        if (i2 < vf9Var.Y) {
            return i;
        }
        Object[] objArr = vf9Var.X;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        uf9 uf9Var = (uf9) obj;
        if (i == 6) {
            vf9 vf9Var2 = vf9VarArr[i + 1];
            Object[] objArr2 = uf9Var.d;
            vf9Var2.a(objArr2, objArr2.length, 0);
        } else {
            vf9VarArr[i + 1].a(uf9Var.d, Integer.bitCount(uf9Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Z;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.Z) {
            ju1.p();
            return null;
        }
        Object next = this.X[this.Y].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
