package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x99 implements b85 {
    public final /* synthetic */ float a;

    public x99(float f) {
        this.a = f;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, final long j) {
        b74 b74Var;
        b74 b74Var2;
        Object obj;
        Object obj2;
        final float fG = qi1.g(j) * this.a;
        int i = 0;
        long jA = qi1.a(0, 0, 0, 0, 10, j);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        while (true) {
            b74Var = b74.Y;
            b74Var2 = b74.X;
            if (i2 >= size) {
                break;
            }
            Object obj3 = list.get(i2);
            x75 x75Var = (x75) obj3;
            if (rr5.P(x75Var) != b74Var2 && rr5.P(x75Var) != b74Var) {
                arrayList.add(obj3);
            }
            i2++;
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList2.add(((x75) arrayList.get(i3)).S(jA));
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (rr5.P((x75) obj) == b74Var2) {
                break;
            }
            i4++;
        }
        x75 x75Var2 = (x75) obj;
        int size4 = list.size();
        while (true) {
            if (i >= size4) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i);
            if (rr5.P((x75) obj2) == b74Var) {
                break;
            }
            i++;
        }
        x75 x75Var3 = (x75) obj2;
        final float size5 = 6.2831855f / arrayList2.size();
        ud6 ud6VarS = x75Var2 != null ? x75Var2.S(jA) : null;
        final ud6 ud6VarS2 = x75Var3 != null ? x75Var3.S(jA) : null;
        final ud6 ud6Var = ud6VarS;
        return e85Var.c0(qi1.j(j), qi1.i(j), he2.X, new h13() { // from class: w99
            @Override // defpackage.h13
            public final Object b(Object obj4) {
                long j2;
                td6 td6Var = (td6) obj4;
                int i5 = 0;
                ud6 ud6Var2 = ud6Var;
                if (ud6Var2 != null) {
                    td6Var.x(ud6Var2, 0, 0, 0.0f);
                }
                ArrayList arrayList3 = arrayList2;
                int size6 = arrayList3.size();
                while (true) {
                    j2 = j;
                    if (i5 >= size6) {
                        break;
                    }
                    ud6 ud6Var3 = (ud6) arrayList3.get(i5);
                    int iH = (qi1.h(j2) / 2) - (ud6Var3.X / 2);
                    int iG = (qi1.g(j2) / 2) - (ud6Var3.Y / 2);
                    double d = fG;
                    double d2 = (size5 * i5) - 1.5707963267948966d;
                    td6Var.x(ud6Var3, k75.l0((Math.cos(d2) * d) + iH), k75.l0((Math.sin(d2) * d) + iG), 0.0f);
                    i5++;
                    arrayList3 = arrayList3;
                }
                ud6 ud6Var4 = ud6VarS2;
                if (ud6Var4 != null) {
                    td6Var.x(ud6Var4, (qi1.j(j2) - ud6Var4.X) / 2, (qi1.i(j2) - ud6Var4.Y) / 2, 0.0f);
                }
                return dj9.a;
            }
        });
    }
}
