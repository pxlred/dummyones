package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i77 extends xf3 {
    public final sk7 b;
    public Socket c;
    public Socket d;
    public w83 e;
    public wz6 f;
    public fg3 g;
    public a77 h;
    public z67 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public i77(id2 id2Var, sk7 sk7Var) {
        sk7Var.getClass();
        this.b = sk7Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(sy5 sy5Var, sk7 sk7Var, IOException iOException) {
        sy5Var.getClass();
        sk7Var.getClass();
        iOException.getClass();
        if (sk7Var.b.type() != Proxy.Type.DIRECT) {
            ra raVar = sk7Var.a;
            raVar.g.connectFailed(raVar.h.h(), sk7Var.b.address(), iOException);
        }
        ag7 ag7Var = sy5Var.F0;
        synchronized (ag7Var) {
            ag7Var.b.add(sk7Var);
        }
    }

    @Override // defpackage.xf3
    public final synchronized void a(fg3 fg3Var, mz7 mz7Var) {
        mz7Var.getClass();
        this.o = (mz7Var.a & 16) != 0 ? mz7Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.xf3
    public final void b(mg3 mg3Var) {
        mg3Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, int i4, boolean z, e77 e77Var) throws Throwable {
        sk7 sk7Var;
        if (this.f != null) {
            qi0.p("already connected");
            return;
        }
        ra raVar = this.b.a;
        List list = raVar.j;
        qh1 qh1Var = new qh1(list);
        if (raVar.c == null) {
            if (!list.contains(ph1.f)) {
                throw new uk7(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.h.d;
            ce6 ce6Var = ce6.a;
            if (!ce6.a.h(str)) {
                throw new uk7(new UnknownServiceException(u06.n("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (raVar.i.contains(wz6.H2_PRIOR_KNOWLEDGE)) {
            throw new uk7(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        uk7 uk7Var = null;
        do {
            try {
                sk7 sk7Var2 = this.b;
                if (sk7Var2.a.c != null && sk7Var2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, e77Var);
                    if (this.c == null) {
                    }
                    sk7Var = this.b;
                    if (sk7Var.a.c == null && sk7Var.b.type() == Proxy.Type.HTTP && this.c == null) {
                        throw new uk7(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    this.q = System.nanoTime();
                    return;
                }
                e(i, i2, e77Var);
                g(qh1Var, i4, e77Var);
                this.b.c.getClass();
                sk7Var = this.b;
                if (sk7Var.a.c == null) {
                }
                this.q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    zn9.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    zn9.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                this.b.c.getClass();
                if (uk7Var == null) {
                    uk7Var = new uk7(e);
                } else {
                    x32.e(uk7Var.X, e);
                    uk7Var.Y = e;
                }
                if (!z) {
                    throw uk7Var;
                }
                qh1Var.d = true;
                if (!qh1Var.c) {
                    throw uk7Var;
                }
                if (e instanceof ProtocolException) {
                    throw uk7Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw uk7Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw uk7Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw uk7Var;
                }
            }
        } while (e instanceof SSLException);
        throw uk7Var;
    }

    public final void e(int i, int i2, e77 e77Var) throws IOException {
        Socket socketCreateSocket;
        sk7 sk7Var = this.b;
        Proxy proxy = sk7Var.b;
        ra raVar = sk7Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : f77.a[type.ordinal()];
        byte b = 1;
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = raVar.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        this.b.c.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            ce6 ce6Var = ce6.a;
            ce6.a.e(socketCreateSocket, this.b.c, i);
            try {
                jb8 jb8Var = new jb8(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new a77(new xx(jb8Var, new xx(inputStream, jb8Var)));
                jb8 jb8Var2 = new jb8(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new z67(new wx(jb8Var2, new wx(outputStream, jb8Var2, b), (byte) 0));
            } catch (NullPointerException e) {
                if (tt3.o0(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, e77 e77Var) throws IOException {
        r81 r81Var = new r81((byte) 14);
        sk7 sk7Var = this.b;
        r81Var.X = sk7Var.a.h;
        r81Var.B("CONNECT", null);
        ra raVar = sk7Var.a;
        r81Var.z("Host", zn9.w(raVar.h, true));
        r81Var.z("Proxy-Connection", "Keep-Alive");
        r81Var.z("User-Agent", "okhttp/4.12.0");
        df7 df7VarM = r81Var.m();
        tl2 tl2Var = new tl2((byte) 1);
        t77 t77Var = zn9.c;
        tl2Var.r("Proxy-Authenticate", "OkHttp-Preemptive");
        raVar.f.c(sk7Var, new kg7(df7VarM, wz6.HTTP_1_1, "Preemptive Authenticate", 407, null, tl2Var.k(), t77Var, null, null, null, -1L, -1L, null));
        zg3 zg3Var = df7VarM.a;
        e(i, i2, e77Var);
        String str = "CONNECT " + zn9.w(zg3Var, true) + " HTTP/1.1";
        a77 a77Var = this.h;
        a77Var.getClass();
        z67 z67Var = this.i;
        z67Var.getClass();
        tf3 tf3Var = new tf3(null, this, a77Var, z67Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        a77Var.X.f().g(i2, timeUnit);
        z67Var.X.f().g(i3, timeUnit);
        tf3Var.j(df7VarM.c, str);
        tf3Var.c();
        jg7 jg7VarF = tf3Var.f(false);
        jg7VarF.getClass();
        jg7VarF.a = df7VarM;
        kg7 kg7VarA = jg7VarF.a();
        int i4 = kg7VarA.h0;
        long jK = zn9.k(kg7VarA);
        if (jK != -1) {
            rf3 rf3VarI = tf3Var.i(jK);
            zn9.u(rf3VarI, Integer.MAX_VALUE);
            rf3VarI.close();
        }
        if (i4 == 200) {
            if (a77Var.Y.l() && z67Var.Y.l()) {
                return;
            }
            ju1.q("TLS tunnel buffered too many bytes!");
            return;
        }
        if (i4 != 407) {
            ju1.q(u06.k(i4, "Unexpected response code for CONNECT: "));
        } else {
            raVar.f.c(sk7Var, kg7VarA);
            ju1.q("Failed to authenticate with proxy");
        }
    }

    public final void g(qh1 qh1Var, int i, e77 e77Var) throws Throwable {
        wz6 wz6VarY = wz6.HTTP_1_1;
        ra raVar = this.b.a;
        SSLSocketFactory sSLSocketFactory = raVar.c;
        if (sSLSocketFactory == null) {
            List list = raVar.i;
            wz6 wz6Var = wz6.H2_PRIOR_KNOWLEDGE;
            boolean zContains = list.contains(wz6Var);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = wz6VarY;
                return;
            } else {
                this.d = socket;
                this.f = wz6Var;
                l(i);
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            zg3 zg3Var = raVar.h;
            byte b = 1;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, zg3Var.d, zg3Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ph1 ph1VarA = qh1Var.a(sSLSocket2);
                if (ph1VarA.b) {
                    ce6 ce6Var = ce6.a;
                    ce6.a.d(sSLSocket2, raVar.h.d, raVar.i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                w83 w83VarZ = n72.z(session);
                HostnameVerifier hostnameVerifier = raVar.d;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(raVar.h.d, session);
                byte b2 = 0;
                if (!zVerify) {
                    List listA = w83VarZ.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + raVar.h.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(raVar.h.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    kv0 kv0Var = kv0.c;
                    ci0 ci0Var = ci0.h0;
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    encoded.getClass();
                    sb.append("sha256/".concat(zh0.u(encoded).c("SHA-256").a()));
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(i81.b1(qy5.a(x509Certificate, 7), qy5.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(tp8.B(sb.toString()));
                }
                kv0 kv0Var2 = raVar.e;
                kv0Var2.getClass();
                this.e = new w83(w83VarZ.a, w83VarZ.b, w83VarZ.c, new g77(kv0Var2, w83VarZ, raVar));
                raVar.h.d.getClass();
                Iterator it = kv0Var2.a.iterator();
                if (it.hasNext()) {
                    um2.s(it.next());
                    throw null;
                }
                if (ph1VarA.b) {
                    ce6 ce6Var2 = ce6.a;
                    strF = ce6.a.f(sSLSocket2);
                }
                this.d = sSLSocket2;
                jb8 jb8Var = new jb8(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new a77(new xx(jb8Var, new xx(inputStream, jb8Var)));
                jb8 jb8Var2 = new jb8(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new z67(new wx(jb8Var2, new wx(outputStream, jb8Var2, b), b2));
                if (strF != null) {
                    wz6VarY = n62.y(strF);
                }
                this.f = wz6VarY;
                ce6 ce6Var3 = ce6.a;
                ce6.a.a(sSLSocket2);
                if (this.f == wz6.HTTP_2) {
                    l(i);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ce6 ce6Var4 = ce6.a;
                    ce6.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    zn9.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(ra raVar, List list) {
        w83 w83Var;
        zg3 zg3Var = raVar.h;
        String str = zg3Var.d;
        byte[] bArr = zn9.a;
        if (this.p.size() < this.o && !this.j) {
            sk7 sk7Var = this.b;
            ra raVar2 = sk7Var.a;
            ra raVar3 = sk7Var.a;
            if (raVar2.a(raVar)) {
                if (tt3.o0(str, raVar3.h.d)) {
                    return true;
                }
                if (this.g != null && list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        sk7 sk7Var2 = (sk7) it.next();
                        Proxy.Type type = sk7Var2.b.type();
                        Proxy.Type type2 = Proxy.Type.DIRECT;
                        if (type == type2 && sk7Var.b.type() == type2 && tt3.o0(sk7Var.c, sk7Var2.c)) {
                            if (raVar.d == qy5.a) {
                                byte[] bArr2 = zn9.a;
                                zg3 zg3Var2 = raVar3.h;
                                if (zg3Var.e == zg3Var2.e) {
                                    if (!tt3.o0(str, zg3Var2.d)) {
                                        if (!this.k && (w83Var = this.e) != null) {
                                            List listA = w83Var.a();
                                            if (!listA.isEmpty()) {
                                                Object obj = listA.get(0);
                                                obj.getClass();
                                                if (qy5.c(str, (X509Certificate) obj)) {
                                                    try {
                                                        kv0 kv0Var = raVar.e;
                                                        kv0Var.getClass();
                                                        w83 w83Var2 = this.e;
                                                        w83Var2.getClass();
                                                        List listA2 = w83Var2.a();
                                                        str.getClass();
                                                        listA2.getClass();
                                                        Iterator it2 = kv0Var.a.iterator();
                                                        if (!it2.hasNext()) {
                                                            return true;
                                                        }
                                                        um2.s(it2.next());
                                                        throw null;
                                                    } catch (SSLPeerUnverifiedException unused) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) throws SocketException {
        long j;
        byte[] bArr = zn9.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        this.h.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        fg3 fg3Var = this.g;
        if (fg3Var != null) {
            synchronized (fg3Var) {
                if (fg3Var.j0) {
                    return false;
                }
                if (fg3Var.s0 < fg3Var.r0) {
                    if (jNanoTime >= fg3Var.t0) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.d();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final hj2 j(sy5 sy5Var, f94 f94Var) throws SocketException {
        sy5Var.getClass();
        int i = f94Var.d;
        Socket socket = this.d;
        socket.getClass();
        a77 a77Var = this.h;
        a77Var.getClass();
        z67 z67Var = this.i;
        z67Var.getClass();
        fg3 fg3Var = this.g;
        if (fg3Var != null) {
            return new gg3(sy5Var, this, f94Var, fg3Var);
        }
        socket.setSoTimeout(i);
        oa9 oa9VarF = a77Var.X.f();
        long j = i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oa9VarF.g(j, timeUnit);
        z67Var.X.f().g(f94Var.e, timeUnit);
        return new tf3(sy5Var, this, a77Var, z67Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l(int i) throws SocketException {
        Socket socket = this.d;
        socket.getClass();
        a77 a77Var = this.h;
        a77Var.getClass();
        z67 z67Var = this.i;
        z67Var.getClass();
        socket.setSoTimeout(0);
        yy8 yy8Var = yy8.h;
        vf3 vf3Var = new vf3(yy8Var);
        String str = this.b.a.h.d;
        str.getClass();
        vf3Var.b = socket;
        vf3Var.c = zn9.g + ' ' + str;
        vf3Var.d = a77Var;
        vf3Var.e = z67Var;
        vf3Var.f = this;
        vf3Var.g = i;
        fg3 fg3Var = new fg3(vf3Var);
        this.g = fg3Var;
        mz7 mz7Var = fg3.E0;
        this.o = (mz7Var.a & 16) != 0 ? mz7Var.b[4] : Integer.MAX_VALUE;
        ng3 ng3Var = fg3Var.B0;
        synchronized (ng3Var) {
            try {
                if (ng3Var.h0) {
                    throw new IOException("closed");
                }
                Logger logger = ng3.j0;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(zn9.i(">> CONNECTION " + uf3.a.e(), new Object[0]));
                }
                ng3Var.X.V(uf3.a);
                ng3Var.X.flush();
            } finally {
            }
        }
        ng3 ng3Var2 = fg3Var.B0;
        mz7 mz7Var2 = fg3Var.u0;
        synchronized (ng3Var2) {
            try {
                mz7Var2.getClass();
                if (ng3Var2.h0) {
                    throw new IOException("closed");
                }
                ng3Var2.l(0, Integer.bitCount(mz7Var2.a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    boolean z = true;
                    if (((1 << i2) & mz7Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        ng3Var2.X.writeShort(i2 != 4 ? i2 != 7 ? i2 : 4 : 3);
                        ng3Var2.X.writeInt(mz7Var2.b[i2]);
                    }
                    i2++;
                }
                ng3Var2.X.flush();
            } finally {
            }
        }
        if (fg3Var.u0.a() != 65535) {
            fg3Var.B0.B(0, r8 - 65535);
        }
        yy8Var.d().c(new cg3(fg3Var.Z, fg3Var.C0, (byte) 2), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sk7 sk7Var = this.b;
        sb.append(sk7Var.a.h.d);
        sb.append(':');
        sb.append(sk7Var.a.h.e);
        sb.append(", proxy=");
        sb.append(sk7Var.b);
        sb.append(" hostAddress=");
        sb.append(sk7Var.c);
        sb.append(" cipherSuite=");
        w83 w83Var = this.e;
        sb.append(w83Var != null ? w83Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
