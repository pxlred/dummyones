package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g38 {
    public static final ig5 i;
    public static final List j;
    public static final List k;
    public static final gd7 l;
    public static final gd7 m;
    public final y57 a;
    public final f13 b;
    public final v13 c;
    public final sy5 d;
    public final p34 e;
    public final or5 f;
    public long g;
    public final LinkedHashMap h;

    static {
        Pattern pattern = ig5.c;
        i = k02.v("application/json; charset=utf-8");
        j = r55.Z("Europe/Paris", "Europe/London", "America/New_York", "America/Los_Angeles", "Asia/Jakarta", "Asia/Tokyo");
        k = r55.Z("Dalvik/2.1.0 (Linux; U; Android 5.1.1; SM-G920F Build/LMY47X)", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/MOB30Y)", "Dalvik/2.1.0 (Linux; U; Android 7.0; SM-G930F Build/NRD90M)", "Dalvik/2.1.0 (Linux; U; Android 8.0.0; Pixel XL Build/OPR6.170623.012)", "Dalvik/2.1.0 (Linux; U; Android 9; Redmi Note 7 Build/PKQ1.180904.001)");
        l = new gd7("(?:youtu\\.be/|youtube\\.com/watch\\?(?:[^#]*&)?v=|youtube\\.com/embed/)([A-Za-z0-9_-]{11})");
        m = new gd7("/(\\d{2,4})x(\\d{2,4})(cc|bb)\\.(jpg|png|webp)$");
    }

    public g38(sy5 sy5Var) {
        x57 x57Var = y57.X;
        y28 y28Var = y28.l0;
        z28 z28Var = new z28(2, null, (byte) 0);
        sy5Var.getClass();
        this.a = x57Var;
        this.b = y28Var;
        this.c = z28Var;
        ry5 ry5VarA = sy5Var.a();
        Duration durationOfSeconds = Duration.ofSeconds(15L);
        durationOfSeconds.getClass();
        long millis = durationOfSeconds.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry5VarA.c(millis, timeUnit);
        Duration durationOfSeconds2 = Duration.ofSeconds(30L);
        durationOfSeconds2.getClass();
        ry5VarA.d(durationOfSeconds2.toMillis(), timeUnit);
        Duration durationOfSeconds3 = Duration.ofSeconds(30L);
        durationOfSeconds3.getClass();
        ry5VarA.b(durationOfSeconds3);
        this.d = new sy5(ry5VarA);
        this.e = o32.e(new fs7((byte) 19));
        this.f = new or5();
        this.h = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r1.l(r4, r0) == r6) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v7, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) throws Throwable {
        d38 d38Var;
        or5 or5Var;
        mr5 mr5Var;
        if (fk1Var instanceof d38) {
            d38Var = (d38) fk1Var;
            int i2 = d38Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d38Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                d38Var = new d38(this, fk1Var);
            }
        }
        Object obj = d38Var.i0;
        int i3 = d38Var.k0;
        f13 f13Var = this.b;
        jm1 jm1Var = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(obj);
                or5Var = this.f;
                d38Var.h0 = or5Var;
                d38Var.k0 = 1;
                if (or5Var.d(d38Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = d38Var.h0;
                try {
                    x32.R(obj);
                    this.g = ((Number) f13Var.a()).longValue();
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th) {
                    th = th;
                    mr5Var.j(null);
                    throw th;
                }
            }
            ?? r1 = d38Var.h0;
            x32.R(obj);
            or5Var = r1;
            long jLongValue = (this.g + 1000) - ((Number) f13Var.a()).longValue();
            if (jLongValue > 0) {
                v13 v13Var = this.c;
                Long l2 = new Long(jLongValue);
                d38Var.h0 = or5Var;
                d38Var.k0 = 2;
            }
            mr5Var = or5Var;
            this.g = ((Number) f13Var.a()).longValue();
            mr5Var.j(null);
            return dj9.a;
        } catch (Throwable th2) {
            th = th2;
            mr5Var = or5Var;
            mr5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable b(x34 x34Var, fk1 fk1Var) {
        e38 e38Var;
        Serializable tg7Var;
        Object next;
        String strS;
        t77 t77Var;
        if (fk1Var instanceof e38) {
            e38Var = (e38) fk1Var;
            int i2 = e38Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e38Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                e38Var = new e38(this, fk1Var);
            }
        }
        Object objJ = e38Var.i0;
        int i3 = e38Var.k0;
        int i4 = 0;
        try {
            if (i3 == 0) {
                x32.R(objJ);
                Iterator it = ym8.r(ym8.f(x34Var, "track", "sections")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (tt3.o0(ym8.x(ym8.f((h34) next, "type")), "VIDEO")) {
                        break;
                    }
                }
                h34 h34Var = (h34) next;
                String strX = ym8.x(h34Var != null ? ym8.f(h34Var, "youtubeurl") : null);
                if (strX == null) {
                    return null;
                }
                if (!zp8.N(strX, "https://", false)) {
                    strX = null;
                }
                if (strX == null) {
                    return null;
                }
                ry5 ry5VarA = this.d.a();
                Duration durationOfSeconds = Duration.ofSeconds(4L);
                durationOfSeconds.getClass();
                ry5VarA.b(durationOfSeconds);
                sy5 sy5Var = new sy5(ry5VarA);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(strX);
                r81Var.z("Accept", "application/json");
                e77 e77Var = new e77(sy5Var, r81Var.m(), false);
                e38Var.h0 = this;
                e38Var.k0 = 1;
                objJ = m52.j(e77Var, e38Var);
                jm1 jm1Var = jm1.X;
                if (objJ == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i3 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = e38Var.h0;
                x32.R(objJ);
            }
            Closeable closeable = (Closeable) objJ;
            try {
                kg7 kg7Var = (kg7) closeable;
                strS = (!kg7Var.j() || (t77Var = kg7Var.k0) == null) ? null : t77Var.s();
                s38.w0(closeable, null);
            } finally {
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (strS == null) {
            return null;
        }
        h34 h34VarD = this.e.d(strS);
        ArrayList arrayList = new ArrayList();
        ym8.i("uri", arrayList, h34VarD);
        int size = arrayList.size();
        while (true) {
            if (i4 >= size) {
                tg7Var = null;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            tg7Var = i52.h0(ym8.x((h34) obj));
            if (tg7Var != null) {
                break;
            }
        }
        if (tg7Var instanceof tg7) {
            return null;
        }
        return tg7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0380 A[LOOP:3: B:118:0x02ee->B:141:0x0380, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x037d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x040b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[LOOP:6: B:155:0x03d9->B:302:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, long j2, fk1 fk1Var) throws bb7 {
        f38 f38Var;
        long jLongValue;
        long j3;
        Closeable closeable;
        Object tg7Var;
        h34 h34VarF;
        String str2;
        Object next;
        Object obj;
        String str3;
        Object next2;
        int i2;
        String str4;
        Object next3;
        String strA;
        String strH0;
        String str5;
        Iterator it;
        Object next4;
        Iterator it2;
        String strX;
        ArrayList arrayList;
        String str6;
        String str7;
        String strX2;
        vb7 vb7Var;
        String str8;
        String strW0;
        Object obj2;
        g76 g76Var;
        String str9;
        vb7 vb7Var2;
        if (fk1Var instanceof f38) {
            f38Var = (f38) fk1Var;
            int i3 = f38Var.m0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f38Var.m0 = i3 - Integer.MIN_VALUE;
            } else {
                f38Var = new f38(this, fk1Var);
            }
        }
        Object objJ = f38Var.k0;
        int i4 = f38Var.m0;
        Object obj3 = jm1.X;
        try {
            try {
                if (i4 == 0) {
                    x32.R(objJ);
                    jLongValue = ((Number) this.b.a()).longValue();
                    y34 y34Var = new y34();
                    s22.d0(y34Var, "geolocation", new gs7((Object) this, (byte) 7));
                    y34 y34Var2 = new y34();
                    s22.a0(y34Var2, "samplems", Long.valueOf(j2));
                    s22.a0(y34Var2, "timestamp", Long.valueOf(jLongValue));
                    s22.b0(y34Var2, "uri", str);
                    y34Var.b(y34Var2.a(), "signature");
                    s22.a0(y34Var, "timestamp", new Long(jLongValue));
                    List list = j;
                    int size = list.size();
                    y57 y57Var = this.a;
                    s22.b0(y34Var, "timezone", (String) list.get(y57Var.e(size)));
                    x34 x34VarA = y34Var.a();
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    Locale locale = Locale.ROOT;
                    String upperCase = string.toUpperCase(locale);
                    upperCase.getClass();
                    String string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    String upperCase2 = string2.toUpperCase(locale);
                    upperCase2.getClass();
                    String strO = u06.o("https://amp.shazam.com/discovery/v5/en/US/android/-/tag/", upperCase, "/", upperCase2, "?sync=true&webv3=true&sampling=true&connected=&shazamapiversion=v3&sharehub=true&video=v3");
                    r81 r81Var = new r81((byte) 14);
                    r81Var.P(strO);
                    r81Var.B("POST", ww6.b(x34VarA.toString(), i));
                    List list2 = k;
                    r81Var.z("User-Agent", (String) list2.get(y57Var.e(list2.size())));
                    r81Var.z("Accept", "application/json");
                    r81Var.z("Accept-Language", "en_US");
                    r81Var.z("Content-Language", "en_US");
                    e77 e77Var = new e77(this.d, r81Var.m(), false);
                    j3 = j2;
                    f38Var.i0 = j3;
                    f38Var.j0 = jLongValue;
                    f38Var.m0 = 1;
                    objJ = m52.j(e77Var, f38Var);
                    if (objJ == obj3) {
                        return obj3;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vb7Var2 = f38Var.h0;
                        x32.R(objJ);
                        str9 = (String) objJ;
                        return new b38(new hb7(new vb7(vb7Var2.a, vb7Var2.b, vb7Var2.c, str9, vb7Var2.e, vb7Var2.f, vb7Var2.g, vb7Var2.h, vb7Var2.i, vb7Var2.j, vb7Var2.k, vb7Var2.l, vb7Var2.m, vb7Var2.n)));
                    }
                    jLongValue = f38Var.j0;
                    j3 = f38Var.i0;
                    x32.R(objJ);
                }
                kg7 kg7Var = (kg7) closeable;
                Integer num = new Integer(kg7Var.h0);
                t77 t77Var = kg7Var.k0;
                String strS = t77Var != null ? t77Var.s() : null;
                String str10 = "";
                if (strS == null) {
                    strS = "";
                }
                s38.w0(closeable, null);
                int iIntValue = num.intValue();
                if (iIntValue == 429) {
                    return a38.a;
                }
                ib7 ib7Var = ib7.a;
                if (iIntValue == 404) {
                    return new b38(ib7Var);
                }
                if (500 <= iIntValue && iIntValue < 600) {
                    throw new bb7(ab7.Z, u06.k(iIntValue, "recognition answered HTTP "));
                }
                ab7 ab7Var = ab7.h0;
                if (200 > iIntValue || iIntValue >= 300) {
                    throw new bb7(ab7Var, u06.k(iIntValue, "recognition answered HTTP "));
                }
                try {
                    Object objD = this.e.d(strS);
                    tg7Var = objD instanceof x34 ? (x34) objD : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                x34 x34Var = (x34) tg7Var;
                if (x34Var == null) {
                    throw new bb7(ab7Var, "recognition answered no JSON object");
                }
                h34 h34VarF2 = ym8.f(x34Var, "track");
                x34 x34Var2 = h34VarF2 instanceof x34 ? (x34) h34VarF2 : null;
                if (x34Var2 != null && ((h34VarF = ym8.f(x34Var, "matches")) == null || !ym8.r(h34VarF).isEmpty())) {
                    String str11 = "title";
                    String strX3 = ym8.x((h34) x34Var2.get("title"));
                    if (strX3 == null) {
                        obj = obj3;
                        vb7Var = null;
                        if (vb7Var != null) {
                            return new b38(ib7Var);
                        }
                        str9 = vb7Var.d;
                        if (str9 == null) {
                            f38Var.h0 = vb7Var;
                            f38Var.i0 = j3;
                            f38Var.j0 = jLongValue;
                            f38Var.m0 = 2;
                            objJ = b(x34Var, f38Var);
                            Object obj4 = obj;
                            if (objJ == obj4) {
                                return obj4;
                            }
                            vb7Var2 = vb7Var;
                            str9 = (String) objJ;
                        } else {
                            vb7Var2 = vb7Var;
                        }
                    } else {
                        String str12 = !rp8.e0(strX3) ? strX3 : null;
                        if (str12 != null) {
                            String strX4 = ym8.x((h34) x34Var2.get("subtitle"));
                            String str13 = strX4 == null ? "" : strX4;
                            List listR = ym8.r((h34) x34Var2.get("sections"));
                            Iterator it3 = listR.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    str2 = str11;
                                    next = null;
                                    break;
                                }
                                next = it3.next();
                                str2 = str11;
                                if (tt3.o0(ym8.x(ym8.f((h34) next, "type")), "SONG")) {
                                    break;
                                }
                                str11 = str2;
                            }
                            h34 h34Var = (h34) next;
                            List listR2 = ym8.r(h34Var != null ? ym8.f(h34Var, "metadata") : null);
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it4 = listR2.iterator();
                            while (it4.hasNext()) {
                                h34 h34Var2 = (h34) it4.next();
                                Iterator it5 = it4;
                                String strX5 = ym8.x(ym8.f(h34Var2, str2));
                                List list3 = listR;
                                if (strX5 != null) {
                                    String lowerCase = strX5.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    g76Var = new g76(lowerCase, ym8.x(ym8.f(h34Var2, "text")));
                                } else {
                                    g76Var = null;
                                }
                                if (g76Var != null) {
                                    arrayList2.add(g76Var);
                                }
                                it4 = it5;
                                listR = list3;
                            }
                            List list4 = listR;
                            Map mapM0 = q65.m0(arrayList2);
                            ArrayList arrayList3 = new ArrayList();
                            ym8.i("uri", arrayList3, x34Var2);
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList3.size();
                            obj = obj3;
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj5 = arrayList3.get(i5);
                                i5++;
                                ArrayList arrayList5 = arrayList3;
                                String strX6 = ym8.x((h34) obj5);
                                if (strX6 != null) {
                                    arrayList4.add(strX6);
                                }
                                arrayList3 = arrayList5;
                            }
                            int size3 = arrayList4.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size3) {
                                    str3 = null;
                                    break;
                                }
                                Object obj6 = arrayList4.get(i6);
                                i6++;
                                String strConcat = (String) obj6;
                                strConcat.getClass();
                                int i7 = size3;
                                ArrayList arrayList6 = arrayList4;
                                if (zp8.N(strConcat, "intent://music.apple.com", false)) {
                                    strConcat = "https://".concat(rp8.x0(rp8.m0(strConcat, "intent://"), "#Intent"));
                                } else {
                                    if (!zp8.N(strConcat, "https://music.apple.com", false) && !zp8.N(strConcat, "https://itunes.apple.com", false)) {
                                        str8 = str10;
                                        strW0 = null;
                                    }
                                    if (strW0 == null) {
                                        str3 = strW0;
                                        break;
                                    }
                                    size3 = i7;
                                    arrayList4 = arrayList6;
                                    str10 = str8;
                                }
                                boolean z = false;
                                strW0 = rp8.w0(strConcat, '?');
                                str8 = str10;
                                Iterator it6 = rp8.r0(rp8.t0('?', strConcat, str10), new char[]{'&'}).iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        obj2 = null;
                                        break;
                                    }
                                    Object next5 = it6.next();
                                    Iterator it7 = it6;
                                    if (zp8.N((String) next5, "i=", z)) {
                                        obj2 = next5;
                                        break;
                                    }
                                    it6 = it7;
                                    z = false;
                                }
                                String str14 = (String) obj2;
                                if (str14 != null) {
                                    strW0 = u06.n(strW0, "?", str14);
                                }
                                if (strW0 == null) {
                                }
                            }
                            Iterator it8 = ym8.r(ym8.f(x34Var2, "hub", "providers")).iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it8.next();
                                if (zp8.G(ym8.x(ym8.f((h34) next2, "type")), "SPOTIFY")) {
                                    break;
                                }
                            }
                            h34 h34Var3 = (h34) next2;
                            Iterator it9 = ym8.r(h34Var3 != null ? ym8.f(h34Var3, "actions") : null).iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    i2 = 0;
                                    str4 = null;
                                    break;
                                }
                                String strX7 = ym8.x(ym8.f((h34) it9.next(), "uri"));
                                if (strX7 != null) {
                                    i2 = 0;
                                    if (zp8.N(strX7, "spotify:", false) || rp8.R(strX7, "spotify.com", false)) {
                                    }
                                    if (strX7 == null) {
                                        str4 = strX7;
                                        break;
                                    }
                                } else {
                                    i2 = 0;
                                }
                                strX7 = null;
                                if (strX7 == null) {
                                }
                            }
                            Iterator it10 = list4.iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it10.next();
                                if (tt3.o0(ym8.x(ym8.f((h34) next3, "type")), "VIDEO")) {
                                    break;
                                }
                            }
                            h34 h34Var4 = (h34) next3;
                            h34 h34VarF3 = h34Var4 != null ? ym8.f(h34Var4, "youtubeurl") : null;
                            c44 c44Var = h34VarF3 instanceof c44 ? (c44) h34VarF3 : null;
                            if (c44Var == null) {
                                strA = null;
                                strH0 = i52.h0(strA);
                                if (strH0 != null) {
                                    h34 h34VarF4 = h34Var4 != null ? ym8.f(h34Var4, "youtubeurl") : null;
                                    ArrayList arrayList7 = new ArrayList();
                                    ym8.i("uri", arrayList7, h34VarF4);
                                    int size4 = arrayList7.size();
                                    int i8 = i2;
                                    while (true) {
                                        if (i8 >= size4) {
                                            str5 = null;
                                            break;
                                        }
                                        Object obj7 = arrayList7.get(i8);
                                        i8++;
                                        String strH02 = i52.h0(ym8.x((h34) obj7));
                                        if (strH02 != null) {
                                            str5 = strH02;
                                            break;
                                        }
                                    }
                                } else {
                                    str5 = strH0;
                                }
                                it = list4.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it.next();
                                    if (tt3.o0(ym8.x(ym8.f((h34) next4, "type")), "LYRICS")) {
                                        break;
                                    }
                                }
                                h34 h34Var5 = (h34) next4;
                                List listR3 = ym8.r(h34Var5 == null ? ym8.f(h34Var5, "text") : null);
                                ArrayList arrayList8 = new ArrayList();
                                it2 = listR3.iterator();
                                while (it2.hasNext()) {
                                    String strX8 = ym8.x((h34) it2.next());
                                    if (strX8 != null) {
                                        arrayList8.add(strX8);
                                    }
                                }
                                String str15 = (String) mapM0.get("album");
                                String str16 = (str15 != null || rp8.e0(str15)) ? null : str15;
                                String strX9 = ym8.x(ym8.f(x34Var2, "images", "coverart"));
                                strX = ym8.x(ym8.f(x34Var2, "images", "coverarthq"));
                                if (strX == null) {
                                    strX = ym8.x(ym8.f(x34Var2, "images", "coverart"));
                                }
                                if (strX == null) {
                                    e75 e75VarA = gd7.a(m, strX);
                                    if (e75VarA == null) {
                                        arrayList = arrayList8;
                                        str6 = strX;
                                    } else {
                                        Integer numP = zp8.P((String) ((c75) e75VarA.a()).get(1));
                                        if ((numP != null ? numP.intValue() : i2) < 800) {
                                            ps3 ps3VarB = e75VarA.b();
                                            arrayList = arrayList8;
                                            String str17 = "/800x800" + ((c75) e75VarA.a()).get(3) + "." + ((c75) e75VarA.a()).get(4);
                                            ps3VarB.getClass();
                                            strX = rp8.o0(strX, ps3VarB.X, ps3VarB.Y + 1, str17).toString();
                                        }
                                        str6 = strX;
                                    }
                                } else {
                                    arrayList = arrayList8;
                                    str6 = null;
                                }
                                String strX10 = ym8.x(ym8.f(x34Var2, "genres", "primary"));
                                str7 = (String) mapM0.get("released");
                                if (str7 == null) {
                                    str7 = (String) mapM0.get("release date");
                                }
                                String str18 = str7;
                                String str19 = (String) mapM0.get("label");
                                strX2 = ym8.x((h34) x34Var2.get("url"));
                                if (strX2 == null) {
                                    strX2 = ym8.x(ym8.f(x34Var2, "share", "href"));
                                }
                                vb7Var = new vb7(str12, str13, str16, str5, strX9, str6, str19, str18, strX10, ym8.x((h34) x34Var2.get("isrc")), str3, str4, strX2, arrayList);
                            } else {
                                if (!c44Var.b()) {
                                    c44Var = null;
                                }
                                if (c44Var != null) {
                                    strA = c44Var.a();
                                }
                                strH0 = i52.h0(strA);
                                if (strH0 != null) {
                                }
                                it = list4.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                h34 h34Var52 = (h34) next4;
                                List listR32 = ym8.r(h34Var52 == null ? ym8.f(h34Var52, "text") : null);
                                ArrayList arrayList82 = new ArrayList();
                                it2 = listR32.iterator();
                                while (it2.hasNext()) {
                                }
                                String str152 = (String) mapM0.get("album");
                                if (str152 != null) {
                                    String strX92 = ym8.x(ym8.f(x34Var2, "images", "coverart"));
                                    strX = ym8.x(ym8.f(x34Var2, "images", "coverarthq"));
                                    if (strX == null) {
                                    }
                                    if (strX == null) {
                                    }
                                    String strX102 = ym8.x(ym8.f(x34Var2, "genres", "primary"));
                                    str7 = (String) mapM0.get("released");
                                    if (str7 == null) {
                                    }
                                    String str182 = str7;
                                    String str192 = (String) mapM0.get("label");
                                    strX2 = ym8.x((h34) x34Var2.get("url"));
                                    if (strX2 == null) {
                                    }
                                    vb7Var = new vb7(str12, str13, str16, str5, strX92, str6, str192, str182, strX102, ym8.x((h34) x34Var2.get("isrc")), str3, str4, strX2, arrayList);
                                }
                            }
                        }
                        if (vb7Var != null) {
                        }
                    }
                }
                return new b38(new hb7(new vb7(vb7Var2.a, vb7Var2.b, vb7Var2.c, str9, vb7Var2.e, vb7Var2.f, vb7Var2.g, vb7Var2.h, vb7Var2.i, vb7Var2.j, vb7Var2.k, vb7Var2.l, vb7Var2.m, vb7Var2.n)));
            } finally {
            }
            closeable = (Closeable) objJ;
        } catch (IOException e) {
            throw new bb7(ab7.X, u06.m("recognition request failed: ", e.getMessage()), e);
        }
    }
}
