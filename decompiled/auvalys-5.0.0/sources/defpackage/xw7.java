package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xw7 {
    public static final Comparator[] a;
    public static final hs7 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new iu(new iu(i == 0 ? vv2.i0 : vv2.Z, (byte) 18), (byte) 19);
            i++;
        }
        a = comparatorArr;
        b = new hs7((byte) 23);
    }

    public static final void a(qw7 qw7Var, ArrayList arrayList, t0 t0Var, y yVar, yp5 yp5Var) {
        lw7 lw7Var = qw7Var.d;
        Object objG = lw7Var.X.g(tw7.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) yVar.b(qw7Var)).booleanValue()) && ((Boolean) t0Var.b(qw7Var)).booleanValue()) {
            arrayList.add(qw7Var);
        }
        if (zBooleanValue) {
            yp5Var.i(qw7Var.f, b(qw7Var, t0Var, yVar, qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0)));
            return;
        }
        List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            a((qw7) listI.get(i), arrayList, t0Var, yVar, yp5Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList b(qw7 qw7Var, t0 t0Var, y yVar, List list) {
        byte b2;
        yp5 yp5Var = ls3.a;
        yp5 yp5Var2 = new yp5();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a((qw7) list.get(i), arrayList, t0Var, yVar, yp5Var2);
        }
        byte b3 = 1;
        char c = qw7Var.c.D0 == y64.Y ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                qw7 qw7Var2 = (qw7) arrayList.get(i2);
                if (i2 != 0) {
                    float f = qw7Var2.h().b;
                    float f2 = qw7Var2.h().d;
                    byte b4 = f >= f2 ? b3 : (byte) 0;
                    int size3 = arrayList2.size() - b3;
                    if (size3 >= 0) {
                        int i3 = 0;
                        while (true) {
                            qc7 qc7Var = (qc7) ((g76) arrayList2.get(i3)).X;
                            float f3 = qc7Var.b;
                            b2 = b3;
                            float f4 = qc7Var.d;
                            byte b5 = f3 >= f4 ? b2 : (byte) 0;
                            if (b4 == 0 && b5 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                                arrayList2.set(i3, new g76(new qc7(Math.max(qc7Var.a, 0.0f), Math.max(qc7Var.b, f), Math.min(qc7Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((g76) arrayList2.get(i3)).Y));
                                ((List) ((g76) arrayList2.get(i3)).Y).add(qw7Var2);
                                break;
                            }
                            if (i3 == size3) {
                                break;
                            }
                            i3++;
                            b3 = b2;
                        }
                    } else {
                        b2 = b3;
                    }
                    arrayList2.add(new g76(qw7Var2.h(), r55.b0(qw7Var2)));
                    if (i2 == size2) {
                        break;
                    }
                    i2++;
                    b3 = b2;
                }
            }
        } else {
            b2 = 1;
        }
        m81.u0(arrayList2, vv2.j0);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            g76 g76Var = (g76) arrayList2.get(i4);
            m81.u0((List) g76Var.Y, comparator);
            arrayList3.addAll((Collection) g76Var.Y);
        }
        byte b6 = b2;
        m81.u0(arrayList3, new vj6(b6));
        int size5 = 0;
        while (size5 <= arrayList3.size() - b6) {
            List list2 = (List) yp5Var2.b(((qw7) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) yVar.b(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
