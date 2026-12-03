package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hj implements hu0 {
    public final sn8 a;
    public final jo0 b;

    public hj(jo0 jo0Var, sn8 sn8Var, x89 x89Var) {
        x89Var.getClass();
        this.a = sn8Var;
        this.b = jo0Var;
    }

    @Override // defpackage.hu0
    public final gu0 a(yn0 yn0Var, Map map, nu0 nu0Var) throws Exception {
        boolean zJ;
        t tVar = t.G0;
        nu0Var.getClass();
        sn8 sn8Var = this.a;
        jo0 jo0Var = this.b;
        d36 d36VarK = bi1.k(jo0Var, sn8Var, map);
        ArrayList arrayList = d36VarK.a;
        if (arrayList.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + jo0Var);
            nu0Var.a();
            return tVar;
        }
        ArrayList arrayList2 = jo0Var.d;
        if (arrayList2 == null) {
            zJ = yn0Var.p(arrayList, nu0Var);
        } else {
            q36 q36Var = (q36) i81.i1(((er3) i81.i1(arrayList2)).a.a);
            zJ = yn0Var.j(new xq3(q36Var.a.getWidth(), q36Var.a.getHeight(), q36Var.b), arrayList, nu0Var);
        }
        if (zJ) {
            return new fu0(he2.X, d36VarK.d);
        }
        Log.w("CXCP", "Failed to create capture session from " + yn0Var + " for " + nu0Var + "!");
        nu0Var.a();
        return tVar;
    }
}
