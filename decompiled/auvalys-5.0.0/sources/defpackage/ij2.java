package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ij2 {
    public final id2 a;
    public final ra b;
    public final e77 c;
    public jd1 d;
    public o80 e;
    public int f;
    public int g;
    public int h;
    public sk7 i;

    public ij2(id2 id2Var, ra raVar, e77 e77Var) {
        this.a = id2Var;
        this.b = raVar;
        this.c = e77Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x02fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i77 a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        ArrayList arrayList;
        String hostAddress;
        int port;
        List listY;
        boolean zContains;
        List listL;
        ag7 ag7Var;
        boolean z3;
        Socket socketJ;
        while (!this.c.s0) {
            e77 e77Var = this.c;
            i77 i77Var = e77Var.m0;
            if (i77Var != null) {
                synchronized (i77Var) {
                    try {
                        if (!i77Var.j) {
                            zg3 zg3Var = i77Var.b.a.h;
                            zg3 zg3Var2 = this.b.h;
                            socketJ = !(zg3Var.e == zg3Var2.e && tt3.o0(zg3Var.d, zg3Var2.d)) ? this.c.j() : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.m0 != null) {
                    if (socketJ != null) {
                        qi0.p("Check failed.");
                        return null;
                    }
                    z3 = z2;
                } else {
                    if (socketJ != null) {
                        zn9.e(socketJ);
                    }
                    e77Var = this.c;
                    this.f = 0;
                    this.g = 0;
                    this.h = 0;
                    if (this.a.a(this.b, e77Var, null, false)) {
                        sk7 sk7Var = this.i;
                        try {
                            if (sk7Var != null) {
                                this.i = null;
                            } else {
                                jd1 jd1Var = this.d;
                                if (jd1Var == null || !jd1Var.m()) {
                                    o80 o80Var = this.e;
                                    if (o80Var == null) {
                                        ra raVar = this.b;
                                        ag7 ag7Var2 = this.c.X.F0;
                                        ag7Var2.getClass();
                                        o80Var = new o80();
                                        o80Var.b = raVar;
                                        o80Var.c = ag7Var2;
                                        ge2 ge2Var = ge2.X;
                                        o80Var.d = ge2Var;
                                        o80Var.e = ge2Var;
                                        o80Var.f = new ArrayList();
                                        URI uriH = raVar.h.h();
                                        if (uriH.getHost() == null) {
                                            listL = zn9.l(Proxy.NO_PROXY);
                                        } else {
                                            List<Proxy> listSelect = raVar.g.select(uriH);
                                            listL = (listSelect == null || listSelect.isEmpty()) ? zn9.l(Proxy.NO_PROXY) : zn9.x(listSelect);
                                        }
                                        o80Var.d = listL;
                                        o80Var.a = 0;
                                        this.e = o80Var;
                                    }
                                    if (!o80Var.d()) {
                                        ju1.p();
                                        return null;
                                    }
                                    arrayList = new ArrayList();
                                    while (o80Var.a < ((List) o80Var.d).size()) {
                                        ra raVar2 = (ra) o80Var.b;
                                        if (o80Var.a >= ((List) o80Var.d).size()) {
                                            throw new SocketException("No route to " + raVar2.h.d + "; exhausted proxy configurations: " + ((List) o80Var.d));
                                        }
                                        List list = (List) o80Var.d;
                                        int i5 = o80Var.a;
                                        o80Var.a = i5 + 1;
                                        Proxy proxy = (Proxy) list.get(i5);
                                        ArrayList arrayList2 = new ArrayList();
                                        o80Var.e = arrayList2;
                                        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            zg3 zg3Var3 = raVar2.h;
                                            hostAddress = zg3Var3.d;
                                            port = zg3Var3.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                w57.o("Proxy.address() is not an InetSocketAddress: ", socketAddressAddress.getClass());
                                                return null;
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                hostAddress.getClass();
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                hostAddress.getClass();
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 > port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = zn9.a;
                                            hostAddress.getClass();
                                            if (zn9.f.d(hostAddress)) {
                                                listY = r55.Y(InetAddress.getByName(hostAddress));
                                            } else {
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                    allByName.getClass();
                                                    List listG1 = rt.g1(allByName);
                                                    if (listG1.isEmpty()) {
                                                        throw new UnknownHostException(raVar2.a + " returned no addresses for " + hostAddress);
                                                    }
                                                    listY = listG1;
                                                } catch (NullPointerException e) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                    unknownHostException.initCause(e);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listY.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = ((List) o80Var.e).iterator();
                                        while (it2.hasNext()) {
                                            sk7 sk7Var2 = new sk7((ra) o80Var.b, proxy, (InetSocketAddress) it2.next());
                                            ag7 ag7Var3 = (ag7) o80Var.c;
                                            synchronized (ag7Var3) {
                                                zContains = ag7Var3.b.contains(sk7Var2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) o80Var.f).add(sk7Var2);
                                            } else {
                                                arrayList.add(sk7Var2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        n81.v0(arrayList, (ArrayList) o80Var.f);
                                        ((ArrayList) o80Var.f).clear();
                                    }
                                    jd1 jd1Var2 = new jd1(arrayList);
                                    this.d = jd1Var2;
                                    if (this.c.s0) {
                                        ju1.q("Canceled");
                                        return null;
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        i77Var = this.c.m0;
                                        i77Var.getClass();
                                    } else {
                                        if (!jd1Var2.m()) {
                                            ju1.p();
                                            return null;
                                        }
                                        int i6 = jd1Var2.Y;
                                        jd1Var2.Y = i6 + 1;
                                        sk7Var = (sk7) arrayList.get(i6);
                                        i77 i77Var2 = new i77(this.a, sk7Var);
                                        this.c.u0 = i77Var2;
                                        i77Var2.c(i, i2, i3, i4, z, this.c);
                                        this.c.u0 = null;
                                        ag7Var = this.c.X.F0;
                                        synchronized (ag7Var) {
                                            ag7Var.b.remove(sk7Var);
                                        }
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            i77Var = this.c.m0;
                                            i77Var.getClass();
                                            this.i = sk7Var;
                                            Socket socket = i77Var2.d;
                                            socket.getClass();
                                            zn9.e(socket);
                                        } else {
                                            synchronized (i77Var2) {
                                                id2 id2Var = this.a;
                                                byte[] bArr2 = zn9.a;
                                                ((ConcurrentLinkedQueue) id2Var.d).add(i77Var2);
                                                ((xy8) id2Var.b).c((cg3) id2Var.c, 0L);
                                                this.c.a(i77Var2);
                                            }
                                            z3 = z2;
                                            i77Var = i77Var2;
                                        }
                                    }
                                } else {
                                    jd1 jd1Var3 = this.d;
                                    jd1Var3.getClass();
                                    if (!jd1Var3.m()) {
                                        ju1.p();
                                        return null;
                                    }
                                    ArrayList arrayList3 = (ArrayList) jd1Var3.Z;
                                    int i7 = jd1Var3.Y;
                                    jd1Var3.Y = i7 + 1;
                                    sk7Var = (sk7) arrayList3.get(i7);
                                }
                            }
                            i77Var2.c(i, i2, i3, i4, z, this.c);
                            this.c.u0 = null;
                            ag7Var = this.c.X.F0;
                            synchronized (ag7Var) {
                            }
                        } catch (Throwable th2) {
                            this.c.u0 = null;
                            throw th2;
                        }
                        arrayList = null;
                        i77 i77Var22 = new i77(this.a, sk7Var);
                        this.c.u0 = i77Var22;
                    } else {
                        i77Var = this.c.m0;
                        i77Var.getClass();
                    }
                    z3 = z2;
                }
            } else {
                this.f = 0;
                this.g = 0;
                this.h = 0;
                if (this.a.a(this.b, e77Var, null, false)) {
                }
                z3 = z2;
            }
            if (i77Var.i(z3)) {
                return i77Var;
            }
            i77Var.k();
            if (this.i == null) {
                jd1 jd1Var4 = this.d;
                if (jd1Var4 != null ? jd1Var4.m() : true) {
                    continue;
                } else {
                    o80 o80Var2 = this.e;
                    if (!(o80Var2 != null ? o80Var2.d() : true)) {
                        ju1.q("exhausted all routes");
                        return null;
                    }
                }
            }
        }
        ju1.q("Canceled");
        return null;
    }

    public final void b(IOException iOException) {
        iOException.getClass();
        this.i = null;
        if ((iOException instanceof zn8) && ((zn8) iOException).X == 8) {
            this.f++;
        } else if (iOException instanceof nh1) {
            this.g++;
        } else {
            this.h++;
        }
    }
}
