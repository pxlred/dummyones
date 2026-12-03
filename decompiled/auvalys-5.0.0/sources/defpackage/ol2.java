package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ol2 implements Handler.Callback, fd5, uq9 {
    public static final long l1 = ao9.Z(10000);
    public final wh6 A0;
    public final ku1 B0;
    public final dx8 C0;
    public final boolean D0;
    public final fz E0;
    public final boolean F0;
    public it7 G0;
    public fr7 H0;
    public boolean I0;
    public boolean J0;
    public nl2 K0;
    public int L0;
    public ag6 M0;
    public ll2 N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public long S0;
    public boolean T0;
    public int U0;
    public boolean V0;
    public boolean W0;
    public final re7[] X;
    public boolean X0;
    public final ha0[] Y;
    public boolean Y0;
    public final boolean[] Z;
    public int Z0;
    public nl2 a1;
    public long b1;
    public long c1;
    public int d1;
    public boolean e1;
    public hk2 f1;
    public long g1;
    public final ty1 h0;
    public jk2 h1;
    public final cd9 i0;
    public long i1;
    public final pu4 j0;
    public boolean j1;
    public final wu1 k0;
    public float k1;
    public final dx8 l0;
    public final jn2 m0;
    public final Looper n0;
    public final ka9 o0;
    public final ia9 p0;
    public final long q0;
    public final boolean r0;
    public final xw1 s0;
    public final ArrayList t0;
    public final zw8 u0;
    public final rk2 v0;
    public final jd5 w0;
    public final hg5 x0;
    public final tw1 y0;
    public final short z0;

    /* JADX WARN: Type inference failed for: r11v5, types: [int, short] */
    public ol2(Context context, ha0[] ha0VarArr, ha0[] ha0VarArr2, ty1 ty1Var, cd9 cd9Var, pu4 pu4Var, wu1 wu1Var, int i, boolean z, ku1 ku1Var, it7 it7Var, tw1 tw1Var, long j, boolean z2, Looper looper, zw8 zw8Var, rk2 rk2Var, wh6 wh6Var, final uq9 uq9Var, boolean z3) {
        Looper looper2;
        jk2 jk2Var = jk2.a;
        this.i1 = -9223372036854775807L;
        this.v0 = rk2Var;
        this.h0 = ty1Var;
        this.i0 = cd9Var;
        this.j0 = pu4Var;
        this.k0 = wu1Var;
        this.U0 = i;
        this.V0 = z;
        this.G0 = it7Var;
        this.y0 = tw1Var;
        this.z0 = (int) j;
        this.P0 = z2;
        this.u0 = zw8Var;
        this.A0 = wh6Var;
        this.h1 = jk2Var;
        this.B0 = ku1Var;
        this.k1 = 1.0f;
        this.H0 = fr7.b;
        this.F0 = z3;
        this.g1 = -9223372036854775807L;
        this.S0 = -9223372036854775807L;
        this.q0 = pu4Var.i(wh6Var);
        this.r0 = pu4Var.d(wh6Var);
        ha9 ha9Var = la9.a;
        ag6 ag6VarK = ag6.k(cd9Var);
        this.M0 = ag6VarK;
        this.N0 = new ll2(ag6VarK);
        this.Y = new ha0[ha0VarArr.length];
        this.Z = new boolean[ha0VarArr.length];
        ty1Var.getClass();
        this.X = new re7[ha0VarArr.length];
        boolean z4 = false;
        boolean z5 = false;
        for (int i2 = 0; i2 < ha0VarArr.length; i2++) {
            ha0 ha0Var = ha0VarArr[i2];
            ha0Var.i0 = i2;
            ha0Var.j0 = wh6Var;
            ha0Var.k0 = zw8Var;
            this.Y[i2] = ha0Var;
            ha0 ha0Var2 = this.Y[i2];
            synchronized (ha0Var2.X) {
                ha0Var2.v0 = ty1Var;
            }
            ha0 ha0Var3 = ha0VarArr2[i2];
            if (ha0Var3 != null) {
                ha0Var3.i0 = i2;
                ha0Var3.j0 = wh6Var;
                ha0Var3.k0 = zw8Var;
                z5 = true;
            }
            this.X[i2] = new re7(ha0VarArr[i2], ha0Var3, i2);
        }
        this.D0 = z5;
        this.s0 = new xw1(this, zw8Var);
        this.t0 = new ArrayList();
        this.o0 = new ka9();
        this.p0 = new ia9();
        w02.L(ty1Var.a == null);
        ty1Var.a = this;
        ty1Var.b = wu1Var;
        this.e1 = true;
        dx8 dx8VarA = zw8Var.a(looper, null);
        this.C0 = dx8VarA;
        this.w0 = new jd5(ku1Var, dx8VarA, new vl1((Object) this, (byte) 15));
        this.x0 = new hg5(this, ku1Var, dx8VarA, wh6Var);
        jn2 jn2Var = new jn2((byte) 2);
        this.m0 = jn2Var;
        synchronized (jn2Var.c) {
            try {
                looper2 = (Looper) jn2Var.d;
                if (looper2 == null) {
                    if (jn2Var.b == 0 && ((HandlerThread) jn2Var.e) == null) {
                        z4 = true;
                    }
                    w02.L(z4);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    jn2Var.e = handlerThread;
                    handlerThread.start();
                    looper2 = ((HandlerThread) jn2Var.e).getLooper();
                    jn2Var.d = looper2;
                }
                jn2Var.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n0 = looper2;
        dx8 dx8VarA2 = zw8Var.a(looper2, this);
        this.l0 = dx8VarA2;
        this.E0 = new fz(context, looper2, this);
        dx8VarA2.c(35, new uq9() { // from class: gl2
            @Override // defpackage.uq9
            public final void b(long j2, long j3, jx2 jx2Var, MediaFormat mediaFormat) {
                uq9Var.b(j2, j3, jx2Var, mediaFormat);
                this.X.b(j2, j3, jx2Var, mediaFormat);
            }
        }).b();
        dx8VarA2.c(39, new hl2(this)).b();
    }

    public static Pair R(la9 la9Var, nl2 nl2Var, boolean z, int i, boolean z2, ka9 ka9Var, ia9 ia9Var) {
        int iS;
        la9 la9Var2 = nl2Var.a;
        if (la9Var.p()) {
            return null;
        }
        la9 la9Var3 = la9Var2.p() ? la9Var : la9Var2;
        try {
            Pair pairI = la9Var3.i(ka9Var, ia9Var, nl2Var.b, nl2Var.c);
            if (!la9Var.equals(la9Var3)) {
                if (la9Var.b(pairI.first) == -1) {
                    if (!z || (iS = S(ka9Var, ia9Var, i, z2, pairI.first, la9Var3, la9Var)) == -1) {
                        return null;
                    }
                    return la9Var.i(ka9Var, ia9Var, iS, -9223372036854775807L);
                }
                if (la9Var3.g(pairI.first, ia9Var).f && la9Var3.m(ia9Var.c, ka9Var, 0L).l == la9Var3.b(pairI.first)) {
                    return la9Var.i(ka9Var, ia9Var, la9Var.g(pairI.first, ia9Var).c, nl2Var.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int S(ka9 ka9Var, ia9 ia9Var, int i, boolean z, Object obj, la9 la9Var, la9 la9Var2) {
        ka9 ka9Var2 = ka9Var;
        la9 la9Var3 = la9Var;
        Object obj2 = la9Var3.m(la9Var3.g(obj, ia9Var).c, ka9Var, 0L).a;
        for (int i2 = 0; i2 < la9Var2.o(); i2++) {
            if (la9Var2.m(i2, ka9Var, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int iB = la9Var3.b(obj);
        int iH = la9Var3.h();
        int iB2 = -1;
        int i3 = 0;
        while (i3 < iH && iB2 == -1) {
            la9 la9Var4 = la9Var3;
            int iD = la9Var4.d(iB, ia9Var, ka9Var2, i, z);
            if (iD == -1) {
                break;
            }
            iB2 = la9Var2.b(la9Var4.l(iD));
            i3++;
            la9Var3 = la9Var4;
            iB = iD;
            ka9Var2 = ka9Var;
        }
        if (iB2 == -1) {
            return -1;
        }
        return la9Var2.f(iB2, ia9Var, false).c;
    }

    public static boolean y(hd5 hd5Var) {
        if (hd5Var != null) {
            try {
                gd5 gd5Var = hd5Var.a;
                if (hd5Var.e) {
                    for (in7 in7Var : hd5Var.c) {
                        if (in7Var != null) {
                            in7Var.i();
                        }
                    }
                } else {
                    gd5Var.f();
                }
                if ((!hd5Var.e ? 0L : gd5Var.c()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        hd5 hd5Var = this.w0.i;
        long j = hd5Var.g.f;
        if (hd5Var.e) {
            return j == -9223372036854775807L || this.M0.s < j || !p0();
        }
        return false;
    }

    public final void A0(la9 la9Var, tf5 tf5Var, la9 la9Var2, tf5 tf5Var2, long j, boolean z) {
        boolean zQ0 = q0(la9Var, tf5Var);
        Object obj = tf5Var.a;
        if (!zQ0) {
            cg6 cg6Var = tf5Var.b() ? cg6.d : this.M0.o;
            xw1 xw1Var = this.s0;
            if (xw1Var.d().equals(cg6Var)) {
                return;
            }
            this.l0.g(16);
            xw1Var.b(cg6Var);
            w(this.M0.o, cg6Var.a, false, false);
            return;
        }
        ia9 ia9Var = this.p0;
        int i = la9Var.g(obj, ia9Var).c;
        ka9 ka9Var = this.o0;
        la9Var.n(i, ka9Var);
        ac5 ac5Var = ka9Var.h;
        String str = ao9.a;
        tw1 tw1Var = this.y0;
        tw1Var.getClass();
        tw1Var.c = ao9.L(ac5Var.a);
        tw1Var.f = ao9.L(ac5Var.b);
        tw1Var.g = ao9.L(ac5Var.c);
        float f = ac5Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        tw1Var.j = f;
        float f2 = ac5Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        tw1Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            tw1Var.c = -9223372036854775807L;
        }
        tw1Var.a();
        if (j != -9223372036854775807L) {
            tw1Var.d = l(la9Var, obj, j);
            tw1Var.a();
            return;
        }
        if (!Objects.equals(!la9Var2.p() ? la9Var2.m(la9Var2.g(tf5Var2.a, ia9Var).c, ka9Var, 0L).a : null, ka9Var.a) || z) {
            tw1Var.d = -9223372036854775807L;
            tw1Var.a();
        }
    }

    public final void B() {
        boolean zH;
        if (y(this.w0.l)) {
            hd5 hd5Var = this.w0.l;
            long jO = o(!hd5Var.e ? 0L : hd5Var.a.c());
            hd5 hd5Var2 = this.w0.i;
            long j = q0(this.M0.a, hd5Var.g.a) ? this.y0.h : -9223372036854775807L;
            wh6 wh6Var = this.A0;
            la9 la9Var = this.M0.a;
            tf5 tf5Var = hd5Var.g.a;
            float f = this.s0.d().a;
            boolean z = this.M0.l;
            ou4 ou4Var = new ou4(wh6Var, la9Var, tf5Var, jO, f, this.R0, j);
            zH = this.j0.h(ou4Var);
            hd5 hd5Var3 = this.w0.i;
            if (!zH && hd5Var3.e && jO < 500000 && (this.q0 > 0 || this.r0)) {
                hd5Var3.a.o(this.M0.s, false);
                zH = this.j0.h(ou4Var);
            }
        } else {
            zH = false;
        }
        this.T0 = zH;
        if (zH) {
            hd5 hd5Var4 = this.w0.l;
            hd5Var4.getClass();
            wu4 wu4Var = new wu4();
            wu4Var.a = this.b1 - hd5Var4.p;
            float f2 = this.s0.d().a;
            w02.A(f2 > 0.0f || f2 == -3.4028235E38f);
            wu4Var.b = f2;
            long j2 = this.S0;
            w02.A(j2 >= 0 || j2 == -9223372036854775807L);
            wu4Var.c = j2;
            xu4 xu4Var = new xu4(wu4Var);
            w02.L(hd5Var4.m == null);
            hd5Var4.a.m(xu4Var);
        }
        u0();
    }

    public final void B0(boolean z, boolean z2) {
        long jElapsedRealtime;
        this.R0 = z;
        if (!z || z2) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            this.u0.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.S0 = jElapsedRealtime;
    }

    public final void C() {
        jd5 jd5Var = this.w0;
        jd5Var.k();
        hd5 hd5Var = jd5Var.m;
        if (hd5Var != null) {
            gd5 gd5Var = hd5Var.a;
            if ((!hd5Var.d || hd5Var.e) && !gd5Var.h()) {
                la9 la9Var = this.M0.a;
                if (hd5Var.e) {
                    gd5Var.n();
                }
                if (this.j0.a()) {
                    if (!hd5Var.d) {
                        long j = hd5Var.g.b;
                        hd5Var.d = true;
                        gd5Var.k(this, j);
                        return;
                    }
                    wu4 wu4Var = new wu4();
                    wu4Var.a = this.b1 - hd5Var.p;
                    float f = this.s0.d().a;
                    w02.A(f > 0.0f || f == -3.4028235E38f);
                    wu4Var.b = f;
                    long j2 = this.S0;
                    w02.A(j2 >= 0 || j2 == -9223372036854775807L);
                    wu4Var.c = j2;
                    xu4 xu4Var = new xu4(wu4Var);
                    w02.L(hd5Var.m == null);
                    gd5Var.m(xu4Var);
                }
            }
        }
    }

    public final void D() {
        ll2 ll2Var = this.N0;
        ag6 ag6Var = this.M0;
        boolean z = ll2Var.a | (ll2Var.b != ag6Var);
        ll2Var.a = z;
        ll2Var.b = ag6Var;
        if (z) {
            el2 el2Var = this.v0.Y;
            el2Var.j.f(new fb((Object) el2Var, (Object) ll2Var, (byte) 28));
            this.N0 = new ll2(this.M0);
        }
    }

    public final void E(int i) {
        re7 re7Var = this.X[i];
        try {
            hd5 hd5Var = this.w0.i;
            hd5Var.getClass();
            ha0 ha0VarD = re7Var.d(hd5Var);
            ha0VarD.getClass();
            in7 in7Var = ha0VarD.m0;
            in7Var.getClass();
            in7Var.i();
        } catch (IOException | RuntimeException e) {
            byte b = re7Var.a.Y;
            if (b != 3 && b != 5) {
                throw e;
            }
            cd9 cd9Var = this.w0.i.o;
            r55.N("ExoPlayerImplInternal", "Disabling track due to error: ".concat(jx2.d(((rl2[]) cd9Var.h0)[i].h())), e);
            cd9 cd9Var2 = new cd9((qe7[]) ((qe7[]) cd9Var.Z).clone(), (rl2[]) ((rl2[]) cd9Var.h0).clone(), (id9) cd9Var.i0, cd9Var.j0);
            ((qe7[]) cd9Var2.Z)[i] = null;
            ((rl2[]) cd9Var2.h0)[i] = null;
            h(i);
            hd5 hd5Var2 = this.w0.i;
            hd5Var2.a(cd9Var2, this.M0.s, false, new boolean[hd5Var2.j.length]);
        }
    }

    public final void F(final int i, final boolean z) {
        boolean[] zArr = this.Z;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.C0.f(new Runnable() { // from class: fl2
                @Override // java.lang.Runnable
                public final void run() {
                    ol2 ol2Var = this.X;
                    ku1 ku1Var = ol2Var.B0;
                    re7[] re7VarArr = ol2Var.X;
                    int i2 = i;
                    byte b = re7VarArr[i2].a.Y;
                    ye yeVarZ = ku1Var.Z();
                    ku1Var.a0(yeVarZ, 1033, new k91(yeVarZ, i2, b, z));
                }
            });
        }
    }

    public final void G() throws Throwable {
        u(this.x0.b(), true);
    }

    public final void H(kl2 kl2Var) throws Throwable {
        la9 la9VarB;
        this.N0.a(1);
        int i = kl2Var.a;
        int i2 = kl2Var.b;
        int i3 = kl2Var.c;
        w38 w38Var = kl2Var.d;
        hg5 hg5Var = this.x0;
        ArrayList arrayList = hg5Var.b;
        w02.A(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        hg5Var.j = w38Var;
        if (i == i2 || i == i3) {
            la9VarB = hg5Var.b();
        } else {
            int iMin = Math.min(i, i3);
            int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int iO = ((gg5) arrayList.get(iMin)).d;
            ao9.K(arrayList, i, i2, i3);
            while (iMin <= iMax) {
                gg5 gg5Var = (gg5) arrayList.get(iMin);
                gg5Var.d = iO;
                iO += gg5Var.a.o.e.o();
                iMin++;
            }
            la9VarB = hg5Var.b();
        }
        u(la9VarB, false);
    }

    public final void I() {
        this.N0.a(1);
        N(false, false, false, true);
        this.j0.e(this.A0);
        l0(this.M0.a.p() ? 4 : 2);
        ag6 ag6Var = this.M0;
        boolean z = ag6Var.l;
        y0(this.E0.c(ag6Var.e, z), ag6Var.n, ag6Var.m, z);
        wu1 wu1Var = this.k0;
        wu1Var.getClass();
        hg5 hg5Var = this.x0;
        ArrayList arrayList = hg5Var.b;
        w02.L(!hg5Var.k);
        hg5Var.l = wu1Var;
        for (int i = 0; i < arrayList.size(); i++) {
            gg5 gg5Var = (gg5) arrayList.get(i);
            hg5Var.e(gg5Var);
            hg5Var.g.add(gg5Var);
        }
        hg5Var.k = true;
        this.l0.h(2);
    }

    public final void J(ug1 ug1Var) {
        jn2 jn2Var = this.m0;
        dx8 dx8Var = this.l0;
        try {
            N(true, false, true, false);
            K();
            this.j0.b(this.A0);
            fz fzVar = this.E0;
            fzVar.c = null;
            fzVar.a();
            fzVar.b(0);
            this.h0.k();
            l0(1);
        } finally {
            dx8Var.a.removeCallbacksAndMessages(null);
            jn2Var.b();
            ug1Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.X.length; i++) {
            ha0 ha0Var = this.Y[i];
            synchronized (ha0Var.X) {
                ha0Var.v0 = null;
            }
            re7 re7Var = this.X[i];
            ha0 ha0Var2 = re7Var.a;
            w02.L(ha0Var2.l0 == 0);
            ha0Var2.r();
            re7Var.e = false;
            ha0 ha0Var3 = re7Var.c;
            if (ha0Var3 != null) {
                w02.L(ha0Var3.l0 == 0);
                ha0Var3.r();
                re7Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, w38 w38Var) throws Throwable {
        this.N0.a(1);
        hg5 hg5Var = this.x0;
        hg5Var.getClass();
        w02.A(i >= 0 && i <= i2 && i2 <= hg5Var.b.size());
        hg5Var.j = w38Var;
        hg5Var.g(i, i2);
        u(hg5Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017c A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        int i;
        int i2;
        boolean z;
        float f = this.s0.d().a;
        jd5 jd5Var = this.w0;
        hd5 hd5Var = jd5Var.i;
        hd5 hd5Var2 = jd5Var.j;
        cd9 cd9Var = null;
        hd5 hd5Var3 = hd5Var;
        boolean z2 = true;
        while (hd5Var3 != null && hd5Var3.e) {
            ag6 ag6Var = this.M0;
            cd9 cd9VarJ = hd5Var3.j(f, ag6Var.a, ag6Var.l);
            cd9 cd9Var2 = hd5Var3 == this.w0.i ? cd9VarJ : cd9Var;
            cd9 cd9Var3 = hd5Var3.o;
            rl2[] rl2VarArr = (rl2[]) cd9VarJ.h0;
            boolean z3 = false;
            if (((rl2[]) cd9Var3.h0).length == rl2VarArr.length) {
                int i3 = 0;
                while (i3 < rl2VarArr.length) {
                    if (cd9VarJ.o(cd9Var3, i3)) {
                        i3++;
                        hd5Var3 = hd5Var3;
                    }
                }
                hd5 hd5Var4 = hd5Var3;
                if (hd5Var4 == hd5Var2) {
                    z2 = false;
                }
                hd5Var3 = hd5Var4.m;
                cd9Var = cd9Var2;
            }
            jd5 jd5Var2 = this.w0;
            if (!z2) {
                i = 4;
                jd5Var2.n(hd5Var3);
                if (hd5Var3.e) {
                    long jMax = Math.max(hd5Var3.g.b, this.b1 - hd5Var3.p);
                    if (this.D0 && f() && this.w0.k == hd5Var3) {
                        g();
                    }
                    i2 = 4;
                    hd5Var3.a(cd9VarJ, jMax, false, new boolean[hd5Var3.j.length]);
                }
                t(true);
                if (this.M0.e == i2) {
                    B();
                    z0();
                    this.l0.h(2);
                    return;
                }
                return;
            }
            hd5 hd5Var5 = jd5Var2.i;
            boolean z4 = (jd5Var2.n(hd5Var5) & 1) != 0;
            boolean[] zArr = new boolean[this.X.length];
            cd9Var2.getClass();
            long jA = hd5Var5.a(cd9Var2, this.M0.s, z4, zArr);
            ag6 ag6Var2 = this.M0;
            if (ag6Var2.e == 4 || jA == ag6Var2.s) {
                z = false;
            } else {
                z = false;
                z3 = true;
            }
            ag6 ag6Var3 = this.M0;
            boolean z5 = z;
            i = 4;
            this.M0 = x(ag6Var3.b, jA, ag6Var3.c, ag6Var3.d, z3, 5);
            if (z3) {
                P(jA, true);
            }
            g();
            boolean[] zArr2 = new boolean[this.X.length];
            int i4 = z5;
            while (true) {
                re7[] re7VarArr = this.X;
                if (i4 >= re7VarArr.length) {
                    break;
                }
                int iC = re7VarArr[i4].c();
                zArr2[i4] = this.X[i4].g();
                re7 re7Var = this.X[i4];
                in7 in7Var = hd5Var5.c[i4];
                xw1 xw1Var = this.s0;
                long j = this.b1;
                boolean z6 = zArr[i4];
                ha0 ha0Var = re7Var.a;
                if (re7.h(ha0Var)) {
                    if (in7Var != ha0Var.m0) {
                        re7Var.a(ha0Var, xw1Var);
                    } else if (z6) {
                        ha0Var.B(j, z5, true);
                    }
                }
                ha0 ha0Var2 = re7Var.c;
                if (ha0Var2 != null && re7.h(ha0Var2)) {
                    if (in7Var != ha0Var2.m0) {
                        re7Var.a(ha0Var2, xw1Var);
                    } else if (z6) {
                        ha0Var2.B(j, z5, true);
                    }
                }
                if (iC - this.X[i4].c() > 0) {
                    F(i4, z5);
                }
                this.Z0 -= iC - this.X[i4].c();
                i4++;
            }
            k(zArr2, this.b1);
            hd5Var5.h = true;
            i2 = i;
            t(true);
            if (this.M0.e == i2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        la9 la9Var;
        la9 rm6Var;
        tf5 tf5Var;
        List list;
        this.l0.g(2);
        this.J0 = false;
        if (this.K0 != null) {
            this.N0.a(1);
            this.K0 = null;
        }
        this.f1 = null;
        B0(false, true);
        xw1 xw1Var = this.s0;
        xw1Var.j0 = false;
        aj8 aj8Var = xw1Var.X;
        if (aj8Var.Y) {
            aj8Var.a(aj8Var.o());
            aj8Var.Y = false;
        }
        this.b1 = 1000000000000L;
        for (int i = 0; i < this.X.length; i++) {
            try {
                h(i);
            } catch (hk2 e) {
                e = e;
                r55.N("ExoPlayerImplInternal", "Disable failed.", e);
                if (z) {
                }
                this.Z0 = 0;
                ag6 ag6Var = this.M0;
                tf5 tf5Var2 = ag6Var.b;
                long j4 = ag6Var.s;
                if (!this.M0.b.b()) {
                }
                if (z2) {
                }
                this.w0.b();
                this.T0 = false;
                la9Var = this.M0.a;
                if (z3) {
                    rm6Var = la9Var;
                    tf5Var = tf5Var2;
                }
                ag6 ag6Var2 = this.M0;
                int i2 = ag6Var2.e;
                if (!z4) {
                }
                tc9 tc9Var = !z5 ? tc9.d : ag6Var2.h;
                cd9 cd9Var = !z5 ? this.i0 : ag6Var2.i;
                if (z5) {
                }
                this.M0 = new ag6(rm6Var, tf5Var, j3, j2, i2, hk2Var, false, tc9Var, cd9Var, list, tf5Var, ag6Var2.l, ag6Var2.m, ag6Var2.n, ag6Var2.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            } catch (RuntimeException e2) {
                e = e2;
                r55.N("ExoPlayerImplInternal", "Disable failed.", e);
                if (z) {
                }
                this.Z0 = 0;
                ag6 ag6Var3 = this.M0;
                tf5 tf5Var22 = ag6Var3.b;
                long j42 = ag6Var3.s;
                if (!this.M0.b.b()) {
                }
                if (z2) {
                }
                this.w0.b();
                this.T0 = false;
                la9Var = this.M0.a;
                if (z3) {
                }
                ag6 ag6Var22 = this.M0;
                int i22 = ag6Var22.e;
                if (!z4) {
                }
                tc9 tc9Var2 = !z5 ? tc9.d : ag6Var22.h;
                cd9 cd9Var2 = !z5 ? this.i0 : ag6Var22.i;
                if (z5) {
                }
                this.M0 = new ag6(rm6Var, tf5Var, j3, j2, i22, hk2Var, false, tc9Var2, cd9Var2, list, tf5Var, ag6Var22.l, ag6Var22.m, ag6Var22.n, ag6Var22.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        this.i1 = -9223372036854775807L;
        if (z) {
            for (re7 re7Var : this.X) {
                try {
                    re7Var.k();
                } catch (RuntimeException e3) {
                    r55.N("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.Z0 = 0;
        ag6 ag6Var32 = this.M0;
        tf5 tf5Var222 = ag6Var32.b;
        long j422 = ag6Var32.s;
        if (!this.M0.b.b()) {
            ag6 ag6Var4 = this.M0;
            ia9 ia9Var = this.p0;
            tf5 tf5Var3 = ag6Var4.b;
            la9 la9Var2 = ag6Var4.a;
            j = (la9Var2.p() || la9Var2.g(tf5Var3.a, ia9Var).f) ? this.M0.c : this.M0.s;
        }
        if (z2) {
            this.a1 = null;
            Pair pairN = n(this.M0.a);
            tf5Var222 = (tf5) pairN.first;
            long jLongValue = ((Long) pairN.second).longValue();
            z5 = tf5Var222.equals(this.M0.b) ? false : true;
            j2 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            j2 = j422;
            j3 = j;
            z5 = false;
        }
        this.w0.b();
        this.T0 = false;
        la9Var = this.M0.a;
        if (z3 && (la9Var instanceof rm6)) {
            rm6 rm6Var2 = (rm6) la9Var;
            w38 w38Var = this.x0.j;
            la9[] la9VarArr = rm6Var2.k;
            la9[] la9VarArr2 = new la9[la9VarArr.length];
            for (int i3 = 0; i3 < la9VarArr.length; i3++) {
                la9VarArr2[i3] = new qm6(la9VarArr[i3]);
            }
            rm6Var = new rm6(la9VarArr2, rm6Var2.l, w38Var);
            if (tf5Var222.b != -1) {
                rm6Var.g(tf5Var222.a, this.p0);
                int i4 = this.p0.c;
                ka9 ka9Var = this.o0;
                rm6Var.m(i4, ka9Var, 0L);
                if (ka9Var.a()) {
                    tf5Var = new tf5(tf5Var222.d, tf5Var222.a);
                }
            }
            ag6 ag6Var222 = this.M0;
            int i222 = ag6Var222.e;
            hk2 hk2Var = !z4 ? null : ag6Var222.f;
            tc9 tc9Var22 = !z5 ? tc9.d : ag6Var222.h;
            cd9 cd9Var22 = !z5 ? this.i0 : ag6Var222.i;
            if (z5) {
                list = ag6Var222.j;
            } else {
                xt2 xt2Var = fm3.Y;
                list = jd7.i0;
            }
            this.M0 = new ag6(rm6Var, tf5Var, j3, j2, i222, hk2Var, false, tc9Var22, cd9Var22, list, tf5Var, ag6Var222.l, ag6Var222.m, ag6Var222.n, ag6Var222.o, j2, 0L, j2, 0L, false);
            if (z3) {
                return;
            }
            jd5 jd5Var = this.w0;
            if (!jd5Var.q.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < jd5Var.q.size(); i5++) {
                    ((hd5) jd5Var.q.get(i5)).i();
                }
                jd5Var.q = arrayList;
                jd5Var.m = null;
                jd5Var.k();
            }
            hg5 hg5Var = this.x0;
            HashMap map = hg5Var.f;
            for (fg5 fg5Var : map.values()) {
                try {
                    fg5Var.a.p(fg5Var.b);
                } catch (RuntimeException e4) {
                    r55.N("MediaSourceList", "Failed to release child source.", e4);
                }
                ga0 ga0Var = fg5Var.a;
                eg5 eg5Var = fg5Var.c;
                ga0Var.s(eg5Var);
                fg5Var.a.r(eg5Var);
            }
            map.clear();
            hg5Var.g.clear();
            hg5Var.k = false;
            return;
        }
        rm6Var = la9Var;
        tf5Var = tf5Var222;
        ag6 ag6Var2222 = this.M0;
        int i2222 = ag6Var2222.e;
        if (!z4) {
        }
        tc9 tc9Var222 = !z5 ? tc9.d : ag6Var2222.h;
        cd9 cd9Var222 = !z5 ? this.i0 : ag6Var2222.i;
        if (z5) {
        }
        this.M0 = new ag6(rm6Var, tf5Var, j3, j2, i2222, hk2Var, false, tc9Var222, cd9Var222, list, tf5Var, ag6Var2222.l, ag6Var2222.m, ag6Var2222.n, ag6Var2222.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        hd5 hd5Var = this.w0.i;
        this.Q0 = hd5Var != null && hd5Var.g.j && this.P0;
    }

    public final void P(long j, boolean z) {
        hd5 hd5Var = this.w0.i;
        long j2 = j + (hd5Var == null ? 1000000000000L : hd5Var.p);
        this.b1 = j2;
        this.s0.X.a(j2);
        for (re7 re7Var : this.X) {
            long j3 = this.b1;
            ha0 ha0VarD = re7Var.d(hd5Var);
            if (ha0VarD != null) {
                ha0VarD.B(j3, false, z);
            }
        }
        for (hd5 hd5Var2 = r0.i; hd5Var2 != null; hd5Var2 = hd5Var2.m) {
            for (rl2 rl2Var : (rl2[]) hd5Var2.o.h0) {
                if (rl2Var != null) {
                    rl2Var.j();
                }
            }
        }
    }

    public final void Q(la9 la9Var, la9 la9Var2) {
        if (la9Var.p() && la9Var2.p()) {
            return;
        }
        ArrayList arrayList = this.t0;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            um2.s(arrayList.get(size));
            throw null;
        }
    }

    public final void T(long j) {
        boolean z;
        if (this.I0) {
            this.H0.getClass();
            z = true;
        } else {
            z = false;
        }
        ag6 ag6Var = this.M0;
        long j2 = l1;
        if (z) {
            jMin = ag6Var.e != 3 ? j2 : 1000L;
            for (re7 re7Var : this.X) {
                long j3 = this.b1;
                long j4 = this.c1;
                ha0 ha0Var = re7Var.c;
                ha0 ha0Var2 = re7Var.a;
                long jG = re7.h(ha0Var2) ? ha0Var2.g(j3, j4) : Long.MAX_VALUE;
                if (ha0Var != null && ha0Var.l0 != 0) {
                    jG = Math.min(jG, ha0Var.g(j3, j4));
                }
                jMin = Math.min(jMin, ao9.Z(jG));
            }
            if (this.M0.m()) {
                hd5 hd5Var = this.w0.i;
                if ((hd5Var != null ? hd5Var.m : null) != null) {
                    if ((ao9.L(jMin) * this.M0.o.a) + this.b1 >= r1.e()) {
                        jMin = Math.min(jMin, j2);
                    }
                }
            }
        } else if (ag6Var.e != 3 || p0()) {
            jMin = j2;
        }
        this.l0.a.sendEmptyMessageAtTime(2, j + jMin);
    }

    public final void U(boolean z) {
        tf5 tf5Var = this.w0.i.g.a;
        long jW = W(tf5Var, this.M0.s, true, false);
        if (jW != this.M0.s) {
            ag6 ag6Var = this.M0;
            this.M0 = x(tf5Var, jW, ag6Var.c, ag6Var.d, z, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:42|(10:(9:121|44|(1:57)(3:50|(1:54)|55)|58|(1:65)|66|67|68|69)(1:72)|125|90|91|117|92|93|94|68|69)|119|73|(1:75)(1:76)|115|77|(1:79)(1:81)|80|82|83|(1:86)|87|112|88|89) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0191, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0193, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0195, code lost:
    
        r9 = r7;
        r3 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0198, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0199, code lost:
    
        r5 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(nl2 nl2Var) throws Throwable {
        long jLongValue;
        long jMax;
        tf5 tf5VarP;
        long j;
        long j2;
        boolean z;
        boolean z2;
        tf5 tf5Var;
        long j3;
        boolean z3;
        long j4;
        long jD;
        ag6 ag6Var;
        int i;
        long j5;
        int i2;
        long j6;
        tf5 tf5Var2;
        long j7;
        long jW;
        ag6 ag6Var2;
        tf5 tf5Var3;
        la9 la9Var;
        long j8;
        ol2 ol2Var = this;
        if (ol2Var.J0) {
            if (ol2Var.K0 != null) {
                ol2Var.L0++;
                ol2Var.N0.a(1);
            }
            ol2Var.K0 = nl2Var;
            return;
        }
        ol2Var.N0.a(1);
        Pair pairR = R(ol2Var.M0.a, nl2Var, true, ol2Var.U0, ol2Var.V0, ol2Var.o0, ol2Var.p0);
        if (pairR == null) {
            Pair pairN = ol2Var.n(ol2Var.M0.a);
            tf5VarP = (tf5) pairN.first;
            jLongValue = ((Long) pairN.second).longValue();
            z = !ol2Var.M0.a.p();
            jMax = -9223372036854775807L;
            j = -9223372036854775807L;
            j2 = 0;
        } else {
            Object obj = pairR.first;
            jLongValue = ((Long) pairR.second).longValue();
            jMax = nl2Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            tf5VarP = ol2Var.w0.p(ol2Var.M0.a, obj, jLongValue);
            if (tf5VarP.b()) {
                ol2Var.M0.a.g(tf5VarP.a, ol2Var.p0);
                jLongValue = ol2Var.p0.f(tf5VarP.b) == tf5VarP.c ? ol2Var.p0.g.b : 0L;
                ea eaVarA = ol2Var.p0.g.a(tf5VarP.b);
                j2 = 0;
                j = -9223372036854775807L;
                jMax = Math.max(jMax, eaVarA.a + eaVarA.j);
            } else {
                j = -9223372036854775807L;
                j2 = 0;
                if (nl2Var.c != -9223372036854775807L) {
                    z = false;
                }
            }
            z = true;
        }
        try {
            try {
                if (ol2Var.M0.a.p()) {
                    ol2Var.a1 = nl2Var;
                } else {
                    ag6 ag6Var3 = ol2Var.M0;
                    if (pairR == null) {
                        if (ag6Var3.e != 1) {
                            ol2Var.l0(4);
                        }
                        ol2Var.N(false, true, false, true);
                    } else {
                        try {
                            try {
                                if (tf5VarP.equals(ag6Var3.b)) {
                                    try {
                                        hd5 hd5Var = ol2Var.w0.i;
                                        if (hd5Var == null || !hd5Var.e || jLongValue == j2) {
                                            jD = jLongValue;
                                        } else {
                                            gd5 gd5Var = hd5Var.a;
                                            long j9 = ol2Var.o0.k;
                                            if (ol2Var.I0 && j9 != j) {
                                                ol2Var.H0.getClass();
                                            }
                                            jD = gd5Var.d(jLongValue, ol2Var.G0);
                                        }
                                        if (ao9.Z(jD) != ao9.Z(ol2Var.M0.s) || ((i = (ag6Var = ol2Var.M0).e) != 2 && i != 3)) {
                                            z2 = z;
                                            tf5Var = tf5VarP;
                                        }
                                        j5 = ag6Var.s;
                                        i2 = 2;
                                        j6 = j5;
                                        z3 = z;
                                        tf5Var2 = tf5VarP;
                                        j7 = jMax;
                                        ol2Var.M0 = ol2Var.x(tf5Var2, j5, j7, j6, z3, i2);
                                    } catch (Throwable th) {
                                        th = th;
                                        boolean z4 = z;
                                        tf5Var = tf5VarP;
                                        z3 = z4;
                                        j4 = jLongValue;
                                        j3 = jMax;
                                        ol2Var.M0 = ol2Var.x(tf5Var, j4, j3, j4, z3, 2);
                                        throw th;
                                    }
                                }
                                z2 = z;
                                tf5Var = tf5VarP;
                                jD = jLongValue;
                                ol2Var.A0(la9Var, tf5Var3, la9Var, ag6Var2.b, j8, true);
                                tf5Var2 = tf5Var3;
                                j7 = j8;
                                j5 = jW;
                                i2 = 2;
                                j6 = j5;
                                ol2Var = this;
                                ol2Var.M0 = ol2Var.x(tf5Var2, j5, j7, j6, z3, i2);
                            } catch (Throwable th2) {
                                th = th2;
                                tf5Var = tf5Var3;
                                j3 = j8;
                                j4 = jW;
                                ol2Var.M0 = ol2Var.x(tf5Var, j4, j3, j4, z3, 2);
                                throw th;
                            }
                            la9Var = ag6Var2.a;
                            j8 = jMax;
                        } catch (Throwable th3) {
                            th = th3;
                            tf5Var = tf5Var3;
                            j3 = jMax;
                            j4 = jW;
                            ol2Var.M0 = ol2Var.x(tf5Var, j4, j3, j4, z3, 2);
                            throw th;
                        }
                        boolean z5 = ol2Var.M0.e == 4;
                        jd5 jd5Var = ol2Var.w0;
                        jW = ol2Var.W(tf5Var, jD, jd5Var.i != jd5Var.j, z5);
                        z3 = (jLongValue != jW) | z2;
                        ag6Var2 = ol2Var.M0;
                        tf5Var3 = tf5Var;
                    }
                }
                z3 = z;
                tf5Var2 = tf5VarP;
                j5 = jLongValue;
                j7 = jMax;
                i2 = 2;
                j6 = j5;
                ol2Var = this;
                ol2Var.M0 = ol2Var.x(tf5Var2, j5, j7, j6, z3, i2);
            } catch (Throwable th4) {
                th = th4;
                z3 = z;
                tf5Var = tf5VarP;
            }
        } catch (Throwable th5) {
            th = th5;
            z2 = z;
            tf5Var = tf5VarP;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long W(tf5 tf5Var, long j, boolean z, boolean z2) {
        jd5 jd5Var;
        byte b;
        t0();
        boolean z3 = true;
        B0(false, true);
        if (z2 || this.M0.e == 3) {
            l0(2);
        }
        hd5 hd5Var = this.w0.i;
        hd5 hd5Var2 = hd5Var;
        while (hd5Var2 != null && !tf5Var.equals(hd5Var2.g.a)) {
            hd5Var2 = hd5Var2.m;
        }
        if (z || hd5Var != hd5Var2 || (hd5Var2 != null && hd5Var2.p + j < 0)) {
            for (int i = 0; i < this.X.length; i++) {
                h(i);
            }
            this.i1 = -9223372036854775807L;
            if (hd5Var2 != null) {
                while (true) {
                    jd5Var = this.w0;
                    if (jd5Var.i == hd5Var2) {
                        break;
                    }
                    jd5Var.a();
                }
                jd5Var.n(hd5Var2);
                hd5Var2.p = 1000000000000L;
                k(new boolean[this.X.length], this.w0.j.e());
                hd5Var2.h = true;
            }
        }
        g();
        if (this.I0) {
            for (re7 re7Var : this.X) {
                if (re7Var.g() && ((b = re7Var.a.Y) == 2 || b == 4)) {
                    this.J0 = true;
                    break;
                }
            }
        }
        jd5 jd5Var2 = this.w0;
        if (hd5Var2 != null) {
            jd5Var2.n(hd5Var2);
            if (!hd5Var2.e) {
                hd5Var2.g = hd5Var2.g.b(j, -9223372036854775807L);
            } else if (hd5Var2.f) {
                if (this.I0) {
                    this.H0.getClass();
                    if (this.M0.a.p() || !hd5Var2.g.a.equals(this.M0.b)) {
                        j = hd5Var2.a.g(j);
                        hd5Var2.a.o(j - this.q0, this.r0);
                    } else {
                        long j2 = hd5Var2.p + j;
                        boolean z4 = true;
                        for (re7 re7Var2 : this.X) {
                            if (re7Var2.g()) {
                                ha0 ha0VarD = re7Var2.d(hd5Var2);
                                z4 &= ha0VarD != null && ha0VarD.F(j2);
                            }
                        }
                        if (z4) {
                            gd5 gd5Var = hd5Var2.a;
                            long j3 = this.M0.s;
                            it7 it7Var = it7.c;
                            if (gd5Var.d(j3, it7Var) == hd5Var2.a.d(j, it7Var)) {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            P(j, z3);
            B();
        } else {
            jd5Var2.b();
            P(j, true);
        }
        t(false);
        this.l0.h(2);
        return j;
    }

    public final void X(ni6 ni6Var) {
        ni6Var.getClass();
        dx8 dx8Var = this.l0;
        if (ni6Var.e != this.n0) {
            dx8Var.c(15, ni6Var).b();
            return;
        }
        synchronized (ni6Var) {
        }
        try {
            ni6Var.a.a(ni6Var.c, ni6Var.d);
            ni6Var.a(true);
            int i = this.M0.e;
            if (i == 3 || i == 2) {
                dx8Var.h(2);
            }
        } catch (Throwable th) {
            ni6Var.a(true);
            throw th;
        }
    }

    public final void Y(ni6 ni6Var) {
        Looper looper = ni6Var.e;
        if (looper.getThread().isAlive()) {
            this.u0.a(looper, null).f(new x0(this, ni6Var));
        } else {
            r55.p0("TAG", "Trying to send message on a dead thread.");
            ni6Var.a(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(ty tyVar, boolean z) {
        int i;
        ty1 ty1Var = this.h0;
        if (!ty1Var.i.equals(tyVar)) {
            ty1Var.i = tyVar;
            ty1Var.i();
        }
        if (!z) {
            tyVar = null;
        }
        fz fzVar = this.E0;
        if (!Objects.equals(fzVar.d, tyVar)) {
            fzVar.d = tyVar;
            if (tyVar == null) {
                i = 0;
                fzVar.f = i;
                w02.z("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i != 1 || i == 0);
            } else {
                int i2 = tyVar.c;
                i = 3;
                switch (i2) {
                    case 0:
                        r55.p0("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i = 1;
                        break;
                    case 1:
                    case 14:
                        i = 1;
                        break;
                    case 2:
                    case 4:
                        i = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case DictionaryEntry.BASE_FORM /* 10 */:
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                    case 13:
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        if (tyVar.a == 1) {
                        }
                        break;
                    case 15:
                    default:
                        wl1.z("Unidentified audio usage: ", i2, "AudioFocusManager");
                        i = 0;
                        break;
                    case 16:
                        i = 4;
                        break;
                }
                fzVar.f = i;
                if (i != 1) {
                    w02.z("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i != 1 || i == 0);
                }
            }
        }
        ag6 ag6Var = this.M0;
        boolean z2 = ag6Var.l;
        y0(fzVar.c(ag6Var.e, z2), ag6Var.n, ag6Var.m, z2);
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        this.l0.c(8, gd5Var).b();
    }

    public final void a0(boolean z, ug1 ug1Var) {
        if (this.W0 != z) {
            this.W0 = z;
            if (!z) {
                for (re7 re7Var : this.X) {
                    re7Var.k();
                }
            }
        }
        if (ug1Var != null) {
            ug1Var.e();
        }
    }

    @Override // defpackage.uq9
    public final void b(long j, long j2, jx2 jx2Var, MediaFormat mediaFormat) {
        if (this.J0) {
            this.l0.a(37).b();
        }
    }

    public final void b0(hl2 hl2Var) {
        for (re7 re7Var : this.X) {
            ha0 ha0Var = re7Var.a;
            if (ha0Var.Y == 4) {
                ha0Var.a(23, hl2Var);
                ha0 ha0Var2 = re7Var.c;
                if (ha0Var2 != null) {
                    ha0Var2.a(23, hl2Var);
                }
            }
        }
    }

    public final void c(jl2 jl2Var, int i) throws Throwable {
        this.N0.a(1);
        hg5 hg5Var = this.x0;
        if (i == -1) {
            i = hg5Var.b.size();
        }
        u(hg5Var.a(i, jl2Var.a, jl2Var.b), false);
    }

    public final void c0(jl2 jl2Var) throws Throwable {
        this.N0.a(1);
        int i = jl2Var.c;
        w38 w38Var = jl2Var.b;
        ArrayList arrayList = jl2Var.a;
        if (i != -1) {
            this.a1 = new nl2(new rm6(arrayList, w38Var), jl2Var.c, jl2Var.d);
        }
        hg5 hg5Var = this.x0;
        ArrayList arrayList2 = hg5Var.b;
        hg5Var.g(0, arrayList2.size());
        u(hg5Var.a(arrayList2.size(), arrayList, w38Var), false);
    }

    public final void d() {
        for (re7 re7Var : this.X) {
            fr7 fr7Var = this.I0 ? this.H0 : null;
            re7Var.a.a(18, fr7Var);
            ha0 ha0Var = re7Var.c;
            if (ha0Var != null) {
                ha0Var.a(18, fr7Var);
            }
        }
    }

    public final void d0(boolean z) {
        this.P0 = z;
        O();
        if (this.Q0) {
            jd5 jd5Var = this.w0;
            if (jd5Var.j != jd5Var.i) {
                U(true);
                t(false);
            }
        }
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        this.l0.c(9, (gd5) lx7Var).b();
    }

    public final void e0(cg6 cg6Var) {
        this.l0.g(16);
        xw1 xw1Var = this.s0;
        xw1Var.b(cg6Var);
        cg6 cg6VarD = xw1Var.d();
        w(cg6VarD, cg6VarD.a, true, true);
    }

    public final boolean f() {
        if (!this.D0) {
            return false;
        }
        for (re7 re7Var : this.X) {
            if (re7Var.f()) {
                return true;
            }
        }
        return false;
    }

    public final void f0(jk2 jk2Var) {
        this.h1 = jk2Var;
        la9 la9Var = this.M0.a;
        jd5 jd5Var = this.w0;
        jd5Var.getClass();
        jk2Var.getClass();
        if (jd5Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jd5Var.q.size(); i++) {
            ((hd5) jd5Var.q.get(i)).i();
        }
        jd5Var.q = arrayList;
        jd5Var.m = null;
        jd5Var.k();
    }

    public final void g() {
        ha0 ha0Var;
        if (this.D0 && f()) {
            for (re7 re7Var : this.X) {
                int iC = re7Var.c();
                xw1 xw1Var = this.s0;
                if (re7Var.f()) {
                    int i = re7Var.d;
                    boolean z = i == 4 || i == 2;
                    int i2 = i != 4 ? 0 : 1;
                    if (z) {
                        try {
                            ha0Var = re7Var.a;
                        } catch (RuntimeException e) {
                            r55.N("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ha0Var = re7Var.c;
                        ha0Var.getClass();
                    }
                    re7Var.a(ha0Var, xw1Var);
                    try {
                        re7Var.i(z);
                    } catch (RuntimeException e2) {
                        r55.N("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    re7Var.d = i2;
                }
                this.Z0 -= iC - re7Var.c();
            }
            this.i1 = -9223372036854775807L;
        }
    }

    public final void g0(int i) {
        this.U0 = i;
        la9 la9Var = this.M0.a;
        jd5 jd5Var = this.w0;
        jd5Var.g = i;
        int iR = jd5Var.r(la9Var);
        if ((iR & 1) != 0) {
            U(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void h(int i) {
        re7[] re7VarArr = this.X;
        int iC = re7VarArr[i].c();
        re7 re7Var = re7VarArr[i];
        ha0 ha0Var = re7Var.a;
        xw1 xw1Var = this.s0;
        re7Var.a(ha0Var, xw1Var);
        ha0 ha0Var2 = re7Var.c;
        if (ha0Var2 != null) {
            boolean z = (ha0Var2.l0 == 0 || re7Var.d == 3) ? false : true;
            re7Var.a(ha0Var2, xw1Var);
            re7Var.i(false);
            if (z) {
                ha0 ha0Var3 = re7Var.a;
                ha0Var2.getClass();
                ha0Var2.a(17, ha0Var3);
            }
        }
        re7Var.d = 0;
        F(i, false);
        this.Z0 -= iC;
    }

    public final void h0(boolean z) throws Throwable {
        if (!z) {
            nl2 nl2Var = this.K0;
            dx8 dx8Var = this.l0;
            if (nl2Var != null && this.J0 && !dx8Var.a.hasMessages(37)) {
                this.L0++;
            }
            int i = this.L0;
            if (i > 0) {
                this.C0.f(new x0(this, i));
            }
            this.L0 = 0;
            this.J0 = false;
            dx8Var.g(37);
            nl2 nl2Var2 = this.K0;
            if (nl2Var2 != null) {
                V(nl2Var2);
                this.K0 = null;
                this.J0 = false;
            }
        }
        this.I0 = z;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i;
        int i2;
        hd5 hd5Var;
        tf5 tf5Var;
        hd5 hd5Var2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.N0.a(1);
                    y0(this.E0.c(this.M0.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    V((nl2) message.obj);
                    break;
                case 4:
                    e0((cg6) message.obj);
                    break;
                case 5:
                    this.G0 = (it7) message.obj;
                    break;
                case 6:
                    s0(false, true);
                    break;
                case 7:
                    J((ug1) message.obj);
                    return true;
                case 8:
                    v((gd5) message.obj);
                    break;
                case 9:
                    r((gd5) message.obj);
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    M();
                    break;
                case DictionaryEntry.READING /* 11 */:
                    g0(message.arg1);
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    j0(message.arg1 != 0);
                    break;
                case 13:
                    a0(message.arg1 != 0, (ug1) message.obj);
                    break;
                case 14:
                    X((ni6) message.obj);
                    break;
                case 15:
                    Y((ni6) message.obj);
                    break;
                case 16:
                    cg6 cg6Var = (cg6) message.obj;
                    w(cg6Var, cg6Var.a, true, false);
                    break;
                case 17:
                    c0((jl2) message.obj);
                    break;
                case 18:
                    c((jl2) message.obj, message.arg1);
                    break;
                case 19:
                    H((kl2) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (w38) message.obj);
                    break;
                case 21:
                    k0((w38) message.obj);
                    break;
                case 22:
                    G();
                    break;
                case 23:
                    d0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    M();
                    U(true);
                    break;
                case 26:
                    M();
                    U(true);
                    break;
                case 27:
                    w0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    f0((jk2) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    n0(pair.first, (ug1) pair.second);
                    break;
                case 31:
                    Z((ty) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    o0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    m0((uq9) message.obj);
                    break;
                case 36:
                    h0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.J0 = false;
                    nl2 nl2Var = this.K0;
                    if (nl2Var != null) {
                        V(nl2Var);
                        this.K0 = null;
                        break;
                    }
                    break;
                case 38:
                    i0((fr7) message.obj);
                    break;
                case 39:
                    b0((hl2) message.obj);
                    break;
            }
        } catch (aa2 e) {
            s(e.X, e);
        } catch (es1 e2) {
            s(e2.X, e2);
        } catch (hk2 e3) {
            e = e3;
            byte b = e.n0;
            jd5 jd5Var = this.w0;
            if (b == 1 && (hd5Var2 = jd5Var.j) != null && e.s0 == null) {
                e = e.c(hd5Var2.g.a);
            }
            byte b2 = e.n0;
            dx8 dx8Var = this.l0;
            if (b2 == 1 && (tf5Var = e.s0) != null && z(e.p0, tf5Var)) {
                this.j1 = true;
                g();
                hd5 hd5Var3 = jd5Var.k;
                hd5 hd5Var4 = jd5Var.i;
                if (hd5Var4 != hd5Var3) {
                    while (hd5Var4 != null) {
                        hd5 hd5Var5 = hd5Var4.m;
                        if (hd5Var5 == hd5Var3) {
                            break;
                        }
                        hd5Var4 = hd5Var5;
                    }
                }
                jd5Var.n(hd5Var4);
                if (this.M0.e != 4) {
                    B();
                    dx8Var.h(2);
                }
            } else {
                hk2 hk2Var = this.f1;
                if (hk2Var != null) {
                    hk2Var.addSuppressed(e);
                    e = this.f1;
                }
                if (e.n0 == 1 && jd5Var.i != jd5Var.j) {
                    while (true) {
                        hd5Var = jd5Var.i;
                        if (hd5Var == jd5Var.j) {
                            break;
                        }
                        jd5Var.a();
                    }
                    w02.E(hd5Var);
                    D();
                    id5 id5Var = hd5Var.g;
                    tf5 tf5Var2 = id5Var.a;
                    long j = id5Var.b;
                    this.M0 = x(tf5Var2, j, id5Var.d, j, true, 0);
                }
                if (e.t0 && (this.f1 == null || (i2 = e.X) == 5004 || i2 == 5003)) {
                    r55.q0("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f1 == null) {
                        this.f1 = e;
                    }
                    cx8 cx8VarC = dx8Var.c(25, e);
                    Handler handler = dx8Var.a;
                    Message message2 = cx8VarC.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    cx8VarC.a();
                } else {
                    r55.N("ExoPlayerImplInternal", "Playback error", e);
                    s0(true, false);
                    this.M0 = this.M0.f(e);
                }
            }
        } catch (IOException e4) {
            s(2000, e4);
        } catch (RuntimeException e5) {
            hk2 hk2Var2 = new hk2(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            r55.N("ExoPlayerImplInternal", "Playback error", hk2Var2);
            s0(true, false);
            this.M0 = this.M0.f(hk2Var2);
        } catch (m86 e6) {
            boolean z2 = e6.X;
            boolean z3 = e6.Y;
            if (z3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (z3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(i, e6);
            }
            i = i;
            s(i, e6);
        }
        D();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zJ;
        ag6 ag6VarI;
        int i;
        this.u0.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.l0.g(2);
        if (!this.F0) {
            x0();
        }
        int i2 = this.M0.e;
        if (i2 == 1 || i2 == 4) {
            return;
        }
        if (this.F0) {
            x0();
        }
        hd5 hd5Var = this.w0.i;
        if (hd5Var == null) {
            T(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        z0();
        if (hd5Var.e) {
            this.u0.getClass();
            this.c1 = ao9.L(SystemClock.elapsedRealtime());
            hd5Var.a.o(this.M0.s - this.q0, this.r0);
            z = true;
            z2 = true;
            int i3 = 0;
            while (true) {
                re7[] re7VarArr = this.X;
                if (i3 >= re7VarArr.length) {
                    break;
                }
                re7 re7Var = re7VarArr[i3];
                if (re7Var.c() == 0) {
                    F(i3, false);
                } else {
                    long j = this.b1;
                    long j2 = this.c1;
                    ha0 ha0Var = re7Var.c;
                    ha0 ha0Var2 = re7Var.a;
                    if (re7.h(ha0Var2)) {
                        ha0Var2.z(j, j2);
                    }
                    if (ha0Var != null && ha0Var.l0 != 0) {
                        ha0Var.z(j, j2);
                    }
                    if (z) {
                        ha0 ha0Var3 = re7Var.c;
                        ha0 ha0Var4 = re7Var.a;
                        boolean zK = re7.h(ha0Var4) ? ha0Var4.k() : true;
                        if (ha0Var3 != null && ha0Var3.l0 != 0) {
                            zK &= ha0Var3.k();
                        }
                        z = zK;
                        ha0 ha0VarD = re7Var.d(hd5Var);
                        boolean z4 = ha0VarD == null || ha0VarD.j() || ha0VarD.m() || ha0VarD.k();
                        F(i3, z4);
                        z2 = z2 && z4;
                        if (!z4) {
                            E(i3);
                        }
                    }
                }
                i3++;
            }
        } else {
            hd5Var.a.f();
            z = true;
            z2 = true;
        }
        long j3 = hd5Var.g.f;
        boolean z5 = z && hd5Var.e && (j3 == -9223372036854775807L || j3 <= this.M0.s);
        if (z5 && this.Q0) {
            this.Q0 = false;
            int i4 = this.M0.n;
            this.N0.a(0);
            y0(this.E0.c(this.M0.e, false), i4, 5, false);
        }
        if (!z5 || !hd5Var.g.k) {
            ag6 ag6Var = this.M0;
            if (ag6Var.e == 2) {
                jd5 jd5Var = this.w0;
                if (this.Z0 == 0) {
                    zJ = A();
                } else if (!z2) {
                    zJ = false;
                } else if (ag6Var.g) {
                    hd5 hd5Var2 = jd5Var.i;
                    long j4 = q0(ag6Var.a, hd5Var2.g.a) ? this.y0.h : -9223372036854775807L;
                    hd5 hd5Var3 = jd5Var.l;
                    boolean z6 = hd5Var3.g() && hd5Var3.g.k;
                    boolean z7 = hd5Var3.g.a.b() && !hd5Var3.e;
                    if (!z6 && !z7) {
                        long jO = o(hd5Var3.d());
                        pu4 pu4Var = this.j0;
                        wh6 wh6Var = this.A0;
                        la9 la9Var = this.M0.a;
                        tf5 tf5Var = hd5Var2.g.a;
                        float f = this.s0.d().a;
                        boolean z8 = this.M0.l;
                        zJ = pu4Var.j(new ou4(wh6Var, la9Var, tf5Var, jO, f, this.R0, j4));
                    }
                } else {
                    zJ = true;
                }
                if (zJ) {
                    l0(3);
                    this.f1 = null;
                    if (p0()) {
                        B0(false, false);
                        xw1 xw1Var = this.s0;
                        z3 = true;
                        xw1Var.j0 = true;
                        xw1Var.X.c();
                        r0();
                    }
                } else {
                    z3 = true;
                    if (this.M0.e == 3 && (this.Z0 != 0 ? !z2 : !A())) {
                        B0(p0(), false);
                        l0(2);
                        if (this.R0) {
                            for (hd5 hd5Var4 = this.w0.i; hd5Var4 != null; hd5Var4 = hd5Var4.m) {
                                for (rl2 rl2Var : (rl2[]) hd5Var4.o.h0) {
                                    if (rl2Var != null) {
                                        rl2Var.k();
                                    }
                                }
                            }
                            tw1 tw1Var = this.y0;
                            long j5 = tw1Var.h;
                            if (j5 != -9223372036854775807L) {
                                long j6 = j5 + tw1Var.b;
                                tw1Var.h = j6;
                                long j7 = tw1Var.g;
                                if (j7 != -9223372036854775807L && j6 > j7) {
                                    tw1Var.h = j7;
                                }
                                tw1Var.l = -9223372036854775807L;
                            }
                        }
                        t0();
                    }
                }
            }
            if (this.M0.e != 2) {
                int i5 = 0;
                while (true) {
                    re7[] re7VarArr2 = this.X;
                    if (i5 >= re7VarArr2.length) {
                        break;
                    }
                    if (re7VarArr2[i5].d(hd5Var) != null) {
                        E(i5);
                    }
                    i5++;
                }
                ag6 ag6Var2 = this.M0;
                if (ag6Var2.g || ag6Var2.r >= 500000 || !y(this.w0.l) || !p0()) {
                    this.g1 = -9223372036854775807L;
                } else {
                    long j8 = this.g1;
                    zw8 zw8Var = this.u0;
                    if (j8 == -9223372036854775807L) {
                        zw8Var.getClass();
                        this.g1 = SystemClock.elapsedRealtime();
                    } else {
                        zw8Var.getClass();
                        if (SystemClock.elapsedRealtime() - this.g1 >= 4000) {
                            throw new hq8(0, 4000);
                        }
                    }
                }
            }
            boolean z9 = (p0() || this.M0.e != 3) ? false : z3;
            if (this.Y0 || !this.X0 || !z9) {
                z3 = false;
            }
            ag6VarI = this.M0;
            if (ag6VarI.p != z3) {
                ag6VarI = ag6VarI.i(z3);
                this.M0 = ag6VarI;
            }
            this.X0 = false;
            if (!z3 && (i = ag6VarI.e) != 4 && (z9 || i == 2 || (i == 3 && this.Z0 != 0))) {
                T(jUptimeMillis);
            }
            Trace.endSection();
        }
        l0(4);
        t0();
        z3 = true;
        if (this.M0.e != 2) {
        }
        if (p0()) {
        }
        if (this.Y0) {
            z3 = false;
        }
        ag6VarI = this.M0;
        if (ag6VarI.p != z3) {
        }
        this.X0 = false;
        if (!z3) {
            T(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void i0(fr7 fr7Var) {
        this.H0 = fr7Var;
        d();
    }

    public final void j(hd5 hd5Var, int i, boolean z, long j) {
        re7 re7Var = this.X[i];
        boolean zG = re7Var.g();
        ha0 ha0Var = re7Var.a;
        if (zG) {
            return;
        }
        boolean z2 = hd5Var == this.w0.i;
        cd9 cd9Var = hd5Var.o;
        qe7 qe7Var = ((qe7[]) cd9Var.Z)[i];
        rl2 rl2Var = ((rl2[]) cd9Var.h0)[i];
        boolean z3 = p0() && this.M0.e == 3;
        boolean z4 = !z && z3;
        this.Z0++;
        in7 in7Var = hd5Var.c[i];
        long j2 = hd5Var.p;
        tf5 tf5Var = hd5Var.g.a;
        ha0 ha0Var2 = re7Var.c;
        int length = rl2Var != null ? rl2Var.length() : 0;
        jx2[] jx2VarArr = new jx2[length];
        for (int i2 = 0; i2 < length; i2++) {
            rl2Var.getClass();
            jx2VarArr[i2] = rl2Var.c(i2);
        }
        int i3 = re7Var.d;
        xw1 xw1Var = this.s0;
        if (i3 == 0 || i3 == 2 || i3 == 4) {
            re7Var.e = true;
            w02.L(ha0Var.l0 == 0);
            ha0Var.h0 = qe7Var;
            ha0Var.u0 = tf5Var;
            ha0Var.l0 = (byte) 1;
            ha0Var.p(z4, z2);
            ha0Var.A(jx2VarArr, in7Var, j, j2, tf5Var);
            ha0Var.B(j, z4, true);
            xw1Var.a(ha0Var);
        } else {
            re7Var.f = true;
            ha0Var2.getClass();
            w02.L(ha0Var2.l0 == 0);
            ha0Var2.h0 = qe7Var;
            ha0Var2.u0 = tf5Var;
            ha0Var2.l0 = (byte) 1;
            ha0Var2.p(z4, z2);
            ha0Var2.A(jx2VarArr, in7Var, j, j2, tf5Var);
            ha0Var2.B(j, z4, true);
            xw1Var.a(ha0Var2);
        }
        il2 il2Var = new il2(this);
        ha0 ha0VarD = re7Var.d(hd5Var);
        ha0VarD.getClass();
        ha0VarD.a(11, il2Var);
        if (z3 && z2) {
            re7Var.m();
        }
    }

    public final void j0(boolean z) {
        this.V0 = z;
        la9 la9Var = this.M0.a;
        jd5 jd5Var = this.w0;
        jd5Var.h = z;
        int iR = jd5Var.r(la9Var);
        if ((iR & 1) != 0) {
            U(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(boolean[] zArr, long j) {
        re7[] re7VarArr;
        ol2 ol2Var;
        long j2;
        hd5 hd5Var = this.w0.j;
        cd9 cd9Var = hd5Var.o;
        int i = 0;
        while (true) {
            re7VarArr = this.X;
            if (i >= re7VarArr.length) {
                break;
            }
            if (!cd9Var.p(i)) {
                re7VarArr[i].k();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < re7VarArr.length) {
            if (cd9Var.p(i2) && re7VarArr[i2].d(hd5Var) == null) {
                ol2Var = this;
                j2 = j;
                ol2Var.j(hd5Var, i2, zArr[i2], j2);
            } else {
                ol2Var = this;
                j2 = j;
            }
            i2++;
            this = ol2Var;
            j = j2;
        }
    }

    public final void k0(w38 w38Var) throws Throwable {
        this.N0.a(1);
        hg5 hg5Var = this.x0;
        int size = hg5Var.b.size();
        if (w38Var.f() != size) {
            w38Var = w38Var.j().g(0, size);
        }
        hg5Var.j = w38Var;
        u(hg5Var.b(), false);
    }

    public final long l(la9 la9Var, Object obj, long j) {
        ia9 ia9Var = this.p0;
        int i = la9Var.g(obj, ia9Var).c;
        ka9 ka9Var = this.o0;
        la9Var.n(i, ka9Var);
        if (ka9Var.d == -9223372036854775807L || !ka9Var.a() || !ka9Var.g) {
            return -9223372036854775807L;
        }
        long j2 = ka9Var.e;
        return ao9.L((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - ka9Var.d) - (j + ia9Var.e);
    }

    public final void l0(int i) {
        ag6 ag6VarI = this.M0;
        if (ag6VarI.e != i) {
            if (i != 2) {
                this.g1 = -9223372036854775807L;
            }
            if (i != 3 && ag6VarI.p) {
                ag6VarI = ag6VarI.i(false);
                this.M0 = ag6VarI;
            }
            this.M0 = ag6VarI.h(i);
        }
    }

    public final long m(hd5 hd5Var) {
        if (hd5Var == null) {
            return 0L;
        }
        long jMax = hd5Var.p;
        if (!hd5Var.e) {
            return jMax;
        }
        int i = 0;
        while (true) {
            re7[] re7VarArr = this.X;
            if (i >= re7VarArr.length) {
                return jMax;
            }
            if (re7VarArr[i].d(hd5Var) != null) {
                ha0 ha0VarD = re7VarArr[i].d(hd5Var);
                Objects.requireNonNull(ha0VarD);
                long j = ha0VarD.q0;
                if (j == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(j, jMax);
            }
            i++;
        }
    }

    public final void m0(uq9 uq9Var) {
        for (re7 re7Var : this.X) {
            ha0 ha0Var = re7Var.a;
            if (ha0Var.Y == 2) {
                ha0Var.a(7, uq9Var);
                ha0 ha0Var2 = re7Var.c;
                if (ha0Var2 != null) {
                    ha0Var2.a(7, uq9Var);
                }
            }
        }
    }

    public final Pair n(la9 la9Var) {
        if (la9Var.p()) {
            return Pair.create(ag6.u, 0L);
        }
        Pair pairI = la9Var.i(this.o0, this.p0, la9Var.a(this.V0), -9223372036854775807L);
        tf5 tf5VarP = this.w0.p(la9Var, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (tf5VarP.b()) {
            Object obj = tf5VarP.a;
            ia9 ia9Var = this.p0;
            la9Var.g(obj, ia9Var);
            jLongValue = tf5VarP.c == ia9Var.f(tf5VarP.b) ? ia9Var.g.b : 0L;
        }
        return Pair.create(tf5VarP, Long.valueOf(jLongValue));
    }

    public final void n0(Object obj, ug1 ug1Var) {
        for (re7 re7Var : this.X) {
            ha0 ha0Var = re7Var.a;
            if (ha0Var.Y == 2) {
                int i = re7Var.d;
                if (i == 4 || i == 1) {
                    ha0 ha0Var2 = re7Var.c;
                    ha0Var2.getClass();
                    ha0Var2.a(1, obj);
                } else {
                    ha0Var.a(1, obj);
                }
            }
        }
        int i2 = this.M0.e;
        if (i2 == 3 || i2 == 2) {
            this.l0.h(2);
        }
        if (ug1Var != null) {
            ug1Var.e();
        }
    }

    public final long o(long j) {
        hd5 hd5Var = this.w0.l;
        if (hd5Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.b1 - hd5Var.p));
    }

    public final void o0(float f) {
        this.k1 = f;
        float f2 = f * this.E0.g;
        for (re7 re7Var : this.X) {
            ha0 ha0Var = re7Var.a;
            if (ha0Var.Y == 1) {
                ha0Var.a(2, Float.valueOf(f2));
                ha0 ha0Var2 = re7Var.c;
                if (ha0Var2 != null) {
                    ha0Var2.a(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void p(int i) {
        ag6 ag6Var = this.M0;
        y0(i, ag6Var.n, ag6Var.m, ag6Var.l);
    }

    public final boolean p0() {
        ag6 ag6Var = this.M0;
        return ag6Var.l && ag6Var.n == 0;
    }

    public final void q() {
        o0(this.k1);
    }

    public final boolean q0(la9 la9Var, tf5 tf5Var) {
        if (tf5Var.b() || la9Var.p()) {
            return false;
        }
        int i = la9Var.g(tf5Var.a, this.p0).c;
        ka9 ka9Var = this.o0;
        la9Var.n(i, ka9Var);
        return ka9Var.a() && ka9Var.g && ka9Var.d != -9223372036854775807L;
    }

    public final void r(gd5 gd5Var) {
        jd5 jd5Var = this.w0;
        hd5 hd5Var = jd5Var.l;
        if (hd5Var != null && hd5Var.a == gd5Var) {
            jd5Var.m(this.b1);
            B();
            return;
        }
        hd5 hd5Var2 = jd5Var.m;
        if (hd5Var2 == null || hd5Var2.a != gd5Var) {
            return;
        }
        C();
    }

    public final void r0() {
        hd5 hd5Var = this.w0.i;
        if (hd5Var == null) {
            return;
        }
        cd9 cd9Var = hd5Var.o;
        int i = 0;
        while (true) {
            re7[] re7VarArr = this.X;
            if (i >= re7VarArr.length) {
                return;
            }
            if (cd9Var.p(i)) {
                re7VarArr[i].m();
            }
            i++;
        }
    }

    public final void s(int i, IOException iOException) {
        hk2 hk2Var = new hk2(0, iOException, i);
        hd5 hd5Var = this.w0.i;
        if (hd5Var != null) {
            hk2Var = hk2Var.c(hd5Var.g.a);
        }
        r55.N("ExoPlayerImplInternal", "Playback error", hk2Var);
        s0(false, false);
        this.M0 = this.M0.f(hk2Var);
    }

    public final void s0(boolean z, boolean z2) {
        N(z || !this.W0, false, true, false);
        this.N0.a(z2 ? 1 : 0);
        this.j0.c(this.A0);
        this.E0.c(1, this.M0.l);
        l0(1);
    }

    public final void t(boolean z) {
        hd5 hd5Var = this.w0.l;
        tf5 tf5Var = hd5Var == null ? this.M0.b : hd5Var.g.a;
        boolean zEquals = this.M0.k.equals(tf5Var);
        if (!zEquals) {
            this.M0 = this.M0.c(tf5Var);
        }
        ag6 ag6Var = this.M0;
        ag6Var.q = hd5Var == null ? ag6Var.s : hd5Var.d();
        ag6 ag6Var2 = this.M0;
        ag6Var2.r = o(ag6Var2.q);
        if ((!zEquals || z) && hd5Var != null && hd5Var.e) {
            v0(hd5Var.g.a, hd5Var.n, hd5Var.o);
        }
    }

    public final void t0() {
        xw1 xw1Var = this.s0;
        xw1Var.j0 = false;
        aj8 aj8Var = xw1Var.X;
        if (aj8Var.Y) {
            aj8Var.a(aj8Var.o());
            aj8Var.Y = false;
        }
        for (re7 re7Var : this.X) {
            ha0 ha0Var = re7Var.c;
            ha0 ha0Var2 = re7Var.a;
            if (re7.h(ha0Var2)) {
                re7.b(ha0Var2);
            }
            if (ha0Var != null && ha0Var.l0 != 0) {
                re7.b(ha0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0313 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(la9 la9Var, boolean z) throws Throwable {
        long j;
        ka9 ka9Var;
        Object obj;
        int iA;
        long j2;
        long jI;
        boolean z2;
        boolean z3;
        boolean z4;
        ia9 ia9Var;
        boolean z5;
        la9 la9Var2;
        ia9 ia9Var2;
        la9 la9Var3;
        long jLongValue;
        boolean z6;
        long jMin;
        long j3;
        int i;
        int i2;
        ml2 ml2Var;
        int i3;
        long jLongValue2;
        boolean z7;
        int iA2;
        boolean z8;
        ia9 ia9Var3;
        la9 la9Var4;
        la9 la9Var5;
        tf5 tf5Var;
        tf5 tf5Var2;
        boolean z9;
        la9 la9Var6;
        hd5 hd5Var;
        tf5 tf5Var3;
        ag6 ag6Var = this.M0;
        nl2 nl2Var = this.a1;
        jd5 jd5Var = this.w0;
        int i4 = this.U0;
        boolean z10 = this.V0;
        ka9 ka9Var2 = this.o0;
        ia9 ia9Var4 = this.p0;
        if (la9Var.p()) {
            tf5 tf5Var4 = ag6.u;
            boolean z11 = (tf5Var4.equals(ag6Var.b) && ag6Var.s == 0) ? false : true;
            ml2 ml2Var2 = new ml2(tf5Var4, 0L, -9223372036854775807L, false, true, false, z11, z11 && z && !ag6Var.a.p() && !ag6Var.a.g(ag6Var.b.a, ia9Var4).f, 4);
            la9Var4 = la9Var;
            ml2Var = ml2Var2;
            ia9Var3 = ia9Var4;
        } else {
            tf5 tf5Var5 = ag6Var.b;
            Object obj2 = tf5Var5.a;
            la9 la9Var7 = ag6Var.a;
            boolean z12 = la9Var7.p() || la9Var7.g(tf5Var5.a, ia9Var4).f;
            long j4 = (ag6Var.b.b() || z12) ? ag6Var.c : ag6Var.s;
            if (nl2Var != null) {
                boolean z13 = true;
                j = 1;
                la9 la9Var8 = la9Var;
                Pair pairR = R(la9Var8, nl2Var, true, i4, z10, ka9Var2, ia9Var4);
                if (pairR == null) {
                    iA2 = la9Var8.a(z10);
                    obj = obj2;
                    jLongValue2 = j4;
                    z7 = false;
                    z8 = false;
                } else {
                    long j5 = nl2Var.c;
                    obj = pairR.first;
                    if (j5 == -9223372036854775807L) {
                        iA2 = la9Var8.g(obj, ia9Var4).c;
                        obj = obj2;
                        jLongValue2 = j4;
                        z7 = false;
                    } else {
                        jLongValue2 = ((Long) pairR.second).longValue();
                        z7 = true;
                        iA2 = -1;
                    }
                    z8 = ag6Var.e == 4;
                    z13 = false;
                }
                j2 = jLongValue2;
                z4 = z7;
                z3 = z13;
                z2 = z8;
                iA = iA2;
                ka9Var = ka9Var2;
                la9Var3 = la9Var8;
                ia9Var2 = ia9Var4;
            } else {
                j = 1;
                la9 la9Var9 = la9Var;
                if (ag6Var.a.p()) {
                    iA = la9Var9.a(z10);
                    ka9Var = ka9Var2;
                    obj = obj2;
                } else if (la9Var9.b(obj2) == -1) {
                    obj = obj2;
                    int iS = S(ka9Var2, ia9Var4, i4, z10, obj, ag6Var.a, la9Var9);
                    ka9Var = ka9Var2;
                    la9 la9Var10 = la9Var9;
                    ia9Var = ia9Var4;
                    if (iS == -1) {
                        iS = la9Var10.a(z10);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    iA = iS;
                    z3 = z5;
                    j2 = j4;
                    z2 = false;
                    la9Var2 = la9Var10;
                    z4 = false;
                    la9Var3 = la9Var2;
                    ia9Var2 = ia9Var;
                } else {
                    ka9Var = ka9Var2;
                    obj = obj2;
                    if (j4 == -9223372036854775807L) {
                        iA = la9Var9.g(obj, ia9Var4).c;
                    } else if (z12) {
                        ag6Var.a.g(tf5Var5.a, ia9Var4);
                        if (ag6Var.a.m(ia9Var4.c, ka9Var, 0L).l == ag6Var.a.b(tf5Var5.a)) {
                            Pair pairI = la9Var9.i(ka9Var, ia9Var4, la9Var9.g(obj, ia9Var4).c, j4 + ia9Var4.e);
                            obj = pairI.first;
                            jI = ((Long) pairI.second).longValue();
                        } else {
                            jI = la9Var9.g(obj, ia9Var4).d != -9223372036854775807L ? ao9.i(j4, 0L, ia9Var4.d - 1) : j4;
                        }
                        j2 = jI;
                        iA = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                        la9Var3 = la9Var9;
                        ia9Var2 = ia9Var4;
                    } else {
                        iA = -1;
                        j2 = j4;
                        z2 = false;
                        z3 = false;
                        la9Var2 = la9Var9;
                        ia9Var = ia9Var4;
                        z4 = false;
                        la9Var3 = la9Var2;
                        ia9Var2 = ia9Var;
                    }
                }
                j2 = j4;
                z2 = false;
                z3 = false;
                la9Var2 = la9Var9;
                ia9Var = ia9Var4;
                z4 = false;
                la9Var3 = la9Var2;
                ia9Var2 = ia9Var;
            }
            if (iA != -1) {
                Pair pairI2 = la9Var3.i(ka9Var, ia9Var2, iA, -9223372036854775807L);
                obj = pairI2.first;
                jLongValue = ((Long) pairI2.second).longValue();
                j2 = -9223372036854775807L;
            } else {
                jLongValue = j2;
            }
            tf5 tf5VarP = jd5Var.p(la9Var3, obj, jLongValue);
            int i5 = tf5VarP.e;
            boolean z14 = i5 == -1 || ((i3 = tf5Var5.e) != -1 && i5 >= i3);
            boolean zEquals = tf5Var5.a.equals(obj);
            boolean z15 = zEquals && !tf5Var5.b() && !tf5VarP.b() && z14;
            ia9 ia9VarG = la9Var3.g(obj, ia9Var2);
            if (z12 || j4 != j2) {
                z6 = false;
                if (!z15 || z6) {
                    tf5VarP = tf5Var5;
                }
                if (tf5VarP.b()) {
                    if (zEquals && tf5Var5.b()) {
                        ea eaVarA = la9Var3.g(obj, ia9Var2).g.a(tf5Var5.b);
                        long j6 = eaVarA.j;
                        long j7 = ag6Var.c;
                        if (j7 != -9223372036854775807L) {
                            long j8 = eaVarA.a;
                            if (j8 == Long.MIN_VALUE || j8 + j6 > j7) {
                                int i6 = eaVarA.b;
                                int i7 = tf5Var5.c;
                                if (i6 > i7 && eaVarA.f[i7] == 2) {
                                    long j9 = la9Var3.g(obj, ia9Var2).d;
                                    jMin = j9 != -9223372036854775807L ? Math.min(j9 - j, jLongValue + j6) : jLongValue + j6;
                                    j3 = jMin;
                                }
                                boolean z16 = (tf5VarP.equals(ag6Var.b) && jMin == ag6Var.s) ? false : true;
                                i = la9Var3.b(ag6Var.b.a) != -1 ? 4 : 3;
                                if (tf5VarP.a.equals(ag6Var.b.a) || tf5VarP.b == -1) {
                                    i2 = i;
                                    ml2Var = new ml2(tf5VarP, jMin, j3, z2, z3, z4, z16, z16 && z && !ag6Var.a.p() && !ag6Var.a.g(ag6Var.b.a, ia9Var2).f, i2);
                                    la9Var4 = la9Var3;
                                    ia9Var3 = ia9Var2;
                                } else {
                                    ea eaVarA2 = la9Var3.g(tf5VarP.a, ia9Var2).g.a(tf5VarP.b);
                                    int i8 = tf5VarP.c;
                                    int[] iArr = eaVarA2.f;
                                    if (i8 >= iArr.length || iArr[i8] != 2) {
                                        i2 = 0;
                                    }
                                    if (z16) {
                                        ml2Var = new ml2(tf5VarP, jMin, j3, z2, z3, z4, z16, z16 && z && !ag6Var.a.p() && !ag6Var.a.g(ag6Var.b.a, ia9Var2).f, i2);
                                        la9Var4 = la9Var3;
                                        ia9Var3 = ia9Var2;
                                    }
                                }
                            }
                        }
                    }
                } else if (tf5VarP.equals(tf5Var5)) {
                    jLongValue = ag6Var.s;
                } else {
                    la9Var3.g(tf5VarP.a, ia9Var2);
                    jLongValue = tf5VarP.c == ia9Var2.f(tf5VarP.b) ? ia9Var2.g.b : 0L;
                }
                jMin = jLongValue;
                j3 = j2;
                if (tf5VarP.equals(ag6Var.b)) {
                    if (la9Var3.b(ag6Var.b.a) != -1) {
                    }
                    if (tf5VarP.a.equals(ag6Var.b.a)) {
                        i2 = i;
                    }
                }
            } else {
                Object obj3 = tf5Var5.a;
                int i9 = tf5Var5.c;
                int i10 = tf5Var5.b;
                if (obj3.equals(tf5VarP.a) && (!tf5Var5.b() || !ia9VarG.h(i10) ? !(!tf5VarP.b() || !ia9VarG.h(tf5VarP.b)) : !(ia9VarG.e(i10, i9) == 4 || ia9VarG.e(i10, i9) == 2))) {
                    z6 = true;
                }
                if (!z15) {
                    tf5VarP = tf5Var5;
                    if (tf5VarP.b()) {
                    }
                    jMin = jLongValue;
                    j3 = j2;
                    if (tf5VarP.equals(ag6Var.b)) {
                    }
                }
            }
        }
        tf5 tf5Var6 = ml2Var.a;
        long jW = ml2Var.b;
        try {
            if (ml2Var.e) {
                z9 = true;
                if (this.M0.e != 1) {
                    l0(4);
                }
                N(false, false, false, true);
            } else {
                z9 = true;
            }
            re7[] re7VarArr = this.X;
            int length = re7VarArr.length;
            int i11 = 0;
            la9 la9Var11 = ia9Var3;
            while (i11 < length) {
                re7 re7Var = re7VarArr[i11];
                ha0 ha0Var = re7Var.a;
                boolean zEquals2 = ha0Var.t0.equals(la9Var4);
                if (zEquals2 == 0) {
                    ha0Var.t0 = la9Var4;
                    ha0Var.x();
                }
                ha0 ha0Var2 = re7Var.c;
                if (ha0Var2 != null && !ha0Var2.t0.equals(la9Var4)) {
                    ha0Var2.t0 = la9Var4;
                    ha0Var2.x();
                }
                i11++;
                la9Var11 = zEquals2;
            }
            try {
                if (ml2Var.g) {
                    la9Var11 = la9Var4;
                    if (la9Var11.p()) {
                        tf5Var = tf5Var6;
                    } else {
                        for (hd5 hd5Var2 = this.w0.i; hd5Var2 != null; hd5Var2 = hd5Var2.m) {
                            if (hd5Var2.g.a.equals(tf5Var6)) {
                                hd5Var2.g = this.w0.h(la9Var11, hd5Var2.g);
                                hd5Var2.k();
                            }
                        }
                        boolean z17 = ml2Var.d;
                        try {
                            jd5 jd5Var2 = this.w0;
                            tf5Var = tf5Var6;
                            try {
                                jW = W(tf5Var, jW, jd5Var2.i != jd5Var2.j ? z9 : false, z17);
                            } catch (Throwable th) {
                                th = th;
                                jW = jW;
                                la9Var6 = la9Var11;
                                la9Var5 = la9Var6;
                                ag6 ag6Var2 = this.M0;
                                la9 la9Var12 = ag6Var2.a;
                                tf5 tf5Var7 = ag6Var2.b;
                                tf5Var2 = tf5Var;
                                A0(la9Var5, tf5Var2, la9Var12, tf5Var7, !ml2Var.f ? jW : -9223372036854775807L, false);
                                if (!ml2Var.g) {
                                }
                                O();
                                Q(la9Var5, this.M0.a);
                                this.M0 = this.M0.j(la9Var5);
                                if (!la9Var5.p()) {
                                }
                                t(false);
                                this.l0.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            tf5Var = tf5Var6;
                            la9Var6 = la9Var11;
                            la9Var5 = la9Var6;
                            ag6 ag6Var22 = this.M0;
                            la9 la9Var122 = ag6Var22.a;
                            tf5 tf5Var72 = ag6Var22.b;
                            tf5Var2 = tf5Var;
                            A0(la9Var5, tf5Var2, la9Var122, tf5Var72, !ml2Var.f ? jW : -9223372036854775807L, false);
                            if (!ml2Var.g) {
                            }
                            O();
                            Q(la9Var5, this.M0.a);
                            this.M0 = this.M0.j(la9Var5);
                            if (!la9Var5.p()) {
                            }
                            t(false);
                            this.l0.h(2);
                            throw th;
                        }
                    }
                    ag6 ag6Var3 = this.M0;
                    tf5Var3 = tf5Var;
                    A0(la9Var, tf5Var3, ag6Var3.a, ag6Var3.b, !ml2Var.f ? jW : -9223372036854775807L, false);
                    if (!ml2Var.g) {
                        long j10 = ml2Var.c;
                        boolean z18 = ml2Var.h;
                        this.M0 = x(tf5Var3, jW, j10, !z18 ? jW : this.M0.d, z18, ml2Var.i);
                    }
                    O();
                    Q(la9Var, this.M0.a);
                    this.M0 = this.M0.j(la9Var);
                    if (!la9Var.p()) {
                    }
                    t(false);
                    this.l0.h(2);
                    return;
                }
                try {
                    hd5 hd5Var3 = this.w0.j;
                    try {
                        try {
                            int iS2 = this.w0.s(la9Var, this.b1, hd5Var3 == null ? 0L : m(hd5Var3), (!f() || (hd5Var = this.w0.k) == null) ? 0L : m(hd5Var));
                            if ((iS2 & 1) != 0) {
                                U(false);
                            } else if ((iS2 & 2) != 0) {
                                g();
                            }
                            tf5Var = tf5Var6;
                            ag6 ag6Var32 = this.M0;
                            tf5Var3 = tf5Var;
                            A0(la9Var, tf5Var3, ag6Var32.a, ag6Var32.b, !ml2Var.f ? jW : -9223372036854775807L, false);
                            if (!ml2Var.g || ml2Var.c != this.M0.c) {
                                long j102 = ml2Var.c;
                                boolean z182 = ml2Var.h;
                                this.M0 = x(tf5Var3, jW, j102, !z182 ? jW : this.M0.d, z182, ml2Var.i);
                            }
                            O();
                            Q(la9Var, this.M0.a);
                            this.M0 = this.M0.j(la9Var);
                            if (!la9Var.p()) {
                                this.a1 = null;
                            }
                            t(false);
                            this.l0.h(2);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            la9Var11 = la9Var;
                            tf5Var = tf5Var6;
                            la9Var6 = la9Var11;
                            la9Var5 = la9Var6;
                            ag6 ag6Var222 = this.M0;
                            la9 la9Var1222 = ag6Var222.a;
                            tf5 tf5Var722 = ag6Var222.b;
                            tf5Var2 = tf5Var;
                            A0(la9Var5, tf5Var2, la9Var1222, tf5Var722, !ml2Var.f ? jW : -9223372036854775807L, false);
                            if (!ml2Var.g) {
                                long j11 = ml2Var.c;
                                boolean z19 = ml2Var.h;
                                this.M0 = x(tf5Var2, jW, j11, !z19 ? jW : this.M0.d, z19, ml2Var.i);
                            }
                            O();
                            Q(la9Var5, this.M0.a);
                            this.M0 = this.M0.j(la9Var5);
                            if (!la9Var5.p()) {
                            }
                            t(false);
                            this.l0.h(2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        la9Var11 = la9Var;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    la9Var11 = la9Var4;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            la9Var5 = la9Var4;
            tf5Var = tf5Var6;
        }
        ag6 ag6Var2222 = this.M0;
        la9 la9Var12222 = ag6Var2222.a;
        tf5 tf5Var7222 = ag6Var2222.b;
        tf5Var2 = tf5Var;
        A0(la9Var5, tf5Var2, la9Var12222, tf5Var7222, !ml2Var.f ? jW : -9223372036854775807L, false);
        if (!ml2Var.g || ml2Var.c != this.M0.c) {
            long j112 = ml2Var.c;
            boolean z192 = ml2Var.h;
            this.M0 = x(tf5Var2, jW, j112, !z192 ? jW : this.M0.d, z192, ml2Var.i);
        }
        O();
        Q(la9Var5, this.M0.a);
        this.M0 = this.M0.j(la9Var5);
        if (!la9Var5.p()) {
            this.a1 = null;
        }
        t(false);
        this.l0.h(2);
        throw th;
    }

    public final void u0() {
        hd5 hd5Var = this.w0.l;
        boolean z = this.T0 || (hd5Var != null && hd5Var.a.h());
        ag6 ag6Var = this.M0;
        if (z != ag6Var.g) {
            this.M0 = ag6Var.b(z);
        }
    }

    public final void v(gd5 gd5Var) {
        hd5 hd5Var;
        ol2 ol2Var;
        jd5 jd5Var = this.w0;
        hd5 hd5Var2 = jd5Var.l;
        xw1 xw1Var = this.s0;
        if (hd5Var2 != null && hd5Var2.a == gd5Var) {
            hd5Var2.getClass();
            if (!hd5Var2.e) {
                float f = xw1Var.d().a;
                ag6 ag6Var = this.M0;
                hd5Var2.f(f, ag6Var.a, ag6Var.l);
            }
            v0(hd5Var2.g.a, hd5Var2.n, hd5Var2.o);
            if (hd5Var2 == jd5Var.i) {
                P(hd5Var2.g.b, true);
                k(new boolean[this.X.length], jd5Var.j.e());
                hd5Var2.h = true;
                ag6 ag6Var2 = this.M0;
                tf5 tf5Var = ag6Var2.b;
                long j = hd5Var2.g.b;
                ol2Var = this;
                ol2Var.M0 = x(tf5Var, j, ag6Var2.c, j, false, 5);
            } else {
                ol2Var = this;
            }
            ol2Var.B();
            return;
        }
        int i = 0;
        while (true) {
            if (i >= jd5Var.q.size()) {
                hd5Var = null;
                break;
            }
            hd5Var = (hd5) jd5Var.q.get(i);
            if (hd5Var.a == gd5Var) {
                break;
            } else {
                i++;
            }
        }
        if (hd5Var != null) {
            w02.L(!hd5Var.e);
            float f2 = xw1Var.d().a;
            ag6 ag6Var3 = this.M0;
            hd5Var.f(f2, ag6Var3.a, ag6Var3.l);
            hd5 hd5Var3 = jd5Var.m;
            if (hd5Var3 == null || hd5Var3.a != gd5Var) {
                return;
            }
            C();
        }
    }

    public final void v0(tf5 tf5Var, tc9 tc9Var, cd9 cd9Var) {
        hd5 hd5Var = this.w0.l;
        hd5Var.getClass();
        long jO = o(hd5Var.d());
        long j = q0(this.M0.a, hd5Var.g.a) ? this.y0.h : -9223372036854775807L;
        la9 la9Var = this.M0.a;
        float f = this.s0.d().a;
        boolean z = this.M0.l;
        this.j0.f(new ou4(this.A0, la9Var, tf5Var, jO, f, this.R0, j), tc9Var, (rl2[]) cd9Var.h0);
    }

    public final void w(cg6 cg6Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.N0.a(1);
            }
            this.M0 = this.M0.g(cg6Var);
        }
        float f2 = cg6Var.a;
        hd5 hd5Var = this.w0.i;
        while (true) {
            i = 0;
            if (hd5Var == null) {
                break;
            }
            rl2[] rl2VarArr = (rl2[]) hd5Var.o.h0;
            int length = rl2VarArr.length;
            while (i < length) {
                rl2 rl2Var = rl2VarArr[i];
                if (rl2Var != null) {
                    rl2Var.i(f2);
                }
                i++;
            }
            hd5Var = hd5Var.m;
        }
        re7[] re7VarArr = this.X;
        int length2 = re7VarArr.length;
        while (i < length2) {
            re7 re7Var = re7VarArr[i];
            float f3 = cg6Var.a;
            re7Var.a.C(f, f3);
            ha0 ha0Var = re7Var.c;
            if (ha0Var != null) {
                ha0Var.C(f, f3);
            }
            i++;
        }
    }

    public final void w0(int i, int i2, List list) throws Throwable {
        this.N0.a(1);
        hg5 hg5Var = this.x0;
        hg5Var.getClass();
        ArrayList arrayList = hg5Var.b;
        w02.A(i >= 0 && i <= i2 && i2 <= arrayList.size());
        w02.A(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((gg5) arrayList.get(i3)).a.t((fc5) list.get(i3 - i));
        }
        u(hg5Var.b(), false);
    }

    public final ag6 x(tf5 tf5Var, long j, long j2, long j3, boolean z, int i) {
        jd7 jd7VarF;
        boolean z2;
        this.e1 = (!this.e1 && j == this.M0.s && tf5Var.equals(this.M0.b)) ? false : true;
        O();
        ag6 ag6Var = this.M0;
        tc9 tc9Var = ag6Var.h;
        cd9 cd9Var = ag6Var.i;
        List list = ag6Var.j;
        if (this.x0.k) {
            hd5 hd5Var = this.w0.i;
            tc9Var = hd5Var == null ? tc9.d : hd5Var.n;
            cd9Var = hd5Var == null ? this.i0 : hd5Var.o;
            rl2[] rl2VarArr = (rl2[]) cd9Var.h0;
            cm3 cm3Var = new cm3(4);
            boolean z3 = false;
            for (rl2 rl2Var : rl2VarArr) {
                if (rl2Var != null) {
                    li5 li5Var = rl2Var.c(0).l;
                    if (li5Var == null) {
                        cm3Var.c(new li5(new ji5[0]));
                    } else {
                        cm3Var.c(li5Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                jd7VarF = cm3Var.f();
            } else {
                xt2 xt2Var = fm3.Y;
                jd7VarF = jd7.i0;
            }
            list = jd7VarF;
            if (hd5Var != null) {
                id5 id5Var = hd5Var.g;
                if (id5Var.d != j2) {
                    hd5Var.g = id5Var.a(j2);
                }
            }
            re7[] re7VarArr = this.X;
            jd5 jd5Var = this.w0;
            hd5 hd5Var2 = jd5Var.i;
            if (hd5Var2 == jd5Var.j && hd5Var2 != null) {
                cd9 cd9Var2 = hd5Var2.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= re7VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (cd9Var2.p(i2)) {
                        if (re7VarArr[i2].a.Y != 1) {
                            z2 = false;
                            break;
                        }
                        if (((qe7[]) cd9Var2.Z)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.Y0) {
                    this.Y0 = z5;
                    if (!z5 && this.M0.p) {
                        this.l0.h(2);
                    }
                }
            }
        } else if (!tf5Var.equals(ag6Var.b)) {
            tc9Var = tc9.d;
            cd9Var = this.i0;
            xt2 xt2Var2 = fm3.Y;
            list = jd7.i0;
        }
        cd9 cd9Var3 = cd9Var;
        List list2 = list;
        tc9 tc9Var2 = tc9Var;
        if (z) {
            ll2 ll2Var = this.N0;
            if (!ll2Var.d || ll2Var.e == 5) {
                ll2Var.a = true;
                ll2Var.d = true;
                ll2Var.e = i;
            } else {
                w02.A(i == 5);
            }
        }
        ag6 ag6Var2 = this.M0;
        return ag6Var2.d(tf5Var, j, j2, j3, o(ag6Var2.q), tc9Var2, cd9Var3, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0234 A[EDGE_INSN: B:388:0x0234->B:117:0x0234 BREAK  A[LOOP:6: B:127:0x0249->B:133:0x025e], EDGE_INSN: B:389:0x0234->B:117:0x0234 BREAK  A[LOOP:6: B:127:0x0249->B:133:0x025e]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x051e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        hd5 hd5Var;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        hd5 hd5Var2;
        hd5 hd5Var3;
        boolean z;
        boolean z2;
        hd5 hd5Var4;
        hd5 hd5Var5;
        boolean z3;
        re7[] re7VarArr;
        cd9 cd9Var;
        hd5 hd5Var6;
        int i5;
        if (this.M0.a.p() || !this.x0.k) {
            return;
        }
        this.w0.m(this.b1);
        jd5 jd5Var = this.w0;
        hd5 hd5Var7 = jd5Var.l;
        if (hd5Var7 == null || (!hd5Var7.g.k && hd5Var7.g() && jd5Var.l.g.f != -9223372036854775807L && jd5Var.n < 100)) {
            jd5 jd5Var2 = this.w0;
            long j = this.b1;
            ag6 ag6Var = this.M0;
            hd5 hd5Var8 = jd5Var2.l;
            id5 id5VarE = hd5Var8 == null ? jd5Var2.e(ag6Var.a, ag6Var.b, ag6Var.c, ag6Var.s, -9223372036854775807L) : jd5Var2.d(ag6Var.a, hd5Var8, j);
            if (id5VarE != null) {
                jd5 jd5Var3 = this.w0;
                hd5 hd5Var9 = jd5Var3.l;
                long j2 = hd5Var9 == null ? 1000000000000L : (hd5Var9.p + hd5Var9.g.f) - id5VarE.b;
                int i6 = 0;
                while (true) {
                    if (i6 >= jd5Var3.q.size()) {
                        hd5Var = null;
                        break;
                    }
                    id5 id5Var = ((hd5) jd5Var3.q.get(i6)).g;
                    long j3 = id5Var.f;
                    long j4 = id5VarE.f;
                    if ((j3 == -9223372036854775807L || j3 == j4) && id5Var.b == id5VarE.b && id5Var.a.equals(id5VarE.a)) {
                        hd5Var = (hd5) jd5Var3.q.remove(i6);
                        break;
                    }
                    i6++;
                }
                if (hd5Var == null) {
                    ol2 ol2Var = (ol2) jd5Var3.e.Y;
                    ha0[] ha0VarArr = ol2Var.Y;
                    ty1 ty1Var = ol2Var.h0;
                    be beVarG = ol2Var.j0.g(ol2Var.A0);
                    hg5 hg5Var = ol2Var.x0;
                    cd9 cd9Var2 = ol2Var.i0;
                    ol2Var.h1.getClass();
                    hd5Var = new hd5(ha0VarArr, j2, ty1Var, beVarG, hg5Var, id5VarE, cd9Var2);
                } else {
                    hd5Var.g = id5VarE;
                    hd5Var.p = j2;
                }
                hd5 hd5Var10 = jd5Var3.l;
                if (hd5Var10 == null) {
                    jd5Var3.i = hd5Var;
                    jd5Var3.j = hd5Var;
                    jd5Var3.k = hd5Var;
                } else if (hd5Var != hd5Var10.m) {
                    hd5Var10.b();
                    hd5Var10.m = hd5Var;
                    hd5Var10.c();
                }
                jd5Var3.o = null;
                jd5Var3.l = hd5Var;
                jd5Var3.n++;
                jd5Var3.l();
                if (!hd5Var.d) {
                    long j5 = id5VarE.b;
                    hd5Var.d = true;
                    hd5Var.a.k(this, j5);
                } else if (hd5Var.e) {
                    this.l0.c(8, hd5Var.a).b();
                }
                if (this.w0.i == hd5Var) {
                    P(id5VarE.b, true);
                }
                t(false);
            }
        }
        if (this.T0) {
            this.T0 = y(this.w0.l);
            u0();
        } else {
            B();
        }
        jd5 jd5Var4 = this.w0;
        if (!this.Q0 && this.D0 && !this.j1 && !f() && (hd5Var4 = jd5Var4.k) != null && hd5Var4 == jd5Var4.j && (hd5Var5 = hd5Var4.m) != null && (z3 = hd5Var5.e)) {
            w02.L(z3);
            if (((long) ((hd5Var5.e() - this.b1) / this.s0.d().a)) <= 10000000) {
                hd5 hd5Var11 = jd5Var4.k;
                hd5Var11.getClass();
                jd5Var4.k = hd5Var11.m;
                jd5Var4.l();
                jd5Var4.k.getClass();
                re7[] re7VarArr2 = this.X;
                hd5 hd5Var12 = jd5Var4.k;
                if (hd5Var12 != null) {
                    cd9 cd9Var3 = hd5Var12.o;
                    hd5 hd5Var13 = hd5Var12;
                    int i7 = 0;
                    while (i7 < re7VarArr2.length) {
                        if (cd9Var3.p(i7)) {
                            re7 re7Var = re7VarArr2[i7];
                            if (re7Var.c == null || re7Var.f()) {
                                re7VarArr = re7VarArr2;
                                cd9Var = cd9Var3;
                                hd5Var6 = hd5Var13;
                            } else {
                                re7 re7Var2 = re7VarArr2[i7];
                                w02.L(!re7Var2.f());
                                if (re7.h(re7Var2.a)) {
                                    i5 = 3;
                                } else {
                                    ha0 ha0Var = re7Var2.c;
                                    i5 = (ha0Var == null || ha0Var.l0 == 0) ? 2 : 4;
                                }
                                re7Var2.d = i5;
                                re7VarArr = re7VarArr2;
                                hd5Var6 = hd5Var13;
                                cd9Var = cd9Var3;
                                j(hd5Var6, i7, false, hd5Var6.e());
                            }
                        }
                        i7++;
                        hd5Var13 = hd5Var6;
                        re7VarArr2 = re7VarArr;
                        cd9Var3 = cd9Var;
                    }
                    hd5 hd5Var14 = hd5Var13;
                    if (f()) {
                        this.i1 = hd5Var14.a.j();
                        if (!hd5Var14.g()) {
                            jd5Var4.n(hd5Var14);
                            t(false);
                            B();
                        }
                    }
                }
            }
        }
        boolean z4 = this.D0;
        re7[] re7VarArr3 = this.X;
        jd5 jd5Var5 = this.w0;
        hd5 hd5Var15 = jd5Var5.j;
        if (hd5Var15 != null) {
            if (hd5Var15.m == null || this.Q0) {
                i = 2;
                if (hd5Var15.g.k || this.Q0) {
                    for (re7 re7Var3 : re7VarArr3) {
                        if (re7Var3.d(hd5Var15) != null) {
                            ha0 ha0VarD = re7Var3.d(hd5Var15);
                            ha0VarD.getClass();
                            if (ha0VarD.j()) {
                                long j6 = hd5Var15.g.f;
                                long j7 = (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? -9223372036854775807L : hd5Var15.p + j6;
                                ha0 ha0VarD2 = re7Var3.d(hd5Var15);
                                ha0VarD2.getClass();
                                re7.l(ha0VarD2, j7);
                            }
                        }
                    }
                }
            } else if (hd5Var15.e) {
                int i8 = 0;
                while (true) {
                    if (i8 < re7VarArr3.length) {
                        re7 re7Var4 = re7VarArr3[i8];
                        if (!re7Var4.e(hd5Var15, re7Var4.a) || !re7Var4.e(hd5Var15, re7Var4.c)) {
                            break;
                        } else {
                            i8++;
                        }
                    } else if (!f() || jd5Var5.k != jd5Var5.j) {
                        hd5 hd5Var16 = hd5Var15.m;
                        if (hd5Var16.e || this.b1 >= hd5Var16.e()) {
                            boolean z5 = hd5Var15.m.e;
                            if (z5) {
                                w02.L(z5);
                                if (((long) ((r5.e() - this.b1) / this.s0.d().a)) > 10000000) {
                                    break;
                                }
                            }
                            cd9 cd9Var4 = hd5Var15.o;
                            hd5 hd5Var17 = jd5Var5.k;
                            hd5 hd5Var18 = jd5Var5.j;
                            if (hd5Var17 == hd5Var18) {
                                hd5Var18.getClass();
                                jd5Var5.k = hd5Var18.m;
                            }
                            hd5 hd5Var19 = jd5Var5.j;
                            hd5Var19.getClass();
                            jd5Var5.j = hd5Var19.m;
                            jd5Var5.l();
                            hd5 hd5Var20 = jd5Var5.j;
                            hd5Var20.getClass();
                            cd9 cd9Var5 = hd5Var20.o;
                            la9 la9Var = this.M0.a;
                            A0(la9Var, hd5Var20.g.a, la9Var, hd5Var15.g.a, -9223372036854775807L, false);
                            if (!hd5Var20.e || ((!z4 || this.i1 == -9223372036854775807L) && hd5Var20.a.j() == -9223372036854775807L)) {
                                i2 = 2;
                                int length = re7VarArr3.length;
                                int i9 = 0;
                                while (i9 < length) {
                                    re7 re7Var5 = re7VarArr3[i9];
                                    long jE = hd5Var20.e();
                                    ha0 ha0Var2 = re7Var5.a;
                                    int i10 = re7Var5.b;
                                    boolean zP = cd9Var4.p(i10);
                                    boolean zP2 = cd9Var5.p(i10);
                                    ha0 ha0Var3 = re7Var5.c;
                                    if (ha0Var3 == null || (i3 = re7Var5.d) == 3 || (i3 == 0 && re7.h(ha0Var2))) {
                                        ha0Var3 = ha0Var2;
                                    }
                                    if (!zP || ha0Var3.r0) {
                                        c = 65534;
                                    } else {
                                        byte b = ha0Var2.Y;
                                        c = 65534;
                                        boolean z6 = b == -2;
                                        qe7 qe7Var = ((qe7[]) cd9Var4.Z)[i10];
                                        qe7 qe7Var2 = ((qe7[]) cd9Var5.Z)[i10];
                                        if (!zP2 || !Objects.equals(qe7Var2, qe7Var) || z6 || re7Var5.f()) {
                                            re7.l(ha0Var3, jE);
                                        }
                                    }
                                    i9++;
                                    i2 = 2;
                                }
                                i = i2;
                            } else {
                                this.i1 = -9223372036854775807L;
                                boolean z7 = z4 && !this.j1;
                                if (z7) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= re7VarArr3.length) {
                                            break;
                                        }
                                        boolean zP3 = cd9Var5.p(i11);
                                        rl2[] rl2VarArr = (rl2[]) cd9Var5.h0;
                                        if (zP3 && re7VarArr3[i11].a.Y != -2 && !tj5.a(rl2VarArr[i11].h().o, rl2VarArr[i11].h().k) && !re7VarArr3[i11].f()) {
                                            z7 = false;
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                if (!z7) {
                                    long jE2 = hd5Var20.e();
                                    for (re7 re7Var6 : re7VarArr3) {
                                        ha0 ha0Var4 = re7Var6.c;
                                        ha0 ha0Var5 = re7Var6.a;
                                        if (re7.h(ha0Var5) && (i4 = re7Var6.d) != 4) {
                                            if (i4 != 2) {
                                                re7.l(ha0Var5, jE2);
                                            }
                                        }
                                        if (ha0Var4 != null && ha0Var4.l0 != 0 && re7Var6.d != 3) {
                                            re7.l(ha0Var4, jE2);
                                        }
                                    }
                                    i2 = 2;
                                    if (!hd5Var20.g()) {
                                        jd5Var5.n(hd5Var20);
                                        t(false);
                                        B();
                                    }
                                }
                                i = i2;
                            }
                        }
                    }
                }
                i = 2;
            } else {
                i = 2;
            }
        }
        jd5 jd5Var6 = this.w0;
        hd5 hd5Var21 = jd5Var6.j;
        if (hd5Var21 != null && jd5Var6.i != hd5Var21 && !hd5Var21.h) {
            re7[] re7VarArr4 = this.X;
            cd9 cd9Var6 = hd5Var21.o;
            boolean z8 = true;
            for (int i12 = 0; i12 < re7VarArr4.length; i12++) {
                int iC = re7VarArr4[i12].c();
                re7 re7Var7 = re7VarArr4[i12];
                xw1 xw1Var = this.s0;
                int iJ = re7Var7.j(re7Var7.a, hd5Var21, cd9Var6, xw1Var);
                int iJ2 = re7Var7.j(re7Var7.c, hd5Var21, cd9Var6, xw1Var);
                if (iJ == 1) {
                    iJ = iJ2;
                }
                if ((iJ & 2) != 0 && (z2 = this.Y0) && z2) {
                    this.Y0 = false;
                    if (this.M0.p) {
                        this.l0.h(i);
                    }
                }
                this.Z0 -= iC - re7VarArr4[i12].c();
                z8 &= (iJ & 1) != 0;
            }
            if (z8) {
                for (int i13 = 0; i13 < re7VarArr4.length; i13++) {
                    if (cd9Var6.p(i13) && re7VarArr4[i13].d(hd5Var21) == null) {
                        j(hd5Var21, i13, false, hd5Var21.e());
                    }
                }
            }
            if (z8) {
                jd5Var6.j.h = true;
            }
        }
        re7[] re7VarArr5 = this.X;
        jd5 jd5Var7 = this.w0;
        boolean z9 = false;
        while (p0() && !this.Q0 && (hd5Var2 = jd5Var7.i) != null && (hd5Var3 = hd5Var2.m) != null && this.b1 >= hd5Var3.e() && hd5Var3.h) {
            if (z9) {
                D();
            }
            this.j1 = false;
            hd5 hd5VarA = jd5Var7.a();
            hd5VarA.getClass();
            if (this.M0.b.a.equals(hd5VarA.g.a.a)) {
                tf5 tf5Var = this.M0.b;
                if (tf5Var.b == -1) {
                    tf5 tf5Var2 = hd5VarA.g.a;
                    z = tf5Var2.b == -1 && tf5Var.e != tf5Var2.e;
                }
            }
            id5 id5Var2 = hd5VarA.g;
            boolean z10 = z;
            tf5 tf5Var3 = id5Var2.a;
            long j8 = id5Var2.b;
            this.M0 = x(tf5Var3, j8, id5Var2.d, j8, !z10, 0);
            O();
            z0();
            if (f() && hd5VarA == jd5Var7.k) {
                for (re7 re7Var8 : re7VarArr5) {
                    int i14 = re7Var8.d;
                    if (i14 == 3 || i14 == 4) {
                        boolean z11 = i14 == 4;
                        ha0 ha0Var6 = re7Var8.a;
                        ha0 ha0Var7 = re7Var8.c;
                        if (z11) {
                            ha0Var7.getClass();
                            ha0Var7.a(17, ha0Var6);
                        } else {
                            ha0Var7.getClass();
                            ha0Var6.a(17, ha0Var7);
                        }
                        re7Var8.d = re7Var8.d == 4 ? 0 : 1;
                    } else if (i14 == i) {
                        re7Var8.d = 0;
                    }
                }
            }
            if (this.M0.e == 3) {
                r0();
            }
            cd9 cd9Var7 = jd5Var7.i.o;
            for (int i15 = 0; i15 < re7VarArr5.length; i15++) {
                if (cd9Var7.p(i15)) {
                    re7 re7Var9 = re7VarArr5[i15];
                    ha0 ha0Var8 = re7Var9.c;
                    ha0 ha0Var9 = re7Var9.a;
                    if (re7.h(ha0Var9)) {
                        ha0Var9.f();
                    } else if (ha0Var8 != null && ha0Var8.l0 != 0) {
                        ha0Var8.f();
                    }
                }
            }
            z9 = true;
        }
        this.h1.getClass();
    }

    public final void y0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.I0;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        ag6 ag6Var = this.M0;
        if (ag6Var.l == z2 && ag6Var.n == i2 && ag6Var.m == i3) {
            return;
        }
        this.M0 = ag6Var.e(i3, i2, z2);
        B0(false, false);
        jd5 jd5Var = this.w0;
        for (hd5 hd5Var = jd5Var.i; hd5Var != null; hd5Var = hd5Var.m) {
            for (rl2 rl2Var : (rl2[]) hd5Var.o.h0) {
                if (rl2Var != null) {
                    rl2Var.b(z2);
                }
            }
        }
        if (!p0()) {
            t0();
            z0();
            ag6 ag6Var2 = this.M0;
            if (ag6Var2.p) {
                this.M0 = ag6Var2.i(false);
            }
            jd5Var.m(this.b1);
            return;
        }
        int i4 = this.M0.e;
        dx8 dx8Var = this.l0;
        if (i4 != 3) {
            if (i4 == 2) {
                dx8Var.h(2);
            }
        } else {
            xw1 xw1Var = this.s0;
            xw1Var.j0 = true;
            xw1Var.X.c();
            r0();
            dx8Var.h(2);
        }
    }

    public final boolean z(int i, tf5 tf5Var) {
        jd5 jd5Var = this.w0;
        hd5 hd5Var = jd5Var.k;
        if (hd5Var != null && hd5Var.g.a.equals(tf5Var)) {
            re7 re7Var = this.X[i];
            hd5 hd5Var2 = jd5Var.k;
            int i2 = re7Var.d;
            boolean z = (i2 == 2 || i2 == 4) && re7Var.d(hd5Var2) == re7Var.a;
            boolean z2 = re7Var.d == 3 && re7Var.d(hd5Var2) == re7Var.c;
            if (z || z2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0() {
        cg6 cg6VarD;
        long j;
        float f;
        long jI;
        hd5 hd5Var = this.w0.i;
        if (hd5Var == null) {
            return;
        }
        long j2 = hd5Var.e ? hd5Var.a.j() : -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            if (!hd5Var.g()) {
                this.w0.n(hd5Var);
                t(false);
                B();
            }
            P(j2, true);
            if (j2 != this.M0.s) {
                ag6 ag6Var = this.M0;
                this.M0 = x(ag6Var.b, j2, ag6Var.c, j2, true, 5);
            }
        } else {
            xw1 xw1Var = this.s0;
            boolean z = hd5Var != this.w0.j;
            aj8 aj8Var = xw1Var.X;
            ha0 ha0Var = xw1Var.Z;
            if (ha0Var == null || ha0Var.k() || ((z && xw1Var.Z.l0 != 2) || (!xw1Var.Z.m() && (z || xw1Var.Z.j())))) {
                xw1Var.i0 = true;
                if (xw1Var.j0) {
                    aj8Var.c();
                }
            } else {
                z85 z85Var = xw1Var.h0;
                z85Var.getClass();
                long jO = z85Var.o();
                if (!xw1Var.i0) {
                    aj8Var.a(jO);
                    cg6VarD = z85Var.d();
                    if (!cg6VarD.equals(aj8Var.i0)) {
                        aj8Var.b(cg6VarD);
                        xw1Var.Y.l0.c(16, cg6VarD).b();
                    }
                } else if (jO >= aj8Var.o()) {
                    xw1Var.i0 = false;
                    if (xw1Var.j0) {
                        aj8Var.c();
                    }
                    aj8Var.a(jO);
                    cg6VarD = z85Var.d();
                    if (!cg6VarD.equals(aj8Var.i0)) {
                    }
                } else if (aj8Var.Y) {
                    aj8Var.a(aj8Var.o());
                    aj8Var.Y = false;
                }
            }
            long jO2 = xw1Var.o();
            this.b1 = jO2;
            long j3 = jO2 - hd5Var.p;
            long j4 = this.M0.s;
            if (!this.t0.isEmpty() && !this.M0.b.b()) {
                if (this.e1) {
                    this.e1 = false;
                }
                ag6 ag6Var2 = this.M0;
                ag6Var2.a.b(ag6Var2.b.a);
                int iMin = Math.min(this.d1, this.t0.size());
                if (iMin > 0 && this.t0.get(iMin - 1) != null) {
                    df5.b();
                    return;
                } else {
                    if (iMin < this.t0.size() && this.t0.get(iMin) != null) {
                        df5.b();
                        return;
                    }
                    this.d1 = iMin;
                }
            }
            if (this.s0.s()) {
                boolean z2 = !this.N0.d;
                ag6 ag6Var3 = this.M0;
                this.M0 = x(ag6Var3.b, j3, ag6Var3.c, j3, z2, 6);
            } else {
                ag6 ag6Var4 = this.M0;
                ag6Var4.s = j3;
                ag6Var4.t = SystemClock.elapsedRealtime();
            }
        }
        this.M0.q = this.w0.l.d();
        ag6 ag6Var5 = this.M0;
        ag6Var5.r = o(ag6Var5.q);
        ag6 ag6Var6 = this.M0;
        if (ag6Var6.l && ag6Var6.e == 3 && q0(ag6Var6.a, ag6Var6.b)) {
            ag6 ag6Var7 = this.M0;
            float fG = 1.0f;
            if (ag6Var7.o.a == 1.0f) {
                tw1 tw1Var = this.y0;
                long jL = l(ag6Var7.a, ag6Var7.b.a, ag6Var7.s);
                long j5 = this.M0.r;
                if (tw1Var.c != -9223372036854775807L) {
                    long j6 = jL - j5;
                    long j7 = tw1Var.m;
                    if (j7 == -9223372036854775807L) {
                        tw1Var.m = j6;
                        tw1Var.n = 0L;
                    } else {
                        tw1Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                        tw1Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (tw1Var.n * 0.999f));
                    }
                    if (tw1Var.l != -9223372036854775807L) {
                        j = 1000;
                        if (SystemClock.elapsedRealtime() - tw1Var.l < 1000) {
                            fG = tw1Var.k;
                        }
                    } else {
                        j = 1000;
                    }
                    tw1Var.l = SystemClock.elapsedRealtime();
                    long j8 = (tw1Var.n * 3) + tw1Var.m;
                    if (tw1Var.h > j8) {
                        float fL = ao9.L(j);
                        f = 1.0E-7f;
                        long[] jArr = {j8, tw1Var.e, tw1Var.h - (((long) ((tw1Var.k - 1.0f) * fL)) + ((long) ((tw1Var.i - 1.0f) * fL)))};
                        jI = jArr[0];
                        for (int i = 1; i < 3; i++) {
                            long j9 = jArr[i];
                            if (j9 > jI) {
                                jI = j9;
                            }
                        }
                        tw1Var.h = jI;
                    } else {
                        f = 1.0E-7f;
                        jI = ao9.i(jL - ((long) (Math.max(0.0f, tw1Var.k - 1.0f) / 1.0E-7f)), tw1Var.h, j8);
                        tw1Var.h = jI;
                        long j10 = tw1Var.g;
                        if (j10 != -9223372036854775807L && jI > j10) {
                            tw1Var.h = j10;
                            jI = j10;
                        }
                    }
                    long j11 = jL - jI;
                    if (Math.abs(j11) < tw1Var.a) {
                        tw1Var.k = 1.0f;
                    } else {
                        fG = ao9.g((f * j11) + 1.0f, tw1Var.j, tw1Var.i);
                        tw1Var.k = fG;
                    }
                }
                if (this.s0.d().a != fG) {
                    cg6 cg6Var = new cg6(fG, this.M0.o.b);
                    this.l0.g(16);
                    this.s0.b(cg6Var);
                    w(this.M0.o, this.s0.d().a, false, false);
                }
            }
        }
    }
}
