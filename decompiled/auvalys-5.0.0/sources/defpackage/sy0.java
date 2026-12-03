package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy0 {
    public static final ry0 Companion = new ry0();
    public static final g84[] k;
    public final int a;
    public final long b;
    public final int c;
    public final List d;
    public final List e;
    public final int f;
    public final double g;
    public final List h;
    public final List i;
    public final List j;

    static {
        gs0 gs0Var = new gs0((byte) 6);
        fc4 fc4Var = fc4.X;
        k = new g84[]{null, null, null, q42.I(fc4Var, gs0Var), q42.I(fc4Var, new gs0((byte) 7)), null, null, q42.I(fc4Var, new gs0((byte) 8)), q42.I(fc4Var, new gs0((byte) 9)), q42.I(fc4Var, new gs0((byte) 10))};
    }

    public /* synthetic */ sy0(int i, int i2, long j, int i3, List list, List list2, int i4, double d, List list3, List list4, List list5) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, qy0.a.d());
            throw null;
        }
        this.a = i2;
        this.b = j;
        if ((i & 4) == 0) {
            this.c = -1;
        } else {
            this.c = i3;
        }
        int i5 = i & 8;
        ge2 ge2Var = ge2.X;
        if (i5 == 0) {
            this.d = ge2Var;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = ge2Var;
        } else {
            this.e = list2;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i4;
        }
        if ((i & 64) == 0) {
            this.g = 0.0d;
        } else {
            this.g = d;
        }
        if ((i & 128) == 0) {
            this.h = ge2Var;
        } else {
            this.h = list3;
        }
        if ((i & 256) == 0) {
            this.i = ge2Var;
        } else {
            this.i = list4;
        }
        if ((i & 512) == 0) {
            this.j = ge2Var;
        } else {
            this.j = list5;
        }
    }

    public final ty0 a() {
        List list = this.h;
        int size = list.size();
        List list2 = this.i;
        y44 y44Var = null;
        if (size == list2.size()) {
            int size2 = list.size();
            List list3 = this.j;
            if (size2 == list3.size()) {
                List list4 = this.d;
                int size3 = list4.size();
                List list5 = this.e;
                if (size3 == list5.size()) {
                    ps3 ps3VarQ = r55.Q(list);
                    ArrayList arrayList = new ArrayList(j81.r0(ps3VarQ, 10));
                    Iterator it = ps3VarQ.iterator();
                    while (true) {
                        os3 os3Var = (os3) it;
                        if (!os3Var.Z) {
                            break;
                        }
                        int iNextInt = os3Var.nextInt();
                        arrayList.add(new z01(((Number) list.get(iNextInt)).longValue(), ((Number) list2.get(iNextInt)).longValue(), ((CharSequence) list3.get(iNextInt)).length() == 0 ? null : sd0.T((String) list3.get(iNextInt))));
                    }
                    int i = this.c;
                    if (i >= 0 && i < 24) {
                        y44Var = new y44(i % 12, i >= 12);
                    }
                    y44 y44Var2 = y44Var;
                    ps3 ps3VarQ2 = r55.Q(list4);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ps3VarQ2.iterator();
                    while (true) {
                        os3 os3Var2 = (os3) it2;
                        if (!os3Var2.Z) {
                            break;
                        }
                        Object next = os3Var2.next();
                        int iIntValue = ((Number) list5.get(((Number) next).intValue())).intValue();
                        if (iIntValue >= 0 && iIntValue < 24) {
                            arrayList2.add(next);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                    int size4 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size4) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        int iIntValue2 = ((Number) obj).intValue();
                        Object obj2 = list4.get(iIntValue2);
                        int iIntValue3 = ((Number) list5.get(iIntValue2)).intValue();
                        arrayList3.add(new g76(obj2, new y44(iIntValue3 % 12, iIntValue3 >= 12)));
                    }
                    return new ty0(this.a, this.b, y44Var2, arrayList3, this.f, this.g, arrayList);
                }
            }
        }
        return null;
    }

    public sy0(int i, long j, int i2, ArrayList arrayList, ArrayList arrayList2, int i3, double d, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = i3;
        this.g = d;
        this.h = arrayList3;
        this.i = arrayList4;
        this.j = arrayList5;
    }
}
