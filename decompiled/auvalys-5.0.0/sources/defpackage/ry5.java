package defpackage;

import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ry5 {
    public short A;
    public ag7 B;
    public aj0 a = new aj0((byte) 9);
    public n85 b = new n85((byte) 27);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public w57 e = new w57(18);
    public boolean f = true;
    public n69 g;
    public boolean h;
    public boolean i;
    public t j;
    public u02 k;
    public ProxySelector l;
    public p20 m;
    public SocketFactory n;
    public SSLSocketFactory o;
    public X509TrustManager p;
    public List q;
    public List r;
    public HostnameVerifier s;
    public kv0 t;
    public k75 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public ry5() {
        n69 n69Var = p20.a;
        this.g = n69Var;
        this.h = true;
        this.i = true;
        this.j = t.V0;
        this.k = u02.Y;
        this.m = n69Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.n = socketFactory;
        this.q = sy5.H0;
        this.r = sy5.G0;
        this.s = qy5.a;
        this.t = kv0.c;
        this.w = 10000;
        this.x = 10000;
        this.y = 10000;
        this.A = (short) 1024;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.v = zn9.b("timeout", j, timeUnit);
    }

    public final void b(Duration duration) {
        duration.getClass();
        a(duration.toMillis(), TimeUnit.MILLISECONDS);
    }

    public final void c(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.w = zn9.b("timeout", j, timeUnit);
    }

    public final void d(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.x = zn9.b("timeout", j, timeUnit);
    }

    public final void e(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.y = zn9.b("timeout", j, timeUnit);
    }
}
