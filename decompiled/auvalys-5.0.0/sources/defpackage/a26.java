package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a26 extends i05 {
    public static final a26 d = new a26(0, 1, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        zb7 zb7Var = (zb7) h21Var.k(0);
        tq5 tq5Var = (tq5) fe7Var.j;
        u96 u96Var = tq5Var != null ? (u96) tq5Var.g(zb7Var) : null;
        if (u96Var != null) {
            ArrayList arrayList = (ArrayList) fe7Var.k;
            if (arrayList == null) {
                arrayList = new ArrayList();
                fe7Var.k = arrayList;
            }
            arrayList.add((dr5) fe7Var.d);
            fe7Var.d = u96Var.Y;
        }
    }
}
