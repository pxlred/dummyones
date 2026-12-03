package defpackage;

import java.io.OutputStream;
import java.io.Serializable;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class og8 {
    public static final ig5 d;
    public static final ig5 e;
    public final fh8 a;
    public final sy5 b;
    public final sy5 c;

    static {
        Pattern pattern = ig5.c;
        d = k02.v("application/json;charset=UTF-8");
        e = k02.v("application/json");
    }

    public og8(sy5 sy5Var, fh8 fh8Var) {
        sy5Var.getClass();
        fh8Var.getClass();
        this.a = fh8Var;
        ry5 ry5VarA = sy5Var.a();
        ry5VarA.h = false;
        ry5VarA.i = false;
        Duration duration = fh8Var.a;
        long millis = duration.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ry5VarA.c(millis, timeUnit);
        Duration duration2 = fh8Var.b;
        ry5VarA.d(duration2.toMillis(), timeUnit);
        Duration duration3 = fh8Var.c;
        ry5VarA.b(duration3);
        this.b = new sy5(ry5VarA);
        ry5 ry5VarA2 = sy5Var.a();
        ry5VarA2.h = true;
        ry5VarA2.i = false;
        ry5VarA2.c(duration.toMillis(), timeUnit);
        ry5VarA2.d(duration2.toMillis(), timeUnit);
        ry5VarA2.b(duration3);
        ry5VarA2.d.add(new jg8());
        this.c = new sy5(ry5VarA2);
    }

    public static Object e(og8 og8Var, String str, Map map, long j, Duration duration, fk1 fk1Var, int i) throws ug8 {
        zg3 zg3VarC;
        sy5 sy5Var;
        if ((i & 2) != 0) {
            map = he2.X;
        }
        if ((i & 8) != 0) {
            duration = null;
        }
        og8Var.getClass();
        str.getClass();
        try {
            yg3 yg3Var = new yg3();
            yg3Var.f(null, str);
            zg3VarC = yg3Var.c();
        } catch (IllegalArgumentException unused) {
            zg3VarC = null;
        }
        if (zg3VarC != null) {
            if (!q42.G(zg3VarC)) {
                zg3VarC = null;
            }
            if (zg3VarC != null) {
                sy5 sy5Var2 = og8Var.c;
                if (duration != null) {
                    ry5 ry5VarA = sy5Var2.a();
                    ry5VarA.b(duration);
                    ry5VarA.d(duration.toMillis(), TimeUnit.MILLISECONDS);
                    sy5Var = new sy5(ry5VarA);
                } else {
                    sy5Var = sy5Var2;
                }
                r81 r81Var = new r81((byte) 14);
                r81Var.X = zg3VarC;
                r81Var.t();
                r81Var.Z = d6.S(map).c();
                String strA = (String) map.get("User-Agent");
                if (strA == null) {
                    strA = mf0.a("ua.chrome142");
                }
                r81Var.z("User-Agent", strA);
                return og8Var.d(sy5Var, r81Var.m(), Math.min(j, og8Var.a.d), fk1Var);
            }
        }
        throw new ug8("refused address", null);
    }

    public final Object a(e77 e77Var, fk1 fk1Var) {
        dt0 dt0Var = new dt0(1, a52.N(fk1Var));
        dt0Var.q();
        dt0Var.s(new vj0(this, e77Var));
        e77Var.d(new xj0(dt0Var, (byte) 2));
        return dt0Var.o();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:12)(2:13|14))(5:15|86|16|(2:21|(1:23))|83)|24|84|25|(1:27)(1:31)|33|(1:35)|36|(3:39|(1:41)(1:42)|(3:45|(1:47)(1:48)|(3:52|(1:55)|(7:58|(1:60)(1:61)|(1:66)(1:65)|(1:68)(4:70|(1:72)(1:73)|(1:77)|(1:79)(1:80))|69|81|82))))|83) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0102, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0107, code lost:
    
        r10 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable b(String str, String str2, String str3, String str4, fk1 fk1Var) {
        kg8 kg8Var;
        zg3 zg3VarC;
        String strA;
        long jLongValue;
        String strA2;
        String strA3;
        if (fk1Var instanceof kg8) {
            kg8Var = (kg8) fk1Var;
            int i = kg8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                kg8Var = new kg8(this, fk1Var);
            }
        }
        kg8 kg8Var2 = kg8Var;
        Object objD = kg8Var2.h0;
        int i2 = kg8Var2.j0;
        Long lQ = null;
        if (i2 == 0) {
            x32.R(objD);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            y34 y34Var = new y34();
            s22.b0(y34Var, "client_version", str);
            s22.b0(y34Var, "client_id", str2);
            y34 y34Var2 = new y34();
            s22.b0(y34Var2, "device_brand", "unknown");
            s22.b0(y34Var2, "device_model", "unknown");
            s22.b0(y34Var2, "os", "android");
            s22.b0(y34Var2, "os_version", str4);
            s22.b0(y34Var2, "device_id", str3);
            s22.b0(y34Var2, "device_type", "smartphone");
            y34Var.b(y34Var2.a(), "js_sdk_data");
            String string = new x34(linkedHashMap).toString();
            try {
                yg3 yg3Var = new yg3();
                yg3Var.f(null, "https://clienttoken.spotify.com/v1/clienttoken");
                zg3VarC = yg3Var.c();
            } catch (IllegalArgumentException unused) {
                zg3VarC = null;
            }
            if (zg3VarC != null) {
                r81 r81Var = new r81((byte) 14);
                r81Var.X = zg3VarC;
                byte[] bytes = string.getBytes(cx0.a);
                bytes.getClass();
                int length = bytes.length;
                zn9.c(bytes.length, 0L, length);
                r81Var.B("POST", new hf7(e, length, bytes));
                r81Var.z("Accept", "application/json");
                r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                df7 df7VarM = r81Var.m();
                long j = this.a.e;
                kg8Var2.j0 = 1;
                objD = d(this.b, df7VarM, j, kg8Var2);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objD);
        String str5 = (String) objD;
        str5.getClass();
        Object objD2 = bh8.a.d(str5);
        Object tg7Var = objD2 instanceof x34 ? (x34) objD2 : null;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x34 x34Var = (x34) tg7Var;
        if (x34Var != null) {
            Object obj = x34Var.get("granted_token");
            x34 x34Var2 = obj instanceof x34 ? (x34) obj : null;
            if (x34Var2 != null) {
                Object obj2 = x34Var2.get("token");
                c44 c44Var = obj2 instanceof c44 ? (c44) obj2 : null;
                if (c44Var != null && (strA = c44Var.a()) != null) {
                    if (rp8.e0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        Object obj3 = x34Var2.get("refresh_after_seconds");
                        c44 c44Var2 = obj3 instanceof c44 ? (c44) obj3 : null;
                        Long lQ2 = (c44Var2 == null || (strA3 = c44Var2.a()) == null) ? null : zp8.Q(strA3);
                        if (lQ2 != null) {
                            jLongValue = lQ2.longValue();
                        } else {
                            Object obj4 = x34Var2.get("expires_after_seconds");
                            c44 c44Var3 = obj4 instanceof c44 ? (c44) obj4 : null;
                            if (c44Var3 != null && (strA2 = c44Var3.a()) != null) {
                                lQ = zp8.Q(strA2);
                            }
                            jLongValue = lQ != null ? lQ.longValue() : 3600L;
                        }
                        return new g76(strA, new Long(v62.C(jLongValue, 60L, 1209600L)));
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, long j, OutputStream outputStream, Duration duration, fk1 fk1Var) throws ug8 {
        lg8 lg8Var;
        zg3 zg3VarC;
        kg7 kg7Var;
        Throwable th;
        kg7 kg7Var2;
        if (fk1Var instanceof lg8) {
            lg8Var = (lg8) fk1Var;
            int i = lg8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lg8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                lg8Var = new lg8(this, fk1Var);
            }
        }
        Object objA = lg8Var.k0;
        int i2 = lg8Var.m0;
        Object obj = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objA);
                str.getClass();
                try {
                    yg3 yg3Var = new yg3();
                    yg3Var.f(null, str);
                    zg3VarC = yg3Var.c();
                } catch (IllegalArgumentException unused) {
                    zg3VarC = null;
                }
                if (zg3VarC != null) {
                    if (!q42.G(zg3VarC)) {
                        zg3VarC = null;
                    }
                    if (zg3VarC != null) {
                        ry5 ry5VarA = this.c.a();
                        ry5VarA.b(duration);
                        Duration durationOfSeconds = Duration.ofSeconds(15L);
                        durationOfSeconds.getClass();
                        ry5VarA.d(durationOfSeconds.toMillis(), TimeUnit.MILLISECONDS);
                        sy5 sy5Var = new sy5(ry5VarA);
                        r81 r81Var = new r81((byte) 14);
                        r81Var.X = zg3VarC;
                        r81Var.t();
                        r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                        e77 e77Var = new e77(sy5Var, r81Var.m(), false);
                        lg8Var.h0 = outputStream;
                        lg8Var.j0 = (int) j;
                        lg8Var.m0 = 1;
                        objA = a(e77Var, lg8Var);
                        if (objA != obj) {
                        }
                        return obj;
                    }
                }
                throw new ug8("refused address", null);
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kg7Var2 = lg8Var.i0;
                try {
                    x32.R(objA);
                    s38.w0(kg7Var2, null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        s38.w0(kg7Var2, th);
                        throw th3;
                    }
                }
            }
            j = lg8Var.j0;
            outputStream = lg8Var.h0;
            x32.R(objA);
            if (!kg7Var.j()) {
                throw new ug8("HTTP " + kg7Var.h0, null);
            }
            t77 t77Var = kg7Var.k0;
            if (t77Var == null) {
                throw new ug8("empty", null);
            }
            if (t77Var.l() > j) {
                throw new ug8("too large", null);
            }
            try {
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                sd3 sd3Var = new sd3(t77Var, j, outputStream, (ek1) null);
                lg8Var.h0 = null;
                lg8Var.i0 = kg7Var;
                lg8Var.j0 = (int) j;
                lg8Var.m0 = 2;
                if (rr5.x0(mw1Var, sd3Var, lg8Var) != obj) {
                    kg7Var2 = kg7Var;
                    s38.w0(kg7Var2, null);
                    return dj9.a;
                }
                return obj;
            } catch (Throwable th4) {
                th = th4;
                kg7Var2 = kg7Var;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        kg7Var = (kg7) objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(sy5 sy5Var, df7 df7Var, long j, fk1 fk1Var) {
        mg8 mg8Var;
        long j2;
        kg7 kg7Var;
        Object tg7Var;
        kg7 kg7Var2;
        Throwable th;
        if (fk1Var instanceof mg8) {
            mg8Var = (mg8) fk1Var;
            int i = mg8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mg8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                mg8Var = new mg8(this, fk1Var);
            }
        }
        mg8 mg8Var2 = mg8Var;
        Object objA = mg8Var2.j0;
        int i2 = mg8Var2.l0;
        Object obj = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objA);
                e77 e77VarB = sy5Var.b(df7Var);
                mg8Var2.i0 = j;
                mg8Var2.l0 = 1;
                objA = a(e77VarB, mg8Var2);
                if (objA != obj) {
                    j2 = j;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kg7Var2 = mg8Var2.h0;
                try {
                    x32.R(objA);
                    String str = (String) objA;
                    s38.w0(kg7Var2, null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    kg7Var = kg7Var2;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        s38.w0(kg7Var, th);
                        throw th3;
                    }
                }
            }
            j2 = mg8Var2.i0;
            x32.R(objA);
            int i3 = kg7Var.h0;
            if (i3 == 401) {
                throw new xg8("unauthorized", null);
            }
            if (i3 == 429) {
                throw new sg8("busy", null);
            }
            if (i3 != 307 && i3 != 308) {
                switch (i3) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        if (!kg7Var.j()) {
                            try {
                                tg7Var = kg7Var.p().s();
                            } catch (Throwable th4) {
                                tg7Var = new tg7(th4);
                            }
                            if (tg7Var instanceof tg7) {
                                tg7Var = "";
                            }
                            if (i52.I((String) tg7Var)) {
                                throw new tg8("retired query", null);
                            }
                            throw new ug8("HTTP " + kg7Var.h0, null);
                        }
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        jm7 jm7Var = new jm7((byte) 1, j2, null, this, kg7Var);
                        mg8Var2.h0 = kg7Var;
                        mg8Var2.i0 = j2;
                        mg8Var2.l0 = 2;
                        objA = rr5.x0(mw1Var, jm7Var, mg8Var2);
                        if (objA != obj) {
                            kg7Var2 = kg7Var;
                            String str2 = (String) objA;
                            s38.w0(kg7Var2, null);
                            return str2;
                        }
                        return obj;
                }
            }
            throw new ug8("redirected", null);
        } catch (Throwable th5) {
            th = th5;
            th = th;
            throw th;
        }
        kg7Var = (kg7) objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ci8 ci8Var, String str, String str2, String str3, String str4, x34 x34Var, fk1 fk1Var) throws tg8, ug8 {
        ng8 ng8Var;
        zg3 zg3VarC;
        Object tg7Var;
        if (fk1Var instanceof ng8) {
            ng8Var = (ng8) fk1Var;
            int i = ng8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ng8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ng8Var = new ng8(this, fk1Var);
            }
        }
        Object objD = ng8Var.h0;
        int i2 = ng8Var.j0;
        if (i2 == 0) {
            x32.R(objD);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            x34Var.getClass();
            c44 c44VarB = i34.b(str3);
            c44VarB.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            y34 y34Var = new y34();
            s22.a0(y34Var, "version", 1);
            s22.b0(y34Var, "sha256Hash", str4);
            String string = new x34(linkedHashMap).toString();
            a65 a65Var = new a65();
            a65Var.put("Authorization", "Bearer ".concat(ci8Var.a));
            if (str != null) {
                a65Var.put("Client-Token", str);
            }
            a65Var.put("Accept", "application/json");
            a65Var.put("Accept-Language", "en");
            a65Var.put("App-Platform", "WebPlayer");
            if (str2 != null) {
                a65Var.put("Spotify-App-Version", str2);
            }
            a65Var.put("Origin", "https://open.spotify.com");
            a65Var.put("Referer", "https://open.spotify.com/");
            a65Var.put("User-Agent", mf0.a("ua.chrome142"));
            a65 a65VarB = a65Var.b();
            ng8Var.j0 = 1;
            try {
                yg3 yg3Var = new yg3();
                yg3Var.f(null, "https://api-partner.spotify.com/pathfinder/v2/query");
                zg3VarC = yg3Var.c();
            } catch (IllegalArgumentException unused) {
                zg3VarC = null;
            }
            if (zg3VarC != null) {
                if (zg3VarC.i) {
                    String lowerCase = zg3VarC.d.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!q42.c0(lowerCase, "spotify.com")) {
                    }
                    if (zg3VarC != null) {
                        r81 r81Var = new r81((byte) 14);
                        r81Var.X = zg3VarC;
                        r81Var.Z = d6.S(a65VarB).c();
                        if (a65VarB.get("User-Agent") == null) {
                            r81Var.z("User-Agent", mf0.a("ua.chrome142"));
                        }
                        r81Var.B("POST", ww6.b(string, d));
                        objD = d(this.b, r81Var.m(), this.a.e, ng8Var);
                        jm1 jm1Var = jm1.X;
                        if (objD == jm1Var) {
                            return jm1Var;
                        }
                    }
                }
                zg3VarC = null;
                if (zg3VarC != null) {
                }
            }
            throw new ug8("refused address", null);
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objD);
        String str5 = (String) objD;
        try {
            str5.getClass();
            tg7Var = bh8.a.d(str5);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (ug7.a(tg7Var) != null) {
            throw new tg8("unreadable answer", null);
        }
        h34 h34Var = (h34) tg7Var;
        if (i52.I(str5)) {
            x34 x34Var2 = h34Var instanceof x34 ? (x34) h34Var : null;
            if ((x34Var2 != null ? (h34) x34Var2.get("data") : null) == null) {
                throw new tg8("retired query", null);
            }
        }
        return h34Var;
    }
}
