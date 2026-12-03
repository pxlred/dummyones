package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j68 extends nt3 {
    public zg9 t0;
    public long u0;
    public long v0;
    public boolean w0;
    public final e86 x0;

    public j68(zg9 zg9Var) {
        super((byte) 1);
        this.t0 = zg9Var;
        this.u0 = -9223372034707292160L;
        this.v0 = ri1.b(0, 0, 0, 0, 15);
        this.x0 = n62.N(null);
    }

    @Override // defpackage.nt3, defpackage.h74
    public final c85 j(final e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS;
        char c;
        long j2;
        long jD;
        if (e85Var.y0()) {
            this.v0 = j;
            this.w0 = true;
            ud6VarS = x75Var.S(j);
        } else {
            ud6VarS = x75Var.S(this.w0 ? this.v0 : j);
        }
        final ud6 ud6Var = ud6VarS;
        long j3 = (ud6Var.Y & 4294967295L) | (ud6Var.X << 32);
        if (e85Var.y0()) {
            this.u0 = j3;
            c = ' ';
            jD = j3;
            j2 = jD;
        } else {
            long j4 = !us3.a(this.u0, -9223372034707292160L) ? this.u0 : j3;
            e86 e86Var = this.x0;
            i68 i68Var = (i68) e86Var.getValue();
            if (i68Var != null) {
                um umVar = i68Var.a;
                c = ' ';
                j2 = j3;
                boolean z = (us3.a(j4, ((us3) umVar.e()).a) || umVar.f()) ? false : true;
                if (!us3.a(j4, ((us3) umVar.f.getValue()).a) || z) {
                    i68Var.b = ((us3) umVar.e()).a;
                    rr5.Y(f1(), null, null, new lu0((byte) 6, j4, null, i68Var, this), 3);
                }
            } else {
                long j5 = j4;
                c = ' ';
                j2 = j3;
                i68Var = new i68(new um(new us3(j5), mj7.u, new us3(4294967297L), 8), j5);
            }
            e86Var.setValue(i68Var);
            jD = ri1.d(j, ((us3) i68Var.a.e()).a);
        }
        final int i = (int) (jD >> c);
        final int i2 = (int) (jD & 4294967295L);
        final long j6 = j2;
        return e85Var.c0(i, i2, he2.X, new h13(this) { // from class: h68
            @Override // defpackage.h13
            public final Object b(Object obj) {
                td6 td6Var = (td6) obj;
                long j7 = (i << 32) | (i2 & 4294967295L);
                y64 layoutDirection = e85Var.getLayoutDirection();
                long j8 = j6;
                float f = (((int) (j7 >> 32)) - ((int) (j8 >> 32))) / 2.0f;
                float f2 = (((int) (j7 & 4294967295L)) - ((int) (j8 & 4294967295L))) / 2.0f;
                float f3 = layoutDirection == y64.X ? -1.0f : (-1.0f) * (-1.0f);
                float f4 = (1.0f - 1.0f) * f2;
                int iRound = Math.round((f3 + 1.0f) * f);
                td6.z(td6Var, ud6Var, (Math.round(f4) & 4294967295L) | (iRound << 32));
                return dj9.a;
            }
        });
    }

    @Override // defpackage.kl5
    public final void j1() {
        this.u0 = -9223372034707292160L;
        this.w0 = false;
    }

    @Override // defpackage.kl5
    public final void l1() {
        this.x0.setValue(null);
    }
}
