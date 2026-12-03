package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lz6 implements gd5, fn2, ru4 {
    public static final Map W0;
    public static final jx2 X0;
    public kz6[] A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public aj0 F0;
    public ht7 G0;
    public long H0;
    public boolean I0;
    public int J0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public int O0;
    public boolean P0;
    public long Q0;
    public long R0;
    public boolean S0;
    public int T0;
    public boolean U0;
    public boolean V0;
    public final Uri X;
    public final as1 Y;
    public final ia2 Z;
    public final ww1 h0;
    public final yy2 i0;
    public final ea2 j0;
    public final oz6 k0;
    public final be l0;
    public final String m0;
    public final jx2 o0;
    public final long p0;
    public final eq q0;
    public final eq r0;
    public final ug1 s0;
    public final ez6 t0;
    public final ez6 u0;
    public final Handler v0;
    public fd5 w0;
    public ji3 x0;
    public hz6[] y0;
    public hn7[] z0;
    public final long n0 = 1048576;
    public final long K0 = Long.MIN_VALUE;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        W0 = Collections.unmodifiableMap(map);
        ix2 ix2Var = new ix2();
        ix2Var.a = "icy";
        ix2Var.n = tj5.k("application/x-icy");
        X0 = new jx2(ix2Var);
    }

    public lz6(Uri uri, as1 as1Var, eq eqVar, ia2 ia2Var, ea2 ea2Var, ww1 ww1Var, yy2 yy2Var, oz6 oz6Var, be beVar, String str, jx2 jx2Var, long j, ee7 ee7Var) {
        this.X = uri;
        this.Y = as1Var;
        this.Z = ia2Var;
        this.j0 = ea2Var;
        this.h0 = ww1Var;
        this.i0 = yy2Var;
        this.k0 = oz6Var;
        this.l0 = beVar;
        this.m0 = str;
        this.o0 = jx2Var;
        this.q0 = ee7Var != null ? new eq(ee7Var, (byte) 1) : new eq("ProgressiveMediaPeriod");
        this.r0 = eqVar;
        this.p0 = j;
        this.s0 = new ug1();
        this.t0 = new ez6(this, (byte) 1);
        this.u0 = new ez6(this, (byte) 2);
        this.v0 = ao9.m(null);
        this.A0 = new kz6[0];
        this.z0 = new hn7[0];
        this.y0 = new hz6[0];
        this.R0 = -9223372036854775807L;
        this.J0 = 1;
    }

    public final void A(ht7 ht7Var) {
        this.G0 = this.x0 == null ? ht7Var : new h70(-9223372036854775807L);
        this.H0 = ht7Var.g();
        boolean z = !this.P0 && ht7Var.g() == -9223372036854775807L;
        this.I0 = z;
        this.J0 = z ? 7 : 1;
        if (this.C0) {
            this.k0.v(this.H0, ht7Var, z);
        } else {
            w();
        }
    }

    public final void B() {
        iz6 iz6Var = new iz6(this, this.X, this.Y, this.r0, this, this.s0);
        if (this.C0) {
            w02.L(v());
            long j = this.K0;
            if (j == Long.MIN_VALUE) {
                j = this.H0;
            }
            if (j != -9223372036854775807L && this.R0 > j) {
                this.U0 = true;
                this.R0 = -9223372036854775807L;
                return;
            }
            ht7 ht7Var = this.G0;
            ht7Var.getClass();
            long j2 = ht7Var.e(this.R0).a.b;
            long j3 = this.R0;
            iz6Var.f.a = j2;
            iz6Var.i = j3;
            iz6Var.h = true;
            iz6Var.l = false;
            for (hn7 hn7Var : this.z0) {
                hn7Var.t = this.R0;
            }
            this.R0 = -9223372036854775807L;
        }
        this.T0 = t();
        int iO = this.h0.O(this.J0);
        eq eqVar = this.q0;
        eqVar.getClass();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        eqVar.h0 = null;
        su4 su4Var = new su4(eqVar, looperMyLooper, iz6Var, this, iO, SystemClock.elapsedRealtime());
        w02.L(((su4) eqVar.Z) == null);
        eqVar.Z = su4Var;
        su4Var.b();
    }

    public final boolean C() {
        return this.M0 || v();
    }

    @Override // defpackage.fn2
    public final vc9 E(int i, int i2) {
        return z(new kz6(i, false));
    }

    @Override // defpackage.fn2
    public final void H(ht7 ht7Var) {
        this.v0.post(new vl5((Object) this, (Object) ht7Var, (byte) 8));
    }

    @Override // defpackage.ru4
    public final void a(tu4 tu4Var, long j, long j2, boolean z) {
        iz6 iz6Var = (iz6) tu4Var;
        kk8 kk8Var = iz6Var.b;
        qu4 qu4Var = new qu4(iz6Var.j, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        this.h0.getClass();
        long j3 = iz6Var.i;
        long j4 = this.H0;
        yy2 yy2Var = this.i0;
        yy2Var.j(new wf5(yy2Var, qu4Var, new uc5(1, -1, null, ao9.Z(j3), ao9.Z(j4)), (byte) 1));
        if (z) {
            return;
        }
        for (hn7 hn7Var : this.z0) {
            hn7Var.q(false);
        }
        if (this.O0 > 0) {
            fd5 fd5Var = this.w0;
            fd5Var.getClass();
            fd5Var.e(this);
        }
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) throws Throwable {
        rl2 rl2Var;
        s();
        aj0 aj0Var = this.F0;
        tc9 tc9Var = (tc9) aj0Var.X;
        boolean[] zArr3 = (boolean[]) aj0Var.Z;
        int i = this.O0;
        for (int i2 = 0; i2 < rl2VarArr.length; i2++) {
            in7 in7Var = in7VarArr[i2];
            if (in7Var != null && (rl2VarArr[i2] == null || !zArr[i2])) {
                int i3 = ((jz6) in7Var).X;
                w02.L(zArr3[i3]);
                this.O0--;
                zArr3[i3] = false;
                in7VarArr[i2] = null;
            }
        }
        boolean z = !this.L0 ? j == 0 || this.E0 : i != 0;
        for (int i4 = 0; i4 < rl2VarArr.length; i4++) {
            if (in7VarArr[i4] == null && (rl2Var = rl2VarArr[i4]) != null) {
                w02.L(rl2Var.length() == 1);
                w02.L(rl2Var.e(0) == 0);
                int iIndexOf = tc9Var.b.indexOf(rl2Var.a());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                w02.L(!zArr3[iIndexOf]);
                this.O0++;
                zArr3[iIndexOf] = true;
                this.N0 = rl2Var.h().u | this.N0;
                in7VarArr[i4] = new jz6(this, iIndexOf);
                zArr2[i4] = true;
                if (!z) {
                    hn7 hn7Var = this.z0[iIndexOf];
                    z = (hn7Var.q + hn7Var.s == 0 || hn7Var.r(j, true)) ? false : true;
                }
            }
        }
        if (this.O0 == 0) {
            this.S0 = false;
            this.M0 = false;
            this.N0 = false;
            eq eqVar = this.q0;
            if (eqVar.J()) {
                for (hn7 hn7Var2 : this.z0) {
                    hn7Var2.i();
                }
                su4 su4Var = (su4) eqVar.Z;
                su4Var.getClass();
                su4Var.a(false);
            } else {
                this.U0 = false;
                for (hn7 hn7Var3 : this.z0) {
                    hn7Var3.q(false);
                }
            }
        } else if (z) {
            j = g(j);
            for (int i5 = 0; i5 < in7VarArr.length; i5++) {
                if (in7VarArr[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.L0 = true;
        return j;
    }

    @Override // defpackage.lx7
    public final long c() {
        return n();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce A[RETURN] */
    @Override // defpackage.gd5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(long j, it7 it7Var) {
        s();
        if (!this.G0.b()) {
            return 0L;
        }
        gt7 gt7VarE = this.G0.e(j);
        long j2 = gt7VarE.a.a;
        long j3 = gt7VarE.b.a;
        long j4 = it7Var.b;
        long j5 = it7Var.a;
        if (j5 == 0 && j4 == 0) {
            return j;
        }
        String str = ao9.a;
        long j6 = j - j5;
        long j7 = Long.MAX_VALUE;
        long j8 = (((j5 ^ j) > 0L ? 1 : ((j5 ^ j) == 0L ? 0 : -1)) >= 0) | (((j ^ j6) > 0L ? 1 : ((j ^ j6) == 0L ? 0 : -1)) >= 0) ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j8 == Long.MIN_VALUE && j6 != Long.MIN_VALUE) || (j8 == Long.MAX_VALUE && j6 != Long.MAX_VALUE)) {
            j8 = Long.MIN_VALUE;
        }
        long j9 = j + j4;
        long j10 = (((j4 ^ j) > 0L ? 1 : ((j4 ^ j) == 0L ? 0 : -1)) < 0) | (((j ^ j9) > 0L ? 1 : ((j ^ j9) == 0L ? 0 : -1)) >= 0) ? j9 : ((j9 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j10 != Long.MIN_VALUE || j9 == Long.MIN_VALUE) && (j10 != Long.MAX_VALUE || j9 == Long.MAX_VALUE)) {
            j7 = j10;
        }
        boolean z = j8 <= j2 && j2 <= j7;
        boolean z2 = j8 <= j3 && j3 <= j7;
        if (!z || !z2) {
            if (!z) {
                return z2 ? j3 : j8;
            }
            return j2;
        }
        if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
            return j2;
        }
    }

    @Override // defpackage.ru4
    public final void e(tu4 tu4Var, long j, long j2) {
        iz6 iz6Var = (iz6) tu4Var;
        if (this.H0 == -9223372036854775807L && this.G0 != null) {
            long jU = u(true);
            long j3 = jU == Long.MIN_VALUE ? 0L : jU + 10000;
            this.H0 = j3;
            this.k0.v(j3, this.G0, this.I0);
        }
        kk8 kk8Var = iz6Var.b;
        qu4 qu4Var = new qu4(iz6Var.j, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        this.h0.getClass();
        long j4 = iz6Var.i;
        long j5 = this.H0;
        yy2 yy2Var = this.i0;
        yy2Var.j(new wf5(yy2Var, qu4Var, new uc5(1, -1, null, ao9.Z(j4), ao9.Z(j5)), (byte) 0));
        this.U0 = true;
        fd5 fd5Var = this.w0;
        fd5Var.getClass();
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() throws IOException {
        int iO = this.h0.O(this.J0);
        eq eqVar = this.q0;
        IOException iOException = (IOException) eqVar.h0;
        if (iOException != null) {
            throw iOException;
        }
        su4 su4Var = (su4) eqVar.Z;
        if (su4Var != null) {
            if (iO == Integer.MIN_VALUE) {
                iO = su4Var.X;
            }
            IOException iOException2 = su4Var.i0;
            if (iOException2 != null && su4Var.j0 > iO) {
                throw iOException2;
            }
        }
        if (this.U0 && !this.C0) {
            throw m86.a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    @Override // defpackage.gd5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(long j) throws Throwable {
        boolean zR;
        s();
        boolean[] zArr = (boolean[]) this.F0.Y;
        if (!this.G0.b()) {
            j = 0;
        }
        this.M0 = false;
        boolean z = this.Q0 == j;
        this.Q0 = j;
        if (v()) {
            this.R0 = j;
            return j;
        }
        if (this.J0 == 7 || !(this.U0 || this.q0.J())) {
            this.S0 = false;
            this.R0 = j;
            this.U0 = false;
            this.N0 = false;
            if (!this.q0.J()) {
                for (hn7 hn7Var : this.z0) {
                    hn7Var.i();
                }
                su4 su4Var = (su4) this.q0.Z;
                su4Var.getClass();
                su4Var.a(false);
                return j;
            }
            this.q0.h0 = null;
            for (hn7 hn7Var2 : this.z0) {
                hn7Var2.q(false);
            }
        } else {
            int length = this.z0.length;
            for (int i = 0; i < length; i++) {
                hn7 hn7Var3 = this.z0[i];
                if (this.y0[i].d.get() == gz6.X) {
                    int i2 = hn7Var3.q;
                    if (hn7Var3.s + i2 != 0 || !z) {
                        if (this.E0) {
                            synchronized (hn7Var3) {
                                synchronized (hn7Var3) {
                                    hn7Var3.s = 0;
                                    mk2 mk2Var = hn7Var3.a;
                                    mk2Var.f = (ie0) mk2Var.e;
                                }
                            }
                            int i3 = hn7Var3.q;
                            if (i2 >= i3 && i2 <= hn7Var3.p + i3) {
                                int i4 = hn7Var3.x;
                                if (i4 == -1 || i2 < i4) {
                                    hn7Var3.t = Long.MIN_VALUE;
                                    hn7Var3.s = i2 - i3;
                                    zR = true;
                                }
                            }
                            zR = false;
                        } else {
                            zR = hn7Var3.r(j, this.U0);
                        }
                        if (!zR && (zArr[i] || !this.D0)) {
                            this.S0 = false;
                            this.R0 = j;
                            this.U0 = false;
                            this.N0 = false;
                            if (!this.q0.J()) {
                            }
                        }
                    }
                }
            }
        }
        return j;
    }

    @Override // defpackage.lx7
    public final boolean h() {
        boolean z;
        if (this.U0 || !this.q0.J()) {
            return false;
        }
        ug1 ug1Var = this.s0;
        synchronized (ug1Var) {
            z = ug1Var.b;
        }
        return z;
    }

    @Override // defpackage.ru4
    public final void i(tu4 tu4Var, long j, long j2, int i) {
        iz6 iz6Var = (iz6) tu4Var;
        kk8 kk8Var = iz6Var.b;
        qu4 qu4Var = i == 0 ? new qu4(iz6Var.j, j) : new qu4(iz6Var.j, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        uc5 uc5Var = new uc5(1, -1, null, ao9.Z(iz6Var.i), ao9.Z(this.H0));
        yy2 yy2Var = this.i0;
        yy2Var.j(new vf5(yy2Var, qu4Var, uc5Var, i));
    }

    @Override // defpackage.gd5
    public final long j() {
        if (this.N0) {
            this.N0 = false;
            return this.Q0;
        }
        if (!this.M0) {
            return -9223372036854775807L;
        }
        if (!this.U0 && t() <= this.T0) {
            return -9223372036854775807L;
        }
        this.M0 = false;
        return this.Q0;
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.w0 = fd5Var;
        jx2 jx2Var = this.o0;
        if (jx2Var == null) {
            this.s0.e();
            B();
        } else {
            E(0, 3).g(jx2Var);
            A(new uo3(-9223372036854775807L, new long[]{0}, new long[]{0}));
            r();
            this.R0 = j;
        }
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        s();
        return (tc9) this.F0.X;
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        if (this.U0) {
            return false;
        }
        eq eqVar = this.q0;
        if (((IOException) eqVar.h0) != null || this.S0) {
            return false;
        }
        if ((this.C0 || this.o0 != null) && this.O0 == 0) {
            return false;
        }
        boolean zE = this.s0.e();
        if (eqVar.J()) {
            return zE;
        }
        B();
        return true;
    }

    @Override // defpackage.lx7
    public final long n() {
        long jU;
        boolean z;
        long j;
        s();
        if (this.U0 || this.O0 == 0) {
            return Long.MIN_VALUE;
        }
        if (v()) {
            return this.R0;
        }
        if (this.D0) {
            int length = this.z0.length;
            jU = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                aj0 aj0Var = this.F0;
                if (((boolean[]) aj0Var.Y)[i] && ((boolean[]) aj0Var.Z)[i]) {
                    hn7 hn7Var = this.z0[i];
                    synchronized (hn7Var) {
                        z = hn7Var.y;
                    }
                    if (z) {
                        continue;
                    } else {
                        hn7 hn7Var2 = this.z0[i];
                        synchronized (hn7Var2) {
                            j = hn7Var2.w;
                        }
                        jU = Math.min(jU, j);
                    }
                }
            }
        } else {
            jU = Long.MAX_VALUE;
        }
        if (jU == Long.MAX_VALUE) {
            jU = u(false);
        }
        return jU == Long.MIN_VALUE ? this.Q0 : jU;
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        long jH;
        int i;
        if (this.E0) {
            return;
        }
        s();
        if (v()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.F0.Z;
        int length = this.z0.length;
        for (int i2 = 0; i2 < length; i2++) {
            hn7 hn7Var = this.z0[i2];
            boolean z2 = zArr[i2];
            mk2 mk2Var = hn7Var.a;
            synchronized (hn7Var) {
                try {
                    int i3 = hn7Var.p;
                    jH = -1;
                    if (i3 != 0) {
                        long[] jArr = hn7Var.n;
                        int i4 = hn7Var.r;
                        if (j >= jArr[i4]) {
                            if (z2 && (i = hn7Var.s) != i3) {
                                i3 = i + 1;
                            }
                            int iK = hn7Var.k(i4, i3, j, z);
                            if (iK != -1) {
                                jH = hn7Var.h(iK);
                            }
                        }
                    }
                } finally {
                }
            }
            mk2Var.b(jH);
        }
    }

    @Override // defpackage.ru4
    public final as3 p(tu4 tu4Var, long j, long j2, IOException iOException, int i) {
        as3 as3Var;
        ht7 ht7Var;
        iz6 iz6Var = (iz6) tu4Var;
        kk8 kk8Var = iz6Var.b;
        qu4 qu4Var = new qu4(iz6Var.j, kk8Var.Z, kk8Var.h0, j, kk8Var.Y);
        ao9.Z(iz6Var.i);
        ao9.Z(this.H0);
        long jP = this.h0.P(new yy2(qu4Var, iOException, i));
        if (jP == -9223372036854775807L) {
            as3Var = eq.l0;
        } else {
            int iT = t();
            int i2 = iT > this.T0 ? 1 : 0;
            if (this.P0 || !((ht7Var = this.G0) == null || ht7Var.g() == -9223372036854775807L)) {
                this.T0 = iT;
            } else if (!this.C0 || C()) {
                this.M0 = this.C0;
                this.Q0 = 0L;
                this.T0 = 0;
                for (hn7 hn7Var : this.z0) {
                    hn7Var.q(false);
                }
                iz6Var.f.a = 0L;
                iz6Var.i = 0L;
                iz6Var.h = true;
                iz6Var.l = false;
            } else {
                this.S0 = true;
                as3Var = eq.k0;
            }
            as3Var = new as3(i2, jP);
        }
        int i3 = as3Var.X;
        boolean z = i3 == 0 || i3 == 1;
        uc5 uc5Var = new uc5(1, -1, null, ao9.Z(iz6Var.i), ao9.Z(this.H0));
        yy2 yy2Var = this.i0;
        yy2Var.j(new xf5(yy2Var, qu4Var, uc5Var, iOException, !z));
        return as3Var;
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        boolean z;
        if (this.O0 <= 0 || v()) {
            return;
        }
        boolean z2 = false;
        if (this.K0 != Long.MIN_VALUE) {
            s();
            boolean z3 = true;
            int i = 0;
            while (true) {
                hn7[] hn7VarArr = this.z0;
                if (i >= hn7VarArr.length) {
                    break;
                }
                aj0 aj0Var = this.F0;
                if (((boolean[]) aj0Var.Z)[i] && (((boolean[]) aj0Var.Y)[i] || !this.D0)) {
                    hn7 hn7Var = hn7VarArr[i];
                    synchronized (hn7Var) {
                        z = hn7Var.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.U0 = true;
        }
    }

    @Override // defpackage.fn2
    public final void r() {
        this.B0 = true;
        this.v0.post(this.t0);
    }

    public final void s() {
        w02.L(this.C0);
        this.F0.getClass();
        this.G0.getClass();
    }

    public final int t() {
        int i = 0;
        for (hn7 hn7Var : this.z0) {
            i += hn7Var.q + hn7Var.p;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u(boolean z) {
        long j;
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.z0.length; i++) {
            if (!z) {
                aj0 aj0Var = this.F0;
                aj0Var.getClass();
                if (((boolean[]) aj0Var.Z)[i]) {
                    hn7 hn7Var = this.z0[i];
                    synchronized (hn7Var) {
                        j = hn7Var.w;
                    }
                    jMax = Math.max(jMax, j);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    public final boolean v() {
        return this.R0 != -9223372036854775807L;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:? -> B:103:0x017b). Please report as a decompilation issue!!! */
    public final void w() {
        hn7 hn7Var;
        int iJ;
        int i;
        long j = this.p0;
        if (this.V0 || this.C0 || !this.B0 || this.G0 == null) {
            return;
        }
        for (hn7 hn7Var2 : this.z0) {
            if (hn7Var2.m() == null) {
                return;
            }
        }
        this.s0.d();
        int length = this.z0.length;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char c = 1;
            if (i3 >= length) {
                break;
            }
            jx2 jx2VarM = this.z0[i3].m();
            jx2VarM.getClass();
            int iF = tj5.f(jx2VarM.o);
            char c2 = iF != 1 ? iF != 2 ? iF != 3 ? iF != 4 ? (char) 0 : (char) 2 : (char) 1 : (char) 4 : (char) 3;
            if (i2 == 1) {
                c = 3;
            } else if (i2 == 2) {
                c = 4;
            } else if (i2 != 3) {
                c = i2 != 4 ? (char) 0 : (char) 2;
            }
            if (c2 > c) {
                i4 = i3;
                i2 = iF;
            }
            i3++;
        }
        sc9[] sc9VarArr = new sc9[length];
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            jx2 jx2VarM2 = this.z0[i5].m();
            jx2VarM2.getClass();
            String str = jx2VarM2.o;
            boolean zG = tj5.g(str);
            boolean z = zG || tj5.j(str);
            zArr[i5] = z;
            this.D0 |= z;
            this.E0 = j != -9223372036854775807L && length == 1 && tj5.h(str);
            ji3 ji3Var = this.x0;
            if (ji3Var != null) {
                int i6 = ji3Var.a;
                if (zG || this.A0[i5].b) {
                    li5 li5Var = jx2VarM2.l;
                    li5 li5Var2 = li5Var == null ? new li5(ji3Var) : li5Var.a(ji3Var);
                    ix2 ix2VarA = jx2VarM2.a();
                    ix2VarA.k = li5Var2;
                    jx2VarM2 = new jx2(ix2VarA);
                }
                if (zG && jx2VarM2.h == -1 && jx2VarM2.i == -1 && i6 != -1) {
                    ix2 ix2VarA2 = jx2VarM2.a();
                    ix2VarA2.h = i6;
                    jx2VarM2 = new jx2(ix2VarA2);
                }
            }
            int iG = this.Z.g(jx2VarM2);
            ix2 ix2VarA3 = jx2VarM2.a();
            ix2VarA3.O = iG;
            jx2 jx2Var = new jx2(ix2VarA3);
            if (i5 != i4) {
                ix2 ix2VarA4 = jx2Var.a();
                ix2VarA4.l = Integer.toString(i4);
                jx2Var = new jx2(ix2VarA4);
            }
            sc9VarArr[i5] = new sc9(Integer.toString(i5), jx2Var);
            this.N0 = jx2Var.u | this.N0;
            hn7 hn7Var3 = this.z0[i5];
            long j2 = this.K0;
            synchronized (hn7Var3) {
                try {
                    if (j2 != hn7Var3.u) {
                        if (j2 == Long.MIN_VALUE) {
                            hn7Var3.x = -1;
                        } else {
                            if (j2 <= hn7Var3.w) {
                                iJ = hn7Var3.j(hn7Var3.r, hn7Var3.p, j2, false);
                                hn7Var = hn7Var3;
                            } else {
                                hn7Var = hn7Var3;
                                iJ = -1;
                            }
                            if (iJ == -1) {
                                i = -1;
                            } else {
                                try {
                                    i = hn7Var.q + iJ;
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                            hn7Var.x = i;
                            hn7Var.u = j2;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hn7Var = hn7Var3;
                    throw th;
                }
            }
        }
        tc9 tc9Var = new tc9(sc9VarArr);
        aj0 aj0Var = new aj0();
        aj0Var.X = tc9Var;
        aj0Var.Y = zArr;
        int i7 = tc9Var.a;
        aj0Var.Z = new boolean[i7];
        aj0Var.h0 = new boolean[i7];
        this.F0 = aj0Var;
        if (this.E0 && this.H0 == -9223372036854775807L) {
            this.H0 = j;
            this.G0 = new fz6(this, this.G0);
        }
        this.k0.v(this.H0, this.G0, this.I0);
        this.C0 = true;
        fd5 fd5Var = this.w0;
        fd5Var.getClass();
        fd5Var.a(this);
    }

    public final void x(int i) {
        s();
        aj0 aj0Var = this.F0;
        boolean[] zArr = (boolean[]) aj0Var.h0;
        if (zArr[i]) {
            return;
        }
        jx2 jx2Var = ((tc9) aj0Var.X).a(i).d[0];
        yy2 yy2Var = this.i0;
        yy2Var.j(new tc((Object) yy2Var, (Object) new uc5(1, tj5.f(jx2Var.o), jx2Var, ao9.Z(this.Q0), -9223372036854775807L), (byte) 29));
        zArr[i] = true;
    }

    public final void y(int i) {
        s();
        if (this.S0) {
            if ((!this.D0 || ((boolean[]) this.F0.Y)[i]) && !this.z0[i].n(false)) {
                this.R0 = 0L;
                this.S0 = false;
                this.M0 = true;
                this.Q0 = 0L;
                this.T0 = 0;
                for (hn7 hn7Var : this.z0) {
                    hn7Var.q(false);
                }
                fd5 fd5Var = this.w0;
                fd5Var.getClass();
                fd5Var.e(this);
            }
        }
    }

    public final vc9 z(kz6 kz6Var) {
        int length = this.z0.length;
        for (int i = 0; i < length; i++) {
            if (kz6Var.equals(this.A0[i])) {
                return this.z0[i];
            }
        }
        if (this.B0) {
            r55.p0("ProgressiveMediaPeriod", "Extractor added new track (id=" + kz6Var.a + ") after finishing tracks.");
            return new g32();
        }
        hn7 hn7Var = new hn7(this.l0, this.Z, this.j0);
        hz6 hz6Var = new hz6(hn7Var);
        hn7Var.f = this;
        int i2 = length + 1;
        kz6[] kz6VarArr = (kz6[]) Arrays.copyOf(this.A0, i2);
        kz6VarArr[length] = kz6Var;
        String str = ao9.a;
        this.A0 = kz6VarArr;
        hn7[] hn7VarArr = (hn7[]) Arrays.copyOf(this.z0, i2);
        hn7VarArr[length] = hn7Var;
        this.z0 = hn7VarArr;
        hz6[] hz6VarArr = (hz6[]) Arrays.copyOf(this.y0, i2);
        hz6VarArr[length] = hz6Var;
        this.y0 = hz6VarArr;
        return hz6Var;
    }
}
