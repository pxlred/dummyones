package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lc8 implements f13 {
    public final /* synthetic */ ku7 X;
    public final /* synthetic */ rk4 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ List h0;

    public lc8(ku7 ku7Var, rk4 rk4Var, int i, List list) {
        this.X = ku7Var;
        this.Y = rk4Var;
        this.Z = i;
        this.h0 = list;
    }

    @Override // defpackage.f13
    public final Object a() {
        String str = this.Y.a;
        List list = this.h0;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((rk4) it.next()).a);
        }
        ku7 ku7Var = this.X;
        ku7Var.getClass();
        str.getClass();
        boolean zB = ku7Var.b();
        int i = this.Z;
        if (zB) {
            int i2 = ku7Var.c;
            if (i2 < 0) {
                ku7Var.e(str);
            } else {
                ps3 ps3Var = i >= i2 ? new ps3(ku7Var.c, i, 1) : new ps3(i, ku7Var.c, 1);
                Set setC = ku7Var.c();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ps3Var.iterator();
                while (true) {
                    os3 os3Var = (os3) it2;
                    if (!os3Var.Z) {
                        break;
                    }
                    String str2 = (String) i81.M0(os3Var.nextInt(), arrayList);
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
                ku7Var.d(kz7.s0(setC, arrayList2));
            }
        } else {
            ku7Var.a.setValue(Boolean.TRUE);
            ku7Var.d(kz7.z0(str));
            ku7Var.c = i;
        }
        return dj9.a;
    }
}
