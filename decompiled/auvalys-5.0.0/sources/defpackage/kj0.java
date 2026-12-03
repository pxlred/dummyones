package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj0 implements at3 {
    public final boolean a;

    public kj0(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c A[Catch: IOException -> 0x00b4, TRY_LEAVE, TryCatch #3 {IOException -> 0x00b4, blocks: (B:46:0x00ac, B:49:0x00b7, B:57:0x00da, B:58:0x00f5, B:62:0x00ff, B:66:0x0138, B:68:0x0149, B:75:0x0162, B:77:0x0166, B:81:0x0173, B:83:0x0186, B:84:0x018e, B:85:0x0198, B:70:0x0153, B:63:0x010c, B:65:0x0132, B:88:0x019b, B:89:0x019e, B:64:0x0110), top: B:102:0x00ac, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153 A[Catch: IOException -> 0x00b4, TryCatch #3 {IOException -> 0x00b4, blocks: (B:46:0x00ac, B:49:0x00b7, B:57:0x00da, B:58:0x00f5, B:62:0x00ff, B:66:0x0138, B:68:0x0149, B:75:0x0162, B:77:0x0166, B:81:0x0173, B:83:0x0186, B:84:0x018e, B:85:0x0198, B:70:0x0153, B:63:0x010c, B:65:0x0132, B:88:0x019b, B:89:0x019e, B:64:0x0110), top: B:102:0x00ac, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0162 A[Catch: IOException -> 0x00b4, TryCatch #3 {IOException -> 0x00b4, blocks: (B:46:0x00ac, B:49:0x00b7, B:57:0x00da, B:58:0x00f5, B:62:0x00ff, B:66:0x0138, B:68:0x0149, B:75:0x0162, B:77:0x0166, B:81:0x0173, B:83:0x0186, B:84:0x018e, B:85:0x0198, B:70:0x0153, B:63:0x010c, B:65:0x0132, B:88:0x019b, B:89:0x019e, B:64:0x0110), top: B:102:0x00ac, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0166 A[Catch: IOException -> 0x00b4, TryCatch #3 {IOException -> 0x00b4, blocks: (B:46:0x00ac, B:49:0x00b7, B:57:0x00da, B:58:0x00f5, B:62:0x00ff, B:66:0x0138, B:68:0x0149, B:75:0x0162, B:77:0x0166, B:81:0x0173, B:83:0x0186, B:84:0x018e, B:85:0x0198, B:70:0x0153, B:63:0x010c, B:65:0x0132, B:88:0x019b, B:89:0x019e, B:64:0x0110), top: B:102:0x00ac, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173 A[Catch: IOException -> 0x00b4, TryCatch #3 {IOException -> 0x00b4, blocks: (B:46:0x00ac, B:49:0x00b7, B:57:0x00da, B:58:0x00f5, B:62:0x00ff, B:66:0x0138, B:68:0x0149, B:75:0x0162, B:77:0x0166, B:81:0x0173, B:83:0x0186, B:84:0x018e, B:85:0x0198, B:70:0x0153, B:63:0x010c, B:65:0x0132, B:88:0x019b, B:89:0x019e, B:64:0x0110), top: B:102:0x00ac, inners: #0 }] */
    @Override // defpackage.at3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kg7 a(f94 f94Var) throws IOException {
        jg7 jg7VarG;
        IOException iOException;
        kg7 kg7VarA;
        int i;
        kg7 kg7VarA2;
        df7 df7Var;
        t77 t77Var;
        fl flVar = (fl) f94Var.h;
        flVar.getClass();
        e77 e77Var = (e77) flVar.Y;
        hj2 hj2Var = (hj2) flVar.h0;
        i77 i77Var = (i77) flVar.i0;
        df7 df7Var2 = (df7) f94Var.i;
        l80 l80Var = df7Var2.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                hj2Var.b(df7Var2);
                boolean z = true;
                try {
                    if (!k02.M(df7Var2.b) || l80Var == null) {
                        e77Var.h(flVar, true, false, null);
                        jg7VarG = null;
                    } else {
                        if ("100-continue".equalsIgnoreCase(df7Var2.c.a("Expect"))) {
                            try {
                                hj2Var.h();
                                jg7VarG = flVar.g(true);
                            } catch (IOException e) {
                                flVar.j(e);
                                throw e;
                            }
                        } else {
                            jg7VarG = null;
                        }
                        if (jg7VarG == null) {
                            l80 l80Var2 = df7Var2.d;
                            l80Var2.getClass();
                            long jC = l80Var2.C();
                            z67 z67Var = new z67(new fj2(flVar, hj2Var.e(df7Var2, jC), jC));
                            l80Var.p0(z67Var);
                            z67Var.close();
                        } else {
                            e77Var.h(flVar, true, false, null);
                            if (i77Var.g == null) {
                                z = false;
                            }
                            if (!z) {
                                hj2Var.g().k();
                            }
                        }
                    }
                    try {
                        hj2Var.c();
                        iOException = null;
                    } catch (IOException e2) {
                        flVar.j(e2);
                        throw e2;
                    }
                } catch (IOException e3) {
                    e = e3;
                    if (!(e instanceof nh1) || !flVar.X) {
                        throw e;
                    }
                    iOException = e;
                    if (jg7VarG == null) {
                    }
                    jg7VarG.a = df7Var2;
                    jg7VarG.e = i77Var.e;
                    jg7VarG.k = jCurrentTimeMillis;
                    jg7VarG.l = System.currentTimeMillis();
                    kg7VarA = jg7VarG.a();
                    i = kg7VarA.h0;
                    if (i != 100) {
                        jg7 jg7VarG2 = flVar.g(false);
                        jg7VarG2.getClass();
                        jg7VarG2.a = df7Var2;
                        jg7VarG2.e = i77Var.e;
                        jg7VarG2.k = jCurrentTimeMillis;
                        jg7VarG2.l = System.currentTimeMillis();
                        kg7VarA = jg7VarG2.a();
                        i = kg7VarA.h0;
                    }
                    if (this.a) {
                        jg7 jg7VarL = kg7VarA.l();
                        try {
                            String strD = kg7.d(kg7VarA, "Content-Type");
                            long jD = hj2Var.d(kg7VarA);
                            jg7VarL.g = new t77(strD, jD, new a77(new gj2(flVar, hj2Var.a(kg7VarA), jD)), (byte) 0);
                            kg7VarA2 = jg7VarL.a();
                        } catch (IOException e4) {
                            flVar.j(e4);
                            throw e4;
                        }
                    }
                    df7Var = kg7VarA2.X;
                    df7Var.getClass();
                    if (!"close".equalsIgnoreCase(df7Var.c.a("Connection"))) {
                        hj2Var.g().k();
                    }
                    if (i != 204) {
                        t77Var = kg7VarA2.k0;
                        if ((t77Var == null ? t77Var.l() : -1L) > 0) {
                        }
                    }
                    return kg7VarA2;
                }
            } catch (IOException e5) {
                flVar.j(e5);
                throw e5;
            }
        } catch (IOException e6) {
            e = e6;
            jg7VarG = null;
            if (!(e instanceof nh1)) {
                throw e;
            }
            throw e;
        }
        if (jg7VarG == null) {
            try {
                jg7VarG = flVar.g(false);
                jg7VarG.getClass();
            } catch (IOException e7) {
                if (iOException == null) {
                    throw e7;
                }
                x32.e(iOException, e7);
                throw iOException;
            }
        }
        jg7VarG.a = df7Var2;
        jg7VarG.e = i77Var.e;
        jg7VarG.k = jCurrentTimeMillis;
        jg7VarG.l = System.currentTimeMillis();
        kg7VarA = jg7VarG.a();
        i = kg7VarA.h0;
        if (i != 100 || (102 <= i && i < 200)) {
            jg7 jg7VarG22 = flVar.g(false);
            jg7VarG22.getClass();
            jg7VarG22.a = df7Var2;
            jg7VarG22.e = i77Var.e;
            jg7VarG22.k = jCurrentTimeMillis;
            jg7VarG22.l = System.currentTimeMillis();
            kg7VarA = jg7VarG22.a();
            i = kg7VarA.h0;
        }
        if (this.a || i != 101) {
            jg7 jg7VarL2 = kg7VarA.l();
            String strD2 = kg7.d(kg7VarA, "Content-Type");
            long jD2 = hj2Var.d(kg7VarA);
            jg7VarL2.g = new t77(strD2, jD2, new a77(new gj2(flVar, hj2Var.a(kg7VarA), jD2)), (byte) 0);
            kg7VarA2 = jg7VarL2.a();
        } else {
            jg7 jg7VarL3 = kg7VarA.l();
            jg7VarL3.g = zn9.c;
            kg7VarA2 = jg7VarL3.a();
        }
        df7Var = kg7VarA2.X;
        df7Var.getClass();
        if (!"close".equalsIgnoreCase(df7Var.c.a("Connection")) || "close".equalsIgnoreCase(kg7.d(kg7VarA2, "Connection"))) {
            hj2Var.g().k();
        }
        if (i != 204 || i == 205) {
            t77Var = kg7VarA2.k0;
            if ((t77Var == null ? t77Var.l() : -1L) > 0) {
                StringBuilder sb = new StringBuilder("HTTP ");
                sb.append(i);
                sb.append(" had non-zero Content-Length: ");
                t77 t77Var2 = kg7VarA2.k0;
                sb.append(t77Var2 != null ? Long.valueOf(t77Var2.l()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return kg7VarA2;
    }
}
