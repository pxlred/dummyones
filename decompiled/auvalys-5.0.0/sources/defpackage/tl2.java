package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tl2 implements p73, mq1 {
    public final ArrayList X;

    public tl2(byte b) {
        switch (b) {
            case 4:
                this.X = new ArrayList();
                break;
            case 5:
                this.X = new ArrayList(10);
                break;
            default:
                this.X = new ArrayList(20);
                break;
        }
    }

    public static g76 m(String str) {
        int i;
        if (zp8.N(str, "'", false) || zp8.N(str, "\"", false)) {
            return null;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ':' && (i2 == str.length() - 1 || str.charAt(i2 + 1) == ' ')) {
                return new g76(rp8.D0(str.substring(0, i2)).toString(), Integer.valueOf(i2));
            }
            if (cCharAt == ' ' && (i = i2 + 1) < str.length() && str.charAt(i) == '#') {
                return null;
            }
        }
        return null;
    }

    public static String q(String str) {
        int i;
        String string = rp8.D0(str).toString();
        int i2 = 0;
        if (string.length() >= 2 && zp8.N(string, "'", false) && zp8.F(string, "'", false)) {
            return zp8.L(string.substring(1, string.length() - 1), "''", "'");
        }
        if (string.length() < 2 || !zp8.N(string, "\"", false) || !zp8.F(string, "\"", false)) {
            int iC0 = rp8.c0(string, " #", 0, false, 6);
            return iC0 >= 0 ? rp8.D0(string.substring(0, iC0)).toString() : string;
        }
        String strSubstring = string.substring(1, string.length() - 1);
        StringBuilder sb = new StringBuilder();
        while (i2 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i2);
            if (cCharAt != '\\' || (i = i2 + 1) >= strSubstring.length()) {
                sb.append(cCharAt);
                i2++;
            } else {
                char cCharAt2 = strSubstring.charAt(i);
                if (cCharAt2 == '\"') {
                    sb.append('\"');
                } else if (cCharAt2 == '\\') {
                    sb.append('\\');
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else if (cCharAt2 != 'u') {
                    sb.append(cCharAt2);
                } else if (i2 + 5 < strSubstring.length()) {
                    int i3 = i2 + 2;
                    i2 += 6;
                    Integer numO = zp8.O(16, strSubstring.substring(i3, i2));
                    if (numO != null) {
                        sb.append((char) numO.intValue());
                    }
                }
                i2 += 2;
            }
        }
        return sb.toString();
    }

    @Override // defpackage.p73
    public String a(Object obj) {
        return (String) obj;
    }

    @Override // defpackage.mq1
    public long b(long j) {
        ArrayList arrayList = this.X;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((nq1) arrayList.get(0)).b) {
            return ((nq1) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((nq1) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((nq1) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((nq1) d6.H(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    @Override // defpackage.mq1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean c(nq1 nq1Var, long j) {
        boolean z;
        long j2 = nq1Var.b;
        w02.A(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = nq1Var.d;
            z = j3 == -9223372036854775807L || j < j3;
        }
        ArrayList arrayList = this.X;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((nq1) arrayList.get(size)).b) {
                arrayList.add(size + 1, nq1Var);
                return z;
            }
            if (((nq1) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, nq1Var);
        return z;
    }

    @Override // defpackage.mq1
    public void clear() {
        this.X.clear();
    }

    @Override // defpackage.mq1
    public fm3 d(long j) {
        int iL = l(j);
        if (iL == 0) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        nq1 nq1Var = (nq1) this.X.get(iL - 1);
        long j2 = nq1Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return nq1Var.a;
        }
        xt2 xt2Var2 = fm3.Y;
        return jd7.i0;
    }

    @Override // defpackage.mq1
    public long e(long j) {
        ArrayList arrayList = this.X;
        if (arrayList.isEmpty() || j < ((nq1) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((nq1) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                nq1 nq1Var = (nq1) arrayList.get(i - 1);
                long j3 = nq1Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? nq1Var.b : j3;
            }
        }
        nq1 nq1Var2 = (nq1) d6.H(arrayList);
        long j4 = nq1Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? nq1Var2.b : j4;
    }

    @Override // defpackage.mq1
    public void f(long j) {
        int iL = l(j);
        if (iL == 0) {
            return;
        }
        ArrayList arrayList = this.X;
        long j2 = ((nq1) arrayList.get(iL - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iL--;
        }
        arrayList.subList(0, iL).clear();
    }

    @Override // defpackage.p73
    public Iterator g() {
        return this.X.iterator();
    }

    public void h(Object obj) {
        if (obj != null) {
            this.X.add(obj);
        } else {
            w57.e("Set contributions cannot be null");
        }
    }

    public void i(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = this.X;
        arrayList.add(str);
        arrayList.add(rp8.D0(str2).toString());
    }

    public void j(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.X;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public i93 k() {
        return new i93((String[]) this.X.toArray(new String[0]));
    }

    public int l(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((nq1) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public g76 n(int i, int i2, String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                break;
            }
            lk5 lk5Var = (lk5) arrayList.get(i);
            if (str != null) {
                str2 = null;
            } else {
                int i3 = lk5Var.a;
                String str3 = lk5Var.b;
                if (i3 != i2 || zp8.N(str3, "- ", false) || str3.equals("-")) {
                    break;
                }
                str2 = str;
                str = str3;
            }
            g76 g76VarM = m(str);
            if (g76VarM == null) {
                break;
            }
            Object obj = g76VarM.X;
            String string = rp8.D0(str.substring(rp8.b0(str, ':', ((Number) g76VarM.Y).intValue(), 4) + 1)).toString();
            i++;
            if (tt3.o0(string, "|") || tt3.o0(string, ">") || zp8.N(string, "|", false) || zp8.N(string, ">", false)) {
                StringBuilder sb = new StringBuilder();
                boolean zN = zp8.N(string, ">", false);
                while (i < arrayList.size() && ((lk5) arrayList.get(i)).a > i2) {
                    if (sb.length() > 0) {
                        sb.append(zN ? ' ' : '\n');
                    }
                    sb.append(((lk5) arrayList.get(i)).b);
                    i++;
                }
                linkedHashMap.put(obj, sb.toString());
            } else if (string.length() != 0) {
                linkedHashMap.put(obj, q(string));
            } else if (i >= arrayList.size() || (((lk5) arrayList.get(i)).a <= i2 && !(((lk5) arrayList.get(i)).a == i2 && zp8.N(((lk5) arrayList.get(i)).b, "- ", false)))) {
                linkedHashMap.put(obj, null);
            } else {
                g76 g76VarO = o(i, ((lk5) arrayList.get(i)).a);
                Object obj2 = g76VarO.X;
                i = ((Number) g76VarO.Y).intValue();
                linkedHashMap.put(obj, obj2);
            }
            str = str2;
        }
        return new g76(linkedHashMap, Integer.valueOf(i));
    }

    public g76 o(int i, int i2) {
        ArrayList arrayList = this.X;
        if (i >= arrayList.size()) {
            return new g76(null, Integer.valueOf(i));
        }
        lk5 lk5Var = (lk5) arrayList.get(i);
        if (!tt3.o0(lk5Var.b, "-") && !zp8.N(lk5Var.b, "- ", false)) {
            return n(i, i2, null);
        }
        int i3 = lk5Var.a;
        ArrayList arrayList2 = new ArrayList();
        while (i < arrayList.size() && ((lk5) arrayList.get(i)).a == i3 && (tt3.o0(((lk5) arrayList.get(i)).b, "-") || zp8.N(((lk5) arrayList.get(i)).b, "- ", false))) {
            String string = tt3.o0(((lk5) arrayList.get(i)).b, "-") ? "" : rp8.H0(((lk5) arrayList.get(i)).b.substring(2)).toString();
            if (string.length() == 0) {
                i++;
                if (i >= arrayList.size() || ((lk5) arrayList.get(i)).a <= i3) {
                    arrayList2.add(null);
                } else {
                    g76 g76VarO = o(i, ((lk5) arrayList.get(i)).a);
                    Object obj = g76VarO.X;
                    i = ((Number) g76VarO.Y).intValue();
                    arrayList2.add(obj);
                }
            } else if (m(string) != null) {
                g76 g76VarN = n(i, (((lk5) arrayList.get(i)).b.length() - string.length()) + i3, string);
                Map map = (Map) g76VarN.X;
                i = ((Number) g76VarN.Y).intValue();
                arrayList2.add(map);
            } else {
                arrayList2.add(q(string));
                i++;
            }
        }
        return new g76(arrayList2, Integer.valueOf(i));
    }

    public void p(String str) {
        str.getClass();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void r(String str, String str2) {
        str.getClass();
        str2.getClass();
        d6.u(str);
        d6.x(str2, str);
        p(str);
        i(str, str2);
    }

    public tl2(int i) {
        this.X = new ArrayList(i);
    }

    public tl2(jk4 jk4Var) {
        jk4Var.getClass();
        this.X = new ArrayList(jk4Var);
    }

    public /* synthetic */ tl2(ArrayList arrayList) {
        this.X = arrayList;
    }
}
