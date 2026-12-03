package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface vn0 {
    public static final un0 h = un0.a;

    static pz1 d(to0 to0Var, wa waVar, xa xaVar, v70 v70Var, List list, List list2, List list3, int i) {
        if ((i & 1) != 0) {
            waVar = null;
        }
        if ((i & 2) != 0) {
            xaVar = null;
        }
        if ((i & 4) != 0) {
            v70Var = null;
        }
        if ((i & 32) != 0) {
            list = null;
        }
        if ((i & 64) != 0) {
            list2 = null;
        }
        List list4 = (i & 128) != 0 ? null : list3;
        if (!to0Var.X.a()) {
            return to0Var.Z.a(waVar, xaVar, v70Var, null, list, list2, list4);
        }
        k91.e("Cannot call update3A on ", to0Var, " after close.");
        return null;
    }
}
