package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ki0 implements as1 {
    public final b58 X;
    public final as1 Y;
    public final wz8 Z;
    public final as1 h0;
    public final boolean i0 = false;
    public final boolean j0;
    public final boolean k0;
    public Uri l0;
    public hs1 m0;
    public hs1 n0;
    public as1 o0;
    public long p0;
    public long q0;
    public long r0;
    public c58 s0;
    public boolean t0;
    public boolean u0;
    public long v0;

    public ki0(b58 b58Var, as1 as1Var, as1 as1Var2, ii0 ii0Var, int i) {
        this.X = b58Var;
        this.Y = as1Var2;
        this.j0 = (i & 2) != 0;
        this.k0 = false;
        if (as1Var != null) {
            this.h0 = as1Var;
            this.Z = ii0Var != null ? new wz8(as1Var, ii0Var) : null;
        } else {
            this.h0 = wd6.X;
            this.Z = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        b58 b58Var = this.X;
        as1 as1Var = this.o0;
        if (as1Var == null) {
            return;
        }
        try {
            as1Var.close();
        } finally {
            this.n0 = null;
            this.o0 = null;
            c58 c58Var = this.s0;
            if (c58Var != null) {
                b58Var.k(c58Var);
                this.s0 = null;
            }
        }
    }

    public final void b(hs1 hs1Var, boolean z) throws InterruptedIOException {
        c58 c58VarO;
        hs1 hs1VarA;
        as1 as1Var;
        String str = hs1Var.h;
        String str2 = ao9.a;
        if (this.u0) {
            c58VarO = null;
        } else {
            boolean z2 = this.i0;
            b58 b58Var = this.X;
            long j = this.q0;
            if (z2) {
                try {
                    long j2 = this.r0;
                    synchronized (b58Var) {
                        b58Var.c();
                        while (true) {
                            c58VarO = b58Var.o(j, j2, str);
                            if (c58VarO != null) {
                                break;
                            } else {
                                b58Var.wait();
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                c58VarO = b58Var.o(j, this.r0, str);
            }
        }
        if (c58VarO == null) {
            as1Var = this.h0;
            gs1 gs1VarA = hs1Var.a();
            gs1VarA.f = this.q0;
            gs1VarA.g = this.r0;
            hs1VarA = gs1VarA.a();
        } else if (c58VarO.h0) {
            Uri uriFromFile = Uri.fromFile(c58VarO.i0);
            long j3 = c58VarO.Y;
            long j4 = this.q0 - j3;
            long jMin = c58VarO.Z - j4;
            long j5 = this.r0;
            if (j5 != -1) {
                jMin = Math.min(jMin, j5);
            }
            gs1 gs1VarA2 = hs1Var.a();
            gs1VarA2.a = uriFromFile;
            gs1VarA2.b = j3;
            gs1VarA2.f = j4;
            gs1VarA2.g = jMin;
            hs1VarA = gs1VarA2.a();
            as1Var = this.Y;
        } else {
            long jMin2 = c58VarO.Z;
            long j6 = this.r0;
            if (jMin2 == -1) {
                jMin2 = j6;
            } else if (j6 != -1) {
                jMin2 = Math.min(jMin2, j6);
            }
            gs1 gs1VarA3 = hs1Var.a();
            gs1VarA3.f = this.q0;
            gs1VarA3.g = jMin2;
            hs1VarA = gs1VarA3.a();
            as1Var = this.Z;
            if (as1Var == null) {
                as1Var = this.h0;
                this.X.k(c58VarO);
                c58VarO = null;
            }
        }
        this.v0 = (this.u0 || as1Var != this.h0) ? Long.MAX_VALUE : this.q0 + 102400;
        if (z) {
            w02.L(this.o0 == this.h0);
            if (as1Var == this.h0) {
                return;
            }
            try {
                a();
            } catch (Throwable th) {
                if (!c58VarO.h0) {
                    this.X.k(c58VarO);
                }
                throw th;
            }
        }
        if (c58VarO != null && !c58VarO.h0) {
            this.s0 = c58VarO;
        }
        this.o0 = as1Var;
        this.n0 = hs1VarA;
        this.p0 = 0L;
        long j7 = as1Var.j(hs1VarA);
        xd5 xd5Var = new xd5((byte) 12);
        if (hs1VarA.g == -1 && j7 != -1) {
            this.r0 = j7;
            xd5Var.d("exo_len", Long.valueOf(this.q0 + j7));
        }
        if (!(this.o0 == this.Y)) {
            Uri uriX = as1Var.x();
            this.l0 = uriX;
            Uri uri = hs1Var.a.equals(uriX) ? null : this.l0;
            if (uri == null) {
                ((ArrayList) xd5Var.Z).add("exo_redir");
                ((HashMap) xd5Var.Y).remove("exo_redir");
            } else {
                xd5Var.d("exo_redir", uri.toString());
            }
        }
        if (this.o0 == this.Z) {
            this.X.b(str, xd5Var);
        }
    }

    @Override // defpackage.as1
    public final void close() {
        this.m0 = null;
        this.l0 = null;
        this.q0 = 0L;
        try {
            a();
        } catch (Throwable th) {
            if (this.o0 == this.Y || (th instanceof fi0)) {
                this.t0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        return !(this.o0 == this.Y) ? this.h0.g() : Collections.EMPTY_MAP;
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) {
        long j;
        b58 b58Var = this.X;
        try {
            String string = hs1Var.h;
            long j2 = hs1Var.f;
            long j3 = hs1Var.g;
            if (string == null) {
                string = hs1Var.a.toString();
            }
            gs1 gs1VarA = hs1Var.a();
            gs1VarA.h = string;
            hs1 hs1VarA = gs1VarA.a();
            this.m0 = hs1VarA;
            Uri uri = hs1VarA.a;
            byte[] bArr = (byte[]) b58Var.g(string).b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.l0 = uri;
            this.q0 = j2;
            long jA = -1;
            boolean z = (this.j0 && this.t0) || (this.k0 && j3 == -1);
            this.u0 = z;
            if (z) {
                this.r0 = -1L;
                j = -1;
            } else {
                j = -1;
                jA = fj1.a(b58Var.g(string));
                this.r0 = jA;
                if (jA != -1) {
                    jA -= j2;
                    this.r0 = jA;
                    if (jA < 0) {
                        throw new es1(2008);
                    }
                }
            }
            if (j3 != j) {
                jA = jA == j ? j3 : Math.min(jA, j3);
                this.r0 = jA;
            }
            if (jA > 0 || jA == j) {
                b(hs1VarA, false);
            }
            return j3 != j ? j3 : this.r0;
        } catch (Throwable th) {
            if (this.o0 == this.Y || (th instanceof fi0)) {
                this.t0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        as1 as1Var = this.Y;
        if (i2 == 0) {
            return 0;
        }
        if (this.r0 == 0) {
            return -1;
        }
        hs1 hs1Var = this.m0;
        hs1Var.getClass();
        hs1 hs1Var2 = this.n0;
        hs1Var2.getClass();
        try {
            if (this.q0 >= this.v0) {
                b(hs1Var, true);
            }
            as1 as1Var2 = this.o0;
            as1Var2.getClass();
            int i4 = as1Var2.read(bArr, i, i2);
            as1 as1Var3 = this.o0;
            if (i4 != -1) {
                long j2 = i4;
                this.q0 += j2;
                this.p0 += j2;
                long j3 = this.r0;
                if (j3 == -1) {
                    return i4;
                }
                this.r0 = j3 - j2;
                return i4;
            }
            if (!(as1Var3 == as1Var)) {
                j = -1;
                long j4 = hs1Var2.g;
                if (j4 != -1) {
                    i3 = i4;
                    if (this.p0 < j4) {
                    }
                } else {
                    i3 = i4;
                }
                String str = hs1Var.h;
                String str2 = ao9.a;
                this.r0 = 0L;
                if (!(as1Var3 == this.Z)) {
                    return i3;
                }
                xd5 xd5Var = new xd5((byte) 12);
                xd5Var.d("exo_len", Long.valueOf(this.q0));
                this.X.b(str, xd5Var);
                return i3;
            }
            i3 = i4;
            j = -1;
            long j5 = this.r0;
            if (j5 <= 0 && j5 != j) {
                return i3;
            }
            a();
            b(hs1Var, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.o0 == as1Var || (th instanceof fi0)) {
                this.t0 = true;
            }
            throw th;
        }
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.l0;
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.Y.y(wu1Var);
        this.h0.y(wu1Var);
    }
}
