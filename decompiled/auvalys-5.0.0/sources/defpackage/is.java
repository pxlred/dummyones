package defpackage;

import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class is {
    public static final gd7 h = new gd7("<script[^>]+src=\"(/assets/[^\"]+\\.js|https://music\\.apple\\.com/assets/[^\"]+\\.js)\"");
    public static final gd7 i = new gd7("eyJh[A-Za-z0-9_-]{10,}\\.[A-Za-z0-9_-]{20,}\\.[A-Za-z0-9_-]{20,}");
    public static final gd7 j = new gd7("/album/(?:[^/?]+/)?([0-9]+)");
    public final fg2 a;
    public final String b;
    public final sy5 c;
    public final sy5 d;
    public final or5 e;
    public volatile long f;
    public volatile String g;

    public is(sy5 sy5Var, fg2 fg2Var) {
        sy5Var.getClass();
        this.a = fg2Var;
        this.b = "us";
        ry5 ry5VarA = sy5Var.a();
        Duration durationOfSeconds = Duration.ofSeconds(6L);
        durationOfSeconds.getClass();
        long millis = durationOfSeconds.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry5VarA.c(millis, timeUnit);
        Duration durationOfSeconds2 = Duration.ofSeconds(10L);
        durationOfSeconds2.getClass();
        ry5VarA.d(durationOfSeconds2.toMillis(), timeUnit);
        Duration durationOfSeconds3 = Duration.ofSeconds(15L);
        durationOfSeconds3.getClass();
        ry5VarA.b(durationOfSeconds3);
        this.c = new sy5(ry5VarA);
        ry5 ry5VarA2 = sy5Var.a();
        Duration durationOfSeconds4 = Duration.ofSeconds(6L);
        durationOfSeconds4.getClass();
        ry5VarA2.c(durationOfSeconds4.toMillis(), timeUnit);
        Duration durationOfSeconds5 = Duration.ofSeconds(15L);
        durationOfSeconds5.getClass();
        ry5VarA2.d(durationOfSeconds5.toMillis(), timeUnit);
        Duration durationOfSeconds6 = Duration.ofSeconds(40L);
        durationOfSeconds6.getClass();
        ry5VarA2.b(durationOfSeconds6);
        this.d = new sy5(ry5VarA2);
        this.e = new or5();
    }

    public static vr b(h34 h34Var) {
        String strX = ym8.x(ym8.f(h34Var, "id"));
        if (strX == null) {
            return null;
        }
        h34 h34VarF = ym8.f(h34Var, "attributes");
        String strX2 = ym8.x(ym8.f(h34VarF, "name"));
        if (strX2 == null) {
            strX2 = "";
        }
        String strX3 = ym8.x(ym8.f(h34VarF, "artistName"));
        String str = strX3 != null ? strX3 : "";
        h34 h34VarF2 = ym8.f(h34VarF, "editorialVideo");
        List listZ = r55.Z("motionDetailSquare", "motionSquareVideo1x1", "motionDetailTall", "motionTallVideo3x4");
        ArrayList arrayList = new ArrayList();
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            String strX4 = ym8.x(ym8.f(h34VarF2, (String) it.next(), "video"));
            if (strX4 == null || !zp8.N(strX4, "https://", false)) {
                strX4 = null;
            }
            if (strX4 != null) {
                arrayList.add(strX4);
            }
        }
        return new vr(strX, strX2, str, arrayList);
    }

    public static Object d(sy5 sy5Var, String str, Map map, long j2, fk1 fk1Var) {
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new bs(str, map, sy5Var, j2, (ek1) null), fk1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fk1 fk1Var) throws Throwable {
        yr yrVar;
        h34 h34VarF;
        if (fk1Var instanceof yr) {
            yrVar = (yr) fk1Var;
            int i2 = yrVar.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yrVar.j0 = i2 - Integer.MIN_VALUE;
            } else {
                yrVar = new yr(this, fk1Var);
            }
        }
        Object objC = yrVar.h0;
        int i3 = yrVar.j0;
        if (i3 == 0) {
            x32.R(objC);
            Map mapSingletonMap = Collections.singletonMap("extend", "editorialVideo");
            mapSingletonMap.getClass();
            yrVar.j0 = 1;
            objC = c("albums/" + str, mapSingletonMap, yrVar);
            Object obj = jm1.X;
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objC);
        }
        h34 h34Var = (h34) objC;
        if (h34Var == null || (h34VarF = ym8.f(h34Var, "data", new Integer(0))) == null) {
            return null;
        }
        return b(h34VarF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:73:0x0177, B:75:0x017b], limit reached: 98 */
    /* JADX WARN: Path cross not found for [B:75:0x017b, B:73:0x0177], limit reached: 98 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v1, types: [yg3] */
    /* JADX WARN: Type inference failed for: r17v0, types: [is] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [zg3] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x013b -> B:92:0x0141). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0155 -> B:71:0x0171). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, Map map, fk1 fk1Var) throws Throwable {
        zr zrVar;
        int i2;
        zr zrVar2;
        int i3;
        String str2;
        Map map2;
        Map map3;
        zr zrVar3;
        String str3;
        int i4;
        String str4;
        int i5;
        Object obj;
        String str5;
        String str6;
        int i6;
        String str7;
        String str8;
        Map map4;
        int i7;
        if (fk1Var instanceof zr) {
            zrVar = (zr) fk1Var;
            int i8 = zrVar.p0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                zrVar.p0 = i8 - Integer.MIN_VALUE;
            } else {
                zrVar = new zr(this, fk1Var);
            }
        }
        Object objD = zrVar.n0;
        jm1 jm1Var = jm1.X;
        int i9 = zrVar.p0;
        int i10 = 1;
        Object obj2 = 0;
        obj2 = 0;
        if (i9 == 0) {
            x32.R(objD);
            i2 = 0;
            zrVar2 = zrVar;
            i3 = 2;
            str2 = str;
            map2 = map;
            if (i2 < i3) {
                zrVar2.h0 = str2;
                zrVar2.i0 = map2;
                zrVar2.j0 = obj2;
                zrVar2.k0 = i3;
                zrVar2.l0 = i2;
                zrVar2.m0 = i2;
                zrVar2.p0 = i10;
                Object objJ = j(zrVar2);
                if (objJ != jm1Var) {
                    map3 = map2;
                    i4 = i2;
                    zrVar3 = zrVar2;
                    str3 = str2;
                    objD = objJ;
                    obj2 = obj2;
                    int i11 = i3;
                    str4 = (String) objD;
                    if (str4 != null) {
                    }
                }
                return jm1Var;
            }
            return obj2;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = zrVar.m0;
            i6 = zrVar.l0;
            i3 = zrVar.k0;
            str7 = zrVar.j0;
            map4 = zrVar.i0;
            str8 = zrVar.h0;
            try {
                x32.R(objD);
                i5 = 1;
                obj = null;
            } catch (js e) {
                e = e;
                zrVar3 = zrVar;
                i5 = 1;
                obj = null;
                map2 = map4;
                str5 = str8;
                i7 = e.X;
                if (i7 == 401) {
                }
                this.g = str7;
                i2 = i6 + 1;
                str2 = str5;
                zrVar2 = zrVar3;
                obj2 = obj;
                i10 = i5;
                if (i2 < i3) {
                }
                return obj2;
            }
            try {
            } catch (js e2) {
                e = e2;
                zrVar3 = zrVar;
                map2 = map4;
                str5 = str8;
                i7 = e.X;
                if (i7 == 401) {
                }
                this.g = str7;
                i2 = i6 + 1;
                str2 = str5;
                zrVar2 = zrVar3;
                obj2 = obj;
                i10 = i5;
                if (i2 < i3) {
                }
                return obj2;
            }
            String str9 = (String) objD;
            ls lsVar = ls.a;
            str9.getClass();
            return ls.b.d(str9);
        }
        i2 = zrVar.m0;
        int i12 = zrVar.l0;
        i3 = zrVar.k0;
        Map map5 = zrVar.i0;
        String str10 = zrVar.h0;
        x32.R(objD);
        zrVar3 = zrVar;
        i4 = i12;
        map3 = map5;
        str3 = str10;
        int i112 = i3;
        str4 = (String) objD;
        if (str4 != null) {
            String strK = um2.k("https://amp-api.music.apple.com/v1/catalog/", this.b, "/", str3);
            ?? yg3Var = new yg3();
            yg3Var.f(obj2, strK);
            yg3 yg3VarF = yg3Var.c().f();
            for (Map.Entry entry : map3.entrySet()) {
                yg3VarF.b((String) entry.getKey(), (String) entry.getValue());
            }
            String str11 = yg3VarF.c().h;
            try {
            } catch (js e3) {
                e = e3;
                i5 = i10;
            }
            sy5 sy5Var = this.c;
            StringBuilder sb = new StringBuilder();
            i5 = i10;
            try {
            } catch (js e4) {
                e = e4;
                obj = obj2;
                str5 = str3;
                str6 = str4;
                i6 = i4;
                str7 = str6;
                i3 = i112;
                map2 = map3;
                i7 = e.X;
                if (i7 == 401) {
                }
                this.g = str7;
                i2 = i6 + 1;
                str2 = str5;
                zrVar2 = zrVar3;
                obj2 = obj;
                i10 = i5;
                if (i2 < i3) {
                }
                return obj2;
            }
            sb.append("Bearer ");
            sb.append(str4);
            try {
            } catch (js e5) {
                e = e5;
                obj = obj2;
            }
            obj = obj2;
            try {
            } catch (js e6) {
                e = e6;
            }
            try {
            } catch (js e7) {
                e = e7;
                str5 = str3;
                str6 = str4;
            }
            Map mapI0 = q65.i0(new g76("Authorization", sb.toString()), new g76("Origin", "https://music.apple.com"), new g76("Referer", "https://music.apple.com/"), new g76("Accept", "application/json"));
            zrVar3.h0 = str3;
            zrVar3.i0 = map3;
            zrVar3.j0 = str4;
            zrVar3.k0 = i112;
            zrVar3.l0 = i4;
            zrVar3.m0 = i2;
            try {
            } catch (js e8) {
                e = e8;
                str5 = str3;
                str6 = str4;
                i6 = i4;
                str7 = str6;
                i3 = i112;
                map2 = map3;
                i7 = e.X;
                if ((i7 == 401 && i7 != 403) || i2 != 0) {
                    if (i7 == 404) {
                        return obj;
                    }
                    throw e;
                }
                this.g = str7;
                i2 = i6 + 1;
                str2 = str5;
                zrVar2 = zrVar3;
                obj2 = obj;
                i10 = i5;
                if (i2 < i3) {
                }
                return obj2;
            }
            zrVar3.p0 = 2;
            str5 = str3;
            str6 = str4;
            try {
            } catch (js e9) {
                e = e9;
                i6 = i4;
                str7 = str6;
                i3 = i112;
                map2 = map3;
                i7 = e.X;
                if (i7 == 401) {
                }
                this.g = str7;
                i2 = i6 + 1;
                str2 = str5;
                zrVar2 = zrVar3;
                obj2 = obj;
                i10 = i5;
                if (i2 < i3) {
                }
                return obj2;
            }
            objD = d(sy5Var, str11, mapI0, 4194304L, zrVar3);
            if (objD != jm1Var) {
                i6 = i4;
                str8 = str5;
                str7 = str6;
                zrVar = zrVar3;
                i3 = i112;
                map4 = map3;
                String str92 = (String) objD;
                ls lsVar2 = ls.a;
                str92.getClass();
                return ls.b.d(str92);
            }
            return jm1Var;
        }
        return obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x010a, code lost:
    
        if (r15 != r8) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kj6 kj6Var, fk1 fk1Var) throws Throwable {
        cs csVar;
        String strA;
        kj6 kj6Var2;
        String str;
        String str2;
        kj6 kj6Var3;
        Object next;
        Iterator it;
        Object next2;
        ns nsVar;
        String str3;
        if (fk1Var instanceof cs) {
            csVar = (cs) fk1Var;
            int i2 = csVar.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csVar.m0 = i2 - Integer.MIN_VALUE;
            } else {
                csVar = new cs(this, fk1Var);
            }
        }
        Object objI = csVar.k0;
        int i3 = csVar.m0;
        Serializable serializable = jm1.X;
        if (i3 == 0) {
            x32.R(objI);
            strA = kj6Var.a();
            if (!rp8.e0(strA)) {
                String str4 = kj6Var.c;
                if (str4 == null || rp8.e0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    String strN = u06.n(strA, " ", str4);
                    csVar.h0 = kj6Var;
                    csVar.i0 = strA;
                    csVar.j0 = str4;
                    csVar.m0 = 1;
                    Serializable serializableH = h(strN, 10, csVar);
                    if (serializableH != serializable) {
                        kj6Var2 = kj6Var;
                        str = str4;
                        objI = serializableH;
                    }
                    return serializable;
                }
                kj6Var2 = kj6Var;
                str2 = strA;
                Map map = j79.a;
                String strJ = um2.j(str2, " ", j79.b(kj6Var2.a));
                csVar.h0 = kj6Var2;
                csVar.i0 = str2;
                csVar.j0 = null;
                csVar.m0 = 2;
                objI = i(strJ, 10, csVar);
                if (objI != serializable) {
                    kj6Var3 = kj6Var2;
                    it = ((List) objI).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    nsVar = (ns) next2;
                    if (nsVar != null) {
                        csVar.h0 = null;
                        csVar.i0 = null;
                        csVar.j0 = null;
                        csVar.m0 = 3;
                        objI = a(str3, csVar);
                    }
                }
                return serializable;
            }
            return ge2.X;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objI);
                vr vrVar = (vr) objI;
                ArrayList arrayList = vrVar != null ? vrVar.d : null;
                if (arrayList != null) {
                    return arrayList;
                }
                return ge2.X;
            }
            str2 = csVar.i0;
            kj6Var3 = csVar.h0;
            x32.R(objI);
            it = ((List) objI).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = it.next();
                    ns nsVar2 = (ns) next2;
                    if (bi1.M(nsVar2.b, kj6Var3.a) && bi1.f(nsVar2.c, str2)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            nsVar = (ns) next2;
            if (nsVar != null && (str3 = nsVar.e) != null) {
                csVar.h0 = null;
                csVar.i0 = null;
                csVar.j0 = null;
                csVar.m0 = 3;
                objI = a(str3, csVar);
            }
            return ge2.X;
        }
        str = csVar.j0;
        strA = csVar.i0;
        kj6Var2 = csVar.h0;
        x32.R(objI);
        Iterator it2 = ((List) objI).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            vr vrVar2 = (vr) next;
            if (bi1.M(vrVar2.b, str) && bi1.f(vrVar2.c, strA)) {
                break;
            }
        }
        vr vrVar3 = (vr) next;
        if (vrVar3 != null) {
            return vrVar3.d;
        }
        str2 = strA;
        Map map2 = j79.a;
        String strJ2 = um2.j(str2, " ", j79.b(kj6Var2.a));
        csVar.h0 = kj6Var2;
        csVar.i0 = str2;
        csVar.j0 = null;
        csVar.m0 = 2;
        objI = i(strJ2, 10, csVar);
        if (objI != serializable) {
        }
        return serializable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x02cb, code lost:
    
        if (r1 == r14) goto L150;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012d A[PHI: r3
      0x012d: PHI (r3v37 java.lang.Long) = (r3v31 java.lang.Long), (r3v38 java.lang.Long) binds: [B:63:0x0144, B:56:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [int] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, fk1 fk1Var) {
        ds dsVar;
        String str2;
        Object next;
        Object next2;
        sb3 sb3Var;
        Object next3;
        sy5 sy5Var;
        boolean z;
        Object next4;
        if (fk1Var instanceof ds) {
            dsVar = (ds) fk1Var;
            int i2 = dsVar.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dsVar.l0 = i2 - Integer.MIN_VALUE;
            } else {
                dsVar = new ds(this, fk1Var);
            }
        }
        ds dsVar2 = dsVar;
        Object objD = dsVar2.j0;
        int i3 = dsVar2.l0;
        sy5 sy5Var2 = this.d;
        char c = ':';
        he2 he2Var = he2.X;
        boolean z2 = false;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objD);
            dsVar2.h0 = str;
            dsVar2.l0 = 1;
            objD = d(sy5Var2, str, he2Var, 2097152L, dsVar2);
            if (objD != jm1Var) {
                str2 = str;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb3Var = dsVar2.i0;
            x32.R(objD);
            String str3 = (String) objD;
            String str4 = sb3Var.a;
            str3.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = rp8.i0(str3).iterator();
            while (it.hasNext()) {
                String string = rp8.D0((String) it.next()).toString();
                if (zp8.N(string, "#EXT-X-MAP:", false)) {
                    String str5 = (String) y32.n(rp8.t0(':', string, string)).get("URI");
                    if (str5 != null) {
                        linkedHashSet.add(str5);
                    }
                } else if (string.length() != 0 && !zp8.N(string, "#", false)) {
                    linkedHashSet.add(string);
                }
            }
            if (linkedHashSet.size() != 1) {
                return null;
            }
            String str6 = (String) i81.I0(linkedHashSet);
            String lowerCase = rp8.w0(str6, '?').toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (zp8.F(lowerCase, ".mp4", false)) {
                return y32.Y(str4, str6);
            }
            return null;
        }
        str2 = dsVar2.h0;
        x32.R(objD);
        String str7 = (String) objD;
        str7.getClass();
        str2.getClass();
        List listI0 = rp8.i0(str7);
        ArrayList arrayList = new ArrayList(j81.r0(listI0, 10));
        Iterator it2 = listI0.iterator();
        while (it2.hasNext()) {
            um2.u((String) it2.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            String str8 = (String) arrayList.get(i4);
            if (zp8.N(str8, "#EXT-X-STREAM-INF:", z2)) {
                HashMap mapN = y32.n(rp8.t0(c, str8, str8));
                Iterator it3 = i81.F0(arrayList, i4 + 1).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it3.next();
                    String str9 = (String) next4;
                    if (str9.length() > 0 && !zp8.N(str9, "#", z2)) {
                        break;
                    }
                }
                String str10 = (String) next4;
                if (str10 == null) {
                    sy5Var = sy5Var2;
                    z = z2;
                } else {
                    String str11 = (String) mapN.get("RESOLUTION");
                    z = z2;
                    if (str11 == null) {
                        str11 = "";
                    }
                    sy5Var = sy5Var2;
                    Integer numO = zp8.O(10, rp8.w0(str11, 'x'));
                    ?? IntValue = numO != null ? numO.intValue() : z;
                    Integer numO2 = zp8.O(10, rp8.t0('x', str11, ""));
                    ?? IntValue2 = numO2 != null ? numO2.intValue() : z;
                    String str12 = (String) mapN.get("AVERAGE-BANDWIDTH");
                    if (str12 == null || (lQ = zp8.Q(str12)) == null) {
                        String str13 = (String) mapN.get("BANDWIDTH");
                        Long lQ = str13 != null ? zp8.Q(str13) : null;
                        long jLongValue = lQ != null ? lQ.longValue() : 0L;
                        long j2 = jLongValue;
                        String strY = y32.Y(str2, str10);
                        if (strY != null) {
                            String str14 = (String) mapN.get("CODECS");
                            arrayList2.add(new sb3(IntValue, IntValue2, j2, strY, str14 == null ? "" : str14));
                        }
                    }
                }
            }
            i4++;
            z2 = z;
            sy5Var2 = sy5Var;
            c = ':';
        }
        sy5 sy5Var3 = sy5Var2;
        boolean z3 = z2;
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i5 = z3 ? 1 : 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            sb3 sb3Var2 = (sb3) obj;
            String str15 = sb3Var2.e;
            char[] cArr = new char[1];
            cArr[z3 ? 1 : 0] = ',';
            List<String> listR0 = rp8.r0(str15, cArr);
            if (!listR0.isEmpty()) {
                for (String str16 : listR0) {
                    boolean z4 = z3;
                    if (!zp8.N(rp8.D0(str16).toString(), "avc1", z4) && !zp8.N(rp8.D0(str16).toString(), "avc3", z4)) {
                        z3 = false;
                    } else if (sb3Var2.c >= 480) {
                        long j3 = sb3Var2.b;
                        if (1 <= j3 && j3 < 1600001) {
                            arrayList3.add(obj);
                        }
                    }
                }
            }
            z3 = false;
        }
        Iterator it4 = arrayList3.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                long j4 = ((sb3) next).b;
                do {
                    Object next5 = it4.next();
                    long j5 = ((sb3) next5).b;
                    if (j4 < j5) {
                        next = next5;
                        j4 = j5;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        sb3 sb3Var3 = (sb3) next;
        if (sb3Var3 != null) {
            sb3Var = sb3Var3;
        } else {
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                if (((sb3) obj2).c >= 480) {
                    arrayList4.add(obj2);
                }
            }
            Iterator it5 = arrayList4.iterator();
            if (it5.hasNext()) {
                next2 = it5.next();
                if (it5.hasNext()) {
                    long j6 = ((sb3) next2).b;
                    do {
                        Object next6 = it5.next();
                        long j7 = ((sb3) next6).b;
                        if (j6 > j7) {
                            next2 = next6;
                            j6 = j7;
                        }
                    } while (it5.hasNext());
                }
            } else {
                next2 = null;
            }
            sb3Var = (sb3) next2;
            if (sb3Var == null) {
                Iterator it6 = arrayList2.iterator();
                if (it6.hasNext()) {
                    next3 = it6.next();
                    if (it6.hasNext()) {
                        int i7 = ((sb3) next3).c;
                        do {
                            Object next7 = it6.next();
                            int i8 = ((sb3) next7).c;
                            if (i7 < i8) {
                                next3 = next7;
                                i7 = i8;
                            }
                        } while (it6.hasNext());
                    }
                } else {
                    next3 = null;
                }
                sb3Var = (sb3) next3;
            }
        }
        if (sb3Var == null) {
            return null;
        }
        String str17 = sb3Var.a;
        dsVar2.h0 = null;
        dsVar2.i0 = sb3Var;
        dsVar2.l0 = 2;
        objD = d(sy5Var3, str17, he2Var, 4194304L, dsVar2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:13|(3:80|14|15)|76|50|51|60|(1:62)|63|(3:66|(3:69|(2:89|87)(2:86|73)|67)|84)|74|91|(5:38|(1:41)|40|42|(6:82|44|45|78|46|(1:94)(11:49|76|50|51|60|(0)|63|(0)|74|91|(1:36)))(1:92))|90|75) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:82)|44|45|78|46|(1:94)(11:49|76|50|51|60|(0)|63|(0)|74|91|(1:36))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f9, code lost:
    
        r3 = r9;
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fb, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00f1 -> B:76:0x00f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0100 -> B:51:0x00f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fk1 fk1Var) {
        es esVar;
        Iterable iterableY;
        Iterator it;
        es esVar2;
        jm1 jm1Var;
        Throwable th;
        Object tg7Var;
        Object objD;
        String str;
        if (fk1Var instanceof es) {
            esVar = (es) fk1Var;
            int i2 = esVar.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esVar.k0 = i2 - Integer.MIN_VALUE;
            } else {
                esVar = new es(this, fk1Var);
            }
        }
        es esVar3 = esVar;
        Object objD2 = esVar3.i0;
        int i3 = esVar3.k0;
        sy5 sy5Var = this.d;
        he2 he2Var = he2.X;
        jm1 jm1Var2 = jm1.X;
        if (i3 == 0) {
            x32.R(objD2);
            esVar3.k0 = 1;
            objD2 = d(sy5Var, "https://music.apple.com/us/new", he2Var, 8388608L, esVar3);
            if (objD2 == jm1Var2) {
                return jm1Var2;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = esVar3.h0;
                try {
                    x32.R(objD2);
                    objD = objD2;
                    jm1Var = jm1Var2;
                } catch (Throwable th2) {
                    th = th2;
                    jm1Var = jm1Var2;
                    tg7Var = new tg7(th);
                    esVar2 = esVar3;
                    if (tg7Var instanceof tg7) {
                    }
                    str = (String) tg7Var;
                    if (str != null) {
                    }
                    jm1Var2 = jm1Var;
                    while (it.hasNext()) {
                    }
                    return null;
                }
                tg7Var = (String) objD;
                esVar2 = esVar3;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                str = (String) tg7Var;
                if (str != null) {
                    n33 n33Var = new n33(gd7.b(i, str));
                    while (n33Var.hasNext()) {
                        String strC = ((e75) n33Var.next()).c();
                        Long lZ = bi1.z(strC);
                        if (lZ != null && lZ.longValue() > System.currentTimeMillis()) {
                            return strC;
                        }
                    }
                }
                jm1Var2 = jm1Var;
                while (it.hasNext()) {
                    String strConcat = (String) it.next();
                    if (!zp8.N(strConcat, "http", false)) {
                        strConcat = "https://music.apple.com".concat(strConcat);
                    }
                    String str2 = strConcat;
                    if (zp8.N(str2, "https://music.apple.com/", false)) {
                        try {
                        } catch (Throwable th3) {
                            th = th3;
                            jm1Var = jm1Var2;
                        }
                        esVar2.h0 = it;
                        esVar2.k0 = 2;
                        he2 he2Var2 = he2Var;
                        jm1Var = jm1Var2;
                        sy5 sy5Var2 = sy5Var;
                        objD = d(sy5Var2, str2, he2Var2, 16777216L, esVar2);
                        if (objD == jm1Var) {
                            return jm1Var;
                        }
                        esVar3 = esVar2;
                        tg7Var = (String) objD;
                        esVar2 = esVar3;
                        if (tg7Var instanceof tg7) {
                        }
                        str = (String) tg7Var;
                        if (str != null) {
                        }
                        jm1Var2 = jm1Var;
                        while (it.hasNext()) {
                        }
                    }
                }
                return null;
            }
            x32.R(objD2);
        }
        u42 u42Var = new u42(new ee9(gd7.b(h, (String) objD2), new gk((byte) 15)).iterator(), new fs7((byte) 14));
        if (u42Var.hasNext()) {
            Object next = u42Var.next();
            if (u42Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (u42Var.hasNext()) {
                    arrayList.add(u42Var.next());
                }
                iterableY = arrayList;
            } else {
                iterableY = r55.Y(next);
            }
        } else {
            iterableY = ge2.X;
        }
        it = i81.m1(iterableY, 6).iterator();
        esVar2 = esVar3;
        while (it.hasNext()) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable h(String str, int i2, fk1 fk1Var) throws Throwable {
        fs fsVar;
        if (fk1Var instanceof fs) {
            fsVar = (fs) fk1Var;
            int i3 = fsVar.j0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fsVar.j0 = i3 - Integer.MIN_VALUE;
            } else {
                fsVar = new fs(this, fk1Var);
            }
        }
        Object objC = fsVar.h0;
        int i4 = fsVar.j0;
        if (i4 == 0) {
            x32.R(objC);
            Map mapI0 = q65.i0(new g76("term", str), new g76("types", "albums"), new g76("limit", String.valueOf(i2)), new g76("extend", "editorialVideo"));
            fsVar.j0 = 1;
            objC = c("search", mapI0, fsVar);
            jm1 jm1Var = jm1.X;
            if (objC == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objC);
        }
        h34 h34Var = (h34) objC;
        if (h34Var == null) {
            return ge2.X;
        }
        List listR = ym8.r(ym8.f(h34Var, "results", "albums", "data"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            vr vrVarB = b((h34) it.next());
            if (vrVarB != null) {
                arrayList.add(vrVarB);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable i(String str, int i2, fk1 fk1Var) throws Throwable {
        gs gsVar;
        String str2;
        ns nsVar;
        if (fk1Var instanceof gs) {
            gsVar = (gs) fk1Var;
            int i3 = gsVar.j0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gsVar.j0 = i3 - Integer.MIN_VALUE;
            } else {
                gsVar = new gs(this, fk1Var);
            }
        }
        Object objC = gsVar.h0;
        int i4 = gsVar.j0;
        if (i4 == 0) {
            x32.R(objC);
            Map mapI0 = q65.i0(new g76("term", str), new g76("types", "songs"), new g76("limit", String.valueOf(i2)));
            gsVar.j0 = 1;
            objC = c("search", mapI0, gsVar);
            jm1 jm1Var = jm1.X;
            if (objC == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objC);
        }
        h34 h34Var = (h34) objC;
        if (h34Var == null) {
            return ge2.X;
        }
        List<h34> listR = ym8.r(ym8.f(h34Var, "results", "songs", "data"));
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            String strX = ym8.x(ym8.f(h34Var2, "id"));
            if (strX == null) {
                nsVar = null;
            } else {
                h34 h34VarF = ym8.f(h34Var2, "attributes");
                String strX2 = ym8.x(ym8.f(h34Var2, "relationships", "albums", "data", new Integer(0), "id"));
                if (strX2 != null) {
                    str2 = strX2;
                    String strX3 = ym8.x(ym8.f(h34VarF, "name"));
                    String str3 = strX3 == null ? "" : strX3;
                    String strX4 = ym8.x(ym8.f(h34VarF, "artistName"));
                    nsVar = new ns(strX, str3, strX4 == null ? "" : strX4, ym8.x(ym8.f(h34VarF, "albumName")), str2, ym8.u(ym8.f(h34VarF, "durationInMillis")));
                } else {
                    String strX5 = ym8.x(ym8.f(h34VarF, "url"));
                    if (strX5 != null) {
                        e75 e75VarA = gd7.a(j, strX5);
                        strX2 = e75VarA != null ? (String) ((c75) e75VarA.a()).get(1) : null;
                        str2 = strX2;
                        String strX32 = ym8.x(ym8.f(h34VarF, "name"));
                        if (strX32 == null) {
                        }
                        String strX42 = ym8.x(ym8.f(h34VarF, "artistName"));
                        nsVar = new ns(strX, str3, strX42 == null ? "" : strX42, ym8.x(ym8.f(h34VarF, "albumName")), str2, ym8.u(ym8.f(h34VarF, "durationInMillis")));
                    } else {
                        str2 = null;
                        String strX322 = ym8.x(ym8.f(h34VarF, "name"));
                        if (strX322 == null) {
                        }
                        String strX422 = ym8.x(ym8.f(h34VarF, "artistName"));
                        nsVar = new ns(strX, str3, strX422 == null ? "" : strX422, ym8.x(ym8.f(h34VarF, "albumName")), str2, ym8.u(ym8.f(h34VarF, "durationInMillis")));
                    }
                }
            }
            if (nsVar != null) {
                arrayList.add(nsVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dd A[Catch: all -> 0x00a6, TryCatch #2 {all -> 0x00a6, blocks: (B:54:0x00d4, B:57:0x00d9, B:59:0x00dd, B:60:0x00e4, B:62:0x00ec, B:64:0x00f9, B:63:0x00f1, B:31:0x007f, B:33:0x0087, B:35:0x009b, B:40:0x00a9), top: B:76:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4 A[Catch: all -> 0x00a6, TryCatch #2 {all -> 0x00a6, blocks: (B:54:0x00d4, B:57:0x00d9, B:59:0x00dd, B:60:0x00e4, B:62:0x00ec, B:64:0x00f9, B:63:0x00f1, B:31:0x007f, B:33:0x0087, B:35:0x009b, B:40:0x00a9), top: B:76:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fk1 fk1Var) throws Throwable {
        hs hsVar;
        long jCurrentTimeMillis;
        mr5 mr5Var;
        mr5 mr5Var2;
        String str;
        Object tg7Var;
        String str2;
        if (fk1Var instanceof hs) {
            hsVar = (hs) fk1Var;
            int i2 = hsVar.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hsVar.l0 = i2 - Integer.MIN_VALUE;
            } else {
                hsVar = new hs(this, fk1Var);
            }
        }
        Object objG = hsVar.j0;
        Object obj = jm1.X;
        int i3 = hsVar.l0;
        try {
            if (i3 == 0) {
                x32.R(objG);
                jCurrentTimeMillis = System.currentTimeMillis();
                g76 g76VarC = this.a.c();
                if (g76VarC != null) {
                    String str3 = (String) g76VarC.X;
                    long jLongValue = ((Number) g76VarC.Y).longValue();
                    if (!tt3.o0(str3, this.g) && jLongValue - jCurrentTimeMillis > 86400000) {
                        return str3;
                    }
                }
                or5 or5Var = this.e;
                hsVar.i0 = or5Var;
                hsVar.h0 = jCurrentTimeMillis;
                hsVar.l0 = 1;
                if (or5Var.d(hsVar) != obj) {
                    mr5Var = or5Var;
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var2 = hsVar.i0;
                try {
                    x32.R(objG);
                    tg7Var = (String) objG;
                } catch (Throwable th) {
                    th = th;
                    try {
                        tg7Var = new tg7(th);
                        mr5Var = mr5Var2;
                        if (tg7Var instanceof tg7) {
                        }
                        str2 = (String) tg7Var;
                        if (str2 != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mr5Var = mr5Var2;
                        mr5Var.j(null);
                        throw th;
                    }
                }
                mr5Var = mr5Var2;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                str2 = (String) tg7Var;
                if (str2 != null) {
                    this.f = System.currentTimeMillis();
                    str = null;
                    mr5Var.j(null);
                    return str;
                }
                fg2 fg2Var = this.a;
                Long lZ = bi1.z(str2);
                fg2Var.X.edit().putString("token", str2).putLong("exp", lZ != null ? lZ.longValue() : System.currentTimeMillis() + 604800000).apply();
                str = str2;
                mr5Var.j(null);
                return str;
            }
            jCurrentTimeMillis = hsVar.h0;
            mr5Var = hsVar.i0;
            x32.R(objG);
            g76 g76VarC2 = this.a.c();
            if (g76VarC2 != null) {
                str = (String) g76VarC2.X;
                long jLongValue2 = ((Number) g76VarC2.Y).longValue();
                if (!tt3.o0(str, this.g) && jLongValue2 - System.currentTimeMillis() > 86400000) {
                    mr5Var.j(null);
                    return str;
                }
            }
            if (System.currentTimeMillis() - this.f >= 1800000) {
                try {
                    hsVar.i0 = mr5Var;
                    hsVar.h0 = jCurrentTimeMillis;
                    hsVar.l0 = 2;
                    objG = g(hsVar);
                } catch (Throwable th3) {
                    th = th3;
                    mr5Var2 = mr5Var;
                    tg7Var = new tg7(th);
                    mr5Var = mr5Var2;
                    if (tg7Var instanceof tg7) {
                    }
                    str2 = (String) tg7Var;
                    if (str2 != null) {
                    }
                }
                if (objG != obj) {
                    mr5Var2 = mr5Var;
                    tg7Var = (String) objG;
                    mr5Var = mr5Var2;
                    if (tg7Var instanceof tg7) {
                    }
                    str2 = (String) tg7Var;
                    if (str2 != null) {
                    }
                }
                return obj;
            }
            str = null;
            mr5Var.j(null);
            return str;
        } catch (Throwable th4) {
            th = th4;
            mr5Var.j(null);
            throw th;
        }
    }
}
