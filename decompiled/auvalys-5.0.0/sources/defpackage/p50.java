package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import java.security.SecureRandom;
import java.util.Base64;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p50 {
    public static final p50 a = new p50();
    public static volatile f50 b = f50.Z;
    public static final sj8 c;
    public static final sj8 d;
    public static final sj8 e;
    public static final sj8 f;
    public static volatile wa6 g;
    public static volatile int h;

    static {
        sj8 sj8VarK = k75.k(h50.a);
        c = sj8VarK;
        d = sj8VarK;
        sj8 sj8VarK2 = k75.k(Boolean.FALSE);
        e = sj8VarK2;
        f = sj8VarK2;
    }

    public static void b(bq bqVar, Integer num) {
        ek1 ek1Var = null;
        g = null;
        sj8 sj8Var = c;
        h50 h50Var = h50.a;
        sj8Var.getClass();
        sj8Var.n(null, h50Var);
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, q55.a, null, new vl(2, ek1Var, (byte) 1), 2);
        rr5.Y(bqVar.b, null, null, new i6(bqVar, ek1Var, (byte) 4), 3);
        if (num != null) {
            e86 e86Var = jb9.a;
            String string = bqVar.a.getString(num.intValue());
            string.getClass();
            jb9.b(string, Boolean.TRUE);
        }
    }

    public static boolean d() {
        String strC = hr7.a.c("google.client");
        return !(strC == null || rp8.e0(strC));
    }

    public static void e() {
        sj8 sj8Var = c;
        k50 k50Var = (k50) sj8Var.getValue();
        if (k50Var instanceof i50) {
            i50 i50Var = (i50) k50Var;
            if (i50Var.b) {
                return;
            }
            sj8Var.n(null, new i50(i50Var.a, true));
        }
    }

    public static void f(Activity activity, l50 l50Var, f50 f50Var) {
        f50Var.getClass();
        bq bqVarD = y76.D(activity);
        if (((Boolean) e.getValue()).booleanValue()) {
            e86 e86Var = jb9.a;
            String string = activity.getString(R.string.account_auvalys_unavailable);
            string.getClass();
            jb9.b(string, Boolean.TRUE);
            return;
        }
        sj8 sj8Var = c;
        k50 k50Var = (k50) sj8Var.getValue();
        if (k50Var instanceof j50) {
            return;
        }
        if (!(k50Var instanceof i50) || System.currentTimeMillis() - ((i50) k50Var).a >= 2000) {
            if (!((Boolean) xh1.b.getValue()).booleanValue()) {
                e86 e86Var2 = jb9.a;
                String string2 = activity.getString(R.string.social_err_offline);
                string2.getClass();
                jb9.b(string2, Boolean.TRUE);
                return;
            }
            Base64.Encoder encoder = o20.a;
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            Base64.Encoder encoder2 = o20.a;
            String strEncodeToString = encoder2.encodeToString(bArr);
            strEncodeToString.getClass();
            byte[] bArr2 = new byte[32];
            new SecureRandom().nextBytes(bArr2);
            String strEncodeToString2 = encoder2.encodeToString(bArr2);
            strEncodeToString2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            wa6 wa6Var = new wa6(jCurrentTimeMillis, strEncodeToString, strEncodeToString2);
            g = wa6Var;
            b = f50Var;
            sj8Var.n(null, new i50(jCurrentTimeMillis, false));
            rr5.Y(bqVarD.b, null, null, new o50(bqVarD, wa6Var, activity, l50Var, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, fk1 fk1Var) {
        m50 m50Var;
        if (fk1Var instanceof m50) {
            m50Var = (m50) fk1Var;
            int i = m50Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m50Var.j0 = i - Integer.MIN_VALUE;
            } else {
                m50Var = new m50(this, fk1Var);
            }
        }
        Object obj = m50Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = m50Var.j0;
        ek1 ek1Var = null;
        byte b2 = 1;
        if (i2 == 0) {
            x32.R(obj);
            g = null;
            b8 b8Var = b8.a;
            Context context = bqVar.a;
            m50Var.j0 = 1;
            px1 px1Var = w32.a;
            if (rr5.x0(mw1.Z, new v7(context, ek1Var, b2), m50Var) == jm1Var) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b5  */
    /* JADX WARN: Type inference failed for: r0v16, types: [hb8, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [hb8, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [ek1, f50, hb8, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, String str2, f50 f50Var, fk1 fk1Var) throws g6 {
        n50 n50Var;
        String string;
        String str3;
        String str4;
        Object obj;
        f50 f50Var2;
        f50 f50Var3;
        bq bqVar2;
        hb8 hb8Var;
        by7 by7Var;
        String str5;
        boolean z;
        ?? r0;
        e20 e20Var;
        bq bqVar3;
        f50 f50Var4;
        Object objC;
        String str6;
        f50 f50Var5;
        ?? r02;
        q7 q7Var;
        b8 b8Var;
        Context context;
        String str7;
        String str8;
        q7 q7VarA;
        f50 f50Var6;
        bq bqVar4;
        ?? r03;
        q83 q83Var;
        vl vlVar;
        bq bqVar5;
        Boolean bool;
        String str9;
        String string2;
        bq bqVar6 = bqVar;
        if (fk1Var instanceof n50) {
            n50Var = (n50) fk1Var;
            int i = n50Var.r0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n50Var.r0 = i - Integer.MIN_VALUE;
            } else {
                n50Var = new n50(this, fk1Var);
            }
        }
        n50 n50Var2 = n50Var;
        Object objG = n50Var2.p0;
        jm1 jm1Var = jm1.X;
        byte b2 = 2;
        switch (n50Var2.r0) {
            case 0:
                x32.R(objG);
                Base64.Encoder encoder = o20.a;
                String str10 = Build.MANUFACTURER;
                String str11 = Build.MODEL;
                String strB = o20.b(str10);
                String strB2 = o20.b(str11);
                if (strB2.length() == 0 && strB.length() == 0) {
                    strB = "Android";
                } else if (strB2.length() != 0) {
                    strB = (strB.length() == 0 || zp8.N(strB2, strB, true)) ? strB2 : u06.n(strB, " ", strB2);
                }
                string = rp8.D0(rp8.A0(40, strB)).toString();
                fb8 fb8Var = fb8.a;
                Context context2 = bqVar6.a;
                n50Var2.h0 = bqVar6;
                str3 = str;
                n50Var2.i0 = str3;
                n50Var2.j0 = str2;
                n50Var2.k0 = f50Var;
                n50Var2.l0 = string;
                n50Var2.r0 = 1;
                Object objB = fb8Var.b(context2, n50Var2);
                if (objB != jm1Var) {
                    str4 = str2;
                    obj = objB;
                    f50Var2 = f50Var;
                    hb8 hb8Var2 = (hb8) obj;
                    s5 s5Var = s5.a;
                    n50Var2.h0 = bqVar6;
                    n50Var2.i0 = null;
                    n50Var2.j0 = null;
                    n50Var2.k0 = f50Var2;
                    n50Var2.l0 = null;
                    n50Var2.m0 = hb8Var2;
                    n50Var2.r0 = 2;
                    bq bqVar7 = bqVar6;
                    objG = s5Var.g(bqVar7, str3, str4, string, n50Var2);
                    if (objG != jm1Var) {
                        f50Var3 = f50Var2;
                        bqVar2 = bqVar7;
                        hb8Var = hb8Var2;
                        e20 e20Var2 = (e20) objG;
                        by7Var = e20Var2.a;
                        if (by7Var.d) {
                            throw new g6(m7.q0, 0, 6);
                        }
                        String str12 = by7Var.b;
                        if (rp8.e0(str12)) {
                            String str13 = hb8Var != null ? hb8Var.b : null;
                            if (str13 == null) {
                                str13 = "";
                            }
                            str12 = str13;
                        }
                        fb8 fb8Var2 = fb8.a;
                        Context context3 = bqVar2.a;
                        by7 by7Var2 = e20Var2.a;
                        String str14 = by7Var2.a;
                        String str15 = e20Var2.b;
                        Long l = new Long(by7Var2.c);
                        if (l.longValue() <= 0) {
                            l = null;
                        }
                        long jLongValue = l != null ? l.longValue() : System.currentTimeMillis();
                        by7 by7Var3 = e20Var2.a;
                        String str16 = by7Var3.e;
                        String str17 = by7Var3.f;
                        String str18 = by7Var3.g;
                        n50Var2.h0 = bqVar2;
                        n50Var2.i0 = null;
                        n50Var2.j0 = null;
                        n50Var2.k0 = f50Var3;
                        n50Var2.l0 = null;
                        n50Var2.m0 = null;
                        n50Var2.n0 = e20Var2;
                        n50Var2.o0 = str12;
                        n50Var2.r0 = 3;
                        f50 f50Var7 = f50Var3;
                        str5 = str12;
                        z = true;
                        bq bqVar8 = bqVar2;
                        r0 = 0;
                        if (fb8Var2.a(context3, str14, str5, str15, jLongValue, str16, str17, str18, n50Var2) != jm1Var) {
                            e20Var = e20Var2;
                            bqVar3 = bqVar8;
                            f50Var4 = f50Var7;
                            x51 x51Var = x51.a;
                            x51.h(z);
                            b8 b8Var2 = b8.a;
                            Context context4 = bqVar3.a;
                            n50Var2.h0 = bqVar3;
                            n50Var2.i0 = r0;
                            n50Var2.j0 = r0;
                            n50Var2.k0 = f50Var4;
                            n50Var2.l0 = r0;
                            n50Var2.m0 = r0;
                            n50Var2.n0 = e20Var;
                            n50Var2.o0 = str5;
                            n50Var2.r0 = 4;
                            objC = b8Var2.c(context4, n50Var2);
                            if (objC != jm1Var) {
                                str6 = str5;
                                f50Var5 = f50Var4;
                                objG = objC;
                                r02 = r0;
                                q7Var = (q7) objG;
                                if (q7Var != null || !tt3.o0(q7Var.a, e20Var.a.a)) {
                                    q7Var = r02;
                                }
                                b8Var = b8.a;
                                context = bqVar3.a;
                                q7 q7Var2 = q7Var != null ? new q7(e20Var.a.a, "", null, null, 0L, false, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null) : q7Var;
                                str7 = e20Var.c;
                                if (str7 == null) {
                                    if (q7Var != null) {
                                        str7 = q7Var.c;
                                    } else {
                                        str8 = r02;
                                        String str19 = e20Var.d;
                                        q7VarA = q7.a(q7Var2, str6, str8, str19 == null ? q7Var != null ? q7Var.d : r02 : str19, System.currentTimeMillis(), false, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null, 131009);
                                        n50Var2.h0 = bqVar3;
                                        n50Var2.i0 = r02;
                                        n50Var2.j0 = r02;
                                        n50Var2.k0 = f50Var5;
                                        n50Var2.l0 = r02;
                                        n50Var2.m0 = r02;
                                        n50Var2.n0 = e20Var;
                                        n50Var2.o0 = r02;
                                        n50Var2.r0 = 5;
                                        if (b8Var.e(context, q7VarA, n50Var2) != jm1Var) {
                                            f50Var6 = f50Var5;
                                            bqVar4 = bqVar3;
                                            r03 = r02;
                                            x51 x51Var2 = x51.a;
                                            x51.b(bqVar4);
                                            h++;
                                            sj8 sj8Var = c;
                                            g50 g50Var = new g50(h, f50Var6);
                                            sj8Var.getClass();
                                            sj8Var.n(r03, g50Var);
                                            px1 px1Var = w32.a;
                                            q83Var = q55.a;
                                            vlVar = new vl(b2, r03, b2);
                                            n50Var2.h0 = bqVar4;
                                            n50Var2.i0 = r03;
                                            n50Var2.j0 = r03;
                                            n50Var2.k0 = r03;
                                            n50Var2.l0 = r03;
                                            n50Var2.m0 = r03;
                                            n50Var2.n0 = e20Var;
                                            n50Var2.o0 = r03;
                                            n50Var2.r0 = 6;
                                            if (rr5.x0(q83Var, vlVar, n50Var2) != jm1Var) {
                                                bqVar5 = bqVar4;
                                                bool = r03;
                                                e86 e86Var = jb9.a;
                                                str9 = e20Var.c;
                                                if (str9 != null || (string2 = bqVar5.a.getString(R.string.account_auvalys_signed_in_as, str9)) == null) {
                                                    string2 = bqVar5.a.getString(R.string.account_auvalys_signed_in);
                                                    string2.getClass();
                                                }
                                                jb9.b(string2, bool);
                                                q41 q41Var = q41.a;
                                                bqVar5.getClass();
                                                q41Var.c(bqVar5);
                                                return dj9.a;
                                            }
                                        }
                                    }
                                }
                                str8 = str7;
                                String str192 = e20Var.d;
                                q7VarA = q7.a(q7Var2, str6, str8, str192 == null ? q7Var != null ? q7Var.d : r02 : str192, System.currentTimeMillis(), false, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null, 131009);
                                n50Var2.h0 = bqVar3;
                                n50Var2.i0 = r02;
                                n50Var2.j0 = r02;
                                n50Var2.k0 = f50Var5;
                                n50Var2.l0 = r02;
                                n50Var2.m0 = r02;
                                n50Var2.n0 = e20Var;
                                n50Var2.o0 = r02;
                                n50Var2.r0 = 5;
                                if (b8Var.e(context, q7VarA, n50Var2) != jm1Var) {
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                String str20 = n50Var2.l0;
                f50Var2 = n50Var2.k0;
                str4 = n50Var2.j0;
                str3 = n50Var2.i0;
                bq bqVar9 = n50Var2.h0;
                x32.R(objG);
                string = str20;
                bqVar6 = bqVar9;
                obj = objG;
                hb8 hb8Var22 = (hb8) obj;
                s5 s5Var2 = s5.a;
                n50Var2.h0 = bqVar6;
                n50Var2.i0 = null;
                n50Var2.j0 = null;
                n50Var2.k0 = f50Var2;
                n50Var2.l0 = null;
                n50Var2.m0 = hb8Var22;
                n50Var2.r0 = 2;
                bq bqVar72 = bqVar6;
                objG = s5Var2.g(bqVar72, str3, str4, string, n50Var2);
                if (objG != jm1Var) {
                }
                return jm1Var;
            case 2:
                hb8Var = n50Var2.m0;
                f50 f50Var8 = n50Var2.k0;
                bq bqVar10 = n50Var2.h0;
                x32.R(objG);
                f50Var3 = f50Var8;
                bqVar2 = bqVar10;
                e20 e20Var22 = (e20) objG;
                by7Var = e20Var22.a;
                if (by7Var.d) {
                }
                break;
            case 3:
                String str21 = n50Var2.o0;
                e20Var = n50Var2.n0;
                f50 f50Var9 = n50Var2.k0;
                bqVar3 = n50Var2.h0;
                x32.R(objG);
                z = true;
                f50Var4 = f50Var9;
                str5 = str21;
                r0 = 0;
                x51 x51Var3 = x51.a;
                x51.h(z);
                b8 b8Var22 = b8.a;
                Context context42 = bqVar3.a;
                n50Var2.h0 = bqVar3;
                n50Var2.i0 = r0;
                n50Var2.j0 = r0;
                n50Var2.k0 = f50Var4;
                n50Var2.l0 = r0;
                n50Var2.m0 = r0;
                n50Var2.n0 = e20Var;
                n50Var2.o0 = str5;
                n50Var2.r0 = 4;
                objC = b8Var22.c(context42, n50Var2);
                if (objC != jm1Var) {
                }
                return jm1Var;
            case 4:
                String str22 = n50Var2.o0;
                e20Var = n50Var2.n0;
                f50Var5 = n50Var2.k0;
                bqVar3 = n50Var2.h0;
                x32.R(objG);
                str6 = str22;
                r02 = 0;
                q7Var = (q7) objG;
                if (q7Var != null) {
                    break;
                }
                q7Var = r02;
                b8Var = b8.a;
                context = bqVar3.a;
                if (q7Var != null) {
                }
                str7 = e20Var.c;
                if (str7 == null) {
                }
                str8 = str7;
                String str1922 = e20Var.d;
                q7VarA = q7.a(q7Var2, str6, str8, str1922 == null ? q7Var != null ? q7Var.d : r02 : str1922, System.currentTimeMillis(), false, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null, 131009);
                n50Var2.h0 = bqVar3;
                n50Var2.i0 = r02;
                n50Var2.j0 = r02;
                n50Var2.k0 = f50Var5;
                n50Var2.l0 = r02;
                n50Var2.m0 = r02;
                n50Var2.n0 = e20Var;
                n50Var2.o0 = r02;
                n50Var2.r0 = 5;
                if (b8Var.e(context, q7VarA, n50Var2) != jm1Var) {
                }
                return jm1Var;
            case 5:
                e20 e20Var3 = n50Var2.n0;
                f50 f50Var10 = n50Var2.k0;
                bqVar4 = n50Var2.h0;
                x32.R(objG);
                f50Var6 = f50Var10;
                e20Var = e20Var3;
                r03 = 0;
                x51 x51Var22 = x51.a;
                x51.b(bqVar4);
                h++;
                sj8 sj8Var2 = c;
                g50 g50Var2 = new g50(h, f50Var6);
                sj8Var2.getClass();
                sj8Var2.n(r03, g50Var2);
                px1 px1Var2 = w32.a;
                q83Var = q55.a;
                vlVar = new vl(b2, r03, b2);
                n50Var2.h0 = bqVar4;
                n50Var2.i0 = r03;
                n50Var2.j0 = r03;
                n50Var2.k0 = r03;
                n50Var2.l0 = r03;
                n50Var2.m0 = r03;
                n50Var2.n0 = e20Var;
                n50Var2.o0 = r03;
                n50Var2.r0 = 6;
                if (rr5.x0(q83Var, vlVar, n50Var2) != jm1Var) {
                }
                return jm1Var;
            case 6:
                e20 e20Var4 = n50Var2.n0;
                bqVar5 = n50Var2.h0;
                x32.R(objG);
                e20Var = e20Var4;
                bool = null;
                e86 e86Var2 = jb9.a;
                str9 = e20Var.c;
                if (str9 != null) {
                    string2 = bqVar5.a.getString(R.string.account_auvalys_signed_in);
                    string2.getClass();
                    break;
                }
                jb9.b(string2, bool);
                q41 q41Var2 = q41.a;
                bqVar5.getClass();
                q41Var2.c(bqVar5);
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
