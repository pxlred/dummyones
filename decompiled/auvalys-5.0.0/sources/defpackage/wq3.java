package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wq3 {
    public static final ig5 j;
    public static final ig5 k;
    public final sy5 a;
    public volatile g5a b;
    public final wv9 c;
    public volatile String d;
    public final or5 e;
    public final p34 f;
    public volatile int g;
    public volatile String h;
    public volatile boolean i;

    static {
        Pattern pattern = ig5.c;
        j = k02.v("application/json; charset=utf-8");
        k = k02.v("application/x-www-form-urlencoded;charset=utf-8");
    }

    public wq3(sy5 sy5Var, g5a g5aVar, fg2 fg2Var, int i) {
        sy5Var = (i & 1) != 0 ? s22.x() : sy5Var;
        g5aVar = (i & 2) != 0 ? new g5a("id", "ID") : g5aVar;
        wv9 og5Var = (i & 4) != 0 ? new og5() : fg2Var;
        this.a = sy5Var;
        this.b = g5aVar;
        this.c = og5Var;
        this.d = null;
        this.e = new or5();
        this.f = o32.e(new sc3((byte) 20));
        this.i = true;
    }

    public static /* synthetic */ Object b(wq3 wq3Var, v21 v21Var, String str, Map map, boolean z, g5a g5aVar, h13 h13Var, fk1 fk1Var, int i) {
        if ((i & 4) != 0) {
            map = he2.X;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            g5aVar = null;
        }
        g5a g5aVar2 = g5aVar;
        if ((i & 32) != 0) {
            h13Var = new sc3((byte) 21);
        }
        return wq3Var.a(v21Var, str, map2, z2, g5aVar2, h13Var, fk1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(v21 v21Var, String str, Map map, boolean z, g5a g5aVar, h13 h13Var, fk1 fk1Var) throws Throwable {
        rq3 rq3Var;
        Map map2;
        g5a g5aVar2;
        h13 h13Var2;
        v21 v21Var2;
        String str2;
        boolean z2;
        String str3;
        String str4;
        x34 x34Var;
        String strX;
        if (fk1Var instanceof rq3) {
            rq3Var = (rq3) fk1Var;
            int i = rq3Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rq3Var.q0 = i - Integer.MIN_VALUE;
            } else {
                rq3Var = new rq3(this, fk1Var);
            }
        }
        Object obj = rq3Var.o0;
        Object obj2 = jm1.X;
        int i2 = rq3Var.q0;
        Object[] objArr = 0;
        if (i2 == 0) {
            x32.R(obj);
            rq3Var.h0 = v21Var;
            rq3Var.i0 = str;
            map2 = map;
            rq3Var.j0 = map2;
            g5aVar2 = g5aVar;
            rq3Var.k0 = g5aVar2;
            h13Var2 = h13Var;
            rq3Var.l0 = h13Var2;
            rq3Var.n0 = z;
            rq3Var.q0 = 1;
            Object objF = f(rq3Var);
            if (objF != obj2) {
                v21Var2 = v21Var;
                obj = objF;
                str2 = str;
                z2 = z;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = rq3Var.m0;
            str4 = rq3Var.i0;
            x32.R(obj);
            h34 h34VarD = this.f.d((String) obj);
            x34Var = h34VarD instanceof x34 ? (x34) h34VarD : null;
            if (x34Var != null) {
                throw new v4a(200, wl1.n(str4, " answered no object"));
            }
            if (str3 == null && (strX = ym8.x(ym8.f(x34Var, "responseContext", "visitorData"))) != null) {
                this.c.b(strX);
            }
            return x34Var;
        }
        z2 = rq3Var.n0;
        h13 h13Var3 = rq3Var.l0;
        g5aVar2 = rq3Var.k0;
        Map map3 = rq3Var.j0;
        str2 = rq3Var.i0;
        v21Var2 = rq3Var.h0;
        x32.R(obj);
        h13Var2 = h13Var3;
        map2 = map3;
        String str5 = (String) obj;
        if (g5aVar2 == null) {
            g5aVar2 = this.b;
        }
        boolean z3 = z2 && v21Var2.g && c();
        y34 y34Var = new y34();
        y34 y34Var2 = new y34();
        s22.d0(y34Var2, "client", new s4((Object) v21Var2, (Object) g5aVar2, (Object) str5, (byte) 27));
        s22.d0(y34Var2, "user", new e60(z3, (Object) this, (byte) 7));
        y34Var.b(y34Var2.a(), "context");
        h13Var2.b(y34Var);
        x34 x34VarA = y34Var.a();
        String strK = um2.k("https://", v21Var2.e, "/youtubei/v1/", str2);
        yg3 yg3Var = new yg3();
        yg3Var.f(null, strK);
        yg3 yg3VarF = yg3Var.c().f();
        yg3VarF.b("prettyPrint", "false");
        for (Map.Entry entry : map2.entrySet()) {
            yg3VarF.b((String) entry.getKey(), (String) entry.getValue());
        }
        zg3 zg3VarC = yg3VarF.c();
        r81 r81Var = new r81((byte) 14);
        r81Var.X = zg3VarC;
        r81Var.B("POST", ww6.b(x34VarA.toString(), j));
        r81Var.z("User-Agent", v21Var2.b());
        r81Var.z("X-YouTube-Client-Name", String.valueOf((int) v21Var2.b));
        r81Var.z("X-YouTube-Client-Version", v21Var2.c);
        r81Var.z("Origin", v21Var2.a());
        r81Var.z("Referer", v21Var2.a().concat("/"));
        if (str5 != null) {
            r81Var.z("X-Goog-Visitor-Id", str5);
        }
        if (z3) {
            d(r81Var, v21Var2.a());
        }
        df7 df7VarM = r81Var.m();
        rq3Var.h0 = null;
        rq3Var.i0 = str2;
        rq3Var.j0 = null;
        rq3Var.k0 = null;
        rq3Var.l0 = null;
        rq3Var.m0 = str5;
        rq3Var.n0 = z2;
        rq3Var.q0 = 2;
        px1 px1Var = w32.a;
        Object objX0 = rr5.x0(mw1.Z, new as(this, df7VarM, str2, objArr == true ? 1 : 0, (byte) 13), rq3Var);
        if (objX0 != obj2) {
            str3 = str5;
            obj = objX0;
            str4 = str2;
            h34 h34VarD2 = this.f.d((String) obj);
            if (h34VarD2 instanceof x34) {
            }
            if (x34Var != null) {
            }
        }
        return obj2;
    }

    public final boolean c() {
        String str = this.d;
        return str != null && rp8.R(str, "SAPISID", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [g76] */
    public final void d(r81 r81Var, String str) throws NoSuchAlgorithmException {
        String strQ0;
        String str2;
        String str3 = this.d;
        if (str3 == null) {
            return;
        }
        r81Var.z("Cookie", str3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        str.getClass();
        List listR0 = rp8.r0(str3, new char[]{';'});
        ArrayList arrayList = new ArrayList();
        Iterator it = listR0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str4 = (String) it.next();
            int iB0 = rp8.b0(str4, '=', 0, 6);
            strQ0 = iB0 > 0 ? new g76(rp8.D0(str4.substring(0, iB0)).toString(), rp8.D0(str4.substring(iB0 + 1)).toString()) : null;
            if (strQ0 != null) {
                arrayList.add(strQ0);
            }
        }
        Map mapM0 = q65.m0(arrayList);
        String str5 = (String) mapM0.get("SAPISID");
        if (str5 == null) {
            str5 = (String) mapM0.get("__Secure-3PAPISID");
        }
        List<g76> listZ = r55.Z(new g76("SAPISIDHASH", str5), new g76("SAPISID1PHASH", mapM0.get("__Secure-1PAPISID")), new g76("SAPISID3PHASH", mapM0.get("__Secure-3PAPISID")));
        ArrayList arrayList2 = new ArrayList();
        for (g76 g76Var : listZ) {
            String str6 = (String) g76Var.X;
            String str7 = (String) g76Var.Y;
            if (str7 != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bytes = (jCurrentTimeMillis + " " + str7 + " " + str).getBytes(cx0.a);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                str2 = str6 + " " + jCurrentTimeMillis + "_" + rt.R0(bArrDigest, "", new sc3((byte) 22), 30);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        ArrayList arrayList3 = !arrayList2.isEmpty() ? arrayList2 : null;
        strQ0 = arrayList3 != null ? i81.Q0(arrayList3, " ", null, null, null, 62) : null;
        if (strQ0 != null) {
            r81Var.z("Authorization", strQ0);
        }
        r81Var.z("X-Goog-AuthUser", String.valueOf(this.g));
        r81Var.z("X-Origin", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, long j2, f13 f13Var, h13 h13Var, fk1 fk1Var) throws v4a, NoSuchAlgorithmException {
        sq3 sq3Var;
        h13 h13Var2;
        long j3;
        f13 f13Var2;
        String str2;
        sy5 sy5Var;
        if (fk1Var instanceof sq3) {
            sq3Var = (sq3) fk1Var;
            int i = sq3Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sq3Var.o0 = i - Integer.MIN_VALUE;
            } else {
                sq3Var = new sq3(this, fk1Var);
            }
        }
        Object obj = sq3Var.m0;
        jm1 jm1Var = jm1.X;
        int i2 = sq3Var.o0;
        byte b = 0;
        byte b2 = 1;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            if (!c()) {
                throw new v4a(401, "not signed in");
            }
            v21 v21Var = w21.a;
            String strA = v21Var.a();
            r81 r81Var = new r81((byte) 14);
            r81Var.P("https://upload.youtube.com/upload/usermusic/http?authuser=" + this.g);
            r81Var.B("POST", ww6.b("filename=" + str, k));
            r81Var.z("User-Agent", v21Var.b());
            r81Var.z("X-Goog-Upload-Command", "start");
            r81Var.z("X-Goog-Upload-Header-Content-Length", String.valueOf(j2));
            r81Var.z("X-Goog-Upload-Protocol", "resumable");
            d(r81Var, strA);
            df7 df7VarM = r81Var.m();
            ry5 ry5VarA = this.a.a();
            ry5VarA.h = false;
            ry5VarA.i = false;
            sy5 sy5Var2 = new sy5(ry5VarA);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            tq3 tq3Var = new tq3(sy5Var2, df7VarM, ek1Var, b2);
            sq3Var.h0 = f13Var;
            h13Var2 = h13Var;
            sq3Var.i0 = h13Var2;
            sq3Var.j0 = strA;
            sq3Var.k0 = sy5Var2;
            j3 = j2;
            sq3Var.l0 = j3;
            sq3Var.o0 = 1;
            Object objX0 = rr5.x0(mw1Var, tq3Var, sq3Var);
            if (objX0 != jm1Var) {
                f13Var2 = f13Var;
                obj = objX0;
                str2 = strA;
                sy5Var = sy5Var2;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j4 = sq3Var.l0;
        sy5Var = sq3Var.k0;
        str2 = sq3Var.j0;
        h13Var2 = sq3Var.i0;
        f13Var2 = sq3Var.h0;
        x32.R(obj);
        j3 = j4;
        uq3 uq3Var = new uq3(j3, f13Var2, h13Var2);
        r81 r81Var2 = new r81((byte) 14);
        r81Var2.P((String) obj);
        r81Var2.B("POST", uq3Var);
        r81Var2.z("User-Agent", w21.a.b());
        r81Var2.z("X-Goog-Upload-Command", "upload, finalize");
        r81Var2.z("X-Goog-Upload-Offset", "0");
        d(r81Var2, str2);
        df7 df7VarM2 = r81Var2.m();
        px1 px1Var2 = w32.a;
        mw1 mw1Var2 = mw1.Z;
        tq3 tq3Var2 = new tq3(sy5Var, df7VarM2, null, b);
        sq3Var.h0 = null;
        sq3Var.i0 = null;
        sq3Var.j0 = null;
        sq3Var.k0 = null;
        sq3Var.l0 = j3;
        sq3Var.o0 = 2;
        Object objX02 = rr5.x0(mw1Var2, tq3Var2, sq3Var);
        return objX02 == jm1Var ? jm1Var : objX02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0135 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #3 {all -> 0x013a, blocks: (B:38:0x012b, B:41:0x0130, B:43:0x0135, B:37:0x0126), top: B:59:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [mr5] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r6v11, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fk1 fk1Var) throws Throwable {
        vq3 vq3Var;
        or5 or5Var;
        String strA;
        ?? r3;
        Object objX0;
        Object tg7Var;
        wv9 wv9Var = this.c;
        if (fk1Var instanceof vq3) {
            vq3Var = (vq3) fk1Var;
            int i = vq3Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq3Var.k0 = i - Integer.MIN_VALUE;
            } else {
                vq3Var = new vq3(this, fk1Var);
            }
        }
        Object obj = vq3Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = vq3Var.k0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(obj);
                String strA2 = wv9Var.a();
                if (strA2 != null) {
                    return strA2;
                }
                or5Var = this.e;
                vq3Var.h0 = or5Var;
                vq3Var.k0 = 1;
                if (or5Var.d(vq3Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r3 = vq3Var.h0;
                try {
                    x32.R(obj);
                    r3 = r3;
                    tg7Var = (String) obj;
                    r3 = r3;
                } catch (Throwable th) {
                    th = th;
                    try {
                        tg7Var = new tg7(th);
                        r3 = r3;
                        if (tg7Var instanceof tg7) {
                        }
                        strA = (String) tg7Var;
                        if (strA == null) {
                        }
                        or5Var.j(null);
                        return strA;
                    } catch (Throwable th2) {
                        th = th2;
                        or5Var = r3;
                        or5Var.j(null);
                        throw th;
                    }
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                strA = (String) tg7Var;
                if (strA == null) {
                    wv9Var.b(strA);
                    or5Var = r3;
                } else {
                    or5Var = r3;
                    strA = null;
                }
                or5Var.j(null);
                return strA;
            }
            ?? r6 = vq3Var.h0;
            x32.R(obj);
            or5Var = r6;
            strA = wv9Var.a();
            if (strA == null) {
                try {
                    v21 v21Var = w21.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    y34 y34Var = new y34();
                    s22.b0(y34Var, "clientName", v21Var.a);
                    s22.b0(y34Var, "clientVersion", v21Var.c);
                    s22.b0(y34Var, "hl", this.b.a);
                    s22.b0(y34Var, "gl", this.b.b);
                    x34 x34Var = new x34(linkedHashMap);
                    r81 r81Var = new r81((byte) 14);
                    r81Var.P("https://" + v21Var.e + "/youtubei/v1/visitor_id?prettyPrint=false");
                    r81Var.B("POST", ww6.b(x34Var.toString(), j));
                    r81Var.z("User-Agent", v21Var.b());
                    r81Var.z("X-YouTube-Client-Name", String.valueOf((int) v21Var.b));
                    r81Var.z("X-YouTube-Client-Version", v21Var.c);
                    r81Var.z("Origin", v21Var.a());
                    df7 df7VarM = r81Var.m();
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    c7 c7Var = new c7((Object) this, (Object) df7VarM, ek1Var, (byte) 19);
                    vq3Var.h0 = or5Var;
                    vq3Var.k0 = 2;
                    objX0 = rr5.x0(mw1Var, c7Var, vq3Var);
                } catch (Throwable th3) {
                    th = th3;
                    r3 = or5Var;
                    tg7Var = new tg7(th);
                    r3 = r3;
                    if (tg7Var instanceof tg7) {
                    }
                    strA = (String) tg7Var;
                    if (strA == null) {
                    }
                    or5Var.j(null);
                    return strA;
                }
                if (objX0 != jm1Var) {
                    r3 = or5Var;
                    obj = objX0;
                    tg7Var = (String) obj;
                    r3 = r3;
                    if (tg7Var instanceof tg7) {
                    }
                    strA = (String) tg7Var;
                    if (strA == null) {
                    }
                }
                return jm1Var;
            }
            or5Var.j(null);
            return strA;
        } catch (Throwable th4) {
            th = th4;
            or5Var.j(null);
            throw th;
        }
    }
}
