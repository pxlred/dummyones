package defpackage;

import android.net.Network;
import android.util.Log;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ String j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(String str, String str2, String str3, l80 l80Var, String str4, Map map, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = str;
        this.k0 = str2;
        this.l0 = str3;
        this.n0 = l80Var;
        this.m0 = str4;
        this.o0 = map;
        this.p0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws g6 {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((p5) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((p5) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.m0;
        Object obj6 = this.l0;
        switch (b) {
            case 0:
                return new p5(this.j0, (String) this.k0, (String) obj6, (l80) obj4, (String) obj5, (Map) obj3, (bq) obj2, ek1Var);
            default:
                p5 p5Var = new p5((List) obj6, (Network) obj5, this.j0, (fu8) obj4, (AtomicReference) obj3, (ed1) obj2, ek1Var);
                p5Var.k0 = obj;
                return p5Var;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #3 {all -> 0x0026, blocks: (B:6:0x0019, B:8:0x001f, B:13:0x0028), top: B:114:0x0019 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws g6 {
        Object objCreateSocket;
        Object tg7Var;
        InetAddress[] allByName;
        InetAddress inetAddress;
        int i = 0;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                s5 s5Var = s5.a;
                r81 r81VarB = s5.b(this.j0);
                r81VarB.z("Accept", (String) this.k0);
                String str = (String) this.l0;
                l80 hf7Var = (l80) this.n0;
                if (hf7Var == null) {
                    if (tt3.o0(str, "POST") || tt3.o0((String) this.l0, "PUT")) {
                        ig5 ig5Var = s5.b;
                        zn9.c(0L, 0L, 0L);
                        hf7Var = new hf7(ig5Var, 0, new byte[0]);
                    } else {
                        hf7Var = null;
                    }
                }
                r81VarB.B(str, hf7Var);
                String str2 = (String) this.m0;
                if (str2 != null) {
                    r81VarB.z("Authorization", "Bearer ".concat(str2));
                }
                for (Map.Entry entry : ((Map) this.o0).entrySet()) {
                    r81VarB.z((String) entry.getKey(), (String) entry.getValue());
                }
                try {
                    kg7 kg7VarE = new e77(s5.a.h((bq) this.p0), r81VarB.m(), false).e();
                    try {
                        t77 t77Var = kg7VarE.k0;
                        String strS = t77Var != null ? t77Var.s() : null;
                        if (strS == null) {
                            strS = "";
                        }
                        if (kg7VarE.j()) {
                            g5 g5Var = new g5(kg7VarE.h0, strS);
                            kg7VarE.close();
                            return g5Var;
                        }
                        p34 p34Var = k7.a;
                        Long lC = k7.c(kg7.d(kg7VarE, "Retry-After"));
                        m7 m7VarB = k7.b(kg7VarE.h0, strS);
                        if (m7VarB == m7.m0) {
                            s5.e = (v62.C(lC != null ? lC.longValue() : 30L, 1L, 3600L) * 1000) + System.currentTimeMillis();
                        }
                        throw new g6(m7VarB, kg7VarE.h0, lC);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s38.w0(kg7VarE, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    Log.w("AuvalysAccount", ((String) this.l0) + " " + rp8.A0(40, rp8.w0(this.j0, '?')) + " failed: " + e.getClass().getSimpleName());
                    throw new g6(((Boolean) xh1.b.getValue()).booleanValue() ? m7.Y : m7.X, 0, 6);
                }
            default:
                dj9 dj9Var = dj9.a;
                String str3 = this.j0;
                im1 im1Var = (im1) this.k0;
                x32.R(obj);
                Network network = (Network) this.m0;
                if (network != null) {
                    try {
                        SocketFactory socketFactory = network.getSocketFactory();
                        if (socketFactory == null || (objCreateSocket = socketFactory.createSocket()) == null) {
                            objCreateSocket = new Socket();
                        }
                    } catch (Throwable th3) {
                        objCreateSocket = new tg7(th3);
                    }
                }
                if (objCreateSocket instanceof tg7) {
                    objCreateSocket = null;
                }
                Socket socket = (Socket) objCreateSocket;
                if (socket != null) {
                    List list = (List) this.l0;
                    list.getClass();
                    list.add(socket);
                    try {
                        try {
                            if (!r55.X(im1Var)) {
                                throw new IOException("stopped");
                            }
                            if (network != null) {
                                try {
                                    tg7Var = network.getAllByName(str3);
                                } catch (Throwable th4) {
                                    tg7Var = new tg7(th4);
                                }
                                if (ug7.a(tg7Var) != null) {
                                    tg7Var = InetAddress.getAllByName(str3);
                                }
                                allByName = (InetAddress[]) tg7Var;
                            } else {
                                allByName = InetAddress.getAllByName(str3);
                            }
                            allByName.getClass();
                            int length = allByName.length;
                            while (true) {
                                if (i < length) {
                                    inetAddress = allByName[i];
                                    List list2 = qu8.a;
                                    byte[] address = inetAddress.getAddress();
                                    address.getClass();
                                    if (!qu8.a(address)) {
                                        i++;
                                    }
                                } else {
                                    inetAddress = null;
                                }
                            }
                            if (inetAddress == null) {
                                throw new IOException("not a local address");
                            }
                            InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, ((fu8) this.n0).b);
                            socket.setTcpNoDelay(true);
                            socket.connect(inetSocketAddress, 3000);
                            AtomicReference atomicReference = (AtomicReference) this.o0;
                            while (true) {
                                if (atomicReference.compareAndSet(null, socket)) {
                                    ((ed1) this.p0).X(socket);
                                } else if (atomicReference.get() != null) {
                                    socket.close();
                                }
                            }
                        } catch (Throwable unused) {
                            socket.close();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(List list, Network network, String str, fu8 fu8Var, AtomicReference atomicReference, ed1 ed1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = list;
        this.m0 = network;
        this.j0 = str;
        this.n0 = fu8Var;
        this.o0 = atomicReference;
        this.p0 = ed1Var;
    }
}
