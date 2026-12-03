package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xk1 {
    public static final p34 a = o32.e(new nj1(2));

    public static final ArrayList a(xb8 xb8Var) {
        xb8Var.getClass();
        List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listS02 = rp8.s0(xb8Var.d, new String[]{","}, 6);
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String str = null;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str2 = (String) obj2;
            String str3 = (String) i81.M0(i, listS02);
            if (str3 != null && str3.length() > 0) {
                str = str3;
            }
            arrayList2.add(new fv(str2, str));
            i = i3;
        }
        return arrayList2;
    }

    public static String b(List list) {
        list.getClass();
        e99 e99VarJ0 = o42.j0(272, list);
        if (e99VarJ0 != null) {
            return o42.q0(e99VarJ0, 544);
        }
        return null;
    }

    public static final boolean c(String str) {
        str.getClass();
        return zp8.N(str, "local:", false);
    }

    public static final List d(String str) {
        return (str == null || str.length() == 0) ? ge2.X : r55.Y(new e99(str, 544, 544));
    }

    public static final bc e(dc dcVar) {
        dcVar.getClass();
        String str = dcVar.a;
        String str2 = dcVar.b;
        List listS0 = rp8.s0(dcVar.c, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listS02 = rp8.s0(dcVar.d, new String[]{","}, 6);
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String str3 = null;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str4 = (String) obj2;
            String str5 = (String) i81.M0(i, listS02);
            if (str5 != null && str5.length() > 0) {
                str3 = str5;
            }
            arrayList2.add(new fv(str4, str3));
            i = i3;
        }
        return new bc(str, str2, arrayList2, dcVar.e, d(dcVar.f), dcVar.g, 96);
    }

    public static final dc f(bc bcVar, dc dcVar) {
        dc dcVar2;
        String strQ0;
        bcVar.getClass();
        if (dcVar == null) {
            dcVar2 = new dc(bcVar.a, bcVar.b, null, null, null, null, null, null, null, 0L, false, 2044);
        } else {
            dcVar2 = dcVar;
        }
        String str = bcVar.b;
        if (str.length() == 0) {
            str = dcVar2.b;
        }
        String str2 = str;
        String strQ02 = i81.Q0(bcVar.c, ", ", null, null, new nj1((byte) 3), 30);
        if (strQ02.length() == 0) {
            strQ02 = dcVar2.c;
        }
        String str3 = strQ02;
        List list = bcVar.c;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((fv) it.next()).b != null) {
                    strQ0 = i81.Q0(bcVar.c, ",", null, null, new nj1((byte) 4), 30);
                    break;
                }
            }
            strQ0 = dcVar2.d;
        } else {
            strQ0 = dcVar2.d;
        }
        String str4 = strQ0;
        Integer num = bcVar.d;
        if (num == null) {
            num = dcVar2.e;
        }
        Integer num2 = num;
        String strB = b(bcVar.e);
        if (strB == null) {
            strB = dcVar2.f;
        }
        String str5 = strB;
        String str6 = bcVar.h;
        if (str6 == null) {
            str6 = dcVar2.g;
        }
        return dc.a(dcVar2, str2, str3, str4, num2, str5, str6, null, null, 0L, 1921);
    }

    public static final yt g(bu buVar) {
        buVar.getClass();
        return new yt(buVar.a, buVar.b, d(buVar.c), (String) null, buVar.d, 8);
    }

    public static final bu h(yt ytVar, bu buVar) {
        ytVar.getClass();
        bu buVar2 = buVar == null ? new bu(ytVar.a, ytVar.b, null, false, null, 0L, false, 124) : buVar;
        String str = ytVar.b;
        if (str.length() == 0) {
            str = buVar2.b;
        }
        String str2 = str;
        String strB = b(ytVar.c);
        if (strB == null) {
            strB = buVar2.c;
        }
        return bu.a(buVar2, str2, strB, ytVar.e || buVar2.d, null, 0L, false, 113);
    }

    public static final nj6 i(wm6 wm6Var) {
        wm6Var.getClass();
        String str = wm6Var.a;
        String str2 = wm6Var.b;
        String str3 = wm6Var.c;
        return new nj6(str, str2, str3 != null ? new fv(str3, wm6Var.e) : null, d(wm6Var.d), (String) null, true, wm6Var.h, 16);
    }

    public static final wm6 j(nj6 nj6Var, wm6 wm6Var) {
        String str;
        String str2;
        nj6Var.getClass();
        wm6 wm6Var2 = wm6Var == null ? new wm6(nj6Var.a, nj6Var.b, null, null, null, null, 0L, null, 252) : wm6Var;
        String str3 = nj6Var.b;
        if (str3.length() == 0) {
            str3 = wm6Var2.b;
        }
        String str4 = str3;
        fv fvVar = nj6Var.c;
        if (fvVar == null || (str = fvVar.a) == null) {
            str = wm6Var2.c;
        }
        String str5 = str;
        if (fvVar == null || (str2 = fvVar.b) == null) {
            str2 = wm6Var2.e;
        }
        String str6 = str2;
        String strB = b(nj6Var.d);
        if (strB == null) {
            strB = wm6Var2.d;
        }
        String str7 = strB;
        Integer num = nj6Var.g;
        if (num == null) {
            num = wm6Var2.h;
        }
        return wm6.a(wm6Var2, str4, str5, str7, str6, null, System.currentTimeMillis(), num, 33);
    }

    public static final oc9 k(xb8 xb8Var) {
        ad adVar;
        xb8Var.getClass();
        String str = xb8Var.f;
        String str2 = xb8Var.a;
        String str3 = xb8Var.b;
        ArrayList arrayListA = a(xb8Var);
        String str4 = xb8Var.e;
        if (str4 == null && str == null) {
            adVar = null;
        } else {
            if (str == null) {
                str = "";
            }
            adVar = new ad(str, str4);
        }
        return new oc9(str2, str3, arrayListA, adVar, xb8Var.g, d(xb8Var.h), xb8Var.i, xb8Var.j, null, null, str4 != null && zp8.N(str4, "MPSP", false), null, null, 129792);
    }
}
