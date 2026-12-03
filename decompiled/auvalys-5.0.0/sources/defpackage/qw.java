package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qw implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public qw(wp7 wp7Var, List list, int i, ny3 ny3Var, oc9 oc9Var) {
        this.X = (byte) 1;
        this.Y = wp7Var;
        this.Z = list;
        this.h0 = i;
        this.j0 = ny3Var;
        this.i0 = oc9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        th6 th6Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj = this.j0;
        Object obj2 = this.i0;
        wp7 wp7Var = this.Y;
        List list = this.Z;
        switch (b) {
            case 0:
                boolean zO0 = tt3.o0(((oc9) obj2).a, (String) obj);
                th6 th6Var2 = wp7Var.b;
                if (zO0) {
                    th6Var2.u();
                    break;
                } else {
                    th6.j(th6Var2, list, i, 4);
                    break;
                }
            case 1:
                if (wp7Var != null && (th6Var = wp7Var.b) != null) {
                    th6.j(th6Var, list, i, 4);
                    break;
                } else {
                    ((ny3) obj).a.l((oc9) obj2, list);
                    break;
                }
                break;
            default:
                th6 th6Var3 = wp7Var.b;
                ql7 ql7Var = (ql7) obj2;
                nl7 nl7Var = ql7Var instanceof nl7 ? (nl7) ql7Var : null;
                if (nl7Var != null) {
                    if (tt3.o0(nl7Var.a.a, (String) obj)) {
                        th6Var3.u();
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        int size = list.size();
                        int size2 = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            Object obj3 = list.get(i2);
                            nl7 nl7Var2 = obj3 instanceof nl7 ? (nl7) obj3 : null;
                            if (nl7Var2 != null) {
                                oc9 oc9Var = nl7Var2.a;
                                if (i2 == i) {
                                    size2 = arrayList.size();
                                }
                                arrayList.add(oc9Var);
                            }
                        }
                        th6.j(th6Var3, arrayList, size2, 4);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ qw(Object obj, String str, wp7 wp7Var, List list, int i, byte b) {
        this.X = b;
        this.i0 = obj;
        this.j0 = str;
        this.Y = wp7Var;
        this.Z = list;
        this.h0 = i;
    }
}
