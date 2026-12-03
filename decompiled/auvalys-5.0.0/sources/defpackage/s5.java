package defpackage;

import android.content.Context;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s5 {
    public static final s5 a = new s5();
    public static final ig5 b;
    public static final ig5 c;
    public static volatile sy5 d;
    public static volatile long e;

    static {
        Pattern pattern = ig5.c;
        b = k02.v("application/json");
        c = k02.v("application/gzip");
    }

    public static r81 b(String str) {
        hr7 hr7Var = hr7.a;
        String strF = hr7Var.f();
        String strB = hr7Var.b();
        if (strF == null || strB == null) {
            throw new g6(m7.r0, 0, 6);
        }
        r81 r81Var = new r81((byte) 14);
        r81Var.P(strF + str);
        r81Var.z("User-Agent", strB);
        return r81Var;
    }

    public static /* synthetic */ Object d(s5 s5Var, bq bqVar, String str, String str2, l80 l80Var, boolean z, Map map, fk1 fk1Var, int i) {
        if ((i & 8) != 0) {
            l80Var = null;
        }
        l80 l80Var2 = l80Var;
        if ((i & 16) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            map = he2.X;
        }
        return s5Var.c(bqVar, str, str2, l80Var2, z2, map, fk1Var);
    }

    public static hf7 i(String str) {
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        int length = bytes.length;
        zn9.c(bytes.length, 0L, length);
        return new hf7(b, length, bytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, fk1 fk1Var) {
        h5 h5Var;
        Object tg7Var;
        if (fk1Var instanceof h5) {
            h5Var = (h5) fk1Var;
            int i = h5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                h5Var = new h5(this, fk1Var);
            }
        }
        h5 h5Var2 = h5Var;
        Object objD = h5Var2.h0;
        int i2 = h5Var2.j0;
        List listK1 = null;
        if (i2 == 0) {
            x32.R(objD);
            h5Var2.j0 = 1;
            objD = d(this, bqVar, "GET", "/v1/backup", null, false, null, h5Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objD);
        }
        g5 g5Var = (g5) objD;
        p34 p34Var = k7.a;
        h34 h34VarA = k7.a(g5Var.b);
        x34 x34Var = h34VarA instanceof x34 ? (x34) h34VarA : null;
        if (x34Var != null) {
            Object obj = x34Var.get("backups");
            w24 w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var != null) {
                try {
                    p34 p34Var2 = k7.a;
                    w44 w44VarSerializer = t80.Companion.serializer();
                    w44VarSerializer.getClass();
                    tg7Var = (List) p34Var2.a(new ht(w44VarSerializer), w24Var);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                List list = (List) tg7Var;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!rp8.e0(((t80) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    listK1 = i81.k1(arrayList, new vv2((byte) 5));
                }
            }
        }
        if (listK1 != null) {
            return listK1;
        }
        throw new g6(m7.q0, g5Var.a, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, String str2, l80 l80Var, boolean z, Map map, fk1 fk1Var) throws g6 {
        i5 i5Var;
        bq bqVar2;
        boolean z2;
        g6 g6Var;
        if (fk1Var instanceof i5) {
            i5Var = (i5) fk1Var;
            int i = i5Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i5Var.m0 = i - Integer.MIN_VALUE;
            } else {
                i5Var = new i5(this, fk1Var);
            }
        }
        i5 i5Var2 = i5Var;
        Object objK = i5Var2.k0;
        int i2 = i5Var2.m0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objK);
            try {
                i5Var2.h0 = bqVar;
                i5Var2.j0 = z;
                i5Var2.m0 = 1;
                objK = k(bqVar, str, str2, l80Var, z, map, "application/json", i5Var2);
                if (objK != obj) {
                    bqVar2 = bqVar;
                    z2 = z;
                }
            } catch (g6 e2) {
                e = e2;
                bqVar2 = bqVar;
                z2 = z;
                if (z2) {
                    throw e;
                }
                throw e;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g6Var = i5Var2.i0;
            x32.R(objK);
            throw g6Var;
        }
        z2 = i5Var2.j0;
        bqVar2 = i5Var2.h0;
        try {
            x32.R(objK);
        } catch (g6 e3) {
            e = e3;
            if (z2 || e.X != m7.h0 || e.Y != 401) {
                throw e;
            }
            fb8 fb8Var = fb8.a;
            Context context = bqVar2.a;
            i5Var2.h0 = null;
            i5Var2.i0 = e;
            i5Var2.j0 = z2;
            i5Var2.m0 = 2;
            if (fb8Var.d(context, i5Var2) != obj) {
                g6Var = e;
                throw g6Var;
            }
            return obj;
        }
        return (g5) objK;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, fk1 fk1Var) {
        j5 j5Var;
        if (fk1Var instanceof j5) {
            j5Var = (j5) fk1Var;
            int i = j5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                j5Var = new j5(this, fk1Var);
            }
        }
        j5 j5Var2 = j5Var;
        Object obj = j5Var2.h0;
        int i2 = j5Var2.j0;
        if (i2 == 0) {
            x32.R(obj);
            j5Var2.j0 = 1;
            Object objD = d(this, bqVar, "DELETE", "/v1/users/me", null, false, null, j5Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e2, code lost:
    
        if (defpackage.rr5.x0(r0, r12, r3) == r4) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, t80 t80Var, File file, fk1 fk1Var) throws g6 {
        k5 k5Var;
        bq bqVar2;
        t80 t80Var2;
        File file2;
        File file3;
        bq bqVar3;
        if (fk1Var instanceof k5) {
            k5Var = (k5) fk1Var;
            int i = k5Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k5Var.n0 = i - Integer.MIN_VALUE;
            } else {
                k5Var = new k5(this, fk1Var);
            }
        }
        Object obj = k5Var.l0;
        Object obj2 = jm1.X;
        int i2 = k5Var.n0;
        if (i2 == 0) {
            x32.R(obj);
            hr7 hr7Var = hr7.a;
            if (hr7Var.f() == null || hr7Var.b() == null) {
                throw new g6(m7.r0, 0, 6);
            }
            k5Var.h0 = bqVar;
            k5Var.i0 = t80Var;
            k5Var.j0 = file;
            k5Var.n0 = 1;
            Object objL = l(bqVar, k5Var);
            if (objL != obj2) {
                bqVar2 = bqVar;
                t80Var2 = t80Var;
                file2 = file;
                obj = objL;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g6 g6Var = k5Var.k0;
                x32.R(obj);
                throw g6Var;
            }
            file3 = k5Var.j0;
            bqVar3 = k5Var.h0;
            try {
                x32.R(obj);
                return dj9.a;
            } catch (g6 e2) {
                e = e2;
                file3.delete();
                if (e.X == m7.h0) {
                    throw e;
                }
                throw e;
            }
        }
        File file4 = k5Var.j0;
        t80Var2 = k5Var.i0;
        bq bqVar4 = k5Var.h0;
        x32.R(obj);
        file2 = file4;
        bqVar2 = bqVar4;
        String str = (String) obj;
        if (System.currentTimeMillis() < e) {
            throw new g6(m7.m0, 429, 4);
        }
        String str2 = t80Var2.a;
        if (str2.length() != 0 && str2.length() <= 64) {
            for (int i3 = 0; i3 < str2.length(); i3++) {
                char cCharAt = str2.charAt(i3);
                if ((Character.isLetterOrDigit(cCharAt) && cCharAt < 128) || cCharAt == '_' || cCharAt == '-') {
                }
            }
            String strConcat = "/v1/backup/".concat(str2);
            try {
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                l5 l5Var = new l5(strConcat, str, bqVar2, file2, t80Var2, null, (byte) 0);
                file3 = file2;
                try {
                    k5Var.h0 = bqVar2;
                    k5Var.i0 = null;
                    k5Var.j0 = file3;
                    k5Var.n0 = 2;
                } catch (g6 e3) {
                    e = e3;
                    bqVar3 = bqVar2;
                    file3.delete();
                    if (e.X == m7.h0 || e.Y != 401) {
                        throw e;
                    }
                    fb8 fb8Var = fb8.a;
                    Context context = bqVar3.a;
                    k5Var.h0 = null;
                    k5Var.i0 = null;
                    k5Var.j0 = null;
                    k5Var.k0 = e;
                    k5Var.n0 = 3;
                    if (fb8Var.d(context, k5Var) == obj2) {
                        return obj2;
                    }
                    throw e;
                }
            } catch (g6 e4) {
                e = e4;
                file3 = file2;
            }
        }
        throw new g6(m7.Z, 0, 6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:(1:(6:14|51|52|(1:54)(1:55)|(6:189|58|62|(1:64)|65|(3:70|(1:72)(1:73)|(2:80|(2:94|(5:97|(2:99|(2:101|(1:115)(6:195|106|110|(1:112)|113|(0)(7:193|116|(1:118)(1:122)|124|(1:126)|127|(0)(3:130|(1:132)(1:133)|(2:141|142)(4:135|(1:138)|(1:140)(0)|142)))))(0))|143|(3:147|(1:152)(1:151)|(6:181|155|159|(1:161)|162|(2:167|(1:174))))|175))(5:84|(3:87|(2:199|94)(1:92)|85)|197|93|(0)))))|(1:177)(2:178|179))(2:15|16))(10:17|183|18|19|185|37|52|(0)(0)|(0)|(0)(0)))(1:22))(2:23|(2:25|50)(1:26))|(1:28)(1:30)|29|191|31|32|187|33|(1:201)(7:36|185|37|52|(0)(0)|(0)|(0)(0))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c4, code lost:
    
        r6 = r4;
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        r4 = r2;
        r2 = r5;
        r1 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0295 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017e  */
    /* JADX WARN: Type inference failed for: r6v12, types: [e20] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, String str, String str2, String str3, fk1 fk1Var) {
        m5 m5Var;
        s5 s5Var;
        String str4;
        bq bqVar2;
        ?? r8;
        jm1 jm1Var;
        bq bqVar3;
        String str5;
        g5 g5Var;
        x34 x34Var;
        Object tg7Var;
        by7 by7Var;
        String str6;
        String string;
        String str7;
        String string2;
        Object tg7Var2;
        String host;
        Object tg7Var3;
        Object tg7Var4;
        String strA;
        if (fk1Var instanceof m5) {
            m5Var = (m5) fk1Var;
            int i = m5Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m5Var.m0 = i - Integer.MIN_VALUE;
                s5Var = this;
            } else {
                s5Var = this;
                m5Var = new m5(s5Var, fk1Var);
            }
        }
        m5 m5Var2 = m5Var;
        Object objD = m5Var2.k0;
        int i2 = m5Var2.m0;
        String e20Var = null;
        jm1 jm1Var2 = jm1.X;
        if (i2 == 0) {
            x32.R(objD);
            y34 y34Var = new y34();
            s22.b0(y34Var, "code", str);
            s22.b0(y34Var, "verifier", str2);
            s22.b0(y34Var, "label", str3);
            String string3 = y34Var.a().toString();
            fb8 fb8Var = fb8.a;
            Context context = bqVar.a;
            m5Var2.h0 = bqVar;
            m5Var2.i0 = string3;
            m5Var2.m0 = 1;
            Object objB = fb8Var.b(context, m5Var2);
            if (objB == jm1Var2) {
                return jm1Var2;
            }
            str4 = string3;
            objD = objB;
            bqVar2 = bqVar;
        } else if (i2 == 1) {
            String str8 = m5Var2.i0;
            bqVar2 = m5Var2.h0;
            x32.R(objD);
            str4 = str8;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objD);
                g5Var = (g5) objD;
                p34 p34Var = k7.a;
                h34 h34VarA = k7.a(g5Var.b);
                x34Var = !(h34VarA instanceof x34) ? (x34) h34VarA : null;
                if (x34Var != null) {
                    try {
                        tg7Var = (j7) k7.a.a(j7.Companion.serializer(), x34Var);
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    boolean z = tg7Var instanceof tg7;
                    Object obj = tg7Var;
                    if (z) {
                        obj = null;
                    }
                    j7 j7Var = (j7) obj;
                    if (j7Var != null && (by7Var = j7Var.a) != null) {
                        by7 by7Var2 = !rp8.e0(by7Var.a) ? by7Var : null;
                        if (by7Var2 != null && (str6 = j7Var.b) != null && (string = rp8.D0(str6).toString()) != null) {
                            if (string.length() <= 0 || string.length() > 512) {
                                str7 = null;
                                if (str7 != null) {
                                    Base64.Encoder encoder = o20.a;
                                    String strA2 = o20.a(j7Var.e);
                                    if (strA2 == null) {
                                        String str9 = j7Var.f;
                                        if (str9 != null) {
                                            List listR0 = rp8.r0(str9, new char[]{'.'});
                                            if (listR0.size() != 3 || ((String) listR0.get(1)).length() > 8192) {
                                                strA2 = null;
                                            } else {
                                                try {
                                                    byte[] bArrDecode = Base64.getUrlDecoder().decode(rp8.G0((String) listR0.get(1), '='));
                                                    bArrDecode.getClass();
                                                    tg7Var3 = new String(bArrDecode, cx0.a);
                                                } catch (Throwable th2) {
                                                    tg7Var3 = new tg7(th2);
                                                }
                                                boolean z2 = tg7Var3 instanceof tg7;
                                                Object obj2 = tg7Var3;
                                                if (z2) {
                                                    obj2 = null;
                                                }
                                                String str10 = (String) obj2;
                                                if (str10 != null) {
                                                    try {
                                                        Object objD2 = o20.b.d(str10);
                                                        tg7Var4 = objD2 instanceof x34 ? (x34) objD2 : null;
                                                    } catch (Throwable th3) {
                                                        tg7Var4 = new tg7(th3);
                                                    }
                                                    boolean z3 = tg7Var4 instanceof tg7;
                                                    Object obj3 = tg7Var4;
                                                    if (z3) {
                                                        obj3 = null;
                                                    }
                                                    x34 x34Var2 = (x34) obj3;
                                                    if (x34Var2 != null) {
                                                        Object obj4 = x34Var2.get("email");
                                                        c44 c44Var = obj4 instanceof c44 ? (c44) obj4 : null;
                                                        if (c44Var == null) {
                                                            strA = null;
                                                            strA2 = o20.a(strA);
                                                        } else {
                                                            if (!c44Var.b()) {
                                                                c44Var = null;
                                                            }
                                                            if (c44Var != null) {
                                                                strA = c44Var.a();
                                                            }
                                                            strA2 = o20.a(strA);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    String str11 = strA2;
                                    Base64.Encoder encoder2 = o20.a;
                                    String str12 = j7Var.g;
                                    if (str12 != null && (string2 = rp8.D0(str12).toString()) != null) {
                                        int length = string2.length();
                                        String str13 = (12 > length || length >= 1001) ? null : string2;
                                        if (str13 != null) {
                                            try {
                                                tg7Var2 = new URI(str13);
                                            } catch (Throwable th4) {
                                                tg7Var2 = new tg7(th4);
                                            }
                                            boolean z4 = tg7Var2 instanceof tg7;
                                            Object obj5 = tg7Var2;
                                            if (z4) {
                                                obj5 = null;
                                            }
                                            URI uri = (URI) obj5;
                                            if (uri != null && (host = uri.getHost()) != null) {
                                                String lowerCase = host.toLowerCase(Locale.ROOT);
                                                lowerCase.getClass();
                                                if (tt3.o0(uri.getScheme(), "https") && (lowerCase.equals("googleusercontent.com") || zp8.F(lowerCase, ".googleusercontent.com", false))) {
                                                    e20Var = str13;
                                                }
                                            }
                                        }
                                    }
                                    e20Var = new e20(by7Var2, str7, str11, e20Var);
                                }
                            } else {
                                for (int i3 = 0; i3 < string.length(); i3++) {
                                    char cCharAt = string.charAt(i3);
                                    if (y76.L(cCharAt) || Character.isISOControl(cCharAt)) {
                                        str7 = null;
                                        break;
                                    }
                                }
                                str7 = string;
                                if (str7 != null) {
                                }
                            }
                        }
                    }
                }
                if (e20Var == null) {
                    return e20Var;
                }
                throw new g6(m7.q0, g5Var.a, 4);
            }
            int i4 = m5Var2.j0;
            str5 = m5Var2.i0;
            bqVar3 = m5Var2.h0;
            try {
                x32.R(objD);
                r8 = i4;
                jm1Var = jm1Var2;
            } catch (g6 e2) {
                e = e2;
                r8 = i4;
                jm1Var = jm1Var2;
                if (r8 != 0 || e.X != m7.h0) {
                    throw e;
                }
                hf7 hf7VarI = i(str5);
                m5Var2.h0 = null;
                m5Var2.i0 = null;
                m5Var2.j0 = r8;
                m5Var2.m0 = 3;
                objD = d(this, bqVar3, "POST", "/v1/auth/handoff", hf7VarI, false, null, m5Var2, 32);
                if (objD == jm1Var) {
                    return jm1Var;
                }
                g5Var = (g5) objD;
                p34 p34Var2 = k7.a;
                h34 h34VarA2 = k7.a(g5Var.b);
                if (!(h34VarA2 instanceof x34)) {
                }
                if (x34Var != null) {
                }
                if (e20Var == null) {
                }
            }
            try {
                g5Var = (g5) objD;
            } catch (g6 e3) {
                e = e3;
                if (r8 != 0) {
                }
                throw e;
            }
            p34 p34Var22 = k7.a;
            h34 h34VarA22 = k7.a(g5Var.b);
            if (!(h34VarA22 instanceof x34)) {
            }
            if (x34Var != null) {
            }
            if (e20Var == null) {
            }
        }
        r8 = objD != null ? 1 : 0;
        hf7 hf7VarI2 = i(str4);
        m5Var2.h0 = bqVar2;
        m5Var2.i0 = str4;
        m5Var2.j0 = r8 == true ? 1 : 0;
        m5Var2.m0 = 2;
        bq bqVar4 = bqVar2;
        jm1Var = jm1Var2;
        String str14 = str4;
        Object objD3 = d(s5Var, bqVar4, "POST", "/v1/auth/handoff", hf7VarI2, r8, null, m5Var2, 32);
        if (objD3 == jm1Var) {
            return jm1Var;
        }
        bqVar3 = bqVar4;
        str5 = str14;
        objD = objD3;
        r8 = r8;
        g5Var = (g5) objD;
        p34 p34Var222 = k7.a;
        h34 h34VarA222 = k7.a(g5Var.b);
        if (!(h34VarA222 instanceof x34)) {
        }
        if (x34Var != null) {
        }
        if (e20Var == null) {
        }
    }

    public final sy5 h(bq bqVar) {
        sy5 sy5Var;
        sy5 sy5Var2 = d;
        if (sy5Var2 != null) {
            return sy5Var2;
        }
        synchronized (this) {
            sy5Var = d;
            if (sy5Var == null) {
                ry5 ry5VarA = bqVar.c.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ry5VarA.c(15L, timeUnit);
                ry5VarA.d(30L, timeUnit);
                ry5VarA.e(60L, timeUnit);
                sy5Var = new sy5(ry5VarA);
                d = sy5Var;
            }
        }
        return sy5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(bq bqVar, fk1 fk1Var) {
        n5 n5Var;
        if (fk1Var instanceof n5) {
            n5Var = (n5) fk1Var;
            int i = n5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                n5Var = new n5(this, fk1Var);
            }
        }
        n5 n5Var2 = n5Var;
        Object obj = n5Var2.h0;
        int i2 = n5Var2.j0;
        if (i2 == 0) {
            x32.R(obj);
            hf7 hf7VarI = i("{}");
            n5Var2.j0 = 1;
            Object objD = d(this, bqVar, "POST", "/v1/auth/logout", hf7VarI, false, null, n5Var2, 48);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d9, code lost:
    
        if (r3 == r5) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(bq bqVar, String str, String str2, l80 l80Var, boolean z, Map map, String str3, fk1 fk1Var) throws g6 {
        o5 o5Var;
        String str4;
        boolean z2;
        String str5;
        l80 l80Var2;
        Map map2;
        bq bqVar2;
        String str6;
        String str7;
        if (fk1Var instanceof o5) {
            o5Var = (o5) fk1Var;
            int i = o5Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o5Var.q0 = i - Integer.MIN_VALUE;
            } else {
                o5Var = new o5(this, fk1Var);
            }
        }
        Object objX0 = o5Var.o0;
        Object obj = jm1.X;
        int i2 = o5Var.q0;
        if (i2 == 0) {
            x32.R(objX0);
            hr7 hr7Var = hr7.a;
            if (hr7Var.f() == null || hr7Var.b() == null) {
                throw new g6(m7.r0, 0, 6);
            }
            if (z) {
                o5Var.h0 = bqVar;
                o5Var.i0 = str;
                o5Var.j0 = str2;
                o5Var.k0 = l80Var;
                o5Var.l0 = map;
                str4 = str3;
                o5Var.m0 = str4;
                o5Var.n0 = z;
                o5Var.q0 = 1;
                Object objL = l(bqVar, o5Var);
                if (objL != obj) {
                    str5 = str2;
                    l80Var2 = l80Var;
                    str6 = str;
                    objX0 = objL;
                    z2 = z;
                    map2 = map;
                    bqVar2 = bqVar;
                }
                return obj;
            }
            str4 = str3;
            z2 = z;
            str5 = str2;
            l80Var2 = l80Var;
            map2 = map;
            bqVar2 = bqVar;
            str6 = str;
            str7 = null;
            if (System.currentTimeMillis() >= e) {
                throw new g6(m7.m0, 429, 4);
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            String str8 = str5;
            String str9 = str6;
            String str10 = str4;
            p5 p5Var = new p5(str8, str10, str9, l80Var2, str7, map2, bqVar2, null);
            o5Var.h0 = null;
            o5Var.i0 = null;
            o5Var.j0 = null;
            o5Var.k0 = null;
            o5Var.l0 = null;
            o5Var.m0 = null;
            o5Var.n0 = z2;
            o5Var.q0 = 2;
            objX0 = rr5.x0(mw1Var, p5Var, o5Var);
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(objX0);
                    return (g5) objX0;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = o5Var.n0;
            String str11 = o5Var.m0;
            map2 = o5Var.l0;
            l80Var2 = o5Var.k0;
            str5 = o5Var.j0;
            str6 = o5Var.i0;
            bqVar2 = o5Var.h0;
            x32.R(objX0);
            str4 = str11;
        }
        str7 = (String) objX0;
        if (System.currentTimeMillis() >= e) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(bq bqVar, fk1 fk1Var) throws g6 {
        q5 q5Var;
        String str;
        if (fk1Var instanceof q5) {
            q5Var = (q5) fk1Var;
            int i = q5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                q5Var = new q5(this, fk1Var);
            }
        }
        Object objB = q5Var.h0;
        int i2 = q5Var.j0;
        if (i2 == 0) {
            x32.R(objB);
            fb8 fb8Var = fb8.a;
            Context context = bqVar.a;
            q5Var.j0 = 1;
            objB = fb8Var.b(context, q5Var);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objB);
        }
        hb8 hb8Var = (hb8) objB;
        if (hb8Var == null || (str = hb8Var.c) == null) {
            throw new g6(m7.h0, 0, 6);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(bq bqVar, File file, String str, fk1 fk1Var) {
        r5 r5Var;
        Object tg7Var;
        if (fk1Var instanceof r5) {
            r5Var = (r5) fk1Var;
            int i = r5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                r5Var = new r5(this, fk1Var);
            }
        }
        r5 r5Var2 = r5Var;
        Object objD = r5Var2.j0;
        int i2 = r5Var2.l0;
        t80 t80Var = null;
        if (i2 == 0) {
            x32.R(objD);
            Map mapI0 = q65.i0(new g76("X-Backup-Format", "1"), new g76("X-Backup-Sha256", str));
            file.getClass();
            ff7 ff7Var = new ff7(c, file);
            r5Var2.h0 = file;
            r5Var2.i0 = str;
            r5Var2.l0 = 1;
            objD = d(this, bqVar, "PUT", "/v1/backup", ff7Var, false, mapI0, r5Var2, 16);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = r5Var2.i0;
            file = r5Var2.h0;
            x32.R(objD);
        }
        String str2 = str;
        p34 p34Var = k7.a;
        h34 h34VarA = k7.a(((g5) objD).b);
        x34 x34Var = h34VarA instanceof x34 ? (x34) h34VarA : null;
        if (x34Var != null) {
            try {
                tg7Var = (t80) k7.a.a(t80.Companion.serializer(), x34Var);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            t80 t80Var2 = (t80) tg7Var;
            if (t80Var2 != null && !rp8.e0(t80Var2.a)) {
                t80Var = t80Var2;
            }
        }
        return t80Var == null ? new t80(System.currentTimeMillis(), file.length(), str2) : t80Var;
    }
}
