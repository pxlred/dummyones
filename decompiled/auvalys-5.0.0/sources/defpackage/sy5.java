package defpackage;

import java.net.ProxySelector;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy5 implements Cloneable {
    public static final List G0 = zn9.l(wz6.HTTP_2, wz6.HTTP_1_1);
    public static final List H0 = zn9.l(ph1.e, ph1.f);
    public final int A0;
    public final int B0;
    public final int C0;
    public final int D0;
    public final short E0;
    public final ag7 F0;
    public final aj0 X;
    public final n85 Y;
    public final List Z;
    public final List h0;
    public final w57 i0;
    public final boolean j0;
    public final n69 k0;
    public final boolean l0;
    public final boolean m0;
    public final t n0;
    public final u02 o0;
    public final ProxySelector p0;
    public final p20 q0;
    public final SocketFactory r0;
    public final SSLSocketFactory s0;
    public final X509TrustManager t0;
    public final List u0;
    public final List v0;
    public final HostnameVerifier w0;
    public final kv0 x0;
    public final k75 y0;
    public final int z0;

    /* JADX WARN: Type inference failed for: r1v9, types: [int, short] */
    public sy5(ry5 ry5Var) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        SSLSocketFactory sSLSocketFactoryL;
        X509TrustManager x509TrustManagerM;
        k75 k75VarB;
        this.X = ry5Var.a;
        this.Y = ry5Var.b;
        this.Z = zn9.x(ry5Var.c);
        this.h0 = zn9.x(ry5Var.d);
        this.i0 = ry5Var.e;
        this.j0 = ry5Var.f;
        this.k0 = ry5Var.g;
        this.l0 = ry5Var.h;
        this.m0 = ry5Var.i;
        this.n0 = ry5Var.j;
        this.o0 = ry5Var.k;
        ProxySelector proxySelector = ry5Var.l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.p0 = proxySelector == null ? bx5.a : proxySelector;
        this.q0 = ry5Var.m;
        this.r0 = ry5Var.n;
        List list = ry5Var.q;
        this.u0 = list;
        this.v0 = ry5Var.r;
        this.w0 = ry5Var.s;
        this.z0 = ry5Var.v;
        this.A0 = ry5Var.w;
        this.B0 = ry5Var.x;
        this.C0 = ry5Var.y;
        this.D0 = ry5Var.z;
        this.E0 = ry5Var.A;
        ag7 ag7Var = ry5Var.B;
        this.F0 = ag7Var == null ? new ag7() : ag7Var;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ph1) it.next()).a) {
                    sSLSocketFactoryL = ry5Var.o;
                    if (sSLSocketFactoryL != null) {
                        this.s0 = sSLSocketFactoryL;
                        k75VarB = ry5Var.u;
                        k75VarB.getClass();
                        this.y0 = k75VarB;
                        x509TrustManagerM = ry5Var.p;
                        x509TrustManagerM.getClass();
                        this.t0 = x509TrustManagerM;
                        kv0 kv0Var = ry5Var.t;
                        kv0Var.getClass();
                        this.x0 = tt3.o0(kv0Var.b, k75VarB) ? kv0Var : new kv0(kv0Var.a, k75VarB);
                    } else {
                        ce6 ce6Var = ce6.a;
                        x509TrustManagerM = ce6.a.m();
                        this.t0 = x509TrustManagerM;
                        sSLSocketFactoryL = ce6.a.l(x509TrustManagerM);
                        this.s0 = sSLSocketFactoryL;
                        k75VarB = ce6.a.b(x509TrustManagerM);
                        this.y0 = k75VarB;
                        kv0 kv0Var2 = ry5Var.t;
                        kv0Var2.getClass();
                        this.x0 = tt3.o0(kv0Var2.b, k75VarB) ? kv0Var2 : new kv0(kv0Var2.a, k75VarB);
                    }
                }
            }
            this.s0 = null;
            this.y0 = null;
            this.t0 = null;
            this.x0 = kv0.c;
            sSLSocketFactoryL = null;
            k75VarB = null;
            x509TrustManagerM = null;
        } else {
            this.s0 = null;
            this.y0 = null;
            this.t0 = null;
            this.x0 = kv0.c;
            sSLSocketFactoryL = null;
            k75VarB = null;
            x509TrustManagerM = null;
        }
        List list2 = this.h0;
        List list3 = this.Z;
        list3.getClass();
        if (list3.contains(null)) {
            df5.l("Null interceptor: ", list3);
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            df5.l("Null network interceptor: ", list2);
            throw null;
        }
        List list4 = this.u0;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ph1) it2.next()).a) {
                    if (sSLSocketFactoryL == null) {
                        qi0.p("sslSocketFactory == null");
                        throw null;
                    }
                    if (k75VarB == null) {
                        qi0.p("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManagerM != null) {
                        return;
                    }
                    qi0.p("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactoryL != null) {
            qi0.p("Check failed.");
            throw null;
        }
        if (k75VarB != null) {
            qi0.p("Check failed.");
            throw null;
        }
        if (x509TrustManagerM != null) {
            qi0.p("Check failed.");
            throw null;
        }
        if (tt3.o0(this.x0, kv0.c)) {
            return;
        }
        qi0.p("Check failed.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v28, types: [int, short] */
    public final ry5 a() {
        ry5 ry5Var = new ry5();
        ry5Var.a = this.X;
        ry5Var.b = this.Y;
        n81.v0(ry5Var.c, this.Z);
        n81.v0(ry5Var.d, this.h0);
        ry5Var.e = this.i0;
        ry5Var.f = this.j0;
        ry5Var.g = this.k0;
        ry5Var.h = this.l0;
        ry5Var.i = this.m0;
        ry5Var.j = this.n0;
        ry5Var.k = this.o0;
        ry5Var.l = this.p0;
        ry5Var.m = this.q0;
        ry5Var.n = this.r0;
        ry5Var.o = this.s0;
        ry5Var.p = this.t0;
        ry5Var.q = this.u0;
        ry5Var.r = this.v0;
        ry5Var.s = this.w0;
        ry5Var.t = this.x0;
        ry5Var.u = this.y0;
        ry5Var.v = this.z0;
        ry5Var.w = this.A0;
        ry5Var.x = this.B0;
        ry5Var.y = this.C0;
        ry5Var.z = this.D0;
        ry5Var.A = this.E0;
        ry5Var.B = this.F0;
        return ry5Var;
    }

    public final e77 b(df7 df7Var) {
        df7Var.getClass();
        return new e77(this, df7Var, false);
    }

    public final Object clone() {
        return super.clone();
    }
}
