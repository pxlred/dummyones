package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ip5 implements dr9 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lp5 Y;

    public /* synthetic */ ip5(lp5 lp5Var, byte b) {
        this.X = b;
        this.Y = lp5Var;
    }

    @Override // defpackage.dr9
    public void a(vq9 vq9Var) {
        lp5 lp5Var = this.Y;
        lp5Var.f.execute(new vl5((Object) lp5Var, (Object) vq9Var, (byte) 1));
    }

    @Override // defpackage.dr9
    public void c(int i, int i2) {
        this.Y.f.execute(new gp5((byte) 0, i, i2, this));
    }

    @Override // defpackage.dr9
    public void e(long j, boolean z) {
        if (j == 0) {
            this.Y.u = true;
        }
        lp5 lp5Var = this.Y;
        lp5Var.t = j;
        lp5Var.f.execute(new hp5(this, j, z, (byte) 0));
    }

    @Override // defpackage.dr9
    public void h(float f) {
        this.Y.f.execute(new fp5(this, f, (byte) 0));
    }

    @Override // defpackage.dr9
    public void q() {
        this.Y.c();
    }

    @Override // defpackage.dr9
    public final void u() {
        byte b = this.X;
        lp5 lp5Var = this.Y;
        switch (b) {
            case 0:
                lp5Var.f.execute(new zm2((Object) this, (byte) 10));
                break;
            default:
                lp5Var.r = true;
                if (!lp5Var.j.isEmpty()) {
                    lp5Var.c();
                    break;
                } else {
                    iz1 iz1Var = lp5Var.o;
                    iz1Var.getClass();
                    iz1Var.k();
                    break;
                }
        }
    }
}
