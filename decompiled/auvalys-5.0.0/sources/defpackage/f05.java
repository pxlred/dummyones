package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f05 implements o45 {
    public final /* synthetic */ byte a;
    public final ya4 b;

    public f05(ya4 ya4Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = ya4Var;
                ww6 ww6Var = fe8.i0;
                break;
            default:
                this.b = ya4Var;
                ww6 ww6Var2 = fe8.i0;
                break;
        }
    }

    public static final void c(ArrayList arrayList, f05 f05Var, String str, String str2, Long l, boolean z, String str3, b15 b15Var) {
        if (b15Var == null || b15Var.c()) {
            return;
        }
        arrayList.add(new ht0(fe8.n0, b15Var, str, str2, l, false, z, str3, 32));
    }

    @Override // defpackage.o45
    public final Object a(yc8 yc8Var, vt8 vt8Var) {
        switch (this.a) {
            case 0:
                return e(yc8Var, true, vt8Var);
            default:
                return f(yc8Var, 3, vt8Var);
        }
    }

    @Override // defpackage.o45
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        switch (this.a) {
            case 0:
                return e(yc8Var, false, (fk1) ek1Var);
            default:
                return f(yc8Var, 1, (fk1) ek1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x010d -> B:31:0x0110). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(yc8 yc8Var, String str, fk1 fk1Var) {
        d05 d05Var;
        Iterator it;
        int i;
        d05 d05Var2;
        String str2;
        if (fk1Var instanceof d05) {
            d05Var = (d05) fk1Var;
            int i2 = d05Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d05Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                d05Var = new d05(this, fk1Var);
            }
        }
        Object objJ = d05Var.k0;
        int i3 = d05Var.m0;
        if (i3 == 0) {
            x32.R(objJ);
            g76 g76Var = new g76("track_name", str);
            String strD = yc8Var.d();
            if (rp8.e0(strD)) {
                strD = null;
            }
            g76 g76Var2 = new g76("artist_name", strD);
            String str3 = yc8Var.c;
            if (str3 == null || rp8.e0(str3)) {
                str3 = null;
            }
            String strK = zr8.k("https://lrclib.net/api/search", g76Var, g76Var2, new g76("album_name", str3));
            String strK2 = zr8.k("https://lrclib.net/api/search", new g76("track_name", str));
            String strK3 = zr8.k("https://lrclib.net/api/search", new g76("q", rp8.D0(yc8Var.d() + " " + str).toString()));
            String strK4 = zr8.k("https://lrclib.net/api/search", new g76("q", str));
            g76 g76Var3 = new g76("track_name", yc8Var.a);
            String strA = yc8Var.a();
            if (rp8.e0(strA)) {
                strA = null;
            }
            it = i81.s1(i81.w1(r55.Z(strK, strK2, strK3, strK4, zr8.k("https://lrclib.net/api/search", g76Var3, new g76("artist_name", strA))))).iterator();
            i = 0;
            d05Var2 = d05Var;
            str2 = null;
            if (!it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = d05Var.j0;
            it = d05Var.i0;
            str2 = d05Var.h0;
            x32.R(objJ);
            d05Var2 = d05Var;
            rg3 rg3Var = (rg3) objJ;
            if (rg3Var instanceof qg3) {
                if (!(rg3Var instanceof pg3)) {
                    if (!(rg3Var instanceof og3)) {
                        k91.d();
                        return null;
                    }
                    str2 = ((og3) rg3Var).a;
                }
                if (!it.hasNext()) {
                    return (i != 0 || str2 == null) ? new b05(ge2.X) : new a05(str2);
                }
                String str4 = (String) it.next();
                d05Var2.h0 = str2;
                d05Var2.i0 = it;
                d05Var2.j0 = i;
                d05Var2.m0 = 1;
                objJ = ya4.J(this.b, str4, null, 0L, d05Var2, 126);
                jm1 jm1Var = jm1.X;
                if (objJ == jm1Var) {
                    return jm1Var;
                }
                rg3 rg3Var2 = (rg3) objJ;
                if (rg3Var2 instanceof qg3) {
                    List listA = zr8.a(zr8.g(((qg3) rg3Var2).b));
                    if (!listA.isEmpty()) {
                        return new b05(listA);
                    }
                }
            }
            i = 1;
            if (!it.hasNext()) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:281:0x06d7, code lost:
    
        r0 = defpackage.i81.m1(r1, 6);
        r1 = new java.util.ArrayList();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06e9, code lost:
    
        if (r0.hasNext() == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06eb, code lost:
    
        r2 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06f8, code lost:
    
        if (((defpackage.ht0) r2).b.c() != false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x06fa, code lost:
    
        r1.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0702, code lost:
    
        if (r1.isEmpty() == false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x070a, code lost:
    
        return new defpackage.ae8(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:296:0x0724, B:250:0x062a], limit reached: 383 */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v73, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v80, types: [b15] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v75, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [b15] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35, types: [b15] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00cc -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(yc8 yc8Var, boolean z, fk1 fk1Var) {
        e05 e05Var;
        yc8 yc8Var2;
        Iterator it;
        List listM1;
        String str;
        int i;
        e05 e05Var2;
        boolean z2;
        Object obj;
        Long l;
        String str2;
        char c;
        Long lValueOf;
        h34 h34Var;
        ?? r0;
        String str3;
        String str4;
        ge2 ge2Var;
        ArrayList arrayList;
        String str5;
        ge2 ge2Var2;
        String strI;
        Object obj2;
        ?? r02;
        ArrayList arrayList2;
        String str6;
        Long l2;
        boolean z3;
        String str7;
        ?? b15Var;
        ArrayList arrayList3;
        String str8;
        Long l3;
        boolean z4;
        String str9;
        ge2 ge2Var3;
        char c2;
        Long lQ;
        ?? arrayList4;
        Long l4;
        Object next;
        int i2;
        ge2 ge2Var4;
        char c3;
        f05 f05Var;
        ?? r7;
        f05 f05Var2 = this;
        if (fk1Var instanceof e05) {
            e05Var = (e05) fk1Var;
            int i3 = e05Var.q0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e05Var.q0 = i3 - Integer.MIN_VALUE;
            } else {
                e05Var = new e05(f05Var2, fk1Var);
            }
        }
        Object obj3 = e05Var.o0;
        int i4 = e05Var.q0;
        ge2 ge2Var5 = ge2.X;
        be8 be8Var = be8.a;
        Long l5 = null;
        int i5 = 1;
        if (i4 == 0) {
            x32.R(obj3);
            Map map = ab9.a;
            yc8Var2 = yc8Var;
            String str10 = yc8Var2.a;
            String strQ = ab9.q(str10);
            String strA = ab9.a(str10);
            it = (!tt3.o0(strA, strQ) ? r55.Z(new g76(strQ, Boolean.FALSE), new g76(strA, Boolean.valueOf(!ab9.r(str10).isEmpty()))) : r55.Y(new g76(strQ, Boolean.FALSE))).iterator();
            listM1 = ge2Var5;
            str = null;
            i = 0;
            e05Var2 = e05Var;
            z2 = z;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z5 = e05Var.m0;
            i = e05Var.n0;
            boolean z6 = e05Var.l0;
            it = e05Var.k0;
            listM1 = e05Var.j0;
            String str11 = e05Var.i0;
            yc8 yc8Var3 = e05Var.h0;
            x32.R(obj3);
            e05 e05Var3 = e05Var;
            String str12 = str11;
            boolean z7 = z6;
            boolean zBooleanValue = z5;
            Iterator it2 = it;
            List list = listM1;
            c05 c05Var = (c05) obj3;
            if (c05Var instanceof a05) {
                z2 = z7;
                e05Var2 = e05Var3;
                it = it2;
                listM1 = list;
                str = ((a05) c05Var).a;
                yc8Var2 = yc8Var3;
            } else {
                if (!(c05Var instanceof b05)) {
                    Long l6 = l5;
                    k91.d();
                    return l6;
                }
                List<h34> list2 = ((b05) c05Var).a;
                ArrayList arrayList5 = new ArrayList();
                for (h34 h34Var2 : list2) {
                    h34Var2.getClass();
                    Boolean boolB = zr8.b(zr8.f(h34Var2, "instrumental"));
                    Boolean bool = Boolean.TRUE;
                    if (tt3.o0(boolB, bool)) {
                        ge2Var = ge2Var5;
                        l = l5;
                        arrayList = arrayList5;
                        ge2Var2 = ge2Var;
                    } else {
                        String strI2 = zr8.i(zr8.f(h34Var2, "trackName"));
                        if (strI2 == null) {
                            strI2 = zr8.i(zr8.f(h34Var2, "name"));
                        }
                        String strI3 = zr8.i(zr8.f(h34Var2, "artistName"));
                        l = l5;
                        Double dC = zr8.c(zr8.f(h34Var2, "duration"));
                        if (dC != null) {
                            str2 = strI2;
                            c = '\n';
                            lValueOf = Long.valueOf((long) (dC.doubleValue() * 1000.0d));
                        } else {
                            str2 = strI2;
                            c = '\n';
                            lValueOf = l;
                        }
                        String strI4 = zr8.i(zr8.f(h34Var2, "albumName"));
                        ArrayList arrayList6 = new ArrayList();
                        boolean z8 = 0;
                        if (!tt3.o0(zr8.b(zr8.f(h34Var2, "hasWordSync")), bool) || (strI = zr8.i(zr8.f(h34Var2, "lyricsfile"))) == null) {
                            h34Var = h34Var2;
                            r0 = arrayList6;
                            str3 = strI4;
                            str4 = strI3;
                            ge2Var = ge2Var5;
                            arrayList = arrayList5;
                            str5 = str2;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it3 = rp8.r0(zp8.L(strI, "\r\n", "\n"), new char[]{c}).iterator();
                            while (it3.hasNext()) {
                                String str13 = (String) it3.next();
                                if (rp8.e0(str13)) {
                                    z8 = 0;
                                } else {
                                    Iterator it4 = it3;
                                    char[] cArr = new char[1];
                                    cArr[z8] = ' ';
                                    String strI0 = rp8.I0(str13, cArr);
                                    if (!zp8.N(strI0, "#", z8) && !strI0.equals("---")) {
                                        arrayList7.add(new lk5(str13.length() - strI0.length(), rp8.F0(strI0).toString()));
                                    }
                                    z8 = 0;
                                    it3 = it4;
                                }
                            }
                            char c4 = ' ';
                            if (arrayList7.isEmpty()) {
                                obj2 = l;
                                r02 = !(obj2 instanceof Map) ? (Map) obj2 : l;
                                if (r02 != 0) {
                                    b15Var = l;
                                    arrayList2 = arrayList5;
                                    str6 = strI4;
                                    l2 = lValueOf;
                                    z3 = zBooleanValue;
                                    str7 = strI3;
                                    ge2Var = ge2Var5;
                                    if (b15Var == 0 && b15Var.b == su8.X) {
                                        f05Var = this;
                                        str5 = str2;
                                        r7 = b15Var;
                                    } else {
                                        f05Var = this;
                                        str5 = str2;
                                        r7 = l;
                                    }
                                    ArrayList arrayList8 = arrayList6;
                                    h34Var = h34Var2;
                                    arrayList = arrayList2;
                                    str3 = str6;
                                    lValueOf = l2;
                                    zBooleanValue = z3;
                                    str4 = str7;
                                    c(arrayList8, f05Var, str5, str4, lValueOf, zBooleanValue, str3, r7);
                                    r0 = arrayList8;
                                } else {
                                    Object obj4 = r02.get("lines");
                                    ?? r03 = obj4 instanceof List ? (List) obj4 : l;
                                    if (r03 != 0) {
                                        ArrayList arrayList9 = new ArrayList();
                                        Iterator it5 = r03.iterator();
                                        while (it5.hasNext()) {
                                            Object next2 = it5.next();
                                            ?? r6 = next2 instanceof Map ? (Map) next2 : l;
                                            if (r6 != 0) {
                                                Object obj5 = r6.get("start_ms");
                                                Iterator it6 = it5;
                                                ?? r12 = obj5 instanceof String ? (String) obj5 : l;
                                                if (r12 == 0 || (lQ = zp8.Q(r12)) == null) {
                                                    arrayList3 = arrayList5;
                                                    str8 = strI4;
                                                    l3 = lValueOf;
                                                    z4 = zBooleanValue;
                                                    str9 = strI3;
                                                    ge2Var3 = ge2Var5;
                                                    c2 = c4;
                                                    c4 = c2;
                                                    ge2Var5 = ge2Var3;
                                                    it5 = it6;
                                                    arrayList5 = arrayList3;
                                                    strI4 = str8;
                                                    lValueOf = l3;
                                                    zBooleanValue = z4;
                                                    strI3 = str9;
                                                    c = '\n';
                                                } else {
                                                    long jLongValue = lQ.longValue();
                                                    Object obj6 = r6.get("end_ms");
                                                    arrayList3 = arrayList5;
                                                    ?? r122 = obj6 instanceof String ? (String) obj6 : l;
                                                    Long lQ2 = r122 != 0 ? zp8.Q(r122) : l;
                                                    Object obj7 = r6.get("words");
                                                    Long l7 = lQ2;
                                                    ?? r123 = obj7 instanceof List ? (List) obj7 : l;
                                                    if (r123 != 0) {
                                                        arrayList4 = new ArrayList();
                                                        for (Object obj8 : r123) {
                                                            String str14 = strI4;
                                                            Long l8 = lValueOf;
                                                            Object obj9 = obj8 instanceof Map ? (Map) obj8 : l;
                                                            if (obj9 != null) {
                                                                arrayList4.add(obj9);
                                                            }
                                                            strI4 = str14;
                                                            lValueOf = l8;
                                                        }
                                                    } else {
                                                        arrayList4 = l;
                                                    }
                                                    str8 = strI4;
                                                    l3 = lValueOf;
                                                    ge2 ge2Var6 = arrayList4;
                                                    if (arrayList4 == 0) {
                                                        ge2Var6 = ge2Var5;
                                                    }
                                                    String str15 = "text";
                                                    if (ge2Var6.isEmpty()) {
                                                        Object obj10 = r6.get("text");
                                                        ?? r04 = obj10 instanceof String ? (String) obj10 : l;
                                                        String string = r04 != 0 ? rp8.D0(r04).toString() : l;
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        arrayList9.add(new k05(string, jLongValue, 0L, (ArrayList) null, (ya) null, 60));
                                                        it5 = it6;
                                                        arrayList5 = arrayList3;
                                                        strI4 = str8;
                                                        lValueOf = l3;
                                                    } else {
                                                        StringBuilder sb = new StringBuilder();
                                                        ArrayList arrayList10 = new ArrayList();
                                                        z4 = zBooleanValue;
                                                        str9 = strI3;
                                                        ArrayList arrayList11 = new ArrayList(j81.r0(ge2Var6, c));
                                                        Iterator it7 = ge2Var6.iterator();
                                                        ge2 ge2Var7 = ge2Var6;
                                                        while (it7.hasNext()) {
                                                            Object obj11 = ((Map) it7.next()).get("start_ms");
                                                            ge2 ge2Var8 = ge2Var7;
                                                            ?? r72 = obj11 instanceof String ? (String) obj11 : l;
                                                            arrayList11.add(r72 != 0 ? zp8.Q(r72) : l);
                                                            ge2Var7 = ge2Var8;
                                                        }
                                                        Iterator it8 = ge2Var7.iterator();
                                                        int i6 = 0;
                                                        while (it8.hasNext()) {
                                                            int i7 = i6 + 1;
                                                            Map map2 = (Map) it8.next();
                                                            Iterator it9 = it8;
                                                            Object obj12 = map2.get(str15);
                                                            String str16 = str15;
                                                            ?? r2 = obj12 instanceof String ? (String) obj12 : l;
                                                            if (r2 == 0 || (l4 = (Long) arrayList11.get(i6)) == null) {
                                                                i2 = i7;
                                                                ge2Var4 = ge2Var5;
                                                                c3 = c4;
                                                            } else {
                                                                long jLongValue2 = l4.longValue();
                                                                if (rp8.e0(r2)) {
                                                                    if (sb.length() > 0) {
                                                                        c3 = c4;
                                                                        if (rp8.f0(sb) != c3) {
                                                                            sb.append(c3);
                                                                        }
                                                                    } else {
                                                                        c3 = c4;
                                                                    }
                                                                    i2 = i7;
                                                                    ge2Var4 = ge2Var5;
                                                                } else {
                                                                    char c5 = c4;
                                                                    if (y76.L(rp8.X(r2)) && sb.length() > 0 && rp8.f0(sb) != c5) {
                                                                        sb.append(c5);
                                                                    }
                                                                    int length = sb.length();
                                                                    sb.append(rp8.D0(r2).toString());
                                                                    Iterator it10 = i81.F0(arrayList11, i7).iterator();
                                                                    while (true) {
                                                                        if (!it10.hasNext()) {
                                                                            next = l;
                                                                            break;
                                                                        }
                                                                        next = it10.next();
                                                                        if (((Long) next) != null) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    Long l9 = (Long) next;
                                                                    Object obj13 = map2.get("end_ms");
                                                                    ?? r4 = obj13 instanceof String ? (String) obj13 : l;
                                                                    Long lQ3 = r4 != 0 ? zp8.Q(r4) : l;
                                                                    i2 = i7;
                                                                    ge2Var4 = ge2Var5;
                                                                    arrayList10.add(new kd6(length, sb.length(), jLongValue2, Math.max(lQ3 != null ? lQ3.longValue() : l9 != null ? l9.longValue() : l7 != null ? l7.longValue() : jLongValue2 + 500, jLongValue2 + 1)));
                                                                    c3 = ' ';
                                                                    if (y76.L(rp8.f0(r2))) {
                                                                        sb.append(' ');
                                                                    }
                                                                }
                                                            }
                                                            c4 = c3;
                                                            ge2Var5 = ge2Var4;
                                                            it8 = it9;
                                                            str15 = str16;
                                                            i6 = i2;
                                                        }
                                                        ge2Var3 = ge2Var5;
                                                        c2 = c4;
                                                        String string2 = rp8.F0(sb.toString()).toString();
                                                        ArrayList arrayList12 = new ArrayList();
                                                        int size = arrayList10.size();
                                                        int i8 = 0;
                                                        while (i8 < size) {
                                                            Object obj14 = arrayList10.get(i8);
                                                            i8++;
                                                            if (((kd6) obj14).b <= string2.length()) {
                                                                arrayList12.add(obj14);
                                                            }
                                                        }
                                                        kd6 kd6Var = (kd6) i81.S0(arrayList12);
                                                        arrayList9.add(new k05(string2, jLongValue, kd6Var != null ? kd6Var.d : -1L, arrayList12, (ya) null, 48));
                                                        c4 = c2;
                                                        ge2Var5 = ge2Var3;
                                                        it5 = it6;
                                                        arrayList5 = arrayList3;
                                                        strI4 = str8;
                                                        lValueOf = l3;
                                                        zBooleanValue = z4;
                                                        strI3 = str9;
                                                        c = '\n';
                                                    }
                                                }
                                            }
                                        }
                                        arrayList2 = arrayList5;
                                        str6 = strI4;
                                        l2 = lValueOf;
                                        z3 = zBooleanValue;
                                        str7 = strI3;
                                        ge2Var = ge2Var5;
                                        if (arrayList9.isEmpty()) {
                                            b15Var = l;
                                        } else {
                                            List list3 = zz4.a;
                                            b15Var = new b15(zz4.f(i81.k1(arrayList9, new d12((byte) 29))));
                                        }
                                    }
                                    if (b15Var == 0) {
                                        f05Var = this;
                                        str5 = str2;
                                        r7 = l;
                                        ArrayList arrayList82 = arrayList6;
                                        h34Var = h34Var2;
                                        arrayList = arrayList2;
                                        str3 = str6;
                                        lValueOf = l2;
                                        zBooleanValue = z3;
                                        str4 = str7;
                                        c(arrayList82, f05Var, str5, str4, lValueOf, zBooleanValue, str3, r7);
                                        r0 = arrayList82;
                                    }
                                }
                            } else {
                                try {
                                    obj2 = new tl2(arrayList7).o(0, ((lk5) arrayList7.get(0)).a).X;
                                } catch (RuntimeException unused) {
                                }
                                if (!(obj2 instanceof Map)) {
                                }
                                if (r02 != 0) {
                                }
                            }
                        }
                        String strI5 = zr8.i(zr8.f(h34Var, "syncedLyrics"));
                        if (strI5 != null) {
                            boolean zE0 = rp8.e0(strI5);
                            ?? r1 = strI5;
                            if (zE0) {
                                r1 = l;
                            }
                            if (r1 != 0) {
                                b15 b15VarD = zz4.d(r1);
                                c(r0, this, str5, str4, lValueOf, zBooleanValue, str3, b15VarD.b() ? b15VarD : l);
                            }
                        }
                        String strI6 = zr8.i(zr8.f(h34Var, "plainLyrics"));
                        if (strI6 != null) {
                            boolean zE02 = rp8.e0(strI6);
                            ?? r13 = strI6;
                            if (zE02) {
                                r13 = l;
                            }
                            if (r13 != 0) {
                                c(r0, this, str5, str4, lValueOf, zBooleanValue, str3, zr8.h(r13));
                            }
                        }
                        ge2Var2 = r0;
                    }
                    n81.v0(arrayList, ge2Var2);
                    l5 = l;
                    arrayList5 = arrayList;
                    ge2Var5 = ge2Var;
                }
                ge2 ge2Var9 = ge2Var5;
                Long l10 = l5;
                ArrayList arrayList13 = arrayList5;
                p34 p34Var = zr8.a;
                yc8Var3.getClass();
                ArrayList arrayList14 = new ArrayList(j81.r0(arrayList13, 10));
                int size2 = arrayList13.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj15 = arrayList13.get(i9);
                    i9++;
                    arrayList14.add(n72.R(yc8Var3, (ht0) obj15));
                }
                i5 = 1;
                List listK1 = i81.k1(i81.s1(i81.y1(arrayList14)), eh9.c0(new hg8((byte) 18), new x48(yc8Var3, (byte) 1), new hg8((byte) 19)));
                ArrayList arrayList15 = new ArrayList(j81.r0(listK1, 10));
                Iterator it11 = listK1.iterator();
                while (it11.hasNext()) {
                    arrayList15.add(((k67) ((xo3) it11.next()).b).a);
                }
                if (!arrayList15.isEmpty()) {
                    if (z7) {
                        ArrayList arrayList16 = new ArrayList();
                        int size3 = arrayList15.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj16 = arrayList15.get(i10);
                            i10++;
                            ht0 ht0Var = (ht0) obj16;
                            if (ht0Var.b.b() && !zr8.j(yc8Var3, ht0Var.e, 5000L)) {
                                arrayList16.add(obj16);
                            }
                        }
                        List listM12 = i81.m1(arrayList16, 5);
                        int size4 = arrayList15.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size4) {
                                obj = l10;
                                break;
                            }
                            Object obj17 = arrayList15.get(i11);
                            i11++;
                            if (!((ht0) obj17).b.b()) {
                                obj = obj17;
                                break;
                            }
                        }
                        ArrayList arrayListB1 = i81.b1(listM12, r55.a0((ht0) obj));
                        ArrayList arrayList17 = new ArrayList();
                        int size5 = arrayListB1.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj18 = arrayListB1.get(i12);
                            i12++;
                            if (!((ht0) obj18).b.c()) {
                                arrayList17.add(obj18);
                            }
                        }
                        return arrayList17.isEmpty() ? be8Var : new ae8(arrayList17);
                    }
                    if (!arrayList15.isEmpty()) {
                        int size6 = arrayList15.size();
                        int i13 = 0;
                        while (i13 < size6) {
                            Object obj19 = arrayList15.get(i13);
                            i13++;
                            ht0 ht0Var2 = (ht0) obj19;
                            ht0Var2.getClass();
                            if (n72.R(yc8Var3, ht0Var2).b != c67.k0) {
                                break;
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        listM1 = i81.m1(arrayList15, 3);
                        f05Var2 = this;
                        l5 = l10;
                        ge2Var5 = ge2Var9;
                        i = 1;
                        z2 = z7;
                        yc8Var2 = yc8Var3;
                        e05Var2 = e05Var3;
                        it = it2;
                    }
                    str = str12;
                }
                f05Var2 = this;
                l5 = l10;
                ge2Var5 = ge2Var9;
                i = 1;
                z2 = z7;
                yc8Var2 = yc8Var3;
                e05Var2 = e05Var3;
                it = it2;
                listM1 = list;
                str = str12;
            }
            if (it.hasNext()) {
                g76 g76Var = (g76) it.next();
                String str17 = (String) g76Var.X;
                zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
                e05Var2.h0 = yc8Var2;
                e05Var2.i0 = str;
                e05Var2.j0 = listM1;
                e05Var2.k0 = it;
                e05Var2.l0 = z2;
                e05Var2.n0 = i;
                e05Var2.m0 = zBooleanValue;
                e05Var2.q0 = i5;
                Object objD = f05Var2.d(yc8Var2, str17, e05Var2);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                yc8Var3 = yc8Var2;
                obj3 = objD;
                e05Var3 = e05Var2;
                str12 = str;
                z7 = z2;
                Iterator it22 = it;
                List list4 = listM1;
                c05 c05Var2 = (c05) obj3;
                if (c05Var2 instanceof a05) {
                }
                if (it.hasNext()) {
                    if (listM1.isEmpty()) {
                        return (i != 0 || str == null) ? be8Var : new ce8(str);
                    }
                    ArrayList arrayList18 = new ArrayList();
                    for (Object obj20 : listM1) {
                        if (!((ht0) obj20).b.c()) {
                            arrayList18.add(obj20);
                        }
                    }
                    return arrayList18.isEmpty() ? be8Var : new ae8(arrayList18);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026d  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v10, types: [g05, java.util.ArrayList, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00e7 -> B:17:0x00a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x021f -> B:88:0x022a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0264 -> B:96:0x0267). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(yc8 yc8Var, int i, fk1 fk1Var) {
        h05 h05Var;
        yc8 yc8Var2;
        Iterator it;
        h05 h05Var2;
        String str;
        int i2;
        yc8 yc8Var3;
        rg3 rg3Var;
        String str2;
        Object g05Var;
        String str3;
        char cCharAt;
        String strI;
        if (fk1Var instanceof h05) {
            h05Var = (h05) fk1Var;
            int i3 = h05Var.q0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                h05Var.q0 = i3 - Integer.MIN_VALUE;
            } else {
                h05Var = new h05(this, fk1Var);
            }
        }
        Object obj = h05Var.o0;
        int i4 = h05Var.q0;
        ya4 ya4Var = this.b;
        int i5 = 2;
        int i6 = 1;
        ?? r12 = 0;
        String str4 = null;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            Map map = ab9.a;
            yc8Var2 = yc8Var;
            String strQ = ab9.q(yc8Var2.a);
            it = i81.s1(i81.w1(r55.Z(rp8.D0(strQ + " " + yc8Var2.d()).toString(), strQ))).iterator();
            h05Var2 = h05Var;
            str = null;
            i2 = i;
            if (!it.hasNext()) {
            }
        } else if (i4 == 1) {
            byte b = h05Var.n0;
            Iterator it2 = h05Var.j0;
            String str5 = h05Var.i0;
            yc8Var3 = h05Var.h0;
            x32.R(obj);
            h05Var2 = h05Var;
            i2 = b;
            it = it2;
            str = str5;
            rg3Var = (rg3) obj;
            if (rg3Var instanceof og3) {
            }
        } else {
            if (i4 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte b2 = h05Var.n0;
            g05 g05Var2 = h05Var.m0;
            Iterator it3 = h05Var.l0;
            ArrayList arrayList = h05Var.k0;
            Iterator it4 = h05Var.j0;
            String str6 = h05Var.i0;
            yc8 yc8Var4 = h05Var.h0;
            x32.R(obj);
            Iterator it5 = it3;
            ArrayList arrayList2 = arrayList;
            str = str6;
            String str7 = null;
            h05Var2 = h05Var;
            i2 = b2;
            it = it4;
            rg3 rg3Var2 = (rg3) obj;
            if (rg3Var2 instanceof qg3) {
                Map map2 = rg9.a;
                wg9 wg9VarD = rg9.d(((qg3) rg3Var2).b);
                if (wg9VarD != null) {
                    b15 b15Var = wg9VarD.a;
                    if (!b15Var.c()) {
                        arrayList2.add(new ht0(fe8.m0, b15Var, g05Var2.b, g05Var2.c, g05Var2.e, false, false, g05Var2.d, 96));
                    }
                }
            } else if (rg3Var2 instanceof og3) {
                str = ((og3) rg3Var2).a;
            } else if (!(rg3Var2 instanceof pg3)) {
                k91.d();
                return str7;
            }
            yc8Var2 = yc8Var4;
            if (it5.hasNext()) {
                g05 g05Var3 = (g05) it5.next();
                if (arrayList2.size() < i2) {
                    String strN = u06.n("https://lrc.red/s/", g05Var3.a, ".ttml");
                    h05Var2.h0 = yc8Var2;
                    h05Var2.i0 = str;
                    h05Var2.j0 = it;
                    h05Var2.k0 = arrayList2;
                    h05Var2.l0 = it5;
                    h05Var2.m0 = g05Var3;
                    h05Var2.n0 = i2 == true ? (byte) 1 : (byte) 0;
                    h05Var2.q0 = 2;
                    Object objJ = ya4.J(ya4Var, strN, null, 0L, h05Var2, 126);
                    if (objJ != jm1Var) {
                        yc8Var4 = yc8Var2;
                        obj = objJ;
                        g05Var2 = g05Var3;
                        rg3 rg3Var22 = (rg3) obj;
                        if (rg3Var22 instanceof qg3) {
                        }
                        yc8Var2 = yc8Var4;
                        if (it5.hasNext()) {
                        }
                    }
                    return jm1Var;
                }
            }
            int i7 = 2;
            if (!arrayList2.isEmpty()) {
                return new ae8(arrayList2);
            }
            i5 = i7;
            r12 = str7;
            i6 = 1;
            if (!it.hasNext()) {
                String strK = zr8.k("https://lrc.red/search.json", new g76("q", (String) it.next()));
                h05Var2.h0 = yc8Var2;
                h05Var2.i0 = str;
                h05Var2.j0 = it;
                h05Var2.k0 = r12;
                h05Var2.l0 = r12;
                h05Var2.m0 = r12;
                h05Var2.n0 = i2 == true ? (byte) 1 : (byte) 0;
                h05Var2.q0 = i6;
                Object objJ2 = ya4.J(ya4Var, strK, null, 0L, h05Var2, 126);
                if (objJ2 != jm1Var) {
                    yc8Var3 = yc8Var2;
                    obj = objJ2;
                    str4 = r12;
                    rg3Var = (rg3) obj;
                    if (rg3Var instanceof og3) {
                        str = ((og3) rg3Var).a;
                        yc8Var2 = yc8Var3;
                        r12 = str4;
                        if (!it.hasNext()) {
                        }
                    } else {
                        if (rg3Var instanceof qg3) {
                            String str8 = ((qg3) rg3Var).b;
                            yc8Var3.getClass();
                            List<h34> listA = zr8.a(zr8.f(zr8.g(str8), "hits"));
                            ArrayList arrayList3 = new ArrayList();
                            String str9 = str4;
                            for (h34 h34Var : listA) {
                                String strI2 = zr8.i(zr8.f(h34Var, "isrc"));
                                if (strI2 != null) {
                                    if (strI2.length() != 12) {
                                        str2 = str9;
                                    } else {
                                        int i8 = 0;
                                        String str10 = str9;
                                        while (true) {
                                            str2 = str10;
                                            if (i8 < i5) {
                                                char cCharAt2 = strI2.charAt(i8);
                                                if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                                    break;
                                                }
                                                i8++;
                                                str10 = str2;
                                                i5 = 2;
                                            } else {
                                                int i9 = 2;
                                                while (true) {
                                                    if (i9 < 5) {
                                                        char cCharAt3 = strI2.charAt(i9);
                                                        if (('A' > cCharAt3 || cCharAt3 >= '[') && ('0' > (cCharAt = strI2.charAt(i9)) || cCharAt >= ':')) {
                                                            break;
                                                        }
                                                        i9++;
                                                    } else {
                                                        for (int i10 = 5; i10 < 12; i10++) {
                                                            char cCharAt4 = strI2.charAt(i10);
                                                            if ('0' <= cCharAt4 && cCharAt4 < ':') {
                                                            }
                                                        }
                                                        str3 = strI2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str3 = str2;
                                    if (str3 != null && (strI = zr8.i(zr8.f(h34Var, "title"))) != null) {
                                        String strI3 = zr8.i(zr8.f(h34Var, "artist"));
                                        String strI4 = zr8.i(zr8.f(h34Var, "album"));
                                        Double dC = zr8.c(zr8.f(h34Var, "duration"));
                                        g05Var = new g05(dC != null ? Long.valueOf((long) (dC.doubleValue() * 1000.0d)) : str2, str3, strI, strI3, strI4);
                                    }
                                    if (g05Var == null) {
                                        arrayList3.add(g05Var);
                                    }
                                    str9 = str2;
                                    i5 = 2;
                                } else {
                                    str2 = str9;
                                }
                                g05Var = str2;
                                if (g05Var == null) {
                                }
                                str9 = str2;
                                i5 = 2;
                            }
                            str7 = str9;
                            ArrayList arrayList4 = new ArrayList();
                            int size = arrayList3.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj2 = arrayList3.get(i11);
                                i11++;
                                g05 g05Var4 = (g05) obj2;
                                Map map3 = ab9.a;
                                if (ab9.b(yc8Var3, g05Var4.b, g05Var4.c).a == ya9.X && !zr8.j(yc8Var3, g05Var4.e, 4000L)) {
                                    arrayList4.add(obj2);
                                }
                            }
                            List listK1 = i81.k1(arrayList4, new vb0(yc8Var3, (byte) 2));
                            if (listK1.isEmpty()) {
                                i7 = 2;
                                yc8Var2 = yc8Var3;
                            } else {
                                ArrayList arrayList5 = new ArrayList();
                                it5 = listK1.iterator();
                                arrayList2 = arrayList5;
                                yc8Var2 = yc8Var3;
                                if (it5.hasNext()) {
                                }
                                int i72 = 2;
                                if (!arrayList2.isEmpty()) {
                                }
                            }
                        } else {
                            i72 = i5;
                            str7 = str4;
                            yc8Var2 = yc8Var3;
                        }
                        i5 = i72;
                        r12 = str7;
                        i6 = 1;
                        if (!it.hasNext()) {
                            return str != null ? new ce8(str) : be8.a;
                        }
                    }
                }
                return jm1Var;
            }
        }
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        switch (this.a) {
            case 0:
                return fe8.n0;
            default:
                return fe8.m0;
        }
    }
}
