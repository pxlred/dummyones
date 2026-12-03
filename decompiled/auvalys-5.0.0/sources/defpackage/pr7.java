package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr7 {
    public static String a(String str) {
        return g(rp8.x0(tr7.q.f(str, " "), " - "));
    }

    public static boolean b(oc9 oc9Var, ArrayList arrayList) {
        oc9Var.getClass();
        String lowerCase = oc9Var.b.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (rp8.s0(lowerCase, new String[]{" / "}, 6).size() >= 3) {
            return true;
        }
        List listZ = r55.Z("medley", "mashup", "non-stop", "nonstop");
        if (!listZ.isEmpty()) {
            Iterator it = listZ.iterator();
            while (it.hasNext()) {
                if (rp8.R(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        Integer num = oc9Var.e;
        if (num != null) {
            int iIntValue = num.intValue();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Integer num2 = ((oc9) obj).e;
                if (num2 != null) {
                    arrayList2.add(num2);
                }
            }
            List listJ1 = i81.j1(arrayList2);
            if (listJ1.size() >= 3) {
                int iIntValue2 = ((Number) listJ1.get(listJ1.size() / 2)).intValue();
                if (iIntValue >= 360 && iIntValue > iIntValue2 * 2.5d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String c(sp5 sp5Var) {
        sp5Var.getClass();
        if (sp5Var instanceof oc9) {
            return u06.m("t:", ((oc9) sp5Var).a);
        }
        if (sp5Var instanceof bc) {
            return u06.m("a:", ((bc) sp5Var).a);
        }
        if (sp5Var instanceof yt) {
            return u06.m("r:", ((yt) sp5Var).a);
        }
        if (sp5Var instanceof nj6) {
            return u06.m("p:", ((nj6) sp5Var).a);
        }
        k91.d();
        return null;
    }

    public static boolean d(sp5 sp5Var) {
        Object obj;
        int i;
        int i2;
        sp5Var.getClass();
        if (!(sp5Var instanceof oc9)) {
            return false;
        }
        oc9 oc9Var = (oc9) sp5Var;
        if (oc9Var.k) {
            return false;
        }
        if (oc9Var.h) {
            return true;
        }
        Iterator it = oc9Var.f.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int i3 = ((e99) next).b;
                do {
                    Object next2 = it.next();
                    int i4 = ((e99) next2).b;
                    if (i3 < i4) {
                        next = next2;
                        i3 = i4;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        e99 e99Var = (e99) obj;
        return e99Var != null && (i = e99Var.b) > 0 && (i2 = e99Var.c) > 0 && i != i2;
    }

    public static oc9 e(oc9 oc9Var, ArrayList arrayList) {
        String strG;
        Object obj;
        oc9Var.getClass();
        String str = oc9Var.b;
        String strA = a(str);
        String strH = h(str);
        fv fvVar = (fv) i81.L0(oc9Var.c);
        Object obj2 = null;
        if (fvVar != null) {
            pr7 pr7Var = tr7.p;
            strG = g(fvVar.a);
        } else {
            strG = null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            oc9 oc9Var2 = (oc9) obj;
            pr7 pr7Var2 = tr7.p;
            if (tt3.o0(a(oc9Var2.b), strA) && h(oc9Var2.b).equals(strH) && f(strG, oc9Var2)) {
                break;
            }
        }
        oc9 oc9Var3 = (oc9) obj;
        if (oc9Var3 != null) {
            return oc9Var3;
        }
        int size2 = arrayList.size();
        while (true) {
            if (i >= size2) {
                break;
            }
            Object obj3 = arrayList.get(i);
            i++;
            oc9 oc9Var4 = (oc9) obj3;
            pr7 pr7Var3 = tr7.p;
            if (tt3.o0(a(oc9Var4.b), strA) && f(strG, oc9Var4)) {
                obj2 = obj3;
                break;
            }
        }
        return (oc9) obj2;
    }

    public static final boolean f(String str, oc9 oc9Var) {
        if (str == null) {
            return true;
        }
        List<fv> list = oc9Var.c;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (fv fvVar : list) {
            pr7 pr7Var = tr7.p;
            if (tt3.o0(g(fvVar.a), str)) {
                return true;
            }
        }
        return false;
    }

    public static String g(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        Pattern patternCompile = Pattern.compile("\\p{Mn}+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
        strReplaceAll.getClass();
        String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pattern patternCompile2 = Pattern.compile("[^\\p{L}\\p{N}]+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(lowerCase).replaceAll(" ");
        strReplaceAll2.getClass();
        return rp8.D0(strReplaceAll2).toString();
    }

    public static String h(String str) {
        return nx7.f0(new tp2(new ee9(gd7.b(tr7.q, str), new vo7((byte) 23)), true, new vo7((byte) 24)), " ", null, 62);
    }
}
