package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gg3 implements hj2 {
    public static final List g = zn9.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = zn9.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final i77 a;
    public final f94 b;
    public final fg3 c;
    public volatile mg3 d;
    public final wz6 e;
    public volatile boolean f;

    public gg3(sy5 sy5Var, i77 i77Var, f94 f94Var, fg3 fg3Var) {
        sy5Var.getClass();
        fg3Var.getClass();
        this.a = i77Var;
        this.b = f94Var;
        this.c = fg3Var;
        List list = sy5Var.v0;
        wz6 wz6Var = wz6.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(wz6Var) ? wz6Var : wz6.HTTP_2;
    }

    @Override // defpackage.hj2
    public final zd8 a(kg7 kg7Var) {
        mg3 mg3Var = this.d;
        mg3Var.getClass();
        return mg3Var.i;
    }

    @Override // defpackage.hj2
    public final void b(df7 df7Var) throws IOException {
        int i;
        mg3 mg3Var;
        boolean z;
        df7Var.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = df7Var.d != null;
        i93 i93Var = df7Var.c;
        ArrayList arrayList = new ArrayList(i93Var.size() + 4);
        arrayList.add(new h93(h93.f, df7Var.b));
        ci0 ci0Var = h93.g;
        zg3 zg3Var = df7Var.a;
        zg3Var.getClass();
        String strB = zg3Var.b();
        String strD = zg3Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new h93(ci0Var, strB));
        String strA = i93Var.a("Host");
        if (strA != null) {
            arrayList.add(new h93(h93.i, strA));
        }
        arrayList.add(new h93(h93.h, zg3Var.a));
        int size = i93Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = i93Var.b(i2);
            Locale locale = Locale.US;
            String strR = fo0.r(locale, strB2, locale);
            if (!g.contains(strR) || (strR.equals("te") && tt3.o0(i93Var.f(i2), "trailers"))) {
                arrayList.add(new h93(strR, i93Var.f(i2)));
            }
        }
        fg3 fg3Var = this.c;
        fg3Var.getClass();
        boolean z3 = !z2;
        synchronized (fg3Var.B0) {
            synchronized (fg3Var) {
                try {
                    if (fg3Var.i0 > 1073741823) {
                        fg3Var.p(8);
                    }
                    if (fg3Var.j0) {
                        throw new nh1();
                    }
                    i = fg3Var.i0;
                    fg3Var.i0 = i + 2;
                    mg3Var = new mg3(i, fg3Var, z3, false, null);
                    z = !z2 || fg3Var.y0 >= fg3Var.z0 || mg3Var.e >= mg3Var.f;
                    if (mg3Var.h()) {
                        fg3Var.Y.put(Integer.valueOf(i), mg3Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            fg3Var.B0.s(z3, i, arrayList);
        }
        if (z) {
            fg3Var.B0.flush();
        }
        this.d = mg3Var;
        boolean z4 = this.f;
        mg3 mg3Var2 = this.d;
        if (z4) {
            mg3Var2.getClass();
            mg3Var2.e(9);
            ju1.q("Canceled");
            return;
        }
        mg3Var2.getClass();
        lg3 lg3Var = mg3Var2.k;
        long j = this.b.d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lg3Var.g(j, timeUnit);
        mg3 mg3Var3 = this.d;
        mg3Var3.getClass();
        mg3Var3.l.g(this.b.e, timeUnit);
    }

    @Override // defpackage.hj2
    public final void c() {
        mg3 mg3Var = this.d;
        mg3Var.getClass();
        mg3Var.f().close();
    }

    @Override // defpackage.hj2
    public final void cancel() {
        this.f = true;
        mg3 mg3Var = this.d;
        if (mg3Var != null) {
            mg3Var.e(9);
        }
    }

    @Override // defpackage.hj2
    public final long d(kg7 kg7Var) {
        if (xg3.a(kg7Var)) {
            return zn9.k(kg7Var);
        }
        return 0L;
    }

    @Override // defpackage.hj2
    public final c68 e(df7 df7Var, long j) {
        df7Var.getClass();
        mg3 mg3Var = this.d;
        mg3Var.getClass();
        return mg3Var.f();
    }

    @Override // defpackage.hj2
    public final jg7 f(boolean z) throws NumberFormatException, IOException {
        i93 i93Var;
        mg3 mg3Var = this.d;
        if (mg3Var == null) {
            ju1.q("stream wasn't created");
            return null;
        }
        synchronized (mg3Var) {
            mg3Var.k.i();
            while (mg3Var.g.isEmpty() && mg3Var.m == 0) {
                try {
                    try {
                        mg3Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    mg3Var.k.l();
                    throw th;
                }
            }
            mg3Var.k.l();
            if (mg3Var.g.isEmpty()) {
                IOException iOException = mg3Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = mg3Var.m;
                if (i != 0) {
                    throw new zn8(i);
                }
                throw null;
            }
            Object objRemoveFirst = mg3Var.g.removeFirst();
            objRemoveFirst.getClass();
            i93Var = (i93) objRemoveFirst;
        }
        wz6 wz6Var = this.e;
        ArrayList arrayList = new ArrayList(20);
        int size = i93Var.size();
        yy2 yy2VarL = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strB = i93Var.b(i2);
            String strF = i93Var.f(i2);
            if (tt3.o0(strB, ":status")) {
                yy2VarL = jl8.l("HTTP/1.1 " + strF);
            } else if (!h.contains(strB)) {
                strB.getClass();
                strF.getClass();
                arrayList.add(strB);
                arrayList.add(rp8.D0(strF).toString());
            }
        }
        if (yy2VarL == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        jg7 jg7Var = new jg7();
        jg7Var.b = wz6Var;
        jg7Var.c = yy2VarL.Y;
        jg7Var.d = (String) yy2VarL.h0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        tl2 tl2Var = new tl2((byte) 1);
        n81.w0(strArr, tl2Var.X);
        jg7Var.f = tl2Var;
        if (z && jg7Var.c == 100) {
            return null;
        }
        return jg7Var;
    }

    @Override // defpackage.hj2
    public final i77 g() {
        return this.a;
    }

    @Override // defpackage.hj2
    public final void h() {
        this.c.flush();
    }
}
