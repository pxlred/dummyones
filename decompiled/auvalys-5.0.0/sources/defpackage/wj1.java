package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wj1 {
    public final r98 a = new r98();

    public static void b(wj1 wj1Var, v13 v13Var, ce1 ce1Var, f13 f13Var, int i) {
        if ((i & 8) != 0) {
            ce1Var = null;
        }
        wj1Var.a.add(new ce1(-1789283891, true, new la4(v13Var, wj1Var, ce1Var, f13Var)));
    }

    public final void a(uj1 uj1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-798501095);
        int i2 = (b33Var.g(uj1Var) ? 4 : 2) | i | (b33Var.g(this) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            r98 r98Var = this.a;
            int size = r98Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((x13) r98Var.get(i3)).d(uj1Var, b33Var, Integer.valueOf(i2 & 14));
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(this, uj1Var, i, (byte) 23);
        }
    }
}
