package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fq4 {
    public static final gd7 a = new gd7("^[A-Za-z0-9_-]{1,64}$");

    public static String a(String str, String str2, h13 h13Var) {
        y34 y34Var = new y34();
        s22.b0(y34Var, "t", str);
        h13Var.b(y34Var);
        if (str2 != null) {
            s22.b0(y34Var, "n", rp8.A0(32, str2));
        }
        return y34Var.a().toString();
    }

    public static /* synthetic */ String b(int i, h13 h13Var, String str, String str2) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            h13Var = new ff4((byte) 24);
        }
        return a(str, str2, h13Var);
    }

    public static mt4 c(String str, String str2, ArrayList arrayList, String str3, Integer num) {
        int iIntValue;
        str.getClass();
        str2.getClass();
        if (!a.d(str)) {
            return null;
        }
        String string = rp8.D0(str2).toString();
        if (string.length() == 0) {
            string = str;
        }
        String strA0 = rp8.A0(200, string);
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(rp8.A0(100, rp8.D0((String) obj).toString()));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        return new mt4(str, strA0, i81.m1(arrayList3, 3), (str3 == null || !zp8.N(str3, "https://", false) || str3.length() > 500) ? null : str3, (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 86401) ? null : num, null);
    }

    public static x34 d(mt4 mt4Var) {
        y34 y34Var = new y34();
        s22.b0(y34Var, "id", mt4Var.a);
        s22.b0(y34Var, "title", mt4Var.b);
        ArrayList arrayList = new ArrayList();
        Iterator it = mt4Var.c.iterator();
        while (it.hasNext()) {
            c44 c44VarB = i34.b((String) it.next());
            c44VarB.getClass();
            arrayList.add(c44VarB);
        }
        y34Var.b(new w24(arrayList), "artists");
        String str = mt4Var.d;
        if (str != null) {
            s22.b0(y34Var, "thumb", str);
        } else {
            y34Var.b(u34.INSTANCE, "thumb");
        }
        Integer num = mt4Var.e;
        if (num != null) {
            s22.a0(y34Var, "dur", num);
        } else {
            y34Var.b(u34.INSTANCE, "dur");
        }
        return y34Var.a();
    }
}
