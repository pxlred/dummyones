package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d16 extends i05 {
    public static final d16 d = new d16(0, 2, 1);

    @Override // defpackage.i05
    public final void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        int i = ((rs3) h21Var.k(0)).a;
        List list = (List) h21Var.k(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            psVar.a(i3, obj);
            psVar.j(i3, obj);
        }
    }
}
