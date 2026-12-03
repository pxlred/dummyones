package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class rg9 {
    public static final Map a = q65.i0(new g76('(', ')'), new g76('[', ']'), new g76((char) 65288, (char) 65289));

    public static final void a(xi xiVar, long j, x1a x1aVar, xi xiVar2, boolean z) {
        xi xiVar3 = xiVar2;
        StringBuilder sb = (StringBuilder) xiVar3.Z;
        if (x1aVar instanceof y1a) {
            String str = ((y1a) x1aVar).a;
            if (str.length() == 0) {
                return;
            }
            if (rp8.e0(str)) {
                xiVar3.v();
                return;
            }
            if (y76.L(rp8.X(str))) {
                xiVar3.v();
            }
            String string = rp8.D0(str).toString();
            if (xiVar3.Y && sb.length() > 0) {
                sb.append(' ');
            }
            xiVar3.Y = false;
            String strReplace = zp8.K(string, '\n', ' ').replace('\t', ' ');
            strReplace.getClass();
            sb.append(strReplace);
            if (y76.L(rp8.f0(str))) {
                xiVar3.v();
                return;
            }
            return;
        }
        if (!(x1aVar instanceof w1a)) {
            k91.d();
            return;
        }
        w1a w1aVar = (w1a) x1aVar;
        List list = w1aVar.c;
        String strA = w1aVar.a("role");
        if (strA == null || !(rp8.R(strA, "translation", false) || rp8.R(strA, "roman", false))) {
            if (tt3.o0(strA, "x-bg") && !z) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a(xiVar, j, (x1a) it.next(), xiVar, true);
                }
                xiVar.v();
                return;
            }
            String strA2 = w1aVar.a("begin");
            Long lF = strA2 != null ? f(strA2) : null;
            String strA3 = w1aVar.a("end");
            Long lF2 = strA3 != null ? f(strA3) : null;
            String str2 = w1aVar.a;
            if (rp8.t0(':', str2, str2).equals("span") && lF != null) {
                ArrayList arrayListC = w1aVar.c();
                if (!arrayListC.isEmpty()) {
                    int size = arrayListC.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListC.get(i);
                        i++;
                        if (((w1a) obj).a("begin") != null) {
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                w1a.d(sb2, w1aVar);
                String string2 = sb2.toString();
                long jLongValue = lF.longValue() + j;
                long jLongValue2 = (lF2 != null ? lF2.longValue() : lF.longValue()) + j;
                String strReplace2 = string2.replace('\n', ' ');
                strReplace2.getClass();
                if (rp8.e0(strReplace2)) {
                    xiVar3.v();
                    return;
                }
                if (y76.L(rp8.X(strReplace2))) {
                    xiVar3.v();
                }
                if (xiVar3.Y && sb.length() > 0) {
                    sb.append(' ');
                }
                xiVar3.Y = false;
                int length = sb.length();
                sb.append(rp8.D0(strReplace2).toString());
                ((ArrayList) xiVar3.h0).add(new kd6(length, sb.length(), jLongValue, Math.max(jLongValue2, jLongValue)));
                if (y76.L(rp8.f0(strReplace2))) {
                    xiVar3.v();
                    return;
                }
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                a(xiVar, j, (x1a) it2.next(), xiVar3, z);
                xiVar3 = xiVar2;
            }
        }
    }

    public static final Long b(String str) {
        String string = rp8.D0(str).toString();
        Double D = yp8.D(rp8.n0(rp8.n0(string, "ms"), "s"));
        if (D == null) {
            return null;
        }
        double dDoubleValue = D.doubleValue();
        if (!zp8.F(string, "ms", false) && (rp8.S(string, '.') || zp8.F(string, "s", false) || Math.abs(dDoubleValue) < 20.0d)) {
            dDoubleValue *= 1000.0d;
        }
        return Long.valueOf((long) dDoubleValue);
    }

    public static final Long c(w1a w1aVar) {
        Long lB;
        for (Map.Entry entry : w1aVar.b.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (rp8.t0(':', str, str).equalsIgnoreCase("lyricOffset") && (lB = b(str2)) != null) {
                return Long.valueOf(lB.longValue());
            }
        }
        String str3 = w1aVar.a;
        if (rp8.t0(':', str3, str3).equalsIgnoreCase("lyricOffset")) {
            StringBuilder sb = new StringBuilder();
            w1a.d(sb, w1aVar);
            Long lB2 = b(sb.toString());
            if (lB2 != null) {
                return Long.valueOf(lB2.longValue());
            }
        }
        ArrayList arrayListC = w1aVar.c();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            Long lC = c((w1a) obj);
            if (lC != null) {
                return Long.valueOf(lC.longValue());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wg9 d(String str) {
        w1a w1aVarD;
        Long lC;
        ya yaVar;
        ya yaVar2;
        ya yaVar3;
        int size;
        int i;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        Object obj;
        Long lF;
        Long lF2;
        Object next;
        try {
            w1aVarD = t32.D(str);
        } catch (RuntimeException unused) {
            w1aVarD = null;
        }
        if (w1aVarD != null) {
            String str2 = w1aVarD.a;
            if (rp8.t0(':', str2, str2).equals("tt")) {
                ArrayList arrayList2 = new ArrayList();
                w1a.b("body", arrayList2, w1aVarD);
                w1a w1aVar = (w1a) i81.L0(arrayList2);
                if (w1aVar != null) {
                    ArrayList arrayList3 = new ArrayList();
                    w1a.b("head", arrayList3, w1aVarD);
                    w1a w1aVar2 = (w1a) i81.L0(arrayList3);
                    long jLongValue = (w1aVar2 == null || (lC = c(w1aVar2)) == null) ? 0L : lC.longValue();
                    HashMap map = new HashMap();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    w1a.b("agent", arrayList5, w1aVarD);
                    int size2 = arrayList5.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        yaVar = ya.i0;
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        w1a w1aVar3 = (w1a) obj2;
                        String strA = w1aVar3.a("id");
                        if (strA != null) {
                            if (!arrayList4.contains(strA)) {
                                arrayList4.add(strA);
                            }
                            if (tt3.o0(w1aVar3.a("type"), "group")) {
                                map.put(strA, yaVar);
                            }
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    w1a.b("p", arrayList6, w1aVarD);
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList6.get(i4);
                        i4++;
                        String strA2 = ((w1a) obj3).a("agent");
                        if (strA2 != null && !arrayList4.contains(strA2)) {
                            arrayList4.add(strA2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    Iterator it3 = arrayList4.iterator();
                    it3.getClass();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        next2.getClass();
                        String str3 = (String) next2;
                        ya.Y.getClass();
                        ya yaVarW = n69.w(str3);
                        if (yaVarW != null) {
                        }
                        ya yaVar4 = (ya) map.get(str3);
                        if (yaVar4 != null) {
                            hashSet.add(yaVar4);
                        }
                    }
                    Iterator it4 = arrayList4.iterator();
                    it4.getClass();
                    while (true) {
                        boolean zHasNext = it4.hasNext();
                        yaVar2 = ya.h0;
                        yaVar3 = ya.Z;
                        if (!zHasNext) {
                            break;
                        }
                        Object next3 = it4.next();
                        next3.getClass();
                        String str4 = (String) next3;
                        if (!map.containsKey(str4)) {
                            Iterator it5 = r55.Z(yaVar3, yaVar2).iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                                if (!hashSet.contains((ya) next)) {
                                    break;
                                }
                            }
                            ya yaVar5 = (ya) next;
                            if (yaVar5 != null) {
                                yaVar2 = yaVar5;
                            } else if (arrayList4.indexOf(str4) % 2 == 0) {
                                yaVar2 = yaVar3;
                            }
                            map.put(str4, yaVar2);
                            hashSet.add(yaVar2);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    w1a.b("p", arrayList8, w1aVar);
                    int size4 = arrayList8.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList8.get(i5);
                        i5++;
                        w1a w1aVar4 = (w1a) obj4;
                        String strA3 = w1aVar4.a("agent");
                        ya yaVar6 = strA3 != null ? (ya) map.get(strA3) : null;
                        ya yaVar7 = yaVar;
                        xi xiVar = new xi();
                        ya yaVar8 = yaVar2;
                        xi xiVar2 = new xi();
                        Iterator it6 = w1aVar4.c.iterator();
                        while (it6.hasNext()) {
                            a(xiVar2, jLongValue, (x1a) it6.next(), xiVar, false);
                            yaVar6 = yaVar6;
                            arrayList8 = arrayList8;
                            yaVar3 = yaVar3;
                        }
                        ArrayList arrayList9 = arrayList8;
                        ya yaVar9 = yaVar3;
                        ya yaVar10 = yaVar6;
                        String strA4 = w1aVar4.a("begin");
                        Long lValueOf = (strA4 == null || (lF2 = f(strA4)) == null) ? null : Long.valueOf(lF2.longValue() + jLongValue);
                        String strA5 = w1aVar4.a("end");
                        Long lValueOf2 = (strA5 == null || (lF = f(strA5)) == null) ? null : Long.valueOf(lF.longValue() + jLongValue);
                        ArrayList arrayList10 = new ArrayList();
                        k05 k05VarO = xiVar.o(lValueOf, lValueOf2, yaVar10, false);
                        if (k05VarO != null) {
                            arrayList10.add(k05VarO);
                        }
                        k05 k05VarO2 = xiVar2.o(null, null, yaVar10, true);
                        if (k05VarO2 != null) {
                            arrayList10.add((k05VarO2.b >= 0 || arrayList10.isEmpty()) ? k05VarO2 : k05.a(k05VarO2, ((k05) i81.J0(arrayList10)).b, 0L, null, 61));
                        }
                        n81.v0(arrayList7, arrayList10);
                        arrayList8 = arrayList9;
                        yaVar2 = yaVar8;
                        yaVar3 = yaVar9;
                        yaVar = yaVar7;
                    }
                    ya yaVar11 = yaVar2;
                    ya yaVar12 = yaVar3;
                    ya yaVar13 = yaVar;
                    if (arrayList7.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                            Object obj5 = arrayList7.get(i);
                            i++;
                            if (!((k05) obj5).f) {
                                arrayList12.add(obj5);
                            }
                        }
                        it = arrayList7.iterator();
                        int i6 = 0;
                        while (it.hasNext()) {
                            i6++;
                            k05 k05Var = (k05) it.next();
                            k05 k05VarA = k05.a(k05Var, 0L, -1L, null, 59);
                            long j = k05Var.c;
                            arrayList11.add(k05VarA);
                            if (k05Var.f || j < 0) {
                                arrayList = arrayList12;
                                it2 = it;
                            } else {
                                int size5 = arrayList12.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size5) {
                                        arrayList = arrayList12;
                                        it2 = it;
                                        obj = null;
                                        break;
                                    }
                                    obj = arrayList12.get(i7);
                                    i7++;
                                    arrayList = arrayList12;
                                    it2 = it;
                                    if (((k05) obj).b > k05Var.b) {
                                        break;
                                    }
                                    arrayList12 = arrayList;
                                    it = it2;
                                }
                                k05 k05Var2 = (k05) obj;
                                Long lValueOf3 = k05Var2 != null ? Long.valueOf(k05Var2.b) : null;
                                k05 k05Var3 = (k05) i81.M0(i6, arrayList7);
                                if (k05Var3 == null || !k05Var3.f) {
                                    if (lValueOf3 == null || lValueOf3.longValue() - j > 1000) {
                                        arrayList11.add(new k05("", k05Var.c, 0L, (ArrayList) null, (ya) null, 60));
                                    }
                                }
                            }
                            arrayList12 = arrayList;
                            it = it2;
                        }
                        arrayList7 = arrayList11;
                    } else {
                        int size6 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size6) {
                            Object obj6 = arrayList7.get(i8);
                            i8++;
                            if (((k05) obj6).b()) {
                                break;
                            }
                        }
                        ArrayList arrayList112 = new ArrayList();
                        ArrayList arrayList122 = new ArrayList();
                        size = arrayList7.size();
                        i = 0;
                        while (i < size) {
                        }
                        it = arrayList7.iterator();
                        int i62 = 0;
                        while (it.hasNext()) {
                        }
                        arrayList7 = arrayList112;
                    }
                    ArrayList arrayList13 = new ArrayList();
                    int size7 = arrayList7.size();
                    int i9 = 0;
                    while (i9 < size7) {
                        Object obj7 = arrayList7.get(i9);
                        i9++;
                        ya yaVar14 = ((k05) obj7).e;
                        if (yaVar14 != null) {
                            arrayList13.add(yaVar14);
                        }
                    }
                    Set setX1 = i81.x1(arrayList13);
                    if (setX1.contains(yaVar13) && setX1.contains(yaVar12) && !setX1.contains(yaVar11)) {
                        ArrayList arrayList14 = new ArrayList(j81.r0(arrayList7, 10));
                        int size8 = arrayList7.size();
                        while (i2 < size8) {
                            Object obj8 = arrayList7.get(i2);
                            i2++;
                            k05 k05VarA2 = (k05) obj8;
                            if (k05VarA2.e == yaVar13) {
                                k05VarA2 = k05.a(k05VarA2, 0L, 0L, null, 47);
                            }
                            arrayList14.add(k05VarA2);
                        }
                        arrayList7 = arrayList14;
                    }
                    b15 b15Var = new b15(zz4.f(arrayList7));
                    String strA6 = w1aVar.a("dur");
                    return new wg9(b15Var, strA6 != null ? f(strA6) : null);
                }
            }
        }
        return null;
    }

    public static g76 e(String str) {
        int i;
        str.getClass();
        int length = str.length();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (!y76.L(str.charAt(i2))) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return new g76("", 0);
        }
        int length2 = str.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i3 = length2 - 1;
                if (!y76.L(str.charAt(length2))) {
                    i = length2;
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                length2 = i3;
            }
        }
        Character ch = (Character) a.get(Character.valueOf(str.charAt(i2)));
        if (ch == null || str.charAt(i) != ch.charValue() || i - i2 < 2) {
            return new g76(str.substring(i2, i + 1), Integer.valueOf(i2));
        }
        do {
            i2++;
            if (i2 >= i) {
                break;
            }
        } while (y76.L(str.charAt(i2)));
        while (i > i2 && y76.L(str.charAt(i - 1))) {
            i--;
        }
        return new g76(str.substring(i2, i), Integer.valueOf(i2));
    }

    public static Long f(String str) {
        String string = rp8.D0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        if (zp8.F(string, "ms", false)) {
            Double D = yp8.D(rp8.U(2, string));
            if (D != null) {
                return Long.valueOf((long) D.doubleValue());
            }
            return null;
        }
        if (zp8.F(string, "s", false) && !rp8.S(string, ':')) {
            Double D2 = yp8.D(rp8.U(1, string));
            if (D2 != null) {
                return Long.valueOf((long) (D2.doubleValue() * 1000.0d));
            }
            return null;
        }
        if (!rp8.S(string, ':')) {
            Double D3 = yp8.D(string);
            if (D3 != null) {
                return Long.valueOf((long) ((D3.doubleValue() * 1000.0d) + 0.5d));
            }
            return null;
        }
        Iterator it = rp8.r0(string, new char[]{':'}).iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            Double D4 = yp8.D((String) it.next());
            if (D4 == null) {
                return null;
            }
            dDoubleValue = (dDoubleValue * 60.0d) + D4.doubleValue();
        }
        return Long.valueOf((long) ((dDoubleValue * 1000.0d) + 0.5d));
    }
}
