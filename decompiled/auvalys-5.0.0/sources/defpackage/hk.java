package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hk implements b85 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ hk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        ArrayList arrayList;
        int i;
        int i2;
        g76 g76Var;
        byte b = this.a;
        he2 he2Var = he2.X;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((so6) obj).setParentLayoutDirection((y64) obj2);
                return e85Var.c0(0, 0, he2Var, new gk((byte) 2));
            case 1:
                list.getClass();
                long jA = qi1.a(0, 0, 0, 0, 11, j);
                ud6 ud6VarS = ((x75) list.get(0)).S(jA);
                ud6 ud6VarS2 = ((x75) list.get(1)).S(jA);
                int iM0 = e85Var.M0(20.0f);
                int i3 = ud6VarS.Y + ud6VarS2.Y;
                u15 u15Var = (u15) obj;
                boolean zA = u15Var.a();
                u15Var.c = i3 - iM0;
                int iH = qi1.h(j);
                if (!zA) {
                    iM0 = i3;
                }
                return e85Var.c0(iH, iM0, he2Var, new uk((pj8) obj2, ud6VarS, zA, ud6VarS2, (byte) 3));
            default:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj3 = list.get(i4);
                    if (!(((x75) obj3).Z() instanceof r79)) {
                        arrayList2.add(obj3);
                    }
                }
                List list2 = (List) ((f13) obj2).a();
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        qc7 qc7Var = (qc7) list2.get(i5);
                        if (qc7Var != null) {
                            float f = qc7Var.b;
                            float f2 = qc7Var.a;
                            x75 x75Var = (x75) arrayList2.get(i5);
                            int iFloor = (int) Math.floor(qc7Var.c - f2);
                            float f3 = qc7Var.d - f;
                            i = size2;
                            i2 = i5;
                            g76Var = new g76(x75Var.S(ri1.b(0, iFloor, 0, (int) Math.floor(f3), 5)), new ms3((Math.round(f) & 4294967295L) | (Math.round(f2) << 32)));
                        } else {
                            i = size2;
                            i2 = i5;
                            g76Var = null;
                        }
                        if (g76Var != null) {
                            arrayList3.add(g76Var);
                        }
                        i5 = i2 + 1;
                        size2 = i;
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    Object obj4 = list.get(i6);
                    if (((x75) obj4).Z() instanceof r79) {
                        arrayList4.add(obj4);
                    }
                }
                return e85Var.c0(qi1.h(j), qi1.g(j), he2Var, new rm8((Object) arrayList, (Object) k75.b0(arrayList4, (f13) obj), (byte) 15));
        }
    }
}
