package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ue0 implements at3 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public ue0(t tVar) {
        tVar.getClass();
        this.b = tVar;
    }

    public static int d(kg7 kg7Var, int i) throws NumberFormatException {
        String strD = kg7.d(kg7Var, "Retry-After");
        if (strD == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strD).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strD);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // defpackage.at3
    public final kg7 a(f94 f94Var) {
        boolean z;
        t77 t77Var;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        kv0 kv0Var;
        switch (this.a) {
            case 0:
                t tVar = (t) this.b;
                df7 df7Var = (df7) f94Var.i;
                r81 r81VarA = df7Var.a();
                zg3 zg3Var = df7Var.a;
                i93 i93Var = df7Var.c;
                l80 l80Var = df7Var.d;
                long j = -1;
                if (l80Var != null) {
                    ig5 ig5VarD = l80Var.D();
                    if (ig5VarD != null) {
                        r81VarA.z("Content-Type", ig5VarD.a);
                    }
                    long jC = l80Var.C();
                    if (jC != -1) {
                        r81VarA.z("Content-Length", String.valueOf(jC));
                        ((tl2) r81VarA.Z).p("Transfer-Encoding");
                    } else {
                        r81VarA.z("Transfer-Encoding", "chunked");
                        ((tl2) r81VarA.Z).p("Content-Length");
                    }
                }
                if (i93Var.a("Host") == null) {
                    z = false;
                    r81VarA.z("Host", zn9.w(zg3Var, false));
                } else {
                    z = false;
                }
                if (i93Var.a("Connection") == null) {
                    r81VarA.z("Connection", "Keep-Alive");
                }
                if (i93Var.a("Accept-Encoding") == null && i93Var.a("Range") == null) {
                    r81VarA.z("Accept-Encoding", "gzip");
                    z = true;
                }
                zg3Var.getClass();
                if (i93Var.a("User-Agent") == null) {
                    r81VarA.z("User-Agent", "okhttp/4.12.0");
                }
                kg7 kg7VarF = f94Var.f(r81VarA.m());
                i93 i93Var2 = kg7VarF.j0;
                xg3.b(tVar, zg3Var, i93Var2);
                jg7 jg7VarL = kg7VarF.l();
                jg7VarL.a = df7Var;
                if (z && "gzip".equalsIgnoreCase(kg7.d(kg7VarF, "Content-Encoding")) && xg3.a(kg7VarF) && (t77Var = kg7VarF.k0) != null) {
                    a83 a83Var = new a83(t77Var.s0());
                    tl2 tl2VarC = i93Var2.c();
                    tl2VarC.p("Content-Encoding");
                    tl2VarC.p("Content-Length");
                    jg7VarL.f = tl2VarC.k().c();
                    jg7VarL.g = new t77(kg7.d(kg7VarF, "Content-Type"), j, new a77(a83Var), (byte) 0);
                }
                return jg7VarL.a();
            default:
                df7 df7Var2 = (df7) f94Var.i;
                e77 e77Var = (e77) f94Var.g;
                List listA1 = ge2.X;
                kg7 kg7Var = null;
                int i = 0;
                df7 df7VarB = df7Var2;
                while (true) {
                    boolean z2 = true;
                    while (true) {
                        df7VarB.getClass();
                        if (e77Var.o0 != null) {
                            qi0.p("Check failed.");
                            return null;
                        }
                        synchronized (e77Var) {
                            try {
                                if (e77Var.q0) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (e77Var.p0) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            id2 id2Var = e77Var.h0;
                            zg3 zg3Var2 = df7VarB.a;
                            sy5 sy5Var = e77Var.X;
                            if (zg3Var2.i) {
                                SSLSocketFactory sSLSocketFactory2 = sy5Var.s0;
                                if (sSLSocketFactory2 == null) {
                                    qi0.p("CLEARTEXT-only client");
                                    return null;
                                }
                                HostnameVerifier hostnameVerifier2 = sy5Var.w0;
                                kv0Var = sy5Var.x0;
                                sSLSocketFactory = sSLSocketFactory2;
                                hostnameVerifier = hostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                kv0Var = null;
                            }
                            e77Var.l0 = new ij2(id2Var, new ra(zg3Var2.d, zg3Var2.e, sy5Var.o0, sy5Var.r0, sSLSocketFactory, hostnameVerifier, kv0Var, sy5Var.q0, sy5Var.v0, sy5Var.u0, sy5Var.p0), e77Var);
                        }
                        try {
                            if (e77Var.s0) {
                                throw new IOException("Canceled");
                            }
                            try {
                                try {
                                    kg7 kg7VarF2 = f94Var.f(df7VarB);
                                    if (kg7Var != null) {
                                        jg7 jg7VarL2 = kg7VarF2.l();
                                        jg7 jg7VarL3 = kg7Var.l();
                                        jg7VarL3.g = null;
                                        kg7 kg7VarA = jg7VarL3.a();
                                        if (kg7VarA.k0 != null) {
                                            throw new IllegalArgumentException("priorResponse.body != null");
                                        }
                                        jg7VarL2.j = kg7VarA;
                                        kg7VarF2 = jg7VarL2.a();
                                    }
                                    kg7Var = kg7VarF2;
                                    df7VarB = b(kg7Var, e77Var.o0);
                                    if (df7VarB == null) {
                                        e77Var.f(false);
                                        return kg7Var;
                                    }
                                    t77 t77Var2 = kg7Var.k0;
                                    if (t77Var2 != null) {
                                        zn9.d(t77Var2);
                                    }
                                    i++;
                                    if (i > 20) {
                                        throw new ProtocolException("Too many follow-up requests: " + i);
                                    }
                                    e77Var.f(true);
                                } catch (uk7 e) {
                                    boolean zC = c(e.Y, e77Var, df7VarB, false);
                                    IOException iOException = e.X;
                                    if (!zC) {
                                        Iterator it = listA1.iterator();
                                        while (it.hasNext()) {
                                            x32.e(iOException, (Exception) it.next());
                                        }
                                        throw iOException;
                                    }
                                    listA1 = i81.a1(iOException, listA1);
                                    e77Var.f(true);
                                }
                            } catch (IOException e2) {
                                if (!c(e2, e77Var, df7VarB, !(e2 instanceof nh1))) {
                                    Iterator it2 = listA1.iterator();
                                    while (it2.hasNext()) {
                                        x32.e(e2, (Exception) it2.next());
                                    }
                                    throw e2;
                                }
                                listA1 = i81.a1(e2, listA1);
                                e77Var.f(true);
                            }
                        } catch (Throwable th2) {
                            e77Var.f(true);
                            throw th2;
                        }
                        z2 = false;
                    }
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public df7 b(kg7 kg7Var, fl flVar) throws ProtocolException {
        yg3 yg3Var;
        kg7 kg7Var2;
        i77 i77Var;
        sk7 sk7Var = (flVar == null || (i77Var = (i77) flVar.i0) == null) ? null : i77Var.b;
        int i = kg7Var.h0;
        String str = kg7Var.X.b;
        if (i == 307 || i == 308) {
            sy5 sy5Var = (sy5) this.b;
            if (sy5Var.l0) {
                String strD = kg7.d(kg7Var, "Location");
                df7 df7Var = kg7Var.X;
                if (strD != null) {
                    zg3 zg3Var = df7Var.a;
                    zg3Var.getClass();
                    try {
                        yg3Var = new yg3();
                        yg3Var.f(zg3Var, strD);
                    } catch (IllegalArgumentException unused) {
                        yg3Var = null;
                    }
                    zg3 zg3VarC = yg3Var != null ? yg3Var.c() : null;
                    if (zg3VarC != null && (tt3.o0(zg3VarC.a, df7Var.a.a) || sy5Var.m0)) {
                        r81 r81VarA = df7Var.a();
                        if (k02.M(str)) {
                            int i2 = kg7Var.h0;
                            boolean z = str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                            if (str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                r81VarA.B(str, z ? df7Var.d : null);
                            } else {
                                r81VarA.B("GET", null);
                            }
                            if (!z) {
                                ((tl2) r81VarA.Z).p("Transfer-Encoding");
                                ((tl2) r81VarA.Z).p("Content-Length");
                                ((tl2) r81VarA.Z).p("Content-Type");
                            }
                        }
                        if (!zn9.a(df7Var.a, zg3VarC)) {
                            ((tl2) r81VarA.Z).p("Authorization");
                        }
                        r81VarA.X = zg3VarC;
                        return r81VarA.m();
                    }
                }
            }
        } else {
            if (i == 401) {
                ((sy5) this.b).k0.getClass();
                return null;
            }
            if (i != 421) {
                if (i == 503) {
                    kg7 kg7Var3 = kg7Var.n0;
                    if ((kg7Var3 == null || kg7Var3.h0 != 503) && d(kg7Var, Integer.MAX_VALUE) == 0) {
                        return kg7Var.X;
                    }
                } else {
                    if (i == 407) {
                        sk7Var.getClass();
                        if (sk7Var.b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        ((sy5) this.b).q0.c(sk7Var, kg7Var);
                        return null;
                    }
                    if (i != 408) {
                        switch (i) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                return null;
                        }
                    } else if (((sy5) this.b).j0 && (((kg7Var2 = kg7Var.n0) == null || kg7Var2.h0 != 408) && d(kg7Var, 0) <= 0)) {
                        return kg7Var.X;
                    }
                }
            } else if (flVar != null && !tt3.o0(((ij2) flVar.Z).b.h.d, ((i77) flVar.i0).b.a.h.d)) {
                i77 i77Var2 = (i77) flVar.i0;
                synchronized (i77Var2) {
                    i77Var2.k = true;
                }
                return kg7Var.X;
            }
        }
        return null;
    }

    public boolean c(IOException iOException, e77 e77Var, df7 df7Var, boolean z) {
        boolean zD;
        o80 o80Var;
        i77 i77Var;
        if (((sy5) this.b).j0 && ((!z || !(iOException instanceof FileNotFoundException)) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && !z))) {
            ij2 ij2Var = e77Var.l0;
            ij2Var.getClass();
            int i = ij2Var.f;
            if (i == 0 && ij2Var.g == 0 && ij2Var.h == 0) {
                zD = false;
            } else if (ij2Var.i != null) {
                zD = true;
            } else {
                sk7 sk7Var = null;
                if (i <= 1 && ij2Var.g <= 1 && ij2Var.h <= 0 && (i77Var = ij2Var.c.m0) != null) {
                    synchronized (i77Var) {
                        if (i77Var.l == 0 && zn9.a(i77Var.b.a.h, ij2Var.b.h)) {
                            sk7Var = i77Var.b;
                        }
                    }
                }
                if (sk7Var != null) {
                    ij2Var.i = sk7Var;
                } else {
                    jd1 jd1Var = ij2Var.d;
                    if ((jd1Var == null || !jd1Var.m()) && (o80Var = ij2Var.e) != null) {
                        zD = o80Var.d();
                    }
                }
                zD = true;
            }
            if (zD) {
                return true;
            }
        }
        return false;
    }

    public ue0(sy5 sy5Var) {
        sy5Var.getClass();
        this.b = sy5Var;
    }
}
