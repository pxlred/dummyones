package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q84 implements ja4 {
    public final k94 a;
    public final p84 b;
    public final yy2 c;

    public q84(k94 k94Var, p84 p84Var, yy2 yy2Var) {
        this.a = k94Var;
        this.b = p84Var;
        this.c = yy2Var;
    }

    @Override // defpackage.ja4
    public final int a() {
        return this.b.w().Y;
    }

    @Override // defpackage.ja4
    public final void b(int i, Object obj, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1493551140);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2 | (b33Var.i(obj) ? 32 : 16) | (b33Var.g(this) ? 256 : 128);
        byte b = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k02.e(obj, i, this.a.o, rw.Y(726189336, new tx3(this, i, b), b33Var), b33Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r((byte) 10, i, i2, (Object) this, obj);
        }
    }

    @Override // defpackage.ja4
    public final Object c(int i) {
        Object objO = this.c.o(i);
        return objO == null ? this.b.y(i) : objO;
    }

    @Override // defpackage.ja4
    public final Object d(int i) {
        return this.b.u(i);
    }

    @Override // defpackage.ja4
    public final int e(Object obj) {
        return this.c.m(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q84)) {
            return false;
        }
        return tt3.o0(this.b, ((q84) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
