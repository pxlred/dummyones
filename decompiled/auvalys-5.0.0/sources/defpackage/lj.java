package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lj implements hu0 {
    public final x89 a;
    public final jo0 b;
    public final sn8 c;

    public lj(jo0 jo0Var, sn8 sn8Var, x89 x89Var) {
        x89Var.getClass();
        this.a = x89Var;
        this.b = jo0Var;
        this.c = sn8Var;
    }

    @Override // defpackage.hu0
    public final gu0 a(yn0 yn0Var, Map map, nu0 nu0Var) throws Exception {
        int i;
        gu0 gu0Var;
        ArrayList arrayList;
        t tVar = t.G0;
        nu0Var.getClass();
        jo0 jo0Var = this.b;
        int i2 = jo0Var.h;
        if (i2 == 0) {
            i = 0;
        } else if (i2 == 1) {
            i = 1;
        } else {
            if (i2 == 2) {
                qi0.n("Unsupported session mode: ".concat(rr5.s0(i2)));
                return null;
            }
            i = i2;
        }
        d36 d36VarK = bi1.k(jo0Var, this.c, map);
        ArrayList arrayList2 = d36VarK.a;
        if (arrayList2.isEmpty()) {
            Log.w("CXCP", "Failed to create OutputConfigurations for " + jo0Var);
            nu0Var.a();
            return tVar;
        }
        ArrayList arrayList3 = jo0Var.d;
        if (arrayList3 != null) {
            arrayList = new ArrayList(j81.r0(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                q36 q36Var = (q36) i81.i1(((er3) obj).a.a);
                arrayList.add(new xq3(q36Var.a.getWidth(), q36Var.a.getHeight(), q36Var.b));
            }
            gu0Var = null;
        } else {
            gu0Var = null;
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (((xq3) obj2).c != ((xq3) arrayList.get(0)).c) {
                    qi0.p("All InputStream.Config objects must have the same format for multi resolution");
                    return gu0Var;
                }
            }
        }
        if (yn0Var.K(new oy7(i, arrayList, arrayList2, (Executor) this.a.g.getValue(), nu0Var, jo0Var.f, jo0Var.g, jo0Var.o))) {
            return new fu0(d36VarK.b, d36VarK.d);
        }
        Log.w("CXCP", "Failed to create capture session from " + yn0Var + " for " + nu0Var + "!");
        nu0Var.a();
        return tVar;
    }
}
