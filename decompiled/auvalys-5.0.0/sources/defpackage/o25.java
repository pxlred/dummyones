package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o25 implements o45 {
    public static final List d = r55.Z("lyricsplus.binimum.org", "lyricsplus.atomix.one", "lyricsplus.prjktla.my.id");
    public final ya4 a;
    public final xb0 b;
    public volatile String c;

    public o25(ya4 ya4Var) {
        this.a = ya4Var;
        this.b = new xb0(ya4Var, 10000L, fe8.s0);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        m25 m25Var;
        de8 de8Var;
        ht0 ht0Var;
        List list;
        ae8 ae8Var;
        List list2;
        ht0 ht0Var2;
        if (ek1Var instanceof m25) {
            m25Var = (m25) ek1Var;
            int i = m25Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m25Var.m0 = i - Integer.MIN_VALUE;
            } else {
                m25Var = new m25(this, (fk1) ek1Var);
            }
        }
        Object objC = m25Var.k0;
        int i2 = m25Var.m0;
        su8 su8Var = su8.X;
        ht0 ht0Var3 = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            m25Var.h0 = yc8Var;
            m25Var.m0 = 1;
            objC = this.b.c(yc8Var, 1, m25Var);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ht0Var = m25Var.j0;
            de8Var = m25Var.i0;
            x32.R(objC);
            de8 de8Var2 = (de8) objC;
            boolean z = de8Var2 instanceof ae8;
            ae8Var = !z ? (ae8) de8Var2 : null;
            if (ae8Var != null && (list2 = ae8Var.a) != null && (ht0Var2 = (ht0) i81.L0(list2)) != null && ht0Var2.b.b == su8Var) {
                ht0Var3 = ht0Var2;
            }
            if (ht0Var3 == null) {
                if (ht0Var != null) {
                    return de8Var;
                }
                if (!z && (!(de8Var instanceof ce8) || !(de8Var2 instanceof ce8))) {
                    return be8.a;
                }
            }
            return de8Var2;
        }
        yc8Var = m25Var.h0;
        x32.R(objC);
        de8 de8Var3 = (de8) objC;
        ae8 ae8Var2 = de8Var3 instanceof ae8 ? (ae8) de8Var3 : null;
        ht0 ht0Var4 = (ae8Var2 == null || (list = ae8Var2.a) == null) ? null : (ht0) i81.L0(list);
        if (ht0Var4 != null && ht0Var4.b.b == su8Var) {
            return de8Var3;
        }
        m25Var.h0 = null;
        m25Var.i0 = de8Var3;
        m25Var.j0 = ht0Var4;
        m25Var.m0 = 2;
        Object objC2 = c(yc8Var, m25Var);
        if (objC2 != obj) {
            de8Var = de8Var3;
            objC = objC2;
            ht0Var = ht0Var4;
            de8 de8Var22 = (de8) objC;
            boolean z2 = de8Var22 instanceof ae8;
            if (!z2) {
            }
            if (ae8Var != null) {
                ht0Var3 = ht0Var2;
            }
            if (ht0Var3 == null) {
            }
            return de8Var22;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:25:0x00a2, B:19:0x008e], limit reached: 201 */
    /* JADX WARN: Path cross not found for [B:28:0x00ad, B:30:0x00b3], limit reached: 201 */
    /* JADX WARN: Path cross not found for [B:30:0x00b3, B:28:0x00ad], limit reached: 201 */
    /* JADX WARN: Removed duplicated region for block: B:131:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [h34] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [b15] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [x34] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e4 -> B:35:0x00ea). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(yc8 yc8Var, fk1 fk1Var) {
        n25 n25Var;
        Iterator it;
        String str;
        yc8 yc8Var2;
        Object objValueOf;
        ?? r10;
        Integer num;
        Object objJ;
        h13 z00Var;
        Object next;
        Object ht0Var;
        String strI;
        ya yaVar = ya.Z;
        be8 be8Var = be8.a;
        if (fk1Var instanceof n25) {
            n25Var = (n25) fk1Var;
            int i = n25Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n25Var.m0 = i - Integer.MIN_VALUE;
            } else {
                n25Var = new n25(this, fk1Var);
            }
        }
        Object obj = n25Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = n25Var.m0;
        Integer num2 = null;
        if (i2 == 0) {
            x32.R(obj);
            it = i81.k1(d, new iu(this, (byte) 3)).iterator();
            str = null;
            yc8Var2 = yc8Var;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = n25Var.j0;
            Iterator it2 = n25Var.i0;
            yc8 yc8Var3 = n25Var.h0;
            x32.R(obj);
            be8 be8Var2 = be8Var;
            Integer num3 = null;
            rg3 rg3Var = (rg3) obj;
            if (rg3Var instanceof qg3) {
                if (rg3Var instanceof pg3) {
                    this.c = str2;
                    return be8Var2;
                }
                if (!(rg3Var instanceof og3)) {
                    k91.d();
                    return num3;
                }
                num2 = num3;
                it = it2;
                be8Var = be8Var2;
                str = ((og3) rg3Var).a;
                yc8Var2 = yc8Var3;
                if (it.hasNext()) {
                    if (str == null) {
                        str = "no mirror";
                    }
                    return new ce8(str);
                }
                String str3 = (String) it.next();
                String strN = u06.n("https://", str3, "/v2/lyrics/get");
                Map map = ab9.a;
                g76 g76Var = new g76("title", ab9.q(yc8Var2.a));
                num3 = num2;
                g76 g76Var2 = new g76("artist", yc8Var2.a());
                Integer num4 = yc8Var2.d;
                if (num4 != null) {
                    if (num4.intValue() <= 0) {
                        num4 = num3;
                    }
                    if (num4 != null) {
                        objValueOf = String.valueOf(num4.intValue());
                    }
                    g76 g76Var3 = new g76("duration", objValueOf);
                    r10 = yc8Var2.c;
                    if (r10 != 0) {
                        boolean zE0 = rp8.e0(r10);
                        num = r10;
                        if (zE0) {
                        }
                        be8Var2 = be8Var;
                        String strK = zr8.k(strN, g76Var, g76Var2, g76Var3, new g76("album", num));
                        ya4 ya4Var = this.a;
                        n25Var.h0 = yc8Var2;
                        n25Var.i0 = it;
                        n25Var.j0 = str3;
                        n25Var.m0 = 1;
                        n25 n25Var2 = n25Var;
                        objJ = ya4.J(ya4Var, strK, null, 15000L, n25Var2, 114);
                        if (objJ == jm1Var) {
                            return jm1Var;
                        }
                        yc8Var3 = yc8Var2;
                        obj = objJ;
                        it2 = it;
                        n25Var = n25Var2;
                        str2 = str3;
                        rg3 rg3Var2 = (rg3) obj;
                        if (rg3Var2 instanceof qg3) {
                            this.c = str2;
                            h34 h34VarG = zr8.g(((qg3) rg3Var2).b);
                            ?? r0 = h34VarG instanceof x34 ? (x34) h34VarG : num3;
                            if (r0 == 0) {
                                ht0Var = num3;
                            } else {
                                h34 h34VarF = zr8.f(zr8.f(r0, "metadata"), "agents");
                                ?? r3 = h34VarF instanceof x34 ? (x34) h34VarF : num3;
                                String str4 = "";
                                if (r3 == 0) {
                                    z00Var = new n15((byte) 8);
                                } else {
                                    HashMap map2 = new HashMap();
                                    HashSet hashSet = new HashSet();
                                    for (Map.Entry entry : r3.X.entrySet()) {
                                        String str5 = (String) entry.getKey();
                                        h34 h34Var = (h34) entry.getValue();
                                        n69 n69Var = ya.Y;
                                        String strI2 = zr8.i(zr8.f(h34Var, "alias"));
                                        if (strI2 == null) {
                                            strI2 = "";
                                        }
                                        n69Var.getClass();
                                        Object objW = n69.w(strI2);
                                        if (objW == null && (objW = n69.w(str5)) == null) {
                                            objW = tt3.o0(zr8.i(zr8.f(h34Var, "type")), "group") ? ya.i0 : num3;
                                        }
                                        if (objW != null) {
                                            map2.put(str5, objW);
                                            hashSet.add(objW);
                                        }
                                    }
                                    for (String str6 : r3.X.keySet()) {
                                        if (!map2.containsKey(str6)) {
                                            Iterator it3 = r55.Z(yaVar, ya.h0).iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    next = num3;
                                                    break;
                                                }
                                                next = it3.next();
                                                if (!hashSet.contains((ya) next)) {
                                                    break;
                                                }
                                            }
                                            ya yaVar2 = (ya) next;
                                            if (yaVar2 == null) {
                                                yaVar2 = yaVar;
                                            }
                                            map2.put(str6, yaVar2);
                                            hashSet.add(yaVar2);
                                        }
                                    }
                                    z00Var = new z00(map2, (byte) 2);
                                }
                                ArrayList arrayList = new ArrayList();
                                Iterator it4 = zr8.a(zr8.f(r0, "lyrics")).iterator();
                                while (it4.hasNext()) {
                                    h34 h34Var2 = (h34) it4.next();
                                    Double dC = zr8.c(zr8.f(h34Var2, "time"));
                                    if (dC != null) {
                                        long jDoubleValue = (long) dC.doubleValue();
                                        Double dC2 = zr8.c(zr8.f(h34Var2, "duration"));
                                        ?? ValueOf = dC2 != null ? Long.valueOf((long) dC2.doubleValue()) : num3;
                                        ya yaVar3 = (ya) z00Var.b(zr8.i(zr8.f(zr8.f(h34Var2, "element"), "singer")));
                                        List listA = zr8.a(zr8.f(h34Var2, "syllabus"));
                                        if (listA.isEmpty()) {
                                            String strI3 = zr8.i(zr8.f(h34Var2, "text"));
                                            ?? string = strI3 != null ? rp8.D0(strI3).toString() : num3;
                                            String str7 = string == null ? str4 : string;
                                            if (str7.length() > 0) {
                                                arrayList.add(new k05(str7, jDoubleValue, 0L, (ArrayList) null, yaVar3, 44));
                                            }
                                        } else {
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj2 : listA) {
                                                h13 h13Var = z00Var;
                                                String str8 = str4;
                                                if (!tt3.o0(zr8.b(zr8.f((h34) obj2, "isBackground")), Boolean.TRUE)) {
                                                    arrayList2.add(obj2);
                                                }
                                                str4 = str8;
                                                z00Var = h13Var;
                                            }
                                            h13 h13Var2 = z00Var;
                                            String str9 = str4;
                                            k05 k05VarL = kz7.L(arrayList2, yaVar3, false);
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj3 : listA) {
                                                Iterator it5 = it4;
                                                if (tt3.o0(zr8.b(zr8.f((h34) obj3, "isBackground")), Boolean.TRUE)) {
                                                    arrayList3.add(obj3);
                                                }
                                                it4 = it5;
                                            }
                                            Iterator it6 = it4;
                                            k05 k05VarL2 = kz7.L(arrayList3, yaVar3, true);
                                            if (k05VarL == null) {
                                                if (k05VarL2 == null && (strI = zr8.i(zr8.f(h34Var2, "text"))) != null) {
                                                    k05VarL = new k05(rp8.D0(strI).toString(), jDoubleValue, ValueOf != 0 ? ValueOf.longValue() + jDoubleValue : -1L, (ArrayList) null, yaVar3, 40);
                                                    arrayList.add(k05VarL);
                                                }
                                                if (k05VarL2 != null) {
                                                    arrayList.add(k05VarL2);
                                                }
                                                it4 = it6;
                                                str4 = str9;
                                                z00Var = h13Var2;
                                            } else {
                                                arrayList.add(k05VarL);
                                                if (k05VarL2 != null) {
                                                }
                                                it4 = it6;
                                                str4 = str9;
                                                z00Var = h13Var2;
                                            }
                                        }
                                    }
                                }
                                ?? b15Var = arrayList.isEmpty() ? num3 : new b15(zz4.f(arrayList));
                                if (b15Var != 0) {
                                    String strI4 = zr8.i(zr8.f(zr8.f(r0, "metadata"), "title"));
                                    ht0Var = new ht0(fe8.s0, b15Var, strI4, null, null, strI4 != null, false, null, 192);
                                }
                            }
                            if (ht0Var != null) {
                                List listY = r55.Y(ht0Var);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj4 : listY) {
                                    if (!((ht0) obj4).b.c()) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                if (!arrayList4.isEmpty()) {
                                    return new ae8(arrayList4);
                                }
                            }
                            return be8Var2;
                        }
                    }
                    num = num3;
                    be8Var2 = be8Var;
                    String strK2 = zr8.k(strN, g76Var, g76Var2, g76Var3, new g76("album", num));
                    ya4 ya4Var2 = this.a;
                    n25Var.h0 = yc8Var2;
                    n25Var.i0 = it;
                    n25Var.j0 = str3;
                    n25Var.m0 = 1;
                    n25 n25Var22 = n25Var;
                    objJ = ya4.J(ya4Var2, strK2, null, 15000L, n25Var22, 114);
                    if (objJ == jm1Var) {
                    }
                }
                objValueOf = num3;
                g76 g76Var32 = new g76("duration", objValueOf);
                r10 = yc8Var2.c;
                if (r10 != 0) {
                }
                num = num3;
                be8Var2 = be8Var;
                String strK22 = zr8.k(strN, g76Var, g76Var2, g76Var32, new g76("album", num));
                ya4 ya4Var22 = this.a;
                n25Var.h0 = yc8Var2;
                n25Var.i0 = it;
                n25Var.j0 = str3;
                n25Var.m0 = 1;
                n25 n25Var222 = n25Var;
                objJ = ya4.J(ya4Var22, strK22, null, 15000L, n25Var222, 114);
                if (objJ == jm1Var) {
                }
            }
        }
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return fe8.s0;
    }
}
