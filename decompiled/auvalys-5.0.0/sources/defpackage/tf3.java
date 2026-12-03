package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf3 implements hj2 {
    public final sy5 a;
    public final i77 b;
    public final lg0 c;
    public final kg0 d;
    public byte e;
    public final uy0 f;
    public i93 g;

    public tf3(sy5 sy5Var, i77 i77Var, a77 a77Var, z67 z67Var) {
        a77Var.getClass();
        z67Var.getClass();
        this.a = sy5Var;
        this.b = i77Var;
        this.c = a77Var;
        this.d = z67Var;
        uy0 uy0Var = new uy0();
        uy0Var.Y = a77Var;
        uy0Var.X = 262144L;
        this.f = uy0Var;
    }

    @Override // defpackage.hj2
    public final zd8 a(kg7 kg7Var) {
        if (!xg3.a(kg7Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(kg7.d(kg7Var, "Transfer-Encoding"))) {
            zg3 zg3Var = kg7Var.X.a;
            if (this.e == 4) {
                this.e = (byte) 5;
                return new qf3(this, zg3Var);
            }
            w57.b(this.e, "state: ");
            return null;
        }
        long jK = zn9.k(kg7Var);
        if (jK != -1) {
            return i(jK);
        }
        if (this.e != 4) {
            w57.b(this.e, "state: ");
            return null;
        }
        this.e = (byte) 5;
        this.b.k();
        return new sf3(this);
    }

    @Override // defpackage.hj2
    public final void b(df7 df7Var) {
        df7Var.getClass();
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(df7Var.b);
        sb.append(' ');
        zg3 zg3Var = df7Var.a;
        if (zg3Var.i || type != Proxy.Type.HTTP) {
            String strB = zg3Var.b();
            String strD = zg3Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(zg3Var);
        }
        sb.append(" HTTP/1.1");
        j(df7Var.c, sb.toString());
    }

    @Override // defpackage.hj2
    public final void c() {
        this.d.flush();
    }

    @Override // defpackage.hj2
    public final void cancel() throws IOException {
        Socket socket = this.b.c;
        if (socket != null) {
            zn9.e(socket);
        }
    }

    @Override // defpackage.hj2
    public final long d(kg7 kg7Var) {
        if (!xg3.a(kg7Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(kg7.d(kg7Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return zn9.k(kg7Var);
    }

    @Override // defpackage.hj2
    public final c68 e(df7 df7Var, long j) {
        df7Var.getClass();
        if ("chunked".equalsIgnoreCase(df7Var.c.a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = (byte) 2;
                return new pf3(this);
            }
            w57.b(this.e, "state: ");
            return null;
        }
        if (j == -1) {
            qi0.p("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = (byte) 2;
            return new yz1(this);
        }
        w57.b(this.e, "state: ");
        return null;
    }

    @Override // defpackage.hj2
    public final jg7 f(boolean z) {
        uy0 uy0Var = this.f;
        byte b = this.e;
        if (b != 1 && b != 2 && b != 3) {
            w57.b(this.e, "state: ");
            return null;
        }
        try {
            String strD = ((lg0) uy0Var.Y).D(uy0Var.X);
            uy0Var.X -= strD.length();
            yy2 yy2VarL = jl8.l(strD);
            int i = yy2VarL.Y;
            jg7 jg7Var = new jg7();
            jg7Var.b = (wz6) yy2VarL.Z;
            jg7Var.c = i;
            jg7Var.d = (String) yy2VarL.h0;
            jg7Var.f = uy0Var.F().c();
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.e = (byte) 3;
                return jg7Var;
            }
            if (102 > i || i >= 200) {
                this.e = (byte) 4;
                return jg7Var;
            }
            this.e = (byte) 3;
            return jg7Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.h.g()), e);
        }
    }

    @Override // defpackage.hj2
    public final i77 g() {
        return this.b;
    }

    @Override // defpackage.hj2
    public final void h() {
        this.d.flush();
    }

    public final rf3 i(long j) {
        if (this.e == 4) {
            this.e = (byte) 5;
            return new rf3(this, j);
        }
        w57.b(this.e, "state: ");
        return null;
    }

    public final void j(i93 i93Var, String str) {
        if (this.e != 0) {
            w57.b(this.e, "state: ");
            return;
        }
        kg0 kg0Var = this.d;
        kg0Var.Q(str).Q("\r\n");
        int size = i93Var.size();
        for (int i = 0; i < size; i++) {
            kg0Var.Q(i93Var.b(i)).Q(": ").Q(i93Var.f(i)).Q("\r\n");
        }
        kg0Var.Q("\r\n");
        this.e = (byte) 1;
    }
}
