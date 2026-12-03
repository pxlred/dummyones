package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p84 extends m52 {
    public static final o84 i = new o84(0);
    public final f94 f = new f94(this);
    public final yy2 g = new yy2();
    public boolean h;

    public p84(h13 h13Var) {
        h13Var.b(this);
    }

    public static void a0(p84 p84Var, String str, h13 h13Var, ce1 ce1Var, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        byte b = 2;
        if ((i2 & 2) != 0) {
            h13Var = null;
        }
        p84Var.g.d(1, new m84(str != null ? new fn(str, b) : null, h13Var != null ? new n84(h13Var, (byte) 0) : i, new ov3((byte) 21), new ce1(-291643851, true, new qj((Object) ce1Var, (byte) 5))));
        if (h13Var != null) {
            p84Var.h = true;
        }
    }

    public static /* synthetic */ void c0(p84 p84Var, int i2, h13 h13Var, hf4 hf4Var, ce1 ce1Var, int i3) {
        h13 h13Var2 = hf4Var;
        if ((i3 & 8) != 0) {
            h13Var2 = jk.k0;
        }
        p84Var.b0(i2, h13Var, null, h13Var2, ce1Var);
    }

    public final void b0(int i2, h13 h13Var, v13 v13Var, h13 h13Var2, ce1 ce1Var) {
        this.g.d(i2, new m84(h13Var, v13Var == null ? i : v13Var, h13Var2, ce1Var));
        if (v13Var != null) {
            this.h = true;
        }
    }

    @Override // defpackage.m52
    public final yy2 w() {
        return this.g;
    }
}
