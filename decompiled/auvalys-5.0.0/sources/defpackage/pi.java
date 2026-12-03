package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi implements hu0 {
    public final sn8 a;

    public pi(sn8 sn8Var, x89 x89Var) {
        x89Var.getClass();
        this.a = sn8Var;
    }

    @Override // defpackage.hu0
    public final gu0 a(yn0 yn0Var, Map map, nu0 nu0Var) throws Exception {
        nu0Var.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Surface) ((Map.Entry) it.next()).getValue());
        }
        if (!yn0Var.k0(arrayList, nu0Var)) {
            Log.w("CXCP", "Failed to create ConstrainedHighSpeedCaptureSession from " + yn0Var + " for " + nu0Var + "!");
            nu0Var.a();
            return t.G0;
        }
        a65 a65Var = new a65();
        ArrayList arrayList2 = this.a.l0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ir0 ir0Var = (ir0) obj;
            Surface surface = (Surface) map.get(new tn8(ir0Var.a));
            if (surface != null) {
                ArrayList arrayList3 = ir0Var.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    a65Var.put(new h36(((rn8) obj2).a), surface);
                }
            }
        }
        return new fu0(he2.X, a65Var.b());
    }
}
