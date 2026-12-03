package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l16 extends i05 {
    public static final l16 d = new l16(0, 1, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        dr5 dr5Var;
        zb7 zb7Var = (zb7) h21Var.k(0);
        tq5 tq5Var = (tq5) fe7Var.j;
        if (tq5Var == null || ((u96) tq5Var.g(zb7Var)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) fe7Var.k;
        if (arrayList != null && (dr5Var = (dr5) arrayList.remove(arrayList.size() - 1)) != null) {
            fe7Var.d = dr5Var;
        }
        tq5Var.k(zb7Var);
    }
}
