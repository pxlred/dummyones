package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lb4 extends m52 {
    public final yy2 f = new yy2();
    public xp5 g;

    public lb4(h13 h13Var) {
        h13Var.b(this);
    }

    public static /* synthetic */ void b0(lb4 lb4Var, String str, x13 x13Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        lb4Var.a0(str, null, x13Var);
    }

    public static /* synthetic */ void d0(lb4 lb4Var, int i, h13 h13Var, ce1 ce1Var, int i2) {
        if ((i2 & 2) != 0) {
            h13Var = null;
        }
        lb4Var.c0(i, h13Var, jk.m0, ce1Var);
    }

    public final void a0(Object obj, String str, x13 x13Var) {
        byte b = 3;
        this.f.d(1, new jb4(obj != null ? new fn(obj, b) : null, new fn(str, b), new ce1(-857469575, true, new qj((Object) x13Var, (byte) 6))));
    }

    public final void c0(int i, h13 h13Var, h13 h13Var2, ce1 ce1Var) {
        this.f.d(i, new jb4(h13Var, h13Var2, ce1Var));
    }

    @Override // defpackage.m52
    public final yy2 w() {
        return this.f;
    }
}
