package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ th6 Y;

    public /* synthetic */ kq(th6 th6Var, byte b) {
        this.X = b;
        this.Y = th6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        th6 th6Var = this.Y;
        switch (b) {
            case 0:
                oc9 oc9Var = (oc9) obj;
                List list = (List) obj2;
                oc9Var.getClass();
                list.getClass();
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                    } else if (!tt3.o0(((oc9) it.next()).a, oc9Var.a)) {
                        i++;
                    }
                }
                if (i >= 0 && list.size() > 1) {
                    th6Var.getClass();
                    if (!list.isEmpty()) {
                        int iB = v62.B(i, 0, list.size() - 1);
                        if (!list.isEmpty()) {
                            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(n72.b0((oc9) it2.next()));
                            }
                            th6Var.k(new r27(arrayList, v62.B(iB, 0, list.size() - 1), 0L, null, null, null, false, 196));
                            break;
                        }
                    }
                } else {
                    th6Var.l(oc9Var);
                    break;
                }
                break;
            case 1:
                oc9 oc9Var2 = (oc9) obj;
                oc9Var2.getClass();
                ((List) obj2).getClass();
                th6Var.l(oc9Var2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                tt3.L(th6Var, (lf1) obj, o42.t0(9));
                break;
            default:
                ((Integer) obj2).getClass();
                o32.g(th6Var, (lf1) obj, o42.t0(9));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ kq(th6 th6Var, int i, byte b) {
        this.X = b;
        this.Y = th6Var;
    }
}
