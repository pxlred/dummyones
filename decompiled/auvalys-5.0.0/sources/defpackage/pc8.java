package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pc8 implements pu4 {
    public final h21 a = new h21((byte) 2);
    public volatile boolean b;

    @Override // defpackage.pu4
    public final void b(wh6 wh6Var) {
        this.b = false;
        h21 h21Var = this.a;
        synchronized (h21Var) {
            h21Var.H(0);
        }
    }

    @Override // defpackage.pu4
    public final void c(wh6 wh6Var) {
        this.b = false;
        h21 h21Var = this.a;
        synchronized (h21Var) {
            h21Var.H(0);
        }
    }

    @Override // defpackage.pu4
    public final boolean d(wh6 wh6Var) {
        return false;
    }

    @Override // defpackage.pu4
    public final void e(wh6 wh6Var) {
        this.b = false;
    }

    @Override // defpackage.pu4
    public final void f(ou4 ou4Var, tc9 tc9Var, rl2[] rl2VarArr) {
        tc9Var.getClass();
    }

    @Override // defpackage.pu4
    public final be g(wh6 wh6Var) {
        return this.a;
    }

    @Override // defpackage.pu4
    public final boolean h(ou4 ou4Var) {
        int i;
        long j = ou4Var.d;
        float f = ou4Var.e;
        if (f > 0.0f) {
            j = (long) (j / f);
        }
        h21 h21Var = this.a;
        synchronized (h21Var) {
            i = h21Var.Z * 65536;
        }
        fv5 fv5Var = fv5.a;
        boolean z = true;
        boolean z2 = (!fv5.b() || x32.d) && !x32.b;
        if (j >= 15000000 ? !(!z2 ? i < 2097152 && (!this.b ? j < 60000000 : j < 90000000) : j < 900000000 && i < 8388608) : i >= 16777216) {
            z = false;
        }
        this.b = z;
        return this.b;
    }

    @Override // defpackage.pu4
    public final long i(wh6 wh6Var) {
        return 0L;
    }

    @Override // defpackage.pu4
    public final boolean j(ou4 ou4Var) {
        long j = ou4Var.d;
        float f = ou4Var.e;
        if (f > 0.0f) {
            j = (long) (j / f);
        }
        if (j < (ou4Var.f ? 2000000L : 750000L)) {
            return !this.b && j > 0;
        }
        return true;
    }
}
