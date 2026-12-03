package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u16 extends i05 {
    public static final u16 d = new u16(0, 1, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        zb7 zb7Var = (zb7) h21Var.k(0);
        Set set = (Set) fe7Var.a;
        if (set == null) {
            return;
        }
        u96 u96Var = new u96(set);
        tq5 tq5Var = (tq5) fe7Var.j;
        if (tq5Var == null) {
            long[] jArr = jp7.a;
            tq5Var = new tq5();
            fe7Var.j = tq5Var;
        }
        tq5Var.m(zb7Var, u96Var);
        ((dr5) fe7Var.d).b(new f33(u96Var, -1));
    }
}
