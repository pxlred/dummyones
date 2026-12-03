package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class wb6 extends ub6 {
    public final vb6 h0;
    public Object i0;
    public boolean j0;
    public int k0;

    public wb6(vb6 vb6Var, vf9[] vf9VarArr) {
        super(vb6Var.Z, vf9VarArr);
        this.h0 = vb6Var;
        this.k0 = vb6Var.i0;
    }

    public final void c(int i, uf9 uf9Var, Object obj, int i2) {
        int i3 = i2 * 5;
        vf9[] vf9VarArr = this.X;
        if (i3 <= 30) {
            int iK = 1 << jp8.k(i, i3);
            if (uf9Var.h(iK)) {
                vf9VarArr[i2].a(uf9Var.d, Integer.bitCount(uf9Var.a) * 2, uf9Var.f(iK));
                this.Y = i2;
                return;
            } else {
                int iT = uf9Var.t(iK);
                uf9 uf9VarS = uf9Var.s(iT);
                vf9VarArr[i2].a(uf9Var.d, Integer.bitCount(uf9Var.a) * 2, iT);
                c(i, uf9VarS, obj, i2 + 1);
                return;
            }
        }
        vf9 vf9Var = vf9VarArr[i2];
        Object[] objArr = uf9Var.d;
        vf9Var.a(objArr, objArr.length, 0);
        while (true) {
            vf9 vf9Var2 = vf9VarArr[i2];
            if (tt3.o0(vf9Var2.X[vf9Var2.Z], obj)) {
                this.Y = i2;
                return;
            } else {
                vf9VarArr[i2].Z += 2;
            }
        }
    }

    @Override // defpackage.ub6, java.util.Iterator
    public final Object next() {
        if (this.h0.i0 != this.k0) {
            qi0.i();
            return null;
        }
        if (!this.Z) {
            ju1.p();
            return null;
        }
        vf9 vf9Var = this.X[this.Y];
        this.i0 = vf9Var.X[vf9Var.Z];
        this.j0 = true;
        return super.next();
    }

    @Override // defpackage.ub6, java.util.Iterator
    public final void remove() {
        if (!this.j0) {
            w57.m();
            return;
        }
        boolean z = this.Z;
        vb6 vb6Var = this.h0;
        if (!z) {
            eh9.T(vb6Var).remove(this.i0);
        } else {
            if (!z) {
                ju1.p();
                return;
            }
            vf9 vf9Var = this.X[this.Y];
            Object obj = vf9Var.X[vf9Var.Z];
            eh9.T(vb6Var).remove(this.i0);
            c(obj != null ? obj.hashCode() : 0, vb6Var.Z, obj, 0);
        }
        this.i0 = null;
        this.j0 = false;
        this.k0 = vb6Var.i0;
    }
}
