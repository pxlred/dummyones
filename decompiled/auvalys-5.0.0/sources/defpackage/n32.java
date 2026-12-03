package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n32 implements AutoCloseable {
    public static final gd7 v0 = new gd7("[a-z0-9_-]{1,120}");
    public final v86 X;
    public final long Y;
    public final v86 Z;
    public final v86 h0;
    public final v86 i0;
    public final LinkedHashMap j0;
    public final ck1 k0;
    public final Object l0;
    public long m0;
    public int n0;
    public z67 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public final m32 u0;

    public n32(long j, ap2 ap2Var, v86 v86Var) {
        this.X = v86Var;
        this.Y = j;
        if (j <= 0) {
            qi0.n("maxSize <= 0");
            throw null;
        }
        this.Z = v86Var.e("journal");
        this.h0 = v86Var.e("journal.tmp");
        this.i0 = v86Var.e("journal.bkp");
        this.j0 = new LinkedHashMap(0, 0.75f, true);
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        am1 am1Var = bm1.Y;
        this.k0 = r55.h(bi1.I(tr8VarA, mw1Var.F0(1)));
        this.l0 = new Object();
        this.u0 = new m32(ap2Var);
    }

    public static void N(String str) {
        if (v0.d(str)) {
            return;
        }
        qi0.m(u06.n("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    public final void B() throws Throwable {
        zd8 zd8VarN = this.u0.Z.N(this.Z);
        zd8VarN.getClass();
        a77 a77Var = new a77(zd8VarN);
        try {
            String strD = a77Var.D(Long.MAX_VALUE);
            String strD2 = a77Var.D(Long.MAX_VALUE);
            String strD3 = a77Var.D(Long.MAX_VALUE);
            String strD4 = a77Var.D(Long.MAX_VALUE);
            String strD5 = a77Var.D(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !tt3.o0(String.valueOf(3), strD3) || !tt3.o0(String.valueOf(2), strD4) || strD5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD3 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    E(a77Var.D(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.n0 = i - this.j0.size();
                    if (a77Var.d()) {
                        this.o0 = w();
                    } else {
                        b0();
                    }
                    try {
                        a77Var.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th != null) {
                        throw th;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                a77Var.close();
            } catch (Throwable th3) {
                x32.e(th, th3);
            }
        }
    }

    public final void E(String str) throws IOException {
        String strSubstring;
        int iB0 = rp8.b0(str, ' ', 0, 6);
        if (iB0 == -1) {
            ju1.q("unexpected journal line: ".concat(str));
            return;
        }
        int i = iB0 + 1;
        int iB02 = rp8.b0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.j0;
        if (iB02 == -1) {
            strSubstring = str.substring(i);
            if (iB0 == 6 && zp8.N(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iB02);
        }
        Object k32Var = linkedHashMap.get(strSubstring);
        if (k32Var == null) {
            k32Var = new k32(this, strSubstring);
            linkedHashMap.put(strSubstring, k32Var);
        }
        k32 k32Var2 = (k32) k32Var;
        if (iB02 == -1 || iB0 != 5 || !zp8.N(str, "CLEAN", false)) {
            if (iB02 == -1 && iB0 == 5 && zp8.N(str, "DIRTY", false)) {
                k32Var2.g = new eq2(this, k32Var2);
                return;
            } else {
                if (iB02 == -1 && iB0 == 4 && zp8.N(str, "READ", false)) {
                    return;
                }
                ju1.q("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listR0 = rp8.r0(str.substring(iB02 + 1), new char[]{' '});
        k32Var2.e = true;
        k32Var2.g = null;
        if (listR0.size() != 2) {
            w57.q("unexpected journal line: ", listR0);
            return;
        }
        try {
            int size = listR0.size();
            for (int i2 = 0; i2 < size; i2++) {
                k32Var2.b[i2] = Long.parseLong((String) listR0.get(i2));
            }
        } catch (NumberFormatException unused) {
            w57.q("unexpected journal line: ", listR0);
        }
    }

    public final void H(k32 k32Var) {
        z67 z67Var;
        int i = k32Var.h;
        String str = k32Var.a;
        if (i > 0 && (z67Var = this.o0) != null) {
            z67Var.Q("DIRTY");
            z67Var.writeByte(32);
            z67Var.Q(str);
            z67Var.writeByte(10);
            z67Var.flush();
        }
        if (k32Var.h > 0 || k32Var.g != null) {
            k32Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.u0.s((v86) k32Var.c.get(i2));
            long j = this.m0;
            long[] jArr = k32Var.b;
            this.m0 = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.n0++;
        z67 z67Var2 = this.o0;
        if (z67Var2 != null) {
            z67Var2.Q("REMOVE");
            z67Var2.writeByte(32);
            z67Var2.Q(str);
            z67Var2.writeByte(10);
            z67Var2.flush();
        }
        this.j0.remove(str);
        if (this.n0 >= 2000) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        H(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        while (this.m0 > this.Y) {
            for (k32 k32Var : this.j0.values()) {
                if (!k32Var.f) {
                    break;
                }
            }
            return;
        }
        this.s0 = false;
    }

    public final void b0() {
        synchronized (this.l0) {
            try {
                z67 z67Var = this.o0;
                if (z67Var != null) {
                    z67Var.close();
                }
                c68 c68VarK = this.u0.K(this.h0, false);
                c68VarK.getClass();
                z67 z67Var2 = new z67(c68VarK);
                try {
                    z67Var2.Q("libcore.io.DiskLruCache");
                    z67Var2.writeByte(10);
                    z67Var2.Q("1");
                    z67Var2.writeByte(10);
                    z67Var2.l(3L);
                    z67Var2.writeByte(10);
                    z67Var2.l(2L);
                    z67Var2.writeByte(10);
                    z67Var2.writeByte(10);
                    for (k32 k32Var : this.j0.values()) {
                        if (k32Var.g != null) {
                            z67Var2.Q("DIRTY");
                            z67Var2.writeByte(32);
                            z67Var2.Q(k32Var.a);
                            z67Var2.writeByte(10);
                        } else {
                            z67Var2.Q("CLEAN");
                            z67Var2.writeByte(32);
                            z67Var2.Q(k32Var.a);
                            for (long j : k32Var.b) {
                                z67Var2.writeByte(32);
                                z67Var2.l(j);
                            }
                            z67Var2.writeByte(10);
                        }
                    }
                    try {
                        z67Var2.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        z67Var2.close();
                    } catch (Throwable th3) {
                        x32.e(th, th3);
                    }
                }
                if (th != null) {
                    throw th;
                }
                boolean zW = this.u0.w(this.Z);
                m32 m32Var = this.u0;
                if (zW) {
                    m32Var.Z.j(this.Z, this.i0);
                    this.u0.Z.j(this.h0, this.Z);
                    this.u0.p(this.i0);
                } else {
                    m32Var.Z.j(this.h0, this.Z);
                }
                this.o0 = w();
                this.n0 = 0;
                this.p0 = false;
                this.t0 = false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.l0) {
            try {
                if (this.q0 && !this.r0) {
                    for (k32 k32Var : (k32[]) this.j0.values().toArray(new k32[0])) {
                        eq2 eq2Var = k32Var.g;
                        if (eq2Var != null) {
                            k32 k32Var2 = (k32) eq2Var.Y;
                            if (tt3.o0(k32Var2.g, eq2Var)) {
                                k32Var2.f = true;
                            }
                        }
                    }
                    K();
                    r55.B(this.k0, null);
                    z67 z67Var = this.o0;
                    z67Var.getClass();
                    z67Var.close();
                    this.o0 = null;
                    this.r0 = true;
                    return;
                }
                this.r0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0116 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:24:0x0040, B:27:0x005a, B:29:0x006e, B:31:0x007e, B:33:0x0085, B:28:0x0063, B:37:0x00a5, B:39:0x00ac, B:42:0x00b1, B:44:0x00c2, B:47:0x00c7, B:52:0x0102, B:54:0x010d, B:58:0x0116, B:48:0x00df, B:50:0x00f4, B:51:0x00ff, B:36:0x0095, B:61:0x011b, B:62:0x0122), top: B:65:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(eq2 eq2Var, boolean z) {
        synchronized (this.l0) {
            k32 k32Var = (k32) eq2Var.Y;
            if (!tt3.o0(k32Var.g, eq2Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || k32Var.f) {
                for (int i = 0; i < 2; i++) {
                    this.u0.s((v86) k32Var.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) eq2Var.Z)[i2] && !this.u0.w((v86) k32Var.d.get(i2))) {
                        eq2Var.q(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    v86 v86Var = (v86) k32Var.d.get(i3);
                    v86 v86Var2 = (v86) k32Var.c.get(i3);
                    boolean zW = this.u0.w(v86Var);
                    m32 m32Var = this.u0;
                    if (zW) {
                        v86Var2.getClass();
                        m32Var.Z.j(v86Var, v86Var2);
                    } else {
                        x32.j(m32Var, (v86) k32Var.c.get(i3));
                    }
                    long j = k32Var.b[i3];
                    Long l = (Long) this.u0.B(v86Var2).e;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    k32Var.b[i3] = jLongValue;
                    this.m0 = (this.m0 - j) + jLongValue;
                }
            }
            k32Var.g = null;
            if (k32Var.f) {
                H(k32Var);
                return;
            }
            this.n0++;
            z67 z67Var = this.o0;
            z67Var.getClass();
            if (z || k32Var.e) {
                k32Var.e = true;
                z67Var.Q("CLEAN");
                z67Var.writeByte(32);
                z67Var.Q(k32Var.a);
                for (long j2 : k32Var.b) {
                    z67Var.writeByte(32);
                    z67Var.l(j2);
                }
                z67Var.writeByte(10);
            } else {
                this.j0.remove(k32Var.a);
                z67Var.Q("REMOVE");
                z67Var.writeByte(32);
                z67Var.Q(k32Var.a);
                z67Var.writeByte(10);
            }
            z67Var.flush();
            if (this.m0 > this.Y) {
                s();
            } else if (this.n0 >= 2000) {
            }
        }
    }

    public final eq2 j(String str) {
        synchronized (this.l0) {
            if (this.r0) {
                throw new IllegalStateException("cache is closed");
            }
            N(str);
            p();
            k32 k32Var = (k32) this.j0.get(str);
            if ((k32Var != null ? k32Var.g : null) != null) {
                return null;
            }
            if (k32Var != null && k32Var.h != 0) {
                return null;
            }
            if (!this.s0 && !this.t0) {
                z67 z67Var = this.o0;
                z67Var.getClass();
                z67Var.Q("DIRTY");
                z67Var.writeByte(32);
                z67Var.Q(str);
                z67Var.writeByte(10);
                z67Var.flush();
                if (this.p0) {
                    return null;
                }
                if (k32Var == null) {
                    k32Var = new k32(this, str);
                    this.j0.put(str, k32Var);
                }
                eq2 eq2Var = new eq2(this, k32Var);
                k32Var.g = eq2Var;
                return eq2Var;
            }
            s();
            return null;
        }
    }

    public final l32 l(String str) {
        l32 l32VarA;
        synchronized (this.l0) {
            if (this.r0) {
                throw new IllegalStateException("cache is closed");
            }
            N(str);
            p();
            k32 k32Var = (k32) this.j0.get(str);
            if (k32Var != null && (l32VarA = k32Var.a()) != null) {
                boolean z = true;
                this.n0++;
                z67 z67Var = this.o0;
                z67Var.getClass();
                z67Var.Q("READ");
                z67Var.writeByte(32);
                z67Var.Q(str);
                z67Var.writeByte(10);
                z67Var.flush();
                if (this.n0 < 2000) {
                    z = false;
                }
                if (z) {
                    s();
                }
                return l32VarA;
            }
            return null;
        }
    }

    public final void p() {
        synchronized (this.l0) {
            try {
                if (this.q0) {
                    return;
                }
                this.u0.p(this.h0);
                if (this.u0.w(this.i0)) {
                    boolean zW = this.u0.w(this.Z);
                    m32 m32Var = this.u0;
                    v86 v86Var = this.i0;
                    if (zW) {
                        m32Var.p(v86Var);
                    } else {
                        m32Var.Z.j(v86Var, this.Z);
                    }
                }
                if (this.u0.w(this.Z)) {
                    try {
                        B();
                        y();
                        this.q0 = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            x32.l(this.u0, this.X);
                            this.r0 = false;
                        } catch (Throwable th) {
                            this.r0 = false;
                            throw th;
                        }
                    }
                }
                b0();
                this.q0 = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s() {
        rr5.Y(this.k0, null, null, new hr((Object) this, (ek1) null, (byte) 5), 3);
    }

    public final z67 w() {
        return new z67(new yz1(this.u0.Z.d(this.Z), new x41((Object) this, (byte) 8)));
    }

    public final void y() {
        Iterator it = this.j0.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            k32 k32Var = (k32) it.next();
            int i = 0;
            if (k32Var.g == null) {
                while (i < 2) {
                    j += k32Var.b[i];
                    i++;
                }
            } else {
                k32Var.g = null;
                while (i < 2) {
                    v86 v86Var = (v86) k32Var.c.get(i);
                    m32 m32Var = this.u0;
                    m32Var.s(v86Var);
                    m32Var.s((v86) k32Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.m0 = j;
    }
}
