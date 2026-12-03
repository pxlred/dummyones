package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wp implements at3 {
    public static final wp b = new wp(0);
    public static final wp c = new wp(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ wp(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.at3
    public final kg7 a(f94 f94Var) throws Throwable {
        i93 i93Var;
        Throwable th = null;
        switch (this.a) {
            case 0:
                df7 df7Var = (df7) f94Var.i;
                hr7 hr7Var = hr7.a;
                String strG = hr7Var.g();
                if (strG == null || !zp8.G(df7Var.a.d, strG) || df7Var.c.a("X-API-Key") != null) {
                    return f94Var.f(df7Var);
                }
                String strC = hr7Var.c("api.key");
                if (strC == null) {
                    return f94Var.f(df7Var);
                }
                r81 r81VarA = df7Var.a();
                r81VarA.z("X-API-Key", strC);
                return f94Var.f(r81VarA.m());
            case 1:
                e77 e77Var = (e77) f94Var.g;
                synchronized (e77Var) {
                    try {
                        if (!e77Var.r0) {
                            throw new IllegalStateException("released");
                        }
                        if (e77Var.q0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (e77Var.p0) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ij2 ij2Var = e77Var.l0;
                ij2Var.getClass();
                sy5 sy5Var = e77Var.X;
                sy5Var.getClass();
                try {
                    hj2 hj2VarJ = ij2Var.a(f94Var.c, f94Var.d, f94Var.e, sy5Var.D0, sy5Var.j0, !tt3.o0(((df7) f94Var.i).b, "GET")).j(sy5Var, f94Var);
                    ij2Var.getClass();
                    fl flVar = new fl();
                    flVar.Y = e77Var;
                    flVar.Z = ij2Var;
                    flVar.h0 = hj2VarJ;
                    flVar.i0 = hj2VarJ.g();
                    e77Var.o0 = flVar;
                    e77Var.t0 = flVar;
                    synchronized (e77Var) {
                        e77Var.p0 = true;
                        e77Var.q0 = true;
                    }
                    if (!e77Var.s0) {
                        return f94.a(f94Var, 0, flVar, null, 61).f((df7) f94Var.i);
                    }
                    ju1.q("Canceled");
                    return null;
                } catch (IOException e) {
                    ij2Var.b(e);
                    throw new uk7(e);
                } catch (uk7 e2) {
                    ij2Var.b(e2.Y);
                    throw e2;
                }
            default:
                System.currentTimeMillis();
                df7 df7Var2 = (df7) f94Var.i;
                df7Var2.getClass();
                byte b2 = 8;
                xd5 xd5Var = new xd5(df7Var2, th, b2);
                gi0 gi0VarH = df7Var2.f;
                if (gi0VarH == null) {
                    int i = gi0.n;
                    gi0VarH = ah.H(df7Var2.c);
                    df7Var2.f = gi0VarH;
                }
                if (gi0VarH.j) {
                    xd5Var = new xd5(th, th, b2);
                }
                df7 df7Var3 = (df7) xd5Var.Y;
                kg7 kg7Var = (kg7) xd5Var.Z;
                if (df7Var3 == null && kg7Var == null) {
                    return new kg7(df7Var2, wz6.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new i93((String[]) new ArrayList(20).toArray(new String[0])), zn9.c, null, null, null, -1L, System.currentTimeMillis(), null);
                }
                if (df7Var3 == null) {
                    kg7Var.getClass();
                    jg7 jg7VarL = kg7Var.l();
                    kg7 kg7VarG0 = rw.g0(kg7Var);
                    jg7.b(kg7VarG0, "cacheResponse");
                    jg7VarL.i = kg7VarG0;
                    return jg7VarL.a();
                }
                kg7 kg7VarF = f94Var.f(df7Var3);
                if (kg7Var != null) {
                    if (kg7VarF.h0 == 304) {
                        jg7 jg7VarL2 = kg7Var.l();
                        i93 i93Var2 = kg7Var.j0;
                        i93 i93Var3 = kg7VarF.j0;
                        ArrayList arrayList = new ArrayList(20);
                        int size = i93Var2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Throwable th3 = th;
                            String strB = i93Var2.b(i2);
                            String strF = i93Var2.f(i2);
                            if ("Warning".equalsIgnoreCase(strB)) {
                                i93Var = i93Var2;
                                if (zp8.N(strF, "1", false)) {
                                }
                                i2++;
                                th = th3;
                                i93Var2 = i93Var;
                            } else {
                                i93Var = i93Var2;
                            }
                            if ("Content-Length".equalsIgnoreCase(strB) || "Content-Encoding".equalsIgnoreCase(strB) || "Content-Type".equalsIgnoreCase(strB) || !rw.K(strB) || i93Var3.a(strB) == null) {
                                strB.getClass();
                                strF.getClass();
                                arrayList.add(strB);
                                arrayList.add(rp8.D0(strF).toString());
                            }
                            i2++;
                            th = th3;
                            i93Var2 = i93Var;
                        }
                        Throwable th4 = th;
                        int size2 = i93Var3.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            String strB2 = i93Var3.b(i3);
                            if (!"Content-Length".equalsIgnoreCase(strB2) && !"Content-Encoding".equalsIgnoreCase(strB2) && !"Content-Type".equalsIgnoreCase(strB2) && rw.K(strB2)) {
                                String strF2 = i93Var3.f(i3);
                                strB2.getClass();
                                strF2.getClass();
                                arrayList.add(strB2);
                                arrayList.add(rp8.D0(strF2).toString());
                            }
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        tl2 tl2Var = new tl2((byte) 1);
                        n81.w0(strArr, tl2Var.X);
                        jg7VarL2.f = tl2Var;
                        jg7VarL2.k = kg7VarF.o0;
                        jg7VarL2.l = kg7VarF.p0;
                        kg7 kg7VarG02 = rw.g0(kg7Var);
                        jg7.b(kg7VarG02, "cacheResponse");
                        jg7VarL2.i = kg7VarG02;
                        kg7 kg7VarG03 = rw.g0(kg7VarF);
                        jg7.b(kg7VarG03, "networkResponse");
                        jg7VarL2.h = kg7VarG03;
                        jg7VarL2.a();
                        t77 t77Var = kg7VarF.k0;
                        t77Var.getClass();
                        t77Var.close();
                        throw th4;
                    }
                    t77 t77Var2 = kg7Var.k0;
                    if (t77Var2 != null) {
                        zn9.d(t77Var2);
                    }
                }
                jg7 jg7VarL3 = kg7VarF.l();
                kg7 kg7VarG04 = rw.g0(kg7Var);
                jg7.b(kg7VarG04, "cacheResponse");
                jg7VarL3.i = kg7VarG04;
                kg7 kg7VarG05 = rw.g0(kg7VarF);
                jg7.b(kg7VarG05, "networkResponse");
                jg7VarL3.h = kg7VarG05;
                return jg7VarL3.a();
        }
    }
}
