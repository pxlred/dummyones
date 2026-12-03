package defpackage;

import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yu5 implements ho2 {
    public final String a;
    public final j26 b;
    public final sw8 c;
    public final sw8 d;
    public final sw8 e;
    public final aq3 f;
    public final sw8 g;

    public yu5(String str, j26 j26Var, sw8 sw8Var, sw8 sw8Var2, sw8 sw8Var3, aq3 aq3Var, sw8 sw8Var4) {
        this.a = str;
        this.b = j26Var;
        this.c = sw8Var;
        this.d = sw8Var2;
        this.e = sw8Var3;
        this.f = aq3Var;
        this.g = sw8Var4;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str, String str2) {
        String mimeTypeFromExtension;
        if (str2 == null || zp8.N(str2, "text/plain", false)) {
            if (rp8.e0(str)) {
                mimeTypeFromExtension = null;
                if (mimeTypeFromExtension != null) {
                    return mimeTypeFromExtension;
                }
            } else {
                String strY0 = rp8.y0(rp8.y0(str, '#'), '?');
                String strV0 = rp8.v0('.', rp8.v0('/', strY0, strY0), "");
                if (!rp8.e0(strV0)) {
                    String lowerCase = strV0.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    mimeTypeFromExtension = (String) uj5.a.get(lowerCase);
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                    }
                }
                if (mimeTypeFromExtension != null) {
                }
            }
        }
        if (str2 != null) {
            return rp8.w0(str2, ';');
        }
        return null;
    }

    public static void f(bv5 bv5Var) {
        int i = bv5Var.a;
        if ((200 > i || i >= 300) && i != 304) {
            throw new id1(u06.k(i, "HTTP "));
        }
    }

    @Override // defpackage.ho2
    public final Object a(we2 we2Var) {
        xi9 xi9Var = (xi9) this.g.getValue();
        String str = this.b.e;
        xi9Var.getClass();
        return b(we2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a8, code lost:
    
        if (r0 == r12) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa A[Catch: Exception -> 0x0043, TryCatch #3 {Exception -> 0x0043, blocks: (B:15:0x003e, B:81:0x01ab, B:22:0x0052, B:76:0x0187, B:78:0x018b, B:58:0x011e, B:60:0x0124, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:73:0x0167, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:52:0x00ea, B:54:0x00f6, B:48:0x00ce, B:50:0x00d8, B:63:0x0143, B:64:0x014a), top: B:93:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152 A[Catch: Exception -> 0x0043, TryCatch #3 {Exception -> 0x0043, blocks: (B:15:0x003e, B:81:0x01ab, B:22:0x0052, B:76:0x0187, B:78:0x018b, B:58:0x011e, B:60:0x0124, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:73:0x0167, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:52:0x00ea, B:54:0x00f6, B:48:0x00ce, B:50:0x00d8, B:63:0x0143, B:64:0x014a), top: B:93:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187 A[Catch: Exception -> 0x0043, PHI: r0 r1
      0x0187: PHI (r0v30 java.lang.Object) = (r0v20 java.lang.Object), (r0v1 java.lang.Object) binds: [B:74:0x0184, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r1v10 ad7) = (r1v8 ad7), (r1v16 ad7) binds: [B:74:0x0184, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0043, blocks: (B:15:0x003e, B:81:0x01ab, B:22:0x0052, B:76:0x0187, B:78:0x018b, B:58:0x011e, B:60:0x0124, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:73:0x0167, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:52:0x00ea, B:54:0x00f6, B:48:0x00ce, B:50:0x00d8, B:63:0x0143, B:64:0x014a), top: B:93:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018b A[Catch: Exception -> 0x0043, TryCatch #3 {Exception -> 0x0043, blocks: (B:15:0x003e, B:81:0x01ab, B:22:0x0052, B:76:0x0187, B:78:0x018b, B:58:0x011e, B:60:0x0124, B:66:0x014c, B:68:0x0152, B:71:0x0161, B:72:0x0166, B:73:0x0167, B:41:0x00a3, B:43:0x00aa, B:45:0x00b8, B:52:0x00ea, B:54:0x00f6, B:48:0x00ce, B:50:0x00d8, B:63:0x0143, B:64:0x014a), top: B:93:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ek1 ek1Var) throws Exception {
        vu5 vu5Var;
        ad7 ad7VarE;
        j77 j77Var;
        ad7 ad7Var;
        ad7 ad7Var2;
        k77 k77Var;
        ee8 ee8Var;
        if (ek1Var instanceof vu5) {
            vu5Var = (vu5) ek1Var;
            int i = vu5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vu5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                vu5Var = new vu5(this, ek1Var);
            }
        }
        vu5 vu5Var2 = vu5Var;
        Object objA = vu5Var2.j0;
        ad7 ad7Var3 = vu5Var2.l0;
        zr1 zr1Var = zr1.Z;
        sw8 sw8Var = this.c;
        String str = this.a;
        j26 j26Var = this.b;
        ek1 ek1Var2 = null;
        jm1 jm1Var = jm1.X;
        try {
            if (ad7Var3 == 0) {
                ad7VarE = yf9.e(objA);
                if (j26Var.h.X && (k77Var = (k77) this.d.getValue()) != null) {
                    String str2 = j26Var.e;
                    if (str2 == null) {
                        str2 = str;
                    }
                    n32 n32Var = k77Var.b;
                    ci0 ci0Var = ci0.h0;
                    l32 l32VarL = n32Var.l(zh0.g(str2).c("SHA-256").e());
                    if (l32VarL != null) {
                        j77Var = new j77(l32VarL);
                    }
                    ad7VarE.X = j77Var;
                    ad7 ad7Var4 = new ad7();
                    if (j77Var != null) {
                        ap2 ap2VarC = c();
                        l32 l32Var = ((j77) ad7VarE.X).X;
                        if (l32Var.Y) {
                            throw new IllegalStateException("snapshot is closed");
                        }
                        Long l = (Long) ap2VarC.B((v86) l32Var.X.c.get(0)).e;
                        if (l != null && l.longValue() == 0) {
                            return new ee8(g((j77) ad7VarE.X), d(str, null), zr1Var);
                        }
                        bv5 bv5VarI = i((j77) ad7VarE.X);
                        ad7Var4.X = bv5VarI;
                        if (bv5VarI != null) {
                            ui0 ui0Var = (ui0) this.e.getValue();
                            bv5 bv5Var = (bv5) ad7Var4.X;
                            e();
                            vu5Var2.h0 = ad7VarE;
                            vu5Var2.i0 = ad7Var4;
                            vu5Var2.l0 = 1;
                            ((xu1) ui0Var).getClass();
                            si0 si0Var = new si0(bv5Var);
                            if (si0Var == jm1Var) {
                                return jm1Var;
                            }
                            ad7Var2 = ad7Var4;
                            objA = si0Var;
                        }
                    }
                    ad7Var = ad7Var4;
                    if (j26Var.i.X && tt3.o0(Looper.myLooper(), Looper.getMainLooper())) {
                        throw new NetworkOnMainThreadException();
                    }
                    av5 av5VarE = e();
                    ij0 ij0Var = (ij0) sw8Var.getValue();
                    bn bnVar = new bn(ad7VarE, this, ad7Var, av5VarE, (ek1) null);
                    vu5Var2.h0 = ad7VarE;
                    vu5Var2.i0 = null;
                    vu5Var2.l0 = 2;
                    objA = ij0.a(ij0Var.a, av5VarE, bnVar, vu5Var2);
                    if (objA != jm1Var) {
                        ee8Var = (ee8) objA;
                        if (ee8Var == null) {
                        }
                    }
                    return jm1Var;
                }
                j77Var = null;
                ad7VarE.X = j77Var;
                ad7 ad7Var42 = new ad7();
                if (j77Var != null) {
                }
                ad7Var = ad7Var42;
                if (j26Var.i.X) {
                    throw new NetworkOnMainThreadException();
                }
                av5 av5VarE2 = e();
                ij0 ij0Var2 = (ij0) sw8Var.getValue();
                bn bnVar2 = new bn(ad7VarE, this, ad7Var, av5VarE2, (ek1) null);
                vu5Var2.h0 = ad7VarE;
                vu5Var2.i0 = null;
                vu5Var2.l0 = 2;
                objA = ij0.a(ij0Var2.a, av5VarE2, bnVar2, vu5Var2);
                if (objA != jm1Var) {
                }
                return jm1Var;
            }
            if (ad7Var3 == 1) {
                ad7 ad7Var5 = vu5Var2.i0;
                ad7 ad7Var6 = vu5Var2.h0;
                try {
                    x32.R(objA);
                    ad7Var2 = ad7Var5;
                    ad7VarE = ad7Var6;
                } catch (Exception e) {
                    e = e;
                    ad7Var3 = ad7Var6;
                    j77 j77Var2 = (j77) ad7Var3.X;
                    if (j77Var2 != null) {
                        try {
                            yf9.j(j77Var2);
                        } catch (RuntimeException e2) {
                            throw e2;
                        } catch (Exception unused) {
                        }
                    }
                    throw e;
                }
            } else {
                if (ad7Var3 != 2) {
                    if (ad7Var3 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7 ad7Var7 = vu5Var2.h0;
                    x32.R(objA);
                    return (ee8) objA;
                }
                ad7VarE = vu5Var2.h0;
                x32.R(objA);
                ee8Var = (ee8) objA;
                if (ee8Var == null) {
                    return ee8Var;
                }
                ij0 ij0Var3 = (ij0) sw8Var.getValue();
                av5 av5VarE3 = e();
                vs4 vs4Var = new vs4(this, ek1Var2, (byte) 9);
                vu5Var2.h0 = ad7VarE;
                vu5Var2.i0 = null;
                vu5Var2.l0 = 3;
                objA = ij0.a(ij0Var3.a, av5VarE3, vs4Var, vu5Var2);
            }
            si0 si0Var2 = (si0) objA;
            bv5 bv5Var2 = si0Var2.a;
            if (bv5Var2 != null) {
                f(bv5Var2);
                return new ee8(g((j77) ad7VarE.X), d(str, si0Var2.a.d.a()), zr1Var);
            }
            ad7Var = ad7Var2;
            if (j26Var.i.X) {
            }
            av5 av5VarE22 = e();
            ij0 ij0Var22 = (ij0) sw8Var.getValue();
            bn bnVar22 = new bn(ad7VarE, this, ad7Var, av5VarE22, (ek1) null);
            vu5Var2.h0 = ad7VarE;
            vu5Var2.i0 = null;
            vu5Var2.l0 = 2;
            objA = ij0.a(ij0Var22.a, av5VarE22, bnVar22, vu5Var2);
            if (objA != jm1Var) {
            }
            return jm1Var;
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final ap2 c() {
        ap2 ap2Var;
        k77 k77Var = (k77) this.d.getValue();
        return (k77Var == null || (ap2Var = k77Var.a) == null) ? this.b.f : ap2Var;
    }

    public final av5 e() {
        o4 o4Var = zk3.b;
        j26 j26Var = this.b;
        zu5 zu5Var = (zu5) y12.X(j26Var, o4Var);
        zu5Var.getClass();
        e21 e21Var = new e21(zu5Var);
        ri0 ri0Var = j26Var.h;
        boolean z = ri0Var.X;
        boolean z2 = j26Var.i.X && ((zh1) this.f.X).a();
        if (!z2 && z) {
            e21Var.c("only-if-cached, max-stale=2147483647");
        } else if (!z2 || z) {
            if (!z2 && !z) {
                e21Var.c("no-cache, only-if-cached");
            }
        } else if (ri0Var.Y) {
            e21Var.c("no-cache");
        } else {
            e21Var.c("no-cache, no-store");
        }
        String str = (String) y12.X(j26Var, zk3.a);
        zu5 zu5Var2 = new zu5(q65.n0(e21Var.X));
        if (y12.X(j26Var, zk3.c) == null) {
            return new av5(this.a, str, zu5Var2, j26Var.j);
        }
        df5.b();
        return null;
    }

    public final qo2 g(j77 j77Var) {
        l32 l32Var = j77Var.X;
        if (l32Var.Y) {
            qi0.p("snapshot is closed");
            return null;
        }
        v86 v86Var = (v86) l32Var.X.c.get(1);
        ap2 ap2VarC = c();
        String str = this.b.e;
        if (str == null) {
            str = this.a;
        }
        return o42.q(v86Var, ap2VarC, str, j77Var, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(je8 je8Var, fk1 fk1Var) {
        wu5 wu5Var;
        tf0 tf0Var;
        if (fk1Var instanceof wu5) {
            wu5Var = (wu5) fk1Var;
            int i = wu5Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wu5Var.k0 = i - Integer.MIN_VALUE;
            } else {
                wu5Var = new wu5(this, fk1Var);
            }
        }
        Object obj = wu5Var.i0;
        int i2 = wu5Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            tf0 tf0Var2 = new tf0();
            wu5Var.h0 = tf0Var2;
            wu5Var.k0 = 1;
            je8Var.X.J(tf0Var2);
            dj9 dj9Var = dj9.a;
            jm1 jm1Var = jm1.X;
            if (dj9Var == jm1Var) {
                return jm1Var;
            }
            tf0Var = tf0Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tf0Var = wu5Var.h0;
            x32.R(obj);
        }
        return new ge8(tf0Var, c(), null);
    }

    public final bv5 i(j77 j77Var) throws Throwable {
        Throwable th;
        bv5 bv5VarI0;
        try {
            ap2 ap2VarC = c();
            l32 l32Var = j77Var.X;
            if (l32Var.Y) {
                throw new IllegalStateException("snapshot is closed");
            }
            zd8 zd8VarN = ap2VarC.N((v86) l32Var.X.c.get(0));
            zd8VarN.getClass();
            a77 a77Var = new a77(zd8VarN);
            try {
                bv5VarI0 = oz.I0(a77Var);
                try {
                    a77Var.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    a77Var.close();
                } catch (Throwable th4) {
                    x32.e(th3, th4);
                }
                th = th3;
                bv5VarI0 = null;
            }
            if (th == null) {
                return bv5VarI0;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0228 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0257 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [cj4] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(j77 j77Var, bv5 bv5Var, bv5 bv5Var2, fk1 fk1Var) {
        xu5 xu5Var;
        j77 j77Var2;
        bv5 bv5Var3;
        ?? cj4Var;
        cj4 cj4Var2;
        ?? th;
        ?? th2;
        eq2 eq2VarJ;
        je8 je8Var;
        je8 je8Var2;
        n32 n32Var;
        l32 l32VarL;
        j77 j77Var3 = j77Var;
        bv5 bv5Var4 = bv5Var2;
        if (fk1Var instanceof xu5) {
            xu5Var = (xu5) fk1Var;
            int i = xu5Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xu5Var.n0 = i - Integer.MIN_VALUE;
            } else {
                xu5Var = new xu5(this, fk1Var);
            }
        }
        Object ti0Var = xu5Var.l0;
        jm1 jm1Var = jm1.X;
        int i2 = xu5Var.n0;
        j77 j77Var4 = null;
        if (i2 == 0) {
            x32.R(ti0Var);
            if (!this.b.h.Y) {
                if (j77Var3 != null) {
                    try {
                        yf9.j(j77Var3);
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
            ui0 ui0Var = (ui0) this.e.getValue();
            xu5Var.h0 = j77Var3;
            xu5Var.i0 = bv5Var4;
            xu5Var.n0 = 1;
            ((xu1) ui0Var).getClass();
            int i3 = bv5Var4.a;
            if (i3 != 304 || bv5Var == null) {
                j77Var2 = null;
                ti0Var = ((200 > i3 || i3 >= 300) && !xu1.b.contains(new Integer(i3))) ? ti0.b : new ti0(bv5Var4);
            } else {
                zu5 zu5Var = bv5Var.d;
                zu5 zu5Var2 = bv5Var4.d;
                zu5Var.getClass();
                Map map = zu5Var.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), i81.u1((Collection) entry.getValue()));
                }
                for (Map.Entry entry2 : zu5Var2.a.entrySet()) {
                    String str = (String) entry2.getKey();
                    List list = (List) entry2.getValue();
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(lowerCase, i81.u1(list));
                }
                j77Var2 = null;
                ti0Var = new ti0(new bv5(bv5Var4.a, bv5Var4.b, bv5Var4.c, new zu5(q65.n0(linkedHashMap)), null, bv5Var4.f));
            }
            if (ti0Var != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 == 1) {
            bv5 bv5Var5 = xu5Var.i0;
            j77 j77Var5 = xu5Var.h0;
            x32.R(ti0Var);
            bv5Var4 = bv5Var5;
            j77Var3 = j77Var5;
            j77Var2 = null;
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cj4Var2 = xu5Var.k0;
            bv5Var3 = xu5Var.j0;
            bv5Var4 = xu5Var.i0;
            try {
                x32.R(ti0Var);
                eq2 eq2Var = (eq2) cj4Var2.X;
                n32Var = (n32) eq2Var.h0;
                synchronized (n32Var.l0) {
                    eq2Var.q(true);
                    l32VarL = n32Var.l(((k32) eq2Var.Y).a);
                }
                return l32VarL != null ? new j77(l32VarL) : j77Var4;
            } catch (Exception e2) {
                e = e2;
                try {
                    ((eq2) cj4Var2.X).q(false);
                } catch (Exception unused2) {
                }
                je8Var = bv5Var4.e;
                if (je8Var != null) {
                }
                je8Var2 = bv5Var3.e;
                if (je8Var2 != null) {
                }
            }
        }
        bv5Var3 = ((ti0) ti0Var).a;
        if (bv5Var3 == null) {
            return j77Var2;
        }
        if (j77Var3 != null) {
            l32 l32Var = j77Var3.X;
            n32 n32Var2 = l32Var.Z;
            synchronized (n32Var2.l0) {
                l32Var.close();
                eq2VarJ = n32Var2.j(l32Var.X.a);
            }
            cj4Var = eq2VarJ != null ? new cj4(eq2VarJ) : j77Var2;
            if (cj4Var != 0) {
                return j77Var2;
            }
            try {
                c68 c68VarK = c().K(((eq2) cj4Var.X).w(0), false);
                c68VarK.getClass();
                z67 z67Var = new z67(c68VarK);
                try {
                    oz.R0(bv5Var3, z67Var);
                    try {
                        z67Var.close();
                        th = j77Var2;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        z67Var.close();
                    } catch (Throwable th5) {
                        x32.e(th4, th5);
                    }
                    th = th4;
                }
                if (th != 0) {
                    throw th;
                }
                je8 je8Var3 = bv5Var3.e;
                if (je8Var3 != null) {
                    ap2 ap2VarC = c();
                    v86 v86VarW = ((eq2) cj4Var.X).w(1);
                    j77Var4 = j77Var2;
                    xu5Var.h0 = j77Var4;
                    xu5Var.i0 = bv5Var4;
                    xu5Var.j0 = bv5Var3;
                    xu5Var.k0 = cj4Var;
                    xu5Var.n0 = 2;
                    lg0 lg0Var = je8Var3.X;
                    c68 c68VarK2 = ap2VarC.K(v86VarW, false);
                    c68VarK2.getClass();
                    z67 z67Var2 = new z67(c68VarK2);
                    try {
                        tt3.r0(lg0Var.J(z67Var2));
                        try {
                            z67Var2.close();
                            th2 = j77Var4;
                        } catch (Throwable th6) {
                            th2 = th6;
                        }
                    } catch (Throwable th7) {
                        try {
                            z67Var2.close();
                        } catch (Throwable th8) {
                            x32.e(th7, th8);
                        }
                        th2 = th7;
                    }
                    if (th2 != 0) {
                        throw th2;
                    }
                    dj9 dj9Var = dj9.a;
                    if (dj9Var != jm1Var) {
                        cj4Var2 = cj4Var;
                        ti0Var = dj9Var;
                    }
                    return jm1Var;
                }
                j77Var4 = j77Var2;
                cj4Var2 = cj4Var;
            } catch (Exception e3) {
                e = e3;
                cj4Var2 = cj4Var;
                ((eq2) cj4Var2.X).q(false);
                je8Var = bv5Var4.e;
                if (je8Var != null) {
                    try {
                        yf9.j(je8Var);
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused3) {
                    }
                }
                je8Var2 = bv5Var3.e;
                if (je8Var2 != null) {
                    throw e;
                }
                try {
                    yf9.j(je8Var2);
                    throw e;
                } catch (RuntimeException e5) {
                    throw e5;
                } catch (Exception unused4) {
                    throw e;
                }
            }
        } else {
            k77 k77Var = (k77) this.d.getValue();
            if (k77Var != null) {
                String str2 = this.b.e;
                if (str2 == null) {
                    str2 = this.a;
                }
                n32 n32Var3 = k77Var.b;
                ci0 ci0Var = ci0.h0;
                eq2 eq2VarJ2 = n32Var3.j(zh0.g(str2).c("SHA-256").e());
                if (eq2VarJ2 != null) {
                    cj4Var = new cj4(eq2VarJ2);
                }
                if (cj4Var != 0) {
                }
            }
        }
        eq2 eq2Var2 = (eq2) cj4Var2.X;
        n32Var = (n32) eq2Var2.h0;
        synchronized (n32Var.l0) {
        }
    }
}
