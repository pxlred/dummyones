package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vb9 {
    public final double a;
    public final double b;
    public final HashMap c = new HashMap();

    public vb9(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final double a(int i) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.c;
        Object objValueOf = map.get(numValueOf);
        if (objValueOf == null) {
            int iO0 = rr5.o0(this.a, 200.0d, i);
            double d = dt1.W(iO0).b;
            rw.Q(iO0);
            objValueOf = Double.valueOf(d);
            map.put(numValueOf, objValueOf);
        }
        return ((Number) objValueOf).doubleValue();
    }
}
