package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b87 {
    public static final List w = r55.Y(wz6.HTTP_1_1);
    public final cj4 a;
    public final Random b;
    public final long c;
    public ax9 d;
    public final short e;
    public final String f;
    public e77 g;
    public a87 h;
    public bx9 i;
    public cx9 j;
    public final xy8 k;
    public String l;
    public h77 m;
    public final ArrayDeque n;
    public final ArrayDeque o;
    public long p;
    public boolean q;
    public int r;
    public String s;
    public boolean t;
    public int u;
    public boolean v;

    /* JADX WARN: Type inference failed for: r5v1, types: [int, short] */
    public b87(yy8 yy8Var, df7 df7Var, cj4 cj4Var, Random random, long j, long j2) {
        yy8Var.getClass();
        this.a = cj4Var;
        this.b = random;
        this.c = j;
        this.d = null;
        this.e = (int) j2;
        this.k = yy8Var.d();
        this.n = new ArrayDeque();
        this.o = new ArrayDeque();
        this.r = -1;
        String str = df7Var.b;
        if (!"GET".equals(str)) {
            qi0.m(u06.m("Request must be GET: ", str));
            throw null;
        }
        ci0 ci0Var = ci0.h0;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f = zh0.u(bArr).a();
    }

    public final void a(kg7 kg7Var, fl flVar) {
        int i = kg7Var.h0;
        if (i != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + i + ' ' + kg7Var.Z + '\'');
        }
        String strD = kg7.d(kg7Var, "Connection");
        if (!"Upgrade".equalsIgnoreCase(strD)) {
            throw new ProtocolException(yf9.f('\'', "Expected 'Connection' header value 'Upgrade' but was '", strD));
        }
        String strD2 = kg7.d(kg7Var, "Upgrade");
        if (!"websocket".equalsIgnoreCase(strD2)) {
            throw new ProtocolException(yf9.f('\'', "Expected 'Upgrade' header value 'websocket' but was '", strD2));
        }
        String strD3 = kg7.d(kg7Var, "Sec-WebSocket-Accept");
        ci0 ci0Var = ci0.h0;
        String strA = zh0.g(this.f.concat("258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).c("SHA-1").a();
        if (strA.equals(strD3)) {
            if (flVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + strD3 + '\'');
    }

    public final void b(int i, String str) {
        String str2;
        synchronized (this) {
            ci0 ci0VarG = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    ci0 ci0Var = ci0.h0;
                    ci0VarG = zh0.g(str);
                    if (ci0VarG.X.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.t && !this.q) {
                    this.q = true;
                    this.o.add(new y77(i, ci0VarG));
                    f();
                }
            } finally {
            }
        }
    }

    public final void c(Exception exc, kg7 kg7Var) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            h77 h77Var = this.m;
            this.m = null;
            bx9 bx9Var = this.i;
            this.i = null;
            cx9 cx9Var = this.j;
            this.j = null;
            this.k.e();
            try {
                this.a.D(this, exc, kg7Var);
            } finally {
                if (h77Var != null) {
                    zn9.d(h77Var);
                }
                if (bx9Var != null) {
                    zn9.d(bx9Var);
                }
                if (cx9Var != null) {
                    zn9.d(cx9Var);
                }
            }
        }
    }

    public final void d(String str, h77 h77Var) {
        b87 b87Var;
        ax9 ax9Var = this.d;
        ax9Var.getClass();
        synchronized (this) {
            try {
                this.l = str;
                this.m = h77Var;
                this.j = new cx9(h77Var.Y, this.b, ax9Var.a, ax9Var.c, this.e);
                this.h = new a87(this);
                long j = this.c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    b87Var = this;
                    try {
                        this.k.c(new dg3(str.concat(" ping"), b87Var, nanos, (byte) 1), nanos);
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        throw th2;
                    }
                } else {
                    b87Var = this;
                }
                if (!b87Var.o.isEmpty()) {
                    b87Var.f();
                }
                b87Var.i = new bx9(h77Var.X, b87Var, ax9Var.a, ax9Var.e);
            } catch (Throwable th3) {
                th = th3;
                b87Var = this;
            }
        }
    }

    public final void e() {
        while (this.r == -1) {
            bx9 bx9Var = this.i;
            bx9Var.getClass();
            bx9Var.j();
            if (!bx9Var.m0) {
                tf0 tf0Var = bx9Var.p0;
                int i = bx9Var.j0;
                if (i != 1 && i != 2) {
                    byte[] bArr = zn9.a;
                    String hexString = Integer.toHexString(i);
                    hexString.getClass();
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (!bx9Var.i0) {
                    long j = bx9Var.k0;
                    if (j > 0) {
                        bx9Var.X.B0(tf0Var, j);
                    }
                    if (bx9Var.l0) {
                        if (bx9Var.n0) {
                            di5 di5Var = bx9Var.q0;
                            if (di5Var == null) {
                                di5Var = new di5((byte) 1, bx9Var.h0);
                                bx9Var.q0 = di5Var;
                            }
                            Inflater inflater = (Inflater) di5Var.h0;
                            tf0 tf0Var2 = di5Var.Z;
                            if (tf0Var2.Y != 0) {
                                qi0.n("Failed requirement.");
                                return;
                            }
                            if (di5Var.Y) {
                                inflater.reset();
                            }
                            tf0Var2.k0(tf0Var);
                            tf0Var2.x0(65535);
                            long bytesRead = inflater.getBytesRead() + tf0Var2.Y;
                            do {
                                ((xp3) di5Var.i0).d(tf0Var, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        b87 b87Var = bx9Var.Y;
                        if (i == 1) {
                            String strN = tf0Var.N();
                            b87Var.getClass();
                            hg0 hg0Var = (hg0) b87Var.a.X;
                            ln4 ln4Var = ln4.a;
                            hg0Var.b(new cn4(strN, SystemClock.elapsedRealtime()));
                        } else {
                            ci0 ci0VarM = tf0Var.m(tf0Var.Y);
                            b87Var.getClass();
                            ci0VarM.getClass();
                        }
                    } else {
                        while (!bx9Var.i0) {
                            bx9Var.j();
                            if (!bx9Var.m0) {
                                break;
                            } else {
                                bx9Var.d();
                            }
                        }
                        if (bx9Var.j0 != 0) {
                            int i2 = bx9Var.j0;
                            byte[] bArr2 = zn9.a;
                            String hexString2 = Integer.toHexString(i2);
                            hexString2.getClass();
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    }
                }
                ju1.q("closed");
                return;
            }
            bx9Var.d();
        }
    }

    public final void f() {
        byte[] bArr = zn9.a;
        a87 a87Var = this.h;
        if (a87Var != null) {
            this.k.c(a87Var, 0L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #2 {all -> 0x007c, blocks: (B:28:0x0070, B:31:0x007f, B:33:0x0083, B:34:0x008d, B:36:0x0099, B:39:0x009d, B:40:0x009e, B:41:0x009f, B:43:0x00a3, B:57:0x00c8, B:61:0x00ee, B:63:0x00f8, B:64:0x00fb, B:67:0x0106, B:69:0x010a, B:78:0x012f, B:79:0x0131, B:80:0x0132, B:81:0x013b, B:59:0x00de, B:82:0x013c, B:83:0x0141, B:35:0x008e, B:66:0x0103), top: B:96:0x006e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f A[Catch: all -> 0x007c, TryCatch #2 {all -> 0x007c, blocks: (B:28:0x0070, B:31:0x007f, B:33:0x0083, B:34:0x008d, B:36:0x0099, B:39:0x009d, B:40:0x009e, B:41:0x009f, B:43:0x00a3, B:57:0x00c8, B:61:0x00ee, B:63:0x00f8, B:64:0x00fb, B:67:0x0106, B:69:0x010a, B:78:0x012f, B:79:0x0131, B:80:0x0132, B:81:0x013b, B:59:0x00de, B:82:0x013c, B:83:0x0141, B:35:0x008e, B:66:0x0103), top: B:96:0x006e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0120 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0125 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012a A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [cx9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() throws IOException {
        Object objPoll;
        String str;
        ?? r8;
        int i;
        h77 h77Var;
        ?? r7;
        String str2;
        synchronized (this) {
            try {
                if (this.t) {
                    return false;
                }
                cx9 cx9Var = this.j;
                Object objPoll2 = this.n.poll();
                try {
                    if (objPoll2 == null) {
                        objPoll = this.o.poll();
                        if (objPoll instanceof y77) {
                            i = this.r;
                            str = this.s;
                            if (i != -1) {
                                h77Var = this.m;
                                this.m = null;
                                bx9 bx9Var = this.i;
                                this.i = null;
                                r8 = this.j;
                                this.j = null;
                                this.k.e();
                                r7 = bx9Var;
                            } else {
                                this.k.c(new a87(this.l + " cancel", this), 60000000000L);
                                h77Var = null;
                                r7 = 0;
                                r8 = null;
                            }
                            if (objPoll2 == null) {
                                cx9Var.getClass();
                                cx9Var.d(10, (ci0) objPoll2);
                            } else if (objPoll instanceof z77) {
                                cx9Var.getClass();
                                cx9Var.j(((z77) objPoll).a);
                                synchronized (this) {
                                    this.p -= r5.a.X.length;
                                }
                            } else {
                                if (!(objPoll instanceof y77)) {
                                    throw new AssertionError();
                                }
                                y77 y77Var = (y77) objPoll;
                                cx9Var.getClass();
                                short s = y77Var.a;
                                ci0 ci0Var = y77Var.b;
                                ci0 ci0Var2 = ci0.h0;
                                if (s < 1000 || s >= 5000) {
                                    str2 = "Code must be in range [1000,5000): " + ((int) s);
                                } else if ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) {
                                    str2 = null;
                                } else {
                                    str2 = "Code " + ((int) s) + " is reserved and may not be used.";
                                }
                                if (str2 != null) {
                                    throw new IllegalArgumentException(str2.toString());
                                }
                                tf0 tf0Var = new tf0();
                                tf0Var.C0(s);
                                if (ci0Var != null) {
                                    tf0Var.h0(ci0Var);
                                }
                                try {
                                    cx9Var.d(8, tf0Var.m(tf0Var.Y));
                                    if (h77Var != null) {
                                        cj4 cj4Var = this.a;
                                        str.getClass();
                                        hg0 hg0Var = (hg0) cj4Var.X;
                                        hg0Var.b(new an4(i));
                                        hg0Var.d(null);
                                    }
                                } finally {
                                    cx9Var.l0 = true;
                                }
                            }
                            return true;
                        }
                        if (objPoll == null) {
                            return false;
                        }
                        str = null;
                    } else {
                        objPoll = null;
                        str = null;
                    }
                    if (objPoll2 == null) {
                    }
                    return true;
                } finally {
                    if (h77Var != null) {
                        zn9.d(h77Var);
                    }
                    if (r7 != 0) {
                        zn9.d(r7);
                    }
                    if (r8 != null) {
                        zn9.d(r8);
                    }
                }
                String str3 = str;
                r8 = str3;
                i = -1;
                h77Var = r8;
                r7 = str3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
