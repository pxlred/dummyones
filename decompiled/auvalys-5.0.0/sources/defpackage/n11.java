package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n11 {
    public static o11 a(z11 z11Var) {
        String strB;
        int i = z11Var.a;
        int i2 = z11Var.b;
        boolean z = z11Var.c;
        List list = z11Var.d;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            strB = "";
            if (!it.hasNext()) {
                break;
            }
            pz0 pz0Var = (pz0) it.next();
            long j = pz0Var.a;
            long j2 = pz0Var.b;
            py0 py0Var = pz0Var.c;
            if (py0Var != null) {
                strB = py0Var.b();
            }
            arrayList.add(new k11(j, j2, strB));
        }
        a21 a21Var = z11Var.e;
        int i3 = a21Var == null ? -1 : m11.a[a21Var.ordinal()];
        if (i3 != -1) {
            if (i3 == 1) {
                strB = "easy";
            } else if (i3 == 2) {
                strB = "keyc";
            } else {
                if (i3 != 3) {
                    k91.d();
                    return null;
                }
                strB = "original";
            }
        }
        return new o11(i, i2, z, arrayList, strB, z11Var.f);
    }

    public final w44 serializer() {
        return l11.a;
    }
}
