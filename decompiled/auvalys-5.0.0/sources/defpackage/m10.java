package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m10 {
    public int A;
    public int B;
    public final xd5 a;
    public final ka4 b;
    public final Set c;
    public final Map d;
    public final id2 e;
    public final i f;
    public final y g;
    public final long h;
    public long o;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap i = new HashMap();
    public final HashSet j = new HashSet();
    public final HashSet k = new HashSet();
    public final HashMap l = new HashMap();
    public final ArrayList m = new ArrayList();
    public long n = 1;
    public rj5 p = rj5.X;

    public m10(xd5 xd5Var, ka4 ka4Var, Set set, Map map, id2 id2Var, i iVar, y yVar) {
        this.a = xd5Var;
        this.b = ka4Var;
        this.c = set;
        this.d = map;
        this.e = id2Var;
        this.f = iVar;
        this.g = yVar;
        this.h = id2Var.a;
    }

    public final void a(long j) {
        this.o += j;
        this.f.l(this.p, Float.valueOf(c()));
    }

    public final void b(xb8 xb8Var, xb8 xb8Var2, pj5 pj5Var, boolean z) {
        Long l = xb8Var2.k;
        if (pj5Var.a != null && xb8Var.k == null && l != null) {
            this.r++;
        } else if (z && xb8Var.l == null && xb8Var2.l != null && l == null) {
            this.s++;
        }
    }

    public final float c() {
        float f = this.o;
        long j = this.n;
        if (j < 1) {
            j = 1;
        }
        return v62.A(f / j, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fk1 fk1Var) {
        a10 a10Var;
        LinkedHashMap linkedHashMap;
        Map map;
        if (fk1Var instanceof a10) {
            a10Var = (a10) fk1Var;
            int i = a10Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a10Var.l0 = i - Integer.MIN_VALUE;
            } else {
                a10Var = new a10(this, fk1Var);
            }
        }
        Object objP = a10Var.j0;
        int i2 = a10Var.l0;
        ka4 ka4Var = this.b;
        Map map2 = this.d;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objP);
            if (!map2.isEmpty()) {
                a10Var.l0 = 1;
                objP = ka4Var.p(a10Var);
                if (objP != jm1Var) {
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            linkedHashMap = a10Var.i0;
            map = a10Var.h0;
            x32.R(objP);
            this.B = linkedHashMap.size() - map.size();
            return dj9Var;
        }
        x32.R(objP);
        Map map3 = (Map) objP;
        if (map3 != null) {
            linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.putAll(map3);
            if (!linkedHashMap.equals(map3)) {
                a10Var.h0 = map3;
                a10Var.i0 = linkedHashMap;
                a10Var.l0 = 2;
                ka4Var.a(linkedHashMap, a10Var);
                if (dj9Var != jm1Var) {
                    map = map3;
                    this.B = linkedHashMap.size() - map.size();
                }
                return jm1Var;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0194 -> B:78:0x0198). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0197 -> B:78:0x0198). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(xi2 xi2Var, fk1 fk1Var) throws IOException {
        b10 b10Var;
        boolean z;
        Iterator it;
        Long l;
        g76 g76Var;
        ef6 ef6Var;
        if (fk1Var instanceof b10) {
            b10Var = (b10) fk1Var;
            int i = b10Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                b10Var.m0 = i - Integer.MIN_VALUE;
            } else {
                b10Var = new b10(this, fk1Var);
            }
        }
        Object obj = b10Var.k0;
        int i2 = b10Var.m0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            this.p = rj5.i0;
            z = xi2Var.a > 0 && (l = xi2Var.b) != null && l.longValue() < 3600;
            xd5 xd5Var = this.a;
            Set setF = xd5Var.f("event");
            it = ((setF.contains("songId") && setF.contains("timestamp") && setF.contains("playTime")) ? new ee9(xd5Var.D(500, "event", "\"songId\", \"timestamp\", \"playTime\"", null), new w10((byte) 6)) : ke2.a).iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = b10Var.j0;
            List<cz5> list = b10Var.i0;
            it = b10Var.h0;
            x32.R(obj);
            byte b = 1;
            a(list.size());
            if (it.hasNext()) {
                list = (List) it.next();
                zl1 zl1Var = b10Var.Y;
                zl1Var.getClass();
                y12.T(zl1Var);
                ArrayList arrayList = new ArrayList();
                for (cz5 cz5Var : list) {
                    String str = cz5Var.a;
                    String str2 = (String) this.i.get(str);
                    String str3 = str2 == null ? this.k.contains(str) ? str : null : str2;
                    if (str3 == null) {
                        ef6Var = null;
                    } else {
                        Set set = qj5.a;
                        Long lI = qj5.i(cz5Var.b);
                        if (lI == null || lI.longValue() > this.h + 86400000) {
                            g76Var = null;
                            if (g76Var == null) {
                                ef6Var = new ef6(0L, ((Number) g76Var.X).longValue(), ((Number) g76Var.Y).longValue(), str3);
                            }
                        } else {
                            long j = cz5Var.c;
                            if (z) {
                                j *= 1000;
                            }
                            if (j >= 30000) {
                                if (j > 21600000) {
                                    j = 21600000;
                                }
                                g76Var = new g76(lI, Long.valueOf(j));
                            }
                            if (g76Var == null) {
                            }
                        }
                    }
                    if (ef6Var != null) {
                        arrayList.add(ef6Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ef6 ef6Var2 = (ef6) obj2;
                    if (hashSet.add(ef6Var2.b + "@" + ef6Var2.c)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    b = 1;
                } else {
                    b = 1;
                    d9 d9Var = new d9(this, arrayList2, ek1Var, b);
                    b10Var.h0 = it;
                    b10Var.i0 = list;
                    b10Var.j0 = z;
                    b10Var.m0 = 1;
                    Object objD = this.b.D(d9Var, b10Var);
                    jm1 jm1Var = jm1.X;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                }
                a(list.size());
                if (it.hasNext()) {
                    return dj9.a;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f1 -> B:48:0x0109). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0106 -> B:48:0x0109). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fk1 fk1Var) throws IOException {
        c10 c10Var;
        Iterator it;
        if (fk1Var instanceof c10) {
            c10Var = (c10) fk1Var;
            int i = c10Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10Var.l0 = i - Integer.MIN_VALUE;
            } else {
                c10Var = new c10(this, fk1Var);
            }
        }
        Object obj = c10Var.j0;
        int i2 = c10Var.l0;
        byte b = 1;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            this.p = rj5.j0;
            xd5 xd5Var = this.a;
            Set setF = xd5Var.f("lyrics");
            it = ((setF.contains("id") && setF.contains("lyrics")) ? new ee9(xd5Var.D(100, "lyrics", xd5Var.I(new String[]{"id", "lyrics", "provider"}, "lyrics"), "length(\"lyrics\") BETWEEN 1 AND 400000"), new w10((byte) 3)) : ke2.a).iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List<dz5> list = c10Var.i0;
            it = c10Var.h0;
            x32.R(obj);
            a(list.size());
            if (it.hasNext()) {
                list = (List) it.next();
                zl1 zl1Var = c10Var.Y;
                zl1Var.getClass();
                y12.T(zl1Var);
                ArrayList arrayList = new ArrayList();
                for (dz5 dz5Var : list) {
                    String str = (String) this.i.get(dz5Var.a);
                    if (str == null) {
                        str = dz5Var.a;
                        if (this.j.contains(str)) {
                            str = null;
                        }
                    }
                    g76 g76Var = str != null ? new g76(str, dz5Var) : null;
                    if (g76Var != null) {
                        arrayList.add(g76Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (hashSet.add((String) ((g76) obj2).X)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sv svVar = new sv(this, arrayList2, ek1Var, b);
                    c10Var.h0 = it;
                    c10Var.i0 = list;
                    c10Var.l0 = 1;
                    Object objD = this.b.D(svVar, c10Var);
                    jm1 jm1Var = jm1.X;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                }
                a(list.size());
                if (it.hasNext()) {
                    return dj9.a;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0463, code lost:
    
        r5.h0 = null;
        r5.i0 = r12;
        r5.j0 = r15;
        r5.k0 = r8;
        r5.l0 = r7;
        r5.m0 = r2;
        r5.n0 = r13;
        r5.o0 = null;
        r5.p0 = r10;
        r5.q0 = r6;
        r5.r0 = r1;
        r5.s0 = r11;
        r5.t0 = r0;
        r5.u0 = r14;
        r5.v0 = r9;
        r3 = r52;
        r5.w0 = r3;
        r5.x0 = r4;
        r25 = r1;
        r5.y0 = r3;
        r5.z0 = r3;
        r5.C0 = 3;
        r3 = r23;
        r23 = r2;
        r2 = r3.L(r3, r5);
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x04a1, code lost:
    
        if (r2 != r1) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x04a6, code lost:
    
        r18 = r10;
        r10 = r4;
        r4 = r25;
        r25 = r18;
        r22 = r11;
        r18 = r14;
        r11 = r52;
        r14 = r9;
        r9 = r3;
        r24 = r0;
        r0 = r2;
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v28, types: [ez5, java.lang.Object, java.lang.String, java.util.Collection, java.util.HashMap, java.util.Iterator, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0510 -> B:133:0x040b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x054f -> B:158:0x055e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x05fd -> B:173:0x0602). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, fk1 fk1Var) throws IOException {
        d10 d10Var;
        List list2;
        Object objJ;
        d10 d10Var2;
        Iterator it;
        HashMap map;
        HashMap map2;
        HashSet hashSet;
        ge2 ge2Var;
        long j;
        String str;
        id2 id2Var;
        HashSet hashSet2;
        HashMap map3;
        HashMap map4;
        List list3;
        ka4 ka4Var;
        ez5 ez5Var;
        HashMap map5;
        oj5 oj5VarC;
        id2 id2Var2;
        jm1 jm1Var;
        HashMap map6;
        ge2 ge2Var2;
        HashMap map7;
        HashMap map8;
        Iterator it2;
        List list4;
        d10 d10Var3;
        HashMap map9;
        List list5;
        HashMap map10;
        Iterator it3;
        Collection arrayList;
        Iterator it4;
        String str2;
        String str3;
        jm1 jm1Var2;
        ge2<bz5> ge2Var3;
        id2 id2Var3;
        HashMap map11;
        HashSet hashSet3;
        HashMap map12;
        jm1 jm1Var3;
        ka4 ka4Var2;
        String str4;
        HashMap map13;
        String str5;
        HashMap map14;
        String str6;
        ArrayList arrayList2;
        Object bz5Var;
        String str7;
        m10 m10Var = this;
        id2 id2Var4 = m10Var.e;
        String str8 = (String) id2Var4.d;
        if (fk1Var instanceof d10) {
            d10Var = (d10) fk1Var;
            int i = d10Var.C0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d10Var.C0 = i - Integer.MIN_VALUE;
            } else {
                d10Var = new d10(m10Var, fk1Var);
            }
        }
        Object obj = d10Var.A0;
        int i2 = d10Var.C0;
        long j2 = m10Var.h;
        ge2 ge2Var4 = ge2.X;
        ka4 ka4Var3 = m10Var.b;
        String str9 = null;
        jm1 jm1Var4 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            m10Var.p = rj5.Z;
            list2 = list;
            d10Var.h0 = list2;
            d10Var.C0 = 1;
            objJ = ka4Var3.j(d10Var);
            if (objJ == jm1Var4) {
                return jm1Var4;
            }
        } else if (i2 == 1) {
            list2 = d10Var.h0;
            x32.R(obj);
            objJ = obj;
        } else if (i2 == 2) {
            str4 = d10Var.o0;
            ?? r3 = d10Var.n0;
            it = d10Var.l0;
            map12 = d10Var.k0;
            hashSet3 = d10Var.j0;
            map11 = d10Var.i0;
            x32.R(obj);
            id2Var3 = id2Var4;
            str = str8;
            j = j2;
            ge2Var = ge2Var4;
            ge2Var3 = r3;
            ka4Var2 = ka4Var3;
            jm1Var3 = jm1Var4;
            hashSet3.add(str4);
            m10Var.q++;
            d10Var2 = d10Var;
            hashSet = hashSet3;
            map4 = map11;
            id2Var2 = id2Var3;
            map6 = map12;
            jm1Var = jm1Var3;
            ka4Var3 = ka4Var2;
            m10Var.a(ge2Var3.size());
            jm1Var4 = jm1Var;
            map2 = map6;
            map = map4;
            id2Var4 = id2Var2;
            str8 = str;
            j2 = j;
            ge2Var4 = ge2Var;
            str9 = null;
            if (it.hasNext()) {
            }
        } else if (i2 == 3) {
            Collection collection = d10Var.z0;
            String str10 = d10Var.y0;
            Iterator it5 = d10Var.x0;
            Collection collection2 = d10Var.w0;
            ?? r7 = d10Var.v0;
            List list6 = d10Var.u0;
            String str11 = d10Var.t0;
            Iterator it6 = (Iterator) d10Var.s0;
            HashMap map15 = d10Var.r0;
            List list7 = d10Var.q0;
            String str12 = d10Var.p0;
            ?? r0 = d10Var.n0;
            ez5 ez5Var2 = d10Var.m0;
            Iterator it7 = d10Var.l0;
            HashMap map16 = d10Var.k0;
            HashSet hashSet4 = d10Var.j0;
            HashMap map17 = d10Var.i0;
            x32.R(obj);
            List list8 = list6;
            id2Var = id2Var4;
            jm1 jm1Var5 = jm1Var4;
            map8 = map16;
            String str13 = str10;
            ka4Var = ka4Var3;
            Collection collection3 = collection2;
            list4 = list7;
            d10Var3 = d10Var;
            String str14 = str11;
            hashSet2 = hashSet4;
            Collection collection4 = collection;
            ge2Var = ge2Var4;
            HashMap map18 = r7;
            it2 = it7;
            map7 = map17;
            Object obj2 = obj;
            ge2Var2 = r0;
            str = str8;
            Iterator it8 = it5;
            HashMap map19 = map15;
            ez5 ez5Var3 = ez5Var2;
            j = j2;
            List list9 = (List) obj2;
            map8.put(str13, list9);
            jm1 jm1Var6 = jm1Var5;
            map9 = map18;
            list5 = list8;
            Collection collection5 = collection4;
            ez5Var = ez5Var3;
            collection5.add(list9);
            map10 = map19;
            it3 = it8;
            arrayList = collection3;
            it4 = it6;
            str2 = str14;
            str3 = str12;
            jm1Var2 = jm1Var6;
            while (it3.hasNext()) {
            }
            HashMap map20 = map10;
            ez5 ez5Var4 = ez5Var;
            jm1 jm1Var7 = jm1Var2;
            map9.put(str2, (List) arrayList);
            if (list5.isEmpty()) {
            }
        } else {
            if (i2 != 4) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str15 = d10Var.t0;
            oj5 oj5Var = (oj5) d10Var.s0;
            List list10 = d10Var.q0;
            ?? r15 = d10Var.n0;
            Iterator it9 = d10Var.l0;
            map6 = d10Var.k0;
            HashSet hashSet5 = d10Var.j0;
            HashMap map21 = d10Var.i0;
            x32.R(obj);
            id2Var2 = id2Var4;
            str = str8;
            j = j2;
            ge2Var = ge2Var4;
            ge2 ge2Var5 = r15;
            hashSet2 = hashSet5;
            d10 d10Var4 = d10Var;
            Iterator it10 = it9;
            List list11 = list10;
            jm1Var = jm1Var4;
            Set set = qj5.a;
            String strK = qj5.k(((mj5) oj5Var).a);
            Object arrayList3 = map21.get(strK);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                map21.put(strK, arrayList3);
            }
            ((Collection) arrayList3).add(str15);
            map6.put(str15, list11);
            int i3 = m10Var.q;
            m10Var.q = i3 + 1;
            tt3.q0(i3);
            map4 = map21;
            it = it10;
            hashSet = hashSet2;
            d10Var2 = d10Var4;
            ge2Var3 = ge2Var5;
            m10Var.a(ge2Var3.size());
            jm1Var4 = jm1Var;
            map2 = map6;
            map = map4;
            id2Var4 = id2Var2;
            str8 = str;
            j2 = j;
            ge2Var4 = ge2Var;
            str9 = null;
            if (it.hasNext()) {
                ez5Var = (ez5) it.next();
                zl1 zl1Var = d10Var2.Y;
                zl1Var.getClass();
                y12.T(zl1Var);
                String str16 = ez5Var.a;
                String str17 = ez5Var.b;
                Iterator it11 = it;
                xd5 xd5Var = m10Var.a;
                Set setF = xd5Var.f("playlist_song_map");
                ka4 ka4Var4 = ka4Var3;
                if (setF.contains("playlistId") && setF.contains("songId")) {
                    map13 = map2;
                    String str18 = setF.contains("position") ? "\"position\", rowid" : "rowid";
                    str5 = str17;
                    String str19 = setF.contains("setVideoId") ? "\"setVideoId\"" : "NULL AS \"setVideoId\"";
                    map14 = map;
                    ?? arrayList4 = new ArrayList();
                    str = str8;
                    j = j2;
                    int i4 = 0;
                    while (true) {
                        ij ijVar = (ij) xd5Var.Y;
                        xd5 xd5Var2 = xd5Var;
                        ge2Var = ge2Var4;
                        StringBuilder sbO = um2.o("SELECT \"songId\", ", str19, " FROM \"playlist_song_map\" WHERE \"playlistId\" = ? ORDER BY ", str18, " LIMIT 500 OFFSET ");
                        sbO.append(i4);
                        ArrayList arrayListA = ijVar.a(sbO.toString(), r55.Y(str16));
                        int size = arrayListA.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj3 = arrayListA.get(i5);
                            i5++;
                            Map map22 = (Map) obj3;
                            String strL = st3.L("songId", map22);
                            if (strL != null) {
                                if (rp8.e0(strL)) {
                                    str6 = str19;
                                    str7 = str9;
                                } else {
                                    str6 = str19;
                                    str7 = strL;
                                }
                                if (str7 != null) {
                                    String strL2 = st3.L("setVideoId", map22);
                                    if (strL2 == null || rp8.e0(strL2)) {
                                        arrayList2 = arrayListA;
                                        strL2 = str9;
                                    } else {
                                        arrayList2 = arrayListA;
                                    }
                                    bz5Var = new bz5(str7, strL2);
                                }
                                if (bz5Var == null) {
                                    arrayList4.add(bz5Var);
                                }
                                str19 = str6;
                                arrayListA = arrayList2;
                            } else {
                                str6 = str19;
                            }
                            arrayList2 = arrayListA;
                            bz5Var = str9;
                            if (bz5Var == null) {
                            }
                            str19 = str6;
                            arrayListA = arrayList2;
                        }
                        String str20 = str19;
                        if (arrayListA.size() < 500) {
                            break;
                        }
                        i4 += 500;
                        xd5Var = xd5Var2;
                        ge2Var4 = ge2Var;
                        str19 = str20;
                    }
                    ge2Var3 = arrayList4;
                } else {
                    map13 = map2;
                    str5 = str17;
                    map14 = map;
                    str = str8;
                    j = j2;
                    ge2Var = ge2Var4;
                    ge2Var3 = ge2Var;
                }
                ArrayList arrayList5 = new ArrayList();
                for (bz5 bz5Var2 : ge2Var3) {
                    String str21 = bz5Var2.a;
                    String str22 = (String) m10Var.i.get(str21);
                    if (str22 != null) {
                        str21 = str22;
                    } else if (!m10Var.k.contains(str21)) {
                        str21 = str9;
                    }
                    Object g76Var = str21 != null ? new g76(str21, bz5Var2.b) : str9;
                    if (g76Var != null) {
                        arrayList5.add(g76Var);
                    }
                }
                String str23 = ez5Var.c;
                if (str23 == null) {
                    it10 = it11;
                    HashSet hashSet6 = hashSet;
                    id2Var = id2Var4;
                    jm1 jm1Var8 = jm1Var4;
                    ka4Var = ka4Var4;
                    HashMap map23 = map13;
                    map4 = map14;
                    String str24 = rp8.e0(str5) ? str : str5;
                    ArrayList arrayList6 = new ArrayList(j81.r0(arrayList5, 10));
                    int size2 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj4 = arrayList5.get(i6);
                        i6++;
                        arrayList6.add((String) ((g76) obj4).X);
                    }
                    HashMap map24 = new HashMap();
                    Iterator qr2Var = new qr2(qj5.b(str24));
                    HashMap map25 = map23;
                    List list12 = arrayList6;
                    if (!qr2Var.hasNext()) {
                        String str25 = (String) qr2Var.next();
                        list5 = (List) map4.get(qj5.k(str25));
                        if (list5 == null) {
                            list5 = ge2Var;
                        }
                        String str26 = str24;
                        jm1Var2 = jm1Var8;
                        it2 = it10;
                        d10Var3 = d10Var2;
                        ge2Var2 = ge2Var3;
                        hashSet2 = hashSet6;
                        str3 = str26;
                        map7 = map4;
                        map9 = map24;
                        arrayList = new ArrayList(j81.r0(list5, 10));
                        str2 = str25;
                        it4 = qr2Var;
                        map8 = map25;
                        list4 = list12;
                        it3 = list5.iterator();
                        map10 = map9;
                        while (it3.hasNext()) {
                            ka4 ka4Var5 = ka4Var;
                            String str27 = (String) it3.next();
                            List list13 = (List) map8.get(str27);
                            if (list13 == null) {
                                break;
                            }
                            HashMap map26 = map10;
                            ka4Var = ka4Var5;
                            String str28 = str3;
                            Iterator it12 = it3;
                            String str29 = str2;
                            jm1 jm1Var9 = jm1Var2;
                            Collection collection6 = arrayList;
                            Iterator it13 = it4;
                            collection6.add(list13);
                            map10 = map26;
                            it3 = it12;
                            arrayList = collection6;
                            it4 = it13;
                            str2 = str29;
                            str3 = str28;
                            jm1Var2 = jm1Var9;
                        }
                        HashMap map202 = map10;
                        ez5 ez5Var42 = ez5Var;
                        jm1 jm1Var72 = jm1Var2;
                        map9.put(str2, (List) arrayList);
                        if (list5.isEmpty()) {
                            ge2 ge2Var6 = ge2Var2;
                            it10 = it2;
                            str24 = str3;
                            ge2Var3 = ge2Var6;
                            list12 = list4;
                            map25 = map8;
                            qr2Var = it4;
                            map4 = map7;
                            hashSet6 = hashSet2;
                            ez5Var = ez5Var42;
                            map24 = map202;
                            d10Var2 = d10Var3;
                            jm1Var8 = jm1Var72;
                            if (!qr2Var.hasNext()) {
                                HashMap map27 = map24;
                                jm1Var72 = jm1Var8;
                                HashSet hashSet7 = hashSet6;
                                ge2Var5 = ge2Var3;
                                d10Var4 = d10Var2;
                                hashSet2 = hashSet7;
                                map5 = map27;
                                map3 = map25;
                                list3 = list12;
                                Set set2 = qj5.a;
                                z00 z00Var = new z00(map5, (byte) 0);
                                str24.getClass();
                                list3.getClass();
                                oj5VarC = qj5.c(str24, list3, qj5.b(str24), z00Var);
                                if (oj5VarC.equals(nj5.a)) {
                                }
                            }
                        } else {
                            list3 = list4;
                            map3 = map8;
                            map4 = map7;
                            ge2Var5 = ge2Var2;
                            ez5Var = ez5Var42;
                            map5 = map202;
                            it10 = it2;
                            str24 = str3;
                            d10Var4 = d10Var3;
                            Set set22 = qj5.a;
                            z00 z00Var2 = new z00(map5, (byte) 0);
                            str24.getClass();
                            list3.getClass();
                            oj5VarC = qj5.c(str24, list3, qj5.b(str24), z00Var2);
                            if (oj5VarC.equals(nj5.a)) {
                                m10Var = this;
                                ka4Var3 = ka4Var;
                                map6 = map3;
                                it = it10;
                                hashSet = hashSet2;
                                id2Var2 = id2Var;
                                jm1Var = jm1Var72;
                                d10Var2 = d10Var4;
                                ge2Var3 = ge2Var5;
                                m10Var.a(ge2Var3.size());
                                jm1Var4 = jm1Var;
                                map2 = map6;
                                map = map4;
                                id2Var4 = id2Var2;
                                str8 = str;
                                j2 = j;
                                ge2Var4 = ge2Var;
                                str9 = null;
                                if (it.hasNext()) {
                                }
                            } else {
                                if (!(oj5VarC instanceof mj5)) {
                                    k91.d();
                                    return null;
                                }
                                id2 id2Var5 = id2Var;
                                String str30 = (String) ((de) id2Var5.c).a();
                                Long l = ez5Var.d;
                                long jLongValue = l != null ? l.longValue() : j;
                                String str31 = ((mj5) oj5VarC).a;
                                String strL3 = qj5.l(ez5Var.i);
                                Long l2 = ez5Var.e;
                                id2Var2 = id2Var5;
                                ka4 ka4Var6 = ka4Var;
                                List list14 = list3;
                                m10Var = this;
                                e10 e10Var = new e10(m10Var, new fk6(str30, str31, null, strL3, null, true, false, jLongValue, l2 != null ? l2.longValue() : jLongValue, "auralys", null, 1108), list14, str30, jLongValue, null, (byte) 1);
                                d10Var4.h0 = null;
                                d10Var4.i0 = map4;
                                d10Var4.j0 = hashSet2;
                                d10Var4.k0 = map3;
                                d10Var4.l0 = it10;
                                d10Var4.m0 = null;
                                d10Var4.n0 = ge2Var5;
                                d10Var4.o0 = null;
                                d10Var4.p0 = null;
                                d10Var4.q0 = list14;
                                d10Var4.r0 = null;
                                d10Var4.s0 = oj5VarC;
                                d10Var4.t0 = str30;
                                d10Var4.u0 = null;
                                d10Var4.v0 = null;
                                d10Var4.w0 = null;
                                d10Var4.x0 = null;
                                d10Var4.y0 = null;
                                d10Var4.z0 = null;
                                d10Var4.C0 = 4;
                                ka4Var3 = ka4Var6;
                                jm1Var = jm1Var72;
                                if (ka4Var3.D(e10Var, d10Var4) == jm1Var) {
                                    return jm1Var;
                                }
                                list11 = list14;
                                str15 = str30;
                                map21 = map4;
                                map6 = map3;
                                oj5Var = oj5VarC;
                                Set set3 = qj5.a;
                                String strK2 = qj5.k(((mj5) oj5Var).a);
                                Object arrayList32 = map21.get(strK2);
                                if (arrayList32 == null) {
                                }
                                ((Collection) arrayList32).add(str15);
                                map6.put(str15, list11);
                                int i32 = m10Var.q;
                                m10Var.q = i32 + 1;
                                tt3.q0(i32);
                                map4 = map21;
                                it = it10;
                                hashSet = hashSet2;
                                d10Var2 = d10Var4;
                                ge2Var3 = ge2Var5;
                                m10Var.a(ge2Var3.size());
                                jm1Var4 = jm1Var;
                                map2 = map6;
                                map = map4;
                                id2Var4 = id2Var2;
                                str8 = str;
                                j2 = j;
                                ge2Var4 = ge2Var;
                                str9 = null;
                                if (it.hasNext()) {
                                    return dj9.a;
                                }
                            }
                        }
                    }
                } else if (hashSet.contains(str23)) {
                    id2 id2Var6 = id2Var4;
                    it = it11;
                    map4 = map14;
                    id2Var2 = id2Var6;
                    map6 = map13;
                    jm1Var = jm1Var4;
                    ka4Var3 = ka4Var4;
                    m10Var.a(ge2Var3.size());
                    jm1Var4 = jm1Var;
                    map2 = map6;
                    map = map4;
                    id2Var4 = id2Var2;
                    str8 = str;
                    j2 = j;
                    ge2Var4 = ge2Var;
                    str9 = null;
                    if (it.hasNext()) {
                    }
                } else {
                    Long l3 = ez5Var.g;
                    long jLongValue2 = (l3 == null && (l3 = ez5Var.d) == null) ? j : l3.longValue();
                    String str32 = rp8.e0(str5) ? str : str5;
                    Set set4 = qj5.a;
                    String strL4 = qj5.l(ez5Var.i);
                    boolean z = ez5Var.f;
                    Long l4 = ez5Var.e;
                    fk6 fk6Var = new fk6(str23, str32, null, strL4, str23, z, false, jLongValue2, l4 != null ? l4.longValue() : jLongValue2, null, ez5Var.h, 580);
                    HashSet hashSet8 = hashSet;
                    id2Var3 = id2Var4;
                    HashMap map28 = map13;
                    HashMap map29 = map14;
                    e10 e10Var2 = new e10(m10Var, fk6Var, arrayList5, str23, jLongValue2, null, (byte) 0);
                    ?? r2 = str9;
                    d10Var2.h0 = r2;
                    d10Var2.i0 = map29;
                    d10Var2.j0 = hashSet8;
                    d10Var2.k0 = map28;
                    d10Var2.l0 = it11;
                    d10Var2.m0 = r2;
                    d10Var2.n0 = ge2Var3;
                    d10Var2.o0 = str23;
                    d10Var2.p0 = r2;
                    d10Var2.q0 = r2;
                    d10Var2.r0 = r2;
                    d10Var2.s0 = r2;
                    d10Var2.t0 = r2;
                    d10Var2.u0 = r2;
                    d10Var2.v0 = r2;
                    d10Var2.w0 = r2;
                    d10Var2.x0 = r2;
                    d10Var2.y0 = r2;
                    d10Var2.z0 = r2;
                    d10Var2.C0 = 2;
                    ka4Var2 = ka4Var4;
                    jm1Var3 = jm1Var4;
                    if (ka4Var2.D(e10Var2, d10Var2) == jm1Var3) {
                        return jm1Var3;
                    }
                    str4 = str23;
                    map11 = map29;
                    hashSet3 = hashSet8;
                    it = it11;
                    map12 = map28;
                    d10Var = d10Var2;
                    hashSet3.add(str4);
                    m10Var.q++;
                    d10Var2 = d10Var;
                    hashSet = hashSet3;
                    map4 = map11;
                    id2Var2 = id2Var3;
                    map6 = map12;
                    jm1Var = jm1Var3;
                    ka4Var3 = ka4Var2;
                    m10Var.a(ge2Var3.size());
                    jm1Var4 = jm1Var;
                    map2 = map6;
                    map = map4;
                    id2Var4 = id2Var2;
                    str8 = str;
                    j2 = j;
                    ge2Var4 = ge2Var;
                    str9 = null;
                    if (it.hasNext()) {
                    }
                }
            }
        }
        HashMap map30 = new HashMap();
        HashSet hashSet9 = new HashSet();
        for (fk6 fk6Var2 : (List) objJ) {
            String str33 = fk6Var2.a;
            List list15 = list2;
            if (!zp8.N(str33, "auto:", false) && !zp8.N(str33, "stats:", false)) {
                Set set5 = qj5.a;
                String strK3 = qj5.k(fk6Var2.b);
                Object obj5 = map30.get(strK3);
                if (obj5 == null) {
                    ArrayList arrayList7 = new ArrayList();
                    map30.put(strK3, arrayList7);
                    obj5 = arrayList7;
                }
                ((Collection) obj5).add(str33);
            }
            hashSet9.add(rp8.m0(str33, "VL"));
            String str34 = fk6Var2.e;
            if (str34 != null) {
                hashSet9.add(rp8.m0(str34, "VL"));
            }
            list2 = list15;
        }
        List list16 = list2;
        HashMap map31 = new HashMap();
        d10Var2 = d10Var;
        it = list16.iterator();
        map = map30;
        map2 = map31;
        hashSet = hashSet9;
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028e  */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Map map, fk1 fk1Var) throws IOException {
        g10 g10Var;
        Iterator it;
        Map map2;
        Map map3;
        g10 g10Var2;
        int i;
        he2 he2Var;
        he2 he2Var2;
        Map map4;
        g10 g10Var3;
        Iterator it2;
        ArrayList arrayList;
        Iterator it3;
        m10 m10Var = this;
        if (fk1Var instanceof g10) {
            g10Var = (g10) fk1Var;
            int i2 = g10Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g10Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                g10Var = new g10(m10Var, fk1Var);
            }
        }
        Object obj = g10Var.m0;
        int i3 = g10Var.o0;
        List listI0 = ge2.X;
        byte b = 0;
        xd5 xd5Var = m10Var.a;
        ka4 ka4Var = m10Var.b;
        int i4 = 500;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            rj5 rj5Var = rj5.h0;
            m10Var.p = rj5Var;
            m10Var.f.l(rj5Var, new Float(m10Var.c()));
            Collection collectionValues = map.values();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collectionValues) {
                zy5 zy5Var = (zy5) obj2;
                if (zy5Var.d != null && !zy5Var.e && !rp8.e0(zy5Var.b)) {
                    arrayList2.add(obj2);
                }
            }
            it = i81.C0(arrayList2, 500).iterator();
            map2 = map;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it3 = g10Var.l0;
                    x32.R(obj);
                    while (it3.hasNext()) {
                        h10 h10Var = new h10(m10Var, (List) it3.next(), null, (byte) 1);
                        g10Var.h0 = null;
                        g10Var.i0 = null;
                        g10Var.j0 = null;
                        g10Var.k0 = null;
                        g10Var.l0 = it3;
                        g10Var.o0 = 3;
                        if (ka4Var.D(h10Var, g10Var) == jm1Var) {
                            return jm1Var;
                        }
                    }
                    return dj9.a;
                }
                Iterator it4 = g10Var.k0;
                ?? r4 = g10Var.j0;
                Map map5 = g10Var.h0;
                x32.R(obj);
                g10Var3 = g10Var;
                it2 = it4;
                he2Var2 = r4;
                map4 = map5;
                while (it2.hasNext()) {
                    List list = (List) it2.next();
                    zl1 zl1Var = g10Var3.Y;
                    zl1Var.getClass();
                    y12.T(zl1Var);
                    f10 f10Var = new f10(this, list, he2Var2, map4, (ek1) null);
                    g10Var3.h0 = map4;
                    g10Var3.i0 = null;
                    g10Var3.j0 = he2Var2;
                    g10Var3.k0 = it2;
                    g10Var3.l0 = null;
                    g10Var3.o0 = 2;
                    if (ka4Var.D(f10Var, g10Var3) == jm1Var) {
                        break;
                    }
                }
                m10Var = this;
                if (xd5Var.f("podcast").contains("bookmarkedAt")) {
                    listI0 = nx7.i0(nx7.d0(xd5Var.D(500, "podcast", xd5Var.I(new String[]{"id", "title", "author", "thumbnailUrl", "channelId", "bookmarkedAt"}, "podcast"), "\"bookmarkedAt\" IS NOT NULL"), new w10((byte) 5)));
                }
                Set set = qj5.a;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listI0) {
                    fz5 fz5Var = (fz5) obj3;
                    fz5Var.getClass();
                    if (zp8.N(fz5Var.a, "MPSP", false) && !rp8.e0(fz5Var.b) && fz5Var.f != null) {
                        arrayList3.add(obj3);
                    }
                }
                it3 = i81.C0(arrayList3, 500).iterator();
                g10Var = g10Var3;
                while (it3.hasNext()) {
                }
                return dj9.a;
            }
            it = g10Var.i0;
            Map map6 = g10Var.h0;
            x32.R(obj);
            map2 = map6;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            zl1 zl1Var2 = g10Var.Y;
            zl1Var2.getClass();
            y12.T(zl1Var2);
            h10 h10Var2 = new h10(m10Var, list2, ek1Var, b);
            g10Var.h0 = map2;
            g10Var.i0 = it;
            g10Var.j0 = null;
            g10Var.o0 = 1;
            if (ka4Var.D(h10Var2, g10Var) == jm1Var) {
                break;
            }
        }
        String strH = xd5Var.H();
        List listI02 = strH == null ? listI0 : nx7.i0(nx7.d0(xd5Var.D(500, "album", xd5Var.I(new String[]{"id", "title", "playlistId", "year", "thumbnailUrl", "songCount", "bookmarkedAt", "likedDate", "isUploaded", "isLocal"}, "album"), strH), new w10((byte) 2)));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listI02) {
            yy5 yy5Var = (yy5) obj4;
            if (!yy5Var.i && !rp8.e0(yy5Var.b) && yy5Var.g != null) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj5 = arrayList4.get(i5);
            i5++;
            arrayList5.add(((yy5) obj5).a);
        }
        Set setF = xd5Var.f("album_artist_map");
        if (setF.contains("albumId") && setF.contains("artistId") && !arrayList5.isEmpty()) {
            String str = setF.contains("order") ? "\"albumId\", \"order\", rowid" : "\"albumId\", rowid";
            ?? linkedHashMap = new LinkedHashMap();
            ArrayList arrayListC0 = i81.C0(i81.s1(i81.w1(arrayList5)), 500);
            int size2 = arrayListC0.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj6 = arrayListC0.get(i6);
                i6++;
                List list3 = (List) obj6;
                Map map7 = map2;
                g10 g10Var4 = g10Var;
                ArrayList arrayList6 = arrayListC0;
                ArrayList arrayListA = ((ij) xd5Var.Y).a(um2.k("SELECT \"albumId\", \"artistId\" FROM \"album_artist_map\" WHERE \"albumId\" IN (", xd5.t(list3.size()), ") ORDER BY ", str), list3);
                int size3 = arrayListA.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj7 = arrayListA.get(i7);
                    i7++;
                    Map map8 = (Map) obj7;
                    String strL = st3.L("albumId", map8);
                    if (strL != null) {
                        String strL2 = st3.L("artistId", map8);
                        if (strL2 == null) {
                            arrayList = arrayListA;
                            arrayListA = arrayList;
                        } else {
                            if (rp8.e0(strL2)) {
                                strL2 = null;
                            }
                            if (strL2 != null) {
                                Object obj8 = linkedHashMap.get(strL);
                                if (obj8 == null) {
                                    arrayList = arrayListA;
                                    ArrayList arrayList7 = new ArrayList();
                                    linkedHashMap.put(strL, arrayList7);
                                    obj8 = arrayList7;
                                } else {
                                    arrayList = arrayListA;
                                }
                                ((Collection) obj8).add(strL2);
                            }
                            arrayListA = arrayList;
                        }
                    }
                }
                i4 = 500;
                arrayListC0 = arrayList6;
                map2 = map7;
                g10Var = g10Var4;
            }
            map3 = map2;
            g10Var2 = g10Var;
            i = i4;
            he2Var = linkedHashMap;
        } else {
            map3 = map2;
            g10Var2 = g10Var;
            i = 500;
            he2Var = he2.X;
        }
        Iterator it5 = i81.C0(arrayList4, i).iterator();
        he2Var2 = he2Var;
        map4 = map3;
        g10Var3 = g10Var2;
        it2 = it5;
        while (it2.hasNext()) {
        }
        m10Var = this;
        if (xd5Var.f("podcast").contains("bookmarkedAt")) {
        }
        Set set2 = qj5.a;
        ArrayList arrayList32 = new ArrayList();
        while (r2.hasNext()) {
        }
        it3 = i81.C0(arrayList32, 500).iterator();
        g10Var = g10Var3;
        while (it3.hasNext()) {
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0393, code lost:
    
        if (r32 != null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0395, code lost:
    
        r4.h0 = r0;
        r4.i0 = r22;
        r4.j0 = r24;
        r4.k0 = null;
        r4.l0 = r13;
        r4.m0 = r9;
        r4.n0 = r14;
        r4.o0 = r3;
        r4.r0 = 1;
        r7 = r23;
        r1 = r7.d(r4);
        r8 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03b9, code lost:
    
        if (r1 != r8) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03bd, code lost:
    
        r5 = r9;
        r15 = r22;
        r9 = r0;
        r0 = r1;
        r1 = r4;
        r4 = r14;
        r14 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0472 -> B:175:0x0478). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x047d -> B:177:0x0485). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Map map, Set set, HashSet hashSet, fk1 fk1Var) throws IOException {
        j10 j10Var;
        HashSet hashSet2;
        Iterator it;
        j10 j10Var2;
        Map map2;
        Map map3;
        Set set2;
        jm1 jm1Var;
        xd5 xd5Var;
        Set set3;
        Set set4;
        Map map4;
        List<hz5> list;
        ka4 ka4Var;
        j10 j10Var3;
        Map map5;
        Map map6;
        ArrayList arrayList;
        Iterator it2;
        ArrayList arrayList2;
        String string;
        jm1 jm1Var2;
        Long lValueOf;
        if (fk1Var instanceof j10) {
            j10Var = (j10) fk1Var;
            int i = j10Var.r0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j10Var.r0 = i - Integer.MIN_VALUE;
            } else {
                j10Var = new j10(this, fk1Var);
            }
        }
        Object obj = j10Var.p0;
        int i2 = j10Var.r0;
        ka4 ka4Var2 = this.b;
        xd5 xd5Var2 = this.a;
        byte b = 1;
        jm1 jm1Var3 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            this.p = rj5.Y;
            Set setF = xd5Var2.f("song");
            gx7 ee9Var = !setF.contains("id") ? ke2.a : new ee9(xd5Var2.D(500, "song", xd5Var2.I(new String[]{"id", "title", "duration", "thumbnailUrl", "albumId", "albumName", "explicit", "liked", "likedDate", "inLibrary", "dateDownload", "isDownloaded", "isLocal", "lyricsOffset", "romanizeLyrics", "isUploaded", "isVideo", "isEpisode"}, "song"), null), new x10(b, setF.contains("liked")));
            hashSet2 = hashSet;
            it = ee9Var.iterator();
            j10Var2 = j10Var;
            map2 = null;
            map3 = map;
            set2 = set;
            if (!it.hasNext()) {
            }
        } else if (i2 == 1) {
            map6 = (Map) j10Var.o0;
            ArrayList arrayList3 = j10Var.n0;
            List list2 = j10Var.m0;
            it = j10Var.l0;
            set4 = j10Var.j0;
            set3 = j10Var.i0;
            Map map7 = j10Var.h0;
            x32.R(obj);
            ka4Var = ka4Var2;
            xd5Var = xd5Var2;
            jm1Var = jm1Var3;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : (Iterable) obj) {
                Set set5 = qj5.a;
                String strE = qj5.e(((xb8) obj2).b);
                Object obj3 = linkedHashMap.get(strE);
                if (obj3 == null) {
                    ArrayList arrayList4 = new ArrayList();
                    linkedHashMap.put(strE, arrayList4);
                    obj3 = arrayList4;
                }
                ((List) obj3).add(obj2);
            }
            j10Var3 = j10Var;
            arrayList = arrayList3;
            map5 = map7;
            list = list2;
            map4 = linkedHashMap;
            it2 = arrayList.iterator();
            it2.getClass();
            while (it2.hasNext()) {
            }
            if (arrayList.isEmpty()) {
            }
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list3 = j10Var.m0;
            Iterator it3 = j10Var.l0;
            map2 = j10Var.k0;
            Set set6 = j10Var.j0;
            Set set7 = j10Var.i0;
            Map map8 = j10Var.h0;
            x32.R(obj);
            list = list3;
            ka4Var = ka4Var2;
            xd5Var = xd5Var2;
            jm1Var = jm1Var3;
            j10Var3 = j10Var;
            Object obj4 = null;
            HashSet hashSet3 = set6;
            j10 j10Var4 = j10Var3;
            Iterator it4 = it3;
            j10Var2 = j10Var4;
            map3 = map8;
            HashSet hashSet4 = hashSet3;
            a(list.size());
            jm1Var3 = jm1Var;
            hashSet2 = hashSet4;
            set2 = set7;
            xd5Var2 = xd5Var;
            it = it4;
            ka4Var2 = ka4Var;
            if (!it.hasNext()) {
                list = (List) it.next();
                zl1 zl1Var = j10Var2.Y;
                zl1Var.getClass();
                y12.T(zl1Var);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (hz5 hz5Var : list) {
                    int i3 = hz5Var.m;
                    boolean z = hz5Var.n;
                    Map map9 = map2;
                    String str = hz5Var.a;
                    if (i3 == 0 && z) {
                        jm1Var2 = jm1Var3;
                    } else {
                        jm1Var2 = jm1Var3;
                        this.l.put(str, new g76(new Integer(i3), Boolean.valueOf(z)));
                    }
                    if (hz5Var.l) {
                        this.j.add(str);
                    } else if (hz5Var.k) {
                        arrayList6.add(hz5Var);
                    }
                    Set set8 = qj5.a;
                    gj5 gj5Var = gj5.X;
                    Set set9 = this.c;
                    boolean z2 = set9.contains(gj5Var) && set2.contains(str);
                    boolean zContains = hashSet2.contains(str);
                    Long l = hz5Var.j;
                    Set set10 = set2;
                    boolean zContains2 = set9.contains(gj5.Y);
                    ka4 ka4Var3 = ka4Var2;
                    long jLongValue = this.h;
                    if (zContains2 && hz5Var.h) {
                        Long l2 = hz5Var.i;
                        lValueOf = Long.valueOf(l2 != null ? l2.longValue() : l != null ? l.longValue() : jLongValue);
                    } else {
                        lValueOf = null;
                    }
                    HashSet hashSet5 = hashSet2;
                    Long lD = set9.contains(gj5.Z) ? l : null;
                    if (lValueOf != null) {
                        lD = qj5.d(lD, Long.valueOf(l != null ? l.longValue() : lValueOf.longValue()));
                    }
                    if (z2) {
                        if (l != null) {
                            jLongValue = l.longValue();
                        }
                        lD = qj5.d(lD, Long.valueOf(jLongValue));
                    }
                    boolean z3 = lValueOf != null || lD != null || z2 || zContains;
                    pj5 pj5Var = new pj5(lValueOf, lD, z3);
                    if (z3) {
                        arrayList5.add(new g76(hz5Var, pj5Var));
                    }
                    map2 = map9;
                    jm1Var3 = jm1Var2;
                    set2 = set10;
                    ka4Var2 = ka4Var3;
                    hashSet2 = hashSet5;
                }
                Set set11 = set2;
                HashSet hashSet6 = hashSet2;
                Map map10 = map2;
                ka4 ka4Var4 = ka4Var2;
                jm1 jm1Var4 = jm1Var3;
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList5.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj5 = arrayList5.get(i4);
                    i4++;
                    if (!((hz5) ((g76) obj5).X).l) {
                        arrayList7.add(obj5);
                    }
                }
                ArrayList arrayList8 = new ArrayList(j81.r0(arrayList7, 10));
                int size2 = arrayList7.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj6 = arrayList7.get(i5);
                    i5++;
                    arrayList8.add(((hz5) ((g76) obj6).X).a);
                }
                ArrayList arrayList9 = new ArrayList(j81.r0(arrayList6, 10));
                int size3 = arrayList6.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj7 = arrayList6.get(i6);
                    i6++;
                    arrayList9.add(((hz5) obj7).a);
                }
                List listS1 = i81.s1(i81.w1(i81.b1(arrayList8, arrayList9)));
                Set setF2 = xd5Var2.f("song_artist_map");
                if (setF2.contains("songId") && setF2.contains("artistId") && !listS1.isEmpty()) {
                    String str2 = setF2.contains("position") ? "\"songId\", \"position\", rowid" : "\"songId\", rowid";
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    ArrayList arrayListC0 = i81.C0(i81.s1(i81.w1(listS1)), 500);
                    int size4 = arrayListC0.size();
                    int i7 = 0;
                    while (i7 < size4) {
                        Object obj8 = arrayListC0.get(i7);
                        int i8 = i7 + 1;
                        List list4 = (List) obj8;
                        ArrayList arrayList10 = arrayListC0;
                        xd5 xd5Var3 = xd5Var2;
                        int i9 = size4;
                        ArrayList arrayListA = ((ij) xd5Var2.Y).a(um2.k("SELECT \"songId\", \"artistId\" FROM \"song_artist_map\" WHERE \"songId\" IN (", xd5.t(list4.size()), ") ORDER BY ", str2), list4);
                        int size5 = arrayListA.size();
                        int i10 = 0;
                        while (i10 < size5) {
                            Object obj9 = arrayListA.get(i10);
                            i10++;
                            Map map11 = (Map) obj9;
                            String strL = st3.L("songId", map11);
                            if (strL != null) {
                                String strL2 = st3.L("artistId", map11);
                                if (strL2 == null || (string = rp8.D0(strL2).toString()) == null) {
                                    arrayList2 = arrayListA;
                                    arrayListA = arrayList2;
                                } else {
                                    if (string.length() <= 0) {
                                        string = null;
                                    }
                                    if (string != null) {
                                        Object obj10 = linkedHashMap2.get(strL);
                                        if (obj10 == null) {
                                            arrayList2 = arrayListA;
                                            ArrayList arrayList11 = new ArrayList();
                                            linkedHashMap2.put(strL, arrayList11);
                                            obj10 = arrayList11;
                                        } else {
                                            arrayList2 = arrayListA;
                                        }
                                        List list5 = (List) obj10;
                                        if (!list5.contains(string)) {
                                            list5.add(string);
                                        }
                                    }
                                    arrayListA = arrayList2;
                                }
                            }
                        }
                        arrayListC0 = arrayList10;
                        size4 = i9;
                        i7 = i8;
                        xd5Var2 = xd5Var3;
                    }
                    xd5Var = xd5Var2;
                    map6 = linkedHashMap2;
                } else {
                    xd5Var = xd5Var2;
                    map6 = he2.X;
                }
                Iterator it5 = arrayList6.iterator();
                it5.getClass();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    next.getClass();
                    hz5 hz5Var2 = (hz5) next;
                    Set set12 = qj5.a;
                    List list6 = (List) map6.get(hz5Var2.a);
                    if (list6 == null) {
                        list6 = ge2.X;
                    }
                    this.m.add(qj5.j(hz5Var2, list6, map3, null, null));
                }
                if (!arrayList5.isEmpty()) {
                    int size6 = arrayList5.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size6) {
                            break;
                        }
                        Object obj11 = arrayList5.get(i11);
                        i11++;
                        if (((hz5) ((g76) obj11).X).l) {
                            break;
                        }
                    }
                }
                jm1Var = jm1Var4;
                ka4Var = ka4Var4;
                map4 = map10;
                j10Var3 = j10Var2;
                arrayList = arrayList5;
                set3 = set11;
                set4 = hashSet6;
                map5 = map3;
                it2 = arrayList.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    next2.getClass();
                    hz5 hz5Var3 = (hz5) ((g76) next2).X;
                    if (hz5Var3.l && map4 != null) {
                        Set set13 = qj5.a;
                        String strF = qj5.f(hz5Var3.b, hz5Var3.c, map4);
                        if (strF != null) {
                            this.i.put(hz5Var3.a, strF);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    k10 k10Var = new k10(arrayList, this, map6, map5, null);
                    j10Var3.h0 = map5;
                    j10Var3.i0 = set3;
                    j10Var3.j0 = set4;
                    j10Var3.k0 = map4;
                    j10Var3.l0 = it;
                    j10Var3.m0 = list;
                    obj4 = null;
                    j10Var3.n0 = null;
                    j10Var3.o0 = null;
                    j10Var3.r0 = 2;
                    if (ka4Var.D(k10Var, j10Var3) != jm1Var) {
                        Set set14 = set3;
                        map8 = map5;
                        it3 = it;
                        hashSet3 = set4;
                        set7 = set14;
                        map2 = map4;
                        j10 j10Var42 = j10Var3;
                        Iterator it42 = it3;
                        j10Var2 = j10Var42;
                        map3 = map8;
                        HashSet hashSet42 = hashSet3;
                        a(list.size());
                        jm1Var3 = jm1Var;
                        hashSet2 = hashSet42;
                        set2 = set7;
                        xd5Var2 = xd5Var;
                        it = it42;
                        ka4Var2 = ka4Var;
                        if (!it.hasNext()) {
                            return dj9.a;
                        }
                    }
                    return jm1Var;
                }
                obj4 = null;
                map3 = map5;
                j10Var2 = j10Var3;
                map2 = map4;
                it42 = it;
                hashSet42 = set4;
                set7 = set3;
                a(list.size());
                jm1Var3 = jm1Var;
                hashSet2 = hashSet42;
                set2 = set7;
                xd5Var2 = xd5Var;
                it = it42;
                ka4Var2 = ka4Var;
                if (!it.hasNext()) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x03c1, code lost:
    
        if (g(r1, r4) == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03df, code lost:
    
        if (h(r14, r4) == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03fc, code lost:
    
        if (e(r12, r4) == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0418, code lost:
    
        if (f(r4) == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0496, code lost:
    
        if (r3 == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0526, code lost:
    
        if (r15 == r13) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x053d, code lost:
    
        if (d(r4) != r13) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03c8 A[PHI: r5 r7 r14 r16 r23 r24 r25 r26 r30 r33
      0x03c8: PHI (r5v15 y) = (r5v13 y), (r5v16 y) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r7v30 xi2) = (r7v28 xi2), (r7v31 xi2) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r14v33 java.util.Map) = (r14v28 java.util.Map), (r14v34 java.util.Map) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r16v5 gj5) = (r16v2 gj5), (r16v6 gj5) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r23v4 ka4) = (r23v1 ka4), (r23v5 ka4) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r24v7 i) = (r24v4 i), (r24v8 i) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r25v6 gj5) = (r25v4 gj5), (r25v7 gj5) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r26v6 gj5) = (r26v4 gj5), (r26v7 gj5) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r30v7 gj5) = (r30v5 gj5), (r30v8 gj5) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]
      0x03c8: PHI (r33v8 ij) = (r33v6 ij), (r33v9 ij) binds: [B:131:0x03b1, B:135:0x03c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e6 A[PHI: r5 r12 r16 r23 r24 r25 r30 r33
      0x03e6: PHI (r5v17 y) = (r5v15 y), (r5v18 y) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r12v7 xi2) = (r12v6 xi2), (r12v8 xi2) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r16v8 gj5) = (r16v5 gj5), (r16v9 gj5) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r23v8 ka4) = (r23v4 ka4), (r23v9 ka4) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r24v10 i) = (r24v7 i), (r24v11 i) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r25v9 gj5) = (r25v6 gj5), (r25v10 gj5) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r30v10 gj5) = (r30v7 gj5), (r30v11 gj5) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]
      0x03e6: PHI (r33v11 ij) = (r33v8 ij), (r33v12 ij) binds: [B:137:0x03cf, B:141:0x03e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x041f A[PHI: r5 r16 r23 r24 r25 r33
      0x041f: PHI (r5v21 y) = (r5v19 y), (r5v22 y) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]
      0x041f: PHI (r16v14 gj5) = (r16v11 gj5), (r16v15 gj5) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]
      0x041f: PHI (r23v14 ka4) = (r23v11 ka4), (r23v15 ka4) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]
      0x041f: PHI (r24v16 i) = (r24v13 i), (r24v17 i) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]
      0x041f: PHI (r25v15 gj5) = (r25v12 gj5), (r25v16 gj5) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]
      0x041f: PHI (r33v17 ij) = (r33v14 ij), (r33v18 ij) binds: [B:150:0x0409, B:154:0x041c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, java.util.Map, xi2] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, java.util.Map, xi2] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r40v0, types: [m10] */
    /* JADX WARN: Type inference failed for: r6v20, types: [he2] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x059a -> B:207:0x059f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fk1 fk1Var) throws IOException {
        l10 l10Var;
        gj5 gj5Var;
        ka4 ka4Var;
        i iVar;
        HashMap map;
        gj5 gj5Var2;
        gj5 gj5Var3;
        String str;
        String string;
        List list;
        gj5 gj5Var4;
        xi2 xi2VarJ;
        ij ijVar;
        y yVar;
        gj5 gj5Var5;
        long j;
        Map map2;
        List list2;
        Iterable iterable;
        Iterator it;
        gj5 gj5Var6;
        gj5 gj5Var7;
        gj5 gj5Var8;
        xi2 xi2Var;
        gj5 gj5Var9;
        gj5 gj5Var10;
        ?? r1;
        Object obj;
        gj5 gj5Var11;
        ka4 ka4Var2;
        v13 v13Var;
        ?? arrayList;
        Object objD;
        gj5 gj5Var12;
        ?? r10;
        ek1 ek1Var;
        Object objD2;
        Object obj2;
        ArrayList arrayList2;
        HashMap map3;
        Iterator it2;
        l10 l10Var2;
        HashMap map4;
        Iterator it3;
        Object obj3;
        HashMap map5;
        xd5 xd5Var = this.a;
        ij ijVar2 = (ij) xd5Var.Y;
        if (fk1Var instanceof l10) {
            l10Var = (l10) fk1Var;
            int i = l10Var.p0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l10Var.p0 = i - Integer.MIN_VALUE;
            } else {
                l10Var = new l10(this, fk1Var);
            }
        }
        Object obj4 = l10Var.n0;
        int i2 = l10Var.p0;
        gj5 gj5Var13 = gj5.l0;
        gj5 gj5Var14 = gj5.k0;
        gj5 gj5Var15 = gj5.i0;
        gj5 gj5Var16 = gj5.j0;
        gj5 gj5Var17 = gj5.h0;
        gj5 gj5Var18 = gj5.X;
        jm1 jm1Var = jm1.X;
        ArrayList arrayList3 = this.m;
        dj9 dj9Var = dj9.a;
        ka4 ka4Var3 = this.b;
        List listI0 = ge2.X;
        i iVar2 = this.f;
        y yVar2 = this.g;
        Set set = this.c;
        switch (i2) {
            case 0:
                x32.R(obj4);
                gj5Var = gj5Var13;
                iVar2.l(rj5.X, new Float(0.0f));
                ka4Var = ka4Var3;
                String str2 = "id";
                if (xd5Var.f("artist").contains("id")) {
                    String strI = xd5Var.I(new String[]{"id", "name", "thumbnailUrl", "bookmarkedAt", "isLocal", "isPodcastChannel"}, "artist");
                    iVar = iVar2;
                    map = new HashMap();
                    gj5Var2 = gj5Var14;
                    gj5Var3 = gj5Var15;
                    kx7 kx7VarH = m52.H((v13) xd5Var.D(500, "artist", strI, null).b);
                    while (kx7VarH.hasNext()) {
                        for (Map map6 : (List) kx7VarH.next()) {
                            String strL = st3.L(str2, map6);
                            if (strL == null || (string = rp8.D0(strL).toString()) == null) {
                                str = str2;
                            } else {
                                String str3 = string.length() > 0 ? string : null;
                                if (str3 != null) {
                                    String strL2 = st3.L("name", map6);
                                    if (strL2 == null) {
                                        strL2 = "";
                                    }
                                    String string2 = rp8.D0(strL2).toString();
                                    String strL3 = st3.L("thumbnailUrl", map6);
                                    Set set2 = qj5.a;
                                    str = str2;
                                    map.put(str3, new zy5(str3, string2, strL3, qj5.i(st3.y("bookmarkedAt", map6)), st3.k(map6, "isLocal", false), st3.k(map6, "isPodcastChannel", false)));
                                }
                            }
                            str2 = str;
                        }
                    }
                } else {
                    iVar = iVar2;
                    map = he2.X;
                    gj5Var2 = gj5Var14;
                    gj5Var3 = gj5Var15;
                }
                if (set.contains(gj5Var18)) {
                    List listF = xd5Var.F();
                    Set set3 = qj5.a;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = listF.iterator();
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        ez5 ez5Var = (ez5) next;
                        ez5Var.getClass();
                        String str4 = ez5Var.c;
                        if (str4 == null) {
                            it = it4;
                        } else {
                            it = it4;
                            if (!qj5.a.contains(str4) && (ez5Var.g != null || ez5Var.f)) {
                            }
                            it4 = it;
                        }
                        arrayList4.add(next);
                        it4 = it;
                    }
                    list = arrayList4;
                } else {
                    list = listI0;
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : list) {
                    if (((ez5) obj5).c == null) {
                        arrayList5.add(obj5);
                    }
                }
                ArrayList arrayList6 = new ArrayList(j81.r0(arrayList5, 10));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj6 = arrayList5.get(i3);
                    i3++;
                    arrayList6.add(((ez5) obj6).a);
                    arrayList5 = arrayList5;
                }
                Set setE = xd5Var.E(arrayList6);
                ArrayList arrayList7 = new ArrayList();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    Iterator it6 = it5;
                    if (((ez5) next2).c != null) {
                        arrayList7.add(next2);
                    }
                    it5 = it6;
                }
                gj5Var4 = gj5Var18;
                ArrayList arrayList8 = new ArrayList(j81.r0(arrayList7, 10));
                int size2 = arrayList7.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj7 = arrayList7.get(i4);
                    i4++;
                    arrayList8.add(((ez5) obj7).a);
                    arrayList7 = arrayList7;
                }
                HashSet hashSet = new HashSet(xd5Var.E(arrayList8));
                xi2VarJ = set.contains(gj5Var17) ? xd5Var.j() : xi2.c;
                long j2 = xi2VarJ.a;
                if (j2 > 0) {
                    gj5Var5 = gj5Var17;
                    j = j2;
                    if (xd5Var.f("event").contains("songId")) {
                        ArrayList arrayListA = ijVar2.a("SELECT DISTINCT \"songId\" FROM \"event\"", ge2.X);
                        HashSet hashSet2 = new HashSet();
                        ijVar = ijVar2;
                        int size3 = arrayListA.size();
                        yVar = yVar2;
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj8 = arrayListA.get(i5);
                            i5++;
                            int i6 = size3;
                            String strL4 = st3.L("songId", (Map) obj8);
                            if (strL4 != null) {
                                hashSet2.add(strL4);
                            }
                            size3 = i6;
                        }
                        iterable = hashSet2;
                    } else {
                        iterable = le2.X;
                        ijVar = ijVar2;
                        yVar = yVar2;
                    }
                    n81.v0(hashSet, iterable);
                } else {
                    ijVar = ijVar2;
                    yVar = yVar2;
                    gj5Var5 = gj5Var17;
                    j = j2;
                }
                long jH = xd5Var.h("song", null);
                long jH2 = !xd5Var.f("playlist_song_map").isEmpty() ? xd5Var.h("playlist_song_map", null) : 0L;
                long jH3 = !xd5Var.f("lyrics").isEmpty() ? xd5Var.h("lyrics", null) : 0L;
                if (list.isEmpty()) {
                    jH2 = 0;
                }
                this.n = jH + jH2 + j + (set.contains(gj5Var16) ? jH3 : 0L) + 1;
                l10Var.h0 = map;
                l10Var.i0 = list;
                l10Var.j0 = xi2VarJ;
                l10Var.p0 = 1;
                if (i(map, setE, hashSet, l10Var) != jm1Var) {
                    List list3 = list;
                    map2 = map;
                    list2 = list3;
                    gj5Var6 = gj5.Y;
                    if (set.contains(gj5Var6)) {
                        yVar2 = yVar;
                    } else {
                        yVar2 = yVar;
                        yVar2.b(gj5Var6);
                    }
                    gj5Var7 = gj5.Z;
                    if (set.contains(gj5Var7)) {
                        yVar2.b(gj5Var7);
                    }
                    gj5Var8 = gj5Var4;
                    if (set.contains(gj5Var8)) {
                        xi2Var = xi2VarJ;
                        gj5Var9 = gj5Var3;
                        if (set.contains(gj5Var9)) {
                            gj5Var10 = gj5Var5;
                            if (set.contains(gj5Var10)) {
                                r1 = 0;
                                if (set.contains(gj5Var16)) {
                                    gj5Var11 = gj5Var2;
                                    if (set.contains(gj5Var11)) {
                                        ka4Var2 = ka4Var;
                                        v13Var = iVar;
                                        gj5Var12 = gj5Var;
                                        if (set.contains(gj5Var12)) {
                                            r10 = 0;
                                            l10Var.h0 = r10;
                                            l10Var.i0 = r10;
                                            l10Var.j0 = r10;
                                            l10Var.p0 = 8;
                                            break;
                                        } else {
                                            l10Var.h0 = null;
                                            l10Var.i0 = null;
                                            l10Var.j0 = null;
                                            l10Var.p0 = 7;
                                            rj5 rj5Var = rj5.l0;
                                            this.p = rj5Var;
                                            v13Var.l(rj5Var, new Float(c()));
                                            if (xd5Var.f("recognition_history").contains("title")) {
                                                ek1Var = null;
                                                listI0 = nx7.i0(nx7.d0(xd5Var.D(500, "recognition_history", xd5Var.I(new String[]{"title", "artist", "album", "coverArtUrl", "coverArtHqUrl", "genre", "releaseDate", "label", "shazamUrl", "appleMusicUrl", "spotifyUrl", "isrc", "youtubeVideoId", "recognizedAt"}, "recognition_history"), null), new w10((byte) 4)));
                                            } else {
                                                ek1Var = null;
                                            }
                                            List list4 = listI0;
                                            if (!list4.isEmpty() && (objD2 = ka4Var2.D(new f10((m10) this, list4, ek1Var), l10Var)) == jm1Var) {
                                                obj2 = objD2;
                                                break;
                                            } else {
                                                obj2 = dj9Var;
                                                break;
                                            }
                                        }
                                    } else {
                                        l10Var.h0 = null;
                                        l10Var.i0 = null;
                                        l10Var.j0 = null;
                                        l10Var.p0 = 6;
                                        rj5 rj5Var2 = rj5.k0;
                                        this.p = rj5Var2;
                                        v13Var = iVar;
                                        v13Var.l(rj5Var2, new Float(c()));
                                        if (xd5Var.f("search_history").contains("query")) {
                                            ArrayList arrayListA2 = ijVar.a("SELECT \"query\" FROM \"search_history\" ORDER BY rowid DESC LIMIT 5000", ge2.X);
                                            arrayList = new ArrayList();
                                            int size4 = arrayListA2.size();
                                            int i7 = 0;
                                            while (i7 < size4) {
                                                Object obj9 = arrayListA2.get(i7);
                                                i7++;
                                                String strL5 = st3.L("query", (Map) obj9);
                                                if (strL5 != null) {
                                                    arrayList.add(strL5);
                                                }
                                            }
                                        } else {
                                            arrayList = listI0;
                                        }
                                        if (arrayList.isEmpty()) {
                                            objD = dj9Var;
                                            ka4Var2 = ka4Var;
                                            break;
                                        } else {
                                            ka4Var2 = ka4Var;
                                            objD = ka4Var2.D(new i10(this, arrayList, null), l10Var);
                                            if (objD != jm1Var) {
                                                objD = dj9Var;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    l10Var.h0 = r1;
                                    l10Var.i0 = r1;
                                    l10Var.j0 = r1;
                                    l10Var.p0 = 5;
                                    break;
                                }
                            } else {
                                obj = null;
                                l10Var.h0 = null;
                                l10Var.i0 = null;
                                l10Var.j0 = null;
                                l10Var.p0 = 4;
                                break;
                            }
                        } else {
                            l10Var.h0 = null;
                            l10Var.i0 = null;
                            l10Var.j0 = xi2Var;
                            l10Var.p0 = 3;
                            break;
                        }
                    } else {
                        l10Var.h0 = map2;
                        l10Var.i0 = null;
                        l10Var.j0 = xi2VarJ;
                        l10Var.p0 = 2;
                        break;
                    }
                }
                return jm1Var;
            case 1:
                xi2 xi2Var2 = l10Var.j0;
                List list5 = (List) l10Var.i0;
                map2 = l10Var.h0;
                x32.R(obj4);
                iVar = iVar2;
                list2 = list5;
                ijVar = ijVar2;
                yVar = yVar2;
                gj5Var = gj5Var13;
                gj5Var2 = gj5Var14;
                gj5Var3 = gj5Var15;
                gj5Var5 = gj5Var17;
                gj5Var4 = gj5Var18;
                xi2VarJ = xi2Var2;
                ka4Var = ka4Var3;
                gj5Var6 = gj5.Y;
                if (set.contains(gj5Var6)) {
                }
                gj5Var7 = gj5.Z;
                if (set.contains(gj5Var7)) {
                }
                gj5Var8 = gj5Var4;
                if (set.contains(gj5Var8)) {
                }
                return jm1Var;
            case 2:
                xi2 xi2Var3 = l10Var.j0;
                map2 = l10Var.h0;
                x32.R(obj4);
                iVar = iVar2;
                ijVar = ijVar2;
                gj5Var = gj5Var13;
                gj5Var2 = gj5Var14;
                gj5Var3 = gj5Var15;
                gj5Var5 = gj5Var17;
                gj5Var8 = gj5Var18;
                xi2VarJ = xi2Var3;
                ka4Var = ka4Var3;
                yVar2.b(gj5Var8);
                xi2Var = xi2VarJ;
                gj5Var9 = gj5Var3;
                if (set.contains(gj5Var9)) {
                }
                return jm1Var;
            case 3:
                xi2Var = l10Var.j0;
                x32.R(obj4);
                iVar = iVar2;
                ijVar = ijVar2;
                ka4Var = ka4Var3;
                gj5Var = gj5Var13;
                gj5Var2 = gj5Var14;
                gj5Var9 = gj5Var15;
                gj5Var5 = gj5Var17;
                yVar2.b(gj5Var9);
                gj5Var10 = gj5Var5;
                if (set.contains(gj5Var10)) {
                }
                break;
            case 4:
                x32.R(obj4);
                iVar = iVar2;
                ijVar = ijVar2;
                ka4Var = ka4Var3;
                gj5Var = gj5Var13;
                gj5Var2 = gj5Var14;
                gj5Var10 = gj5Var17;
                obj = null;
                yVar2.b(gj5Var10);
                r1 = obj;
                if (set.contains(gj5Var16)) {
                }
                return jm1Var;
            case 5:
                x32.R(obj4);
                iVar = iVar2;
                ijVar = ijVar2;
                ka4Var = ka4Var3;
                gj5Var = gj5Var13;
                gj5Var2 = gj5Var14;
                yVar2.b(gj5Var16);
                gj5Var11 = gj5Var2;
                if (set.contains(gj5Var11)) {
                }
                break;
            case 6:
                x32.R(obj4);
                gj5Var = gj5Var13;
                ka4Var2 = ka4Var3;
                v13Var = iVar2;
                gj5Var11 = gj5Var14;
                yVar2.b(gj5Var11);
                gj5Var12 = gj5Var;
                if (set.contains(gj5Var12)) {
                }
                break;
            case 7:
                x32.R(obj4);
                v13Var = iVar2;
                gj5Var12 = gj5Var13;
                ka4Var2 = ka4Var3;
                ek1Var = null;
                yVar2.b(gj5Var12);
                r10 = ek1Var;
                l10Var.h0 = r10;
                l10Var.i0 = r10;
                l10Var.j0 = r10;
                l10Var.p0 = 8;
                break;
            case 8:
                x32.R(obj4);
                ka4Var2 = ka4Var3;
                v13Var = iVar2;
                HashMap map7 = new HashMap();
                arrayList2 = arrayList3;
                ArrayList arrayList9 = new ArrayList(j81.r0(arrayList2, 10));
                int size5 = arrayList2.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj10 = arrayList2.get(i8);
                    i8++;
                    arrayList9.add(((xb8) obj10).a);
                }
                Iterator it7 = i81.C0(arrayList9, 500).iterator();
                map3 = map7;
                it2 = it7;
                if (it2.hasNext()) {
                    List list6 = (List) it2.next();
                    l10Var.h0 = null;
                    l10Var.i0 = null;
                    l10Var.j0 = null;
                    l10Var.k0 = map3;
                    l10Var.l0 = it2;
                    l10Var.m0 = map3;
                    l10Var.p0 = 9;
                    Object objS = ka4Var2.S(list6, l10Var);
                    if (objS != jm1Var) {
                        l10Var2 = l10Var;
                        map4 = map3;
                        it3 = it2;
                        obj3 = objS;
                        map5 = map4;
                        map4.putAll((Map) obj3);
                        it2 = it3;
                        map3 = map5;
                        l10Var = l10Var2;
                        if (it2.hasNext()) {
                            ArrayList arrayList10 = new ArrayList();
                            int size6 = arrayList2.size();
                            int i9 = 0;
                            while (i9 < size6) {
                                Object obj11 = arrayList2.get(i9);
                                i9++;
                                if (!i81.D0(rt.i1(new String[]{"QUEUED", "RUNNING", "DONE"}), map3.get(((xb8) obj11).a))) {
                                    arrayList10.add(obj11);
                                }
                            }
                            HashSet hashSet3 = new HashSet();
                            ArrayList arrayList11 = new ArrayList();
                            int size7 = arrayList10.size();
                            int i10 = 0;
                            while (i10 < size7) {
                                Object obj12 = arrayList10.get(i10);
                                i10++;
                                if (hashSet3.add(((xb8) obj12).a)) {
                                    arrayList11.add(obj12);
                                }
                            }
                            v13Var.l(this.p, new Float(1.0f));
                            return new kj5(this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, arrayList11);
                        }
                    }
                    return jm1Var;
                }
            case 9:
                HashMap map8 = l10Var.m0;
                Iterator it8 = l10Var.l0;
                map5 = l10Var.k0;
                x32.R(obj4);
                l10Var2 = l10Var;
                ka4Var2 = ka4Var3;
                v13Var = iVar2;
                map4 = map8;
                it3 = it8;
                obj3 = obj4;
                arrayList2 = arrayList3;
                map4.putAll((Map) obj3);
                it2 = it3;
                map3 = map5;
                l10Var = l10Var2;
                if (it2.hasNext()) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
