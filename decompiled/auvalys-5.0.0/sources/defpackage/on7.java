package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class on7 implements nn7 {
    public static final ya4 i0 = new ya4(new i07(14), new mc7((byte) 9));
    public final Map X;
    public final tq5 Y;
    public qn7 Z;
    public final xn6 h0;

    public on7(Map map) {
        this.X = map;
        long[] jArr = jp7.a;
        this.Y = new tq5();
        this.h0 = new xn6(this, (byte) 27);
    }

    @Override // defpackage.nn7
    public final void b(Object obj, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(533563200);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(this) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            b33Var.d0(obj);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                xn6 xn6Var = this.h0;
                if (!((Boolean) xn6Var.b(obj)).booleanValue()) {
                    ju1.o("Type of the key ", obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.");
                    return;
                }
                Map map = (Map) this.X.get(obj);
                rb2 rb2Var = sn7.a;
                tn7 tn7Var = new tn7(new rn7(map, xn6Var));
                b33Var.k0(tn7Var);
                objP = tn7Var;
            }
            tn7 tn7Var2 = (tn7) objP;
            st3.e(new zz6[]{sn7.a.a(tn7Var2), iw4.a.a(tn7Var2)}, ce1Var, b33Var, (i2 & 112) | 8);
            boolean zI = b33Var.i(this) | b33Var.i(obj) | b33Var.i(tn7Var2);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new ox3((Object) this, obj, (Object) tn7Var2, (byte) 26);
                b33Var.k0(objP2);
            }
            mj7.R(dj9.a, (h13) objP2, b33Var);
            if (b33Var.y && b33Var.H.i == b33Var.z) {
                b33Var.z = -1;
                b33Var.y = false;
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) this, obj, (w13) ce1Var, i, (byte) 21);
        }
    }

    @Override // defpackage.nn7
    public final void f(Object obj) {
        if (this.Y.k(obj) == null) {
            this.X.remove(obj);
        }
    }
}
