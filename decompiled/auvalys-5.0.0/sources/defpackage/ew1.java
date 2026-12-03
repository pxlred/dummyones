package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ew1 extends dy2 {
    public final boolean i;
    public final long j;
    public long k;
    public long l;
    public int m;
    public h43 n;

    public ew1(Context context, boolean z, float f) {
        super(context, 1, z);
        this.i = z;
        this.j = (long) (1000000.0f / f);
        this.l = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.dy2, defpackage.aa0, defpackage.g43
    public final void a() throws vq9 {
        super.a();
        try {
            h43 h43Var = this.n;
            if (h43Var != null) {
                h43Var.a();
            }
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void b() {
        super.b();
        try {
            h43 h43Var = this.n;
            if (h43Var != null) {
                h43Var.a();
            }
        } catch (k43 e) {
            this.e.execute(new z90(this, e, (byte) 1));
        }
        this.l = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.m = 0;
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void d(z33 z33Var, h43 h43Var, long j) {
        int i = this.m + 1;
        this.m = i;
        if (i == 1) {
            k(z33Var, h43Var, j);
            l(z33Var);
            this.b.l(h43Var);
            return;
        }
        if (i != 2) {
            long j2 = this.k;
            long j3 = this.l;
            long j4 = j2 - j3;
            long j5 = this.j;
            if (Math.abs(j4 - j5) < Math.abs((j - j3) - j5)) {
                l(z33Var);
            }
        }
        k(z33Var, h43Var, j);
        this.b.l(h43Var);
        if (this.a.d() > 0) {
            this.b.j();
        }
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void flush() {
        super.flush();
        try {
            h43 h43Var = this.n;
            if (h43Var != null) {
                h43Var.a();
            }
        } catch (k43 e) {
            this.e.execute(new z90(this, e, (byte) 1));
        }
        this.l = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.m = 0;
    }

    public final void k(z33 z33Var, h43 h43Var, long j) {
        try {
            h43 h43VarJ = this.n;
            boolean z = this.i;
            if (h43VarJ == null) {
                int i = h43Var.c;
                int i2 = h43Var.d;
                h43VarJ = z33Var.J(k75.C(i, i2, z), h43Var.c, i2);
                this.n = h43VarJ;
            }
            h43VarJ.getClass();
            int i3 = h43VarJ.d;
            int i4 = h43Var.d;
            int i5 = h43Var.c;
            if (i3 != i4 || h43VarJ.c != i5) {
                h43VarJ.a();
                h43VarJ = z33Var.J(k75.C(i5, i4, z), i5, i4);
            }
            k75.L(h43VarJ.b, h43VarJ.c, h43VarJ.d);
            k75.v();
            i(h43Var.a, j);
            this.k = j;
            this.n = h43VarJ;
        } catch (k43 e) {
            e = e;
            this.e.execute(new z90(this, e, (byte) 1));
        } catch (vq9 e2) {
            e = e2;
            this.e.execute(new z90(this, e, (byte) 1));
        }
    }

    public final void l(z33 z33Var) {
        h89 h89Var = this.a;
        try {
            h43 h43Var = this.n;
            h43Var.getClass();
            d68 d68Var = new d68(h43Var.c, h43Var.d);
            h89Var.c(z33Var, d68Var.a, d68Var.b);
            h43 h43VarF = h89Var.f();
            k75.L(h43VarF.b, h43VarF.c, h43VarF.d);
            k75.v();
            i(h43Var.a, this.k);
            this.c.k(h43VarF, this.k);
            this.l = this.k;
        } catch (k43 | vq9 e) {
            this.e.execute(new z90(this, e, (byte) 1));
        }
    }
}
