package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class el2 implements nh6 {
    public final yz4 A;
    public final short B;
    public final o80 C;
    public final go0 D;
    public final eq E;
    public final xd5 F;
    public final xd5 G;
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public final fr7 M;
    public w38 N;
    public boolean O;
    public jh6 P;
    public wc5 Q;
    public wc5 R;
    public Object S;
    public Surface T;
    public SurfaceHolder U;
    public boolean V;
    public TextureView W;
    public boolean X;
    public d68 Y;
    public ty Z;
    public final ka9 a;
    public float a0;
    public final cd9 b;
    public float b0;
    public final jh6 c;
    public boolean c0;
    public final ug1 d;
    public lq1 d0;
    public final Context e;
    public final boolean e0;
    public final el2 f;
    public boolean f0;
    public final ha0[] g;
    public final int g0;
    public final ha0[] h;
    public boolean h0;
    public final ty1 i;
    public final q12 i0;
    public final dx8 j;
    public it9 j0;
    public final rk2 k;
    public final short k0;
    public final ol2 l;
    public final short l0;
    public final mu2 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public wc5 n0;
    public final ia9 o;
    public ag6 o0;
    public final ArrayList p;
    public int p0;
    public final boolean q;
    public long q0;
    public final sf5 r;
    public final ku1 s;
    public final Looper t;
    public final wu1 u;
    public final zw8 v;
    public final yk2 w;
    public final zk2 x;
    public final eq2 y;
    public final yz4 z;

    static {
        gc5.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [el2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [el2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int, short] */
    public el2(ik2 ik2Var) throws Throwable {
        el2 el2Var;
        ?? obj = new Object();
        obj.a = new ka9();
        obj.d = new ug1();
        try {
            r55.V("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "]");
            Context context = ik2Var.a;
            obj.e = context.getApplicationContext();
            xg0 xg0Var = ik2Var.h;
            zw8 zw8Var = ik2Var.b;
            xg0Var.getClass();
            obj.s = new ku1(zw8Var);
            obj.g0 = ik2Var.j;
            obj.Z = ik2Var.k;
            obj.X = ik2Var.o;
            obj.c0 = false;
            obj.B = ik2Var.x;
            yk2 yk2Var = new yk2(obj);
            obj.w = yk2Var;
            obj.x = new zk2();
            Handler handler = new Handler(ik2Var.i);
            se7 se7Var = (se7) ik2Var.c.get();
            ha0[] ha0VarArrB = se7Var.b(handler, yk2Var, yk2Var, yk2Var, yk2Var);
            obj.g = ha0VarArrB;
            byte b = 1;
            w02.L(ha0VarArrB.length > 0);
            obj.h = new ha0[ha0VarArrB.length];
            int i = 0;
            while (true) {
                ha0[] ha0VarArr = obj.h;
                if (i >= ha0VarArr.length) {
                    break;
                }
                se7Var.a(obj.g[i]);
                ha0VarArr[i] = null;
                i++;
            }
            ty1 ty1Var = (ty1) ik2Var.e.get();
            obj.i = ty1Var;
            obj.r = (sf5) ik2Var.d.get();
            wu1 wu1Var = (wu1) ik2Var.g.get();
            obj.u = wu1Var;
            obj.q = ik2Var.p;
            it7 it7Var = ik2Var.q;
            obj.k0 = ik2Var.s;
            obj.l0 = ik2Var.t;
            obj.m0 = ik2Var.u;
            obj.M = ik2Var.r;
            obj.O = false;
            Looper looper = ik2Var.i;
            obj.t = looper;
            zw8 zw8Var2 = ik2Var.b;
            obj.v = zw8Var2;
            obj.f = obj;
            obj.m = new mu2(looper, zw8Var2, new rk2(obj, b));
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.N = new v38();
            ha0[] ha0VarArr2 = obj.g;
            cd9 cd9Var = new cd9(new qe7[ha0VarArr2.length], new rl2[ha0VarArr2.length], id9.b, null);
            obj.b = cd9Var;
            obj.o = new ia9();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                boolean z = b;
                int i3 = iArr[i2];
                w02.L(!false);
                sparseBooleanArray.append(i3, z);
                i2++;
                ty1Var = ty1Var;
                b = 1;
            }
            ty1 ty1Var2 = ty1Var;
            ty1Var2.getClass();
            w02.L(!false);
            sparseBooleanArray.append(29, true);
            w02.L(!false);
            wq2 wq2Var = new wq2(sparseBooleanArray);
            obj.c = new jh6(wq2Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i4 = 0; i4 < wq2Var.a.size(); i4++) {
                int iB = wq2Var.b(i4);
                w02.L(!false);
                sparseBooleanArray2.append(iB, true);
            }
            w02.L(!false);
            sparseBooleanArray2.append(4, true);
            w02.L(!false);
            sparseBooleanArray2.append(10, true);
            w02.L(!false);
            obj.P = new jh6(new wq2(sparseBooleanArray2));
            obj.j = zw8Var2.a(looper, null);
            rk2 rk2Var = new rk2(obj, (byte) 2);
            obj.k = rk2Var;
            obj.o0 = ag6.k(cd9Var);
            obj.s.b0(obj, looper);
            wh6 wh6Var = new wh6(ik2Var.E);
            ol2 ol2Var = new ol2(obj.e, obj.g, obj.h, ty1Var2, cd9Var, (pu4) ik2Var.f.get(), wu1Var, obj.H, obj.I, obj.s, it7Var, ik2Var.v, ik2Var.w, obj.O, looper, zw8Var2, rk2Var, wh6Var, obj.x, ik2Var.F);
            dx8 dx8Var = ol2Var.l0;
            obj.l = ol2Var;
            Looper looper2 = ol2Var.n0;
            obj.a0 = 1.0f;
            obj.H = 0;
            wc5 wc5Var = wc5.L;
            obj.Q = wc5Var;
            obj.R = wc5Var;
            obj.n0 = wc5Var;
            obj.p0 = -1;
            obj.d0 = lq1.d;
            obj.e0 = true;
            obj.x(obj.s);
            Handler handler2 = new Handler(looper);
            ku1 ku1Var = obj.s;
            ku1Var.getClass();
            l90 l90Var = wu1Var.c;
            l90Var.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = l90Var.a;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                k90 k90Var = (k90) it.next();
                if (k90Var.b == ku1Var) {
                    k90Var.c = true;
                    copyOnWriteArrayList.remove(k90Var);
                }
            }
            copyOnWriteArrayList.add(new k90(handler2, ku1Var));
            copyOnWriteArraySet.add(obj.w);
            int i5 = Build.VERSION.SDK_INT;
            obj = obj;
            if (i5 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z2 = ik2Var.C;
                    dx8 dx8VarA = zw8Var2.a(ol2Var.n0, null);
                    nn1 nn1Var = new nn1(context2, z2, obj, wh6Var, (byte) 1);
                    obj = obj;
                    dx8VarA.f(nn1Var);
                } catch (Throwable th) {
                    th = th;
                    el2Var = obj;
                    el2Var.d.e();
                    throw th;
                }
            }
            rk2 rk2Var2 = new rk2(obj, (byte) 3);
            o80 o80Var = new o80();
            o80Var.b = zw8Var2.a(looper2, null);
            o80Var.c = zw8Var2.a(looper, null);
            o80Var.e = 0;
            o80Var.f = 0;
            o80Var.d = rk2Var2;
            obj.C = o80Var;
            o80Var.e(new x0((Object) obj, (byte) 27));
            eq2 eq2Var = new eq2(ik2Var.a, looper2, ik2Var.i, obj.w, zw8Var2);
            obj.y = eq2Var;
            eq2Var.F(ik2Var.n);
            int i6 = ik2Var.m ? ik2Var.l : (ik2Var.y == Integer.MAX_VALUE || ik2Var.z == Integer.MAX_VALUE || ik2Var.A == Integer.MAX_VALUE || ik2Var.B == Integer.MAX_VALUE) ? 0 : 1;
            yz4 yz4Var = new yz4(context, looper2, zw8Var2, (byte) 1);
            obj.z = yz4Var;
            boolean z3 = i6 != 0;
            if (yz4Var.b != z3) {
                yz4Var.b = z3;
                yz4Var.a(z3, yz4Var.c);
            }
            yz4 yz4Var2 = new yz4(context, looper2, zw8Var2, (byte) 2);
            obj.A = yz4Var2;
            boolean z4 = i6 == 2;
            if (yz4Var2.b != z4) {
                yz4Var2.b = z4;
                yz4Var2.b(z4, yz4Var2.c);
            }
            obj.i0 = q12.e;
            obj.j0 = it9.d;
            obj.Y = d68.c;
            obj.E = i5 >= 34 ? new eq((el2) obj, context) : null;
            obj.F = new xd5((byte) 22);
            obj.G = new xd5((byte) 22);
            obj.D = new go0((el2) obj, obj.w, obj.v, ik2Var.y, ik2Var.z, ik2Var.A, ik2Var.B);
            dx8Var.c(38, obj.M).b();
            dx8Var.d(obj.Z, 31, 0, 0).b();
            obj.o1(1, 3, obj.Z);
            obj.o1(2, 4, Integer.valueOf(obj.X ? 1 : 0));
            obj.o1(2, 5, 0);
            obj.o1(1, 9, Boolean.valueOf(obj.c0));
            obj.o1(6, 8, obj.x);
            obj.o1(-1, 16, Integer.valueOf(obj.g0));
            obj.d.e();
        } catch (Throwable th2) {
            th = th2;
            el2Var = obj;
        }
    }

    public static long d1(ag6 ag6Var) {
        ka9 ka9Var = new ka9();
        ia9 ia9Var = new ia9();
        ag6Var.a.g(ag6Var.b.a, ia9Var);
        long j = ag6Var.c;
        return j == -9223372036854775807L ? ag6Var.a.m(ia9Var.c, ka9Var, 0L).j : ia9Var.e + j;
    }

    public static ag6 e1(ag6 ag6Var, int i) {
        ag6 ag6VarH = ag6Var.h(i);
        return (i == 1 || i == 4) ? ag6VarH.b(false) : ag6VarH;
    }

    @Override // defpackage.nh6
    public final it9 A() {
        B1();
        return this.j0;
    }

    @Override // defpackage.nh6
    public final void A0() {
        B1();
    }

    public final void A1() {
        int i = i();
        yz4 yz4Var = this.A;
        yz4 yz4Var2 = this.z;
        boolean z = false;
        if (i != 1) {
            if (i == 2 || i == 3) {
                B1();
                boolean z2 = this.o0.p;
                if (s() && !z2) {
                    z = true;
                }
                yz4Var2.c(z);
                yz4Var.c(s());
                return;
            }
            if (i != 4) {
                w57.m();
                return;
            }
        }
        yz4Var2.c(false);
        yz4Var.c(false);
    }

    @Override // defpackage.nh6
    public final void B() {
        n1();
    }

    @Override // defpackage.nh6
    public final boolean B0() {
        B1();
        return this.I;
    }

    public final void B1() {
        this.d.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = ao9.a;
            Locale locale = Locale.US;
            String strO = u06.o("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.e0) {
                qi0.p(strO);
            } else {
                r55.q0("ExoPlayerImpl", strO, this.f0 ? null : new IllegalStateException());
                this.f0 = true;
            }
        }
    }

    @Override // defpackage.nh6
    public final float C() {
        B1();
        return this.a0;
    }

    @Override // defpackage.nh6
    public final bd9 C0() {
        B1();
        return this.i.h();
    }

    @Override // defpackage.nh6
    public final void D() {
        l1(m0(), -9223372036854775807L, false);
    }

    @Override // defpackage.nh6
    public final long D0() {
        B1();
        if (this.o0.a.p()) {
            return this.q0;
        }
        ag6 ag6Var = this.o0;
        if (ag6Var.k.d != ag6Var.b.d) {
            return ao9.Z(ag6Var.a.m(m0(), this.a, 0L).k);
        }
        long j = ag6Var.q;
        if (this.o0.k.b()) {
            ag6 ag6Var2 = this.o0;
            ia9 ia9VarG = ag6Var2.a.g(ag6Var2.k.a, this.o);
            long jD = ia9VarG.d(this.o0.k.b);
            j = jD == Long.MIN_VALUE ? ia9VarG.d : jD;
        }
        ag6 ag6Var3 = this.o0;
        la9 la9Var = ag6Var3.a;
        Object obj = ag6Var3.k.a;
        ia9 ia9Var = this.o;
        la9Var.g(obj, ia9Var);
        return ao9.Z(j + ia9Var.e);
    }

    @Override // defpackage.nh6
    public final ty E() {
        B1();
        return this.Z;
    }

    @Override // defpackage.nh6
    public final void E0(int i) {
        B1();
    }

    @Override // defpackage.nh6
    public final void F(int i, boolean z) {
        B1();
    }

    @Override // defpackage.nh6
    public final void F0() {
        if (v0().p() || m()) {
            B1();
            return;
        }
        if (!f0()) {
            if (T0() && R0()) {
                l1(m0(), -9223372036854775807L, false);
                return;
            } else {
                B1();
                return;
            }
        }
        int iB1 = b1();
        if (iB1 == -1) {
            B1();
        } else if (iB1 == m0()) {
            l1(m0(), -9223372036854775807L, true);
        } else {
            l1(iB1, -9223372036854775807L, false);
        }
    }

    @Override // defpackage.nh6
    public final q12 G() {
        B1();
        return this.i0;
    }

    @Override // defpackage.nh6
    public final void G0() {
        B1();
        long jK0 = K0() + this.l0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jK0 = Math.min(jK0, duration);
        }
        m1(Math.max(jK0, 0L));
    }

    @Override // defpackage.nh6
    public final void H() {
        B1();
    }

    @Override // defpackage.nh6
    public final void H0() {
        B1();
        long jK0 = K0() + (-this.k0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jK0 = Math.min(jK0, duration);
        }
        m1(Math.max(jK0, 0L));
    }

    @Override // defpackage.nh6
    public final void I(int i, int i2) {
        B1();
    }

    @Override // defpackage.nh6
    public final wc5 I0() {
        B1();
        return this.Q;
    }

    @Override // defpackage.nh6
    public final boolean J() {
        int iK;
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            iK = -1;
        } else {
            int iM0 = m0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            iK = la9VarV0.k(iM0, i, this.I);
        }
        return iK != -1;
    }

    @Override // defpackage.nh6
    public final void J0(List list) {
        B1();
        ArrayList arrayListX0 = X0(list);
        B1();
        p1(arrayListX0, -1, -9223372036854775807L, true);
    }

    @Override // defpackage.nh6
    public final void K(int i) {
        B1();
    }

    @Override // defpackage.nh6
    public final long K0() {
        B1();
        return ao9.Z(Z0(this.o0));
    }

    @Override // defpackage.nh6
    public final int L() {
        B1();
        if (m()) {
            return this.o0.b.c;
        }
        return -1;
    }

    @Override // defpackage.nh6
    public final long L0() {
        B1();
        return this.k0;
    }

    @Override // defpackage.nh6
    public final void M(int i, int i2, List list) {
        B1();
        w02.A(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int iMin = Math.min(i2, size);
        if (iMin - i == list.size()) {
            for (int i3 = i; i3 < iMin; i3++) {
                if (((al2) arrayList.get(i3)).b.k.a((fc5) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.l0.d(list, 27, i, iMin).b();
            for (int i4 = i; i4 < iMin; i4++) {
                al2 al2Var = (al2) arrayList.get(i4);
                la9 la9Var = al2Var.c;
                fc5 fc5Var = (fc5) list.get(i4 - i);
                al2Var.c = la9Var instanceof ma9 ? new ma9(((ma9) la9Var).e, fc5Var) : new ma9(la9Var, fc5Var);
            }
            z1(this.o0.j(W0()), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList arrayListX0 = X0(list);
        if (!this.o0.a.p()) {
            ag6 ag6VarJ1 = j1(U0(this.o0, iMin, arrayListX0), i, iMin);
            z1(ag6VarJ1, 0, !ag6VarJ1.b.a.equals(this.o0.b.a), 4, Z0(ag6VarJ1), -1, false);
        } else {
            boolean z = this.p0 == -1;
            B1();
            p1(arrayListX0, -1, -9223372036854775807L, z);
        }
    }

    @Override // defpackage.nh6
    public final fc5 M0(int i) {
        return v0().m(i, this.a, 0L).b;
    }

    @Override // defpackage.nh6
    public final void N(bd9 bd9Var) {
        B1();
        ty1 ty1Var = this.i;
        ty1Var.getClass();
        bd9 bd9VarC0 = C0();
        if (!bd9Var.equals(ty1Var.h())) {
            ty1Var.o(bd9Var);
        }
        if (bd9VarC0.equals(bd9Var)) {
            return;
        }
        this.m.g(19, new uk2(bd9Var, (byte) 0));
    }

    @Override // defpackage.nh6
    public final boolean N0() {
        return true;
    }

    @Override // defpackage.nh6
    public final void O(int i) {
        Q(i, i + 1);
    }

    @Override // defpackage.nh6
    public final int O0() {
        return v0().o();
    }

    @Override // defpackage.nh6
    public final void P(long j) {
        m1(j);
    }

    @Override // defpackage.nh6
    public final boolean P0() {
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).f;
    }

    @Override // defpackage.nh6
    public final void Q(int i, int i2) {
        B1();
        w02.A(i >= 0 && i2 >= i);
        int size = this.p.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        ag6 ag6VarJ1 = j1(this.o0, i, iMin);
        z1(ag6VarJ1, 0, !ag6VarJ1.b.a.equals(this.o0.b.a), 4, Z0(ag6VarJ1), -1, false);
    }

    @Override // defpackage.nh6
    public final boolean Q0(int i) {
        B1();
        return this.P.a(i);
    }

    @Override // defpackage.nh6
    public final void R(SurfaceHolder surfaceHolder) {
        B1();
        if (surfaceHolder == null) {
            B1();
            k1();
            u1(null);
            h1(0, 0);
            return;
        }
        k1();
        this.V = true;
        this.U = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            u1(null);
            h1(0, 0);
        } else {
            u1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            h1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // defpackage.nh6
    public final boolean R0() {
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).g;
    }

    @Override // defpackage.nh6
    public final void S() {
        if (v0().p() || m()) {
            B1();
            return;
        }
        boolean zJ = J();
        if (T0() && !P0()) {
            if (zJ) {
                n1();
                return;
            } else {
                B1();
                return;
            }
        }
        if (zJ) {
            long jK0 = K0();
            B1();
            if (jK0 <= this.m0) {
                n1();
                return;
            }
        }
        m1(0L);
    }

    @Override // defpackage.nh6
    public final Looper S0() {
        return this.t;
    }

    @Override // defpackage.nh6
    public final void T(List list, int i, long j) {
        B1();
        ArrayList arrayListX0 = X0(list);
        B1();
        p1(arrayListX0, i, j, false);
    }

    @Override // defpackage.nh6
    public final boolean T0() {
        la9 la9VarV0 = v0();
        return !la9VarV0.p() && la9VarV0.m(m0(), this.a, 0L).a();
    }

    @Override // defpackage.nh6
    public final vf6 U() {
        B1();
        return this.o0.f;
    }

    public final ag6 U0(ag6 ag6Var, int i, ArrayList arrayList) {
        la9 la9Var = ag6Var.a;
        this.J++;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gg5 gg5Var = new gg5((ga0) arrayList.get(i2), this.q);
            arrayList2.add(gg5Var);
            this.p.add(i2 + i, new al2(gg5Var.b, gg5Var.a));
        }
        this.N = this.N.g(i, arrayList2.size());
        rm6 rm6VarW0 = W0();
        ag6 ag6VarF1 = f1(ag6Var, rm6VarW0, c1(la9Var, rm6VarW0, a1(ag6Var), Y0(ag6Var)));
        this.l.l0.d(new jl2(arrayList2, this.N, -1, -9223372036854775807L), 18, i, 0).b();
        return ag6VarF1;
    }

    @Override // defpackage.nh6
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final wc5 V0() {
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            return this.n0;
        }
        fc5 fc5Var = la9VarV0.m(m0(), this.a, 0L).b;
        vc5 vc5VarA = this.n0.a();
        wc5 wc5Var = fc5Var.d;
        if (wc5Var != null) {
            fm3 fm3Var = wc5Var.K;
            byte[] bArr = wc5Var.k;
            CharSequence charSequence = wc5Var.a;
            if (charSequence != null) {
                vc5VarA.a = charSequence;
            }
            CharSequence charSequence2 = wc5Var.b;
            if (charSequence2 != null) {
                vc5VarA.b = charSequence2;
            }
            CharSequence charSequence3 = wc5Var.c;
            if (charSequence3 != null) {
                vc5VarA.c = charSequence3;
            }
            CharSequence charSequence4 = wc5Var.d;
            if (charSequence4 != null) {
                vc5VarA.d = charSequence4;
            }
            CharSequence charSequence5 = wc5Var.e;
            if (charSequence5 != null) {
                vc5VarA.e = charSequence5;
            }
            CharSequence charSequence6 = wc5Var.f;
            if (charSequence6 != null) {
                vc5VarA.f = charSequence6;
            }
            CharSequence charSequence7 = wc5Var.g;
            if (charSequence7 != null) {
                vc5VarA.g = charSequence7;
            }
            Long l = wc5Var.h;
            if (l != null) {
                vc5VarA.c(l);
            }
            l67 l67Var = wc5Var.i;
            if (l67Var != null) {
                vc5VarA.i = l67Var;
            }
            l67 l67Var2 = wc5Var.j;
            if (l67Var2 != null) {
                vc5VarA.j = l67Var2;
            }
            Uri uri = wc5Var.n;
            if (uri != null || bArr != null) {
                vc5VarA.n = uri;
                vc5VarA.b(bArr, wc5Var.m);
                vc5VarA.l = wc5Var.l;
            }
            Integer num = wc5Var.o;
            if (num != null) {
                vc5VarA.o = num;
            }
            Integer num2 = wc5Var.p;
            if (num2 != null) {
                vc5VarA.p = num2;
            }
            Integer num3 = wc5Var.q;
            if (num3 != null) {
                vc5VarA.q = num3;
            }
            Boolean bool = wc5Var.r;
            if (bool != null) {
                vc5VarA.r = bool;
            }
            Boolean bool2 = wc5Var.s;
            if (bool2 != null) {
                vc5VarA.s = bool2;
            }
            Integer num4 = wc5Var.t;
            if (num4 != null) {
                vc5VarA.t = num4;
            }
            Integer num5 = wc5Var.u;
            if (num5 != null) {
                vc5VarA.t = num5;
            }
            Integer num6 = wc5Var.v;
            if (num6 != null) {
                vc5VarA.u = num6;
            }
            Integer num7 = wc5Var.w;
            if (num7 != null) {
                vc5VarA.v = num7;
            }
            Integer num8 = wc5Var.x;
            if (num8 != null) {
                vc5VarA.w = num8;
            }
            Integer num9 = wc5Var.y;
            if (num9 != null) {
                vc5VarA.x = num9;
            }
            Integer num10 = wc5Var.z;
            if (num10 != null) {
                vc5VarA.y = num10;
            }
            CharSequence charSequence8 = wc5Var.A;
            if (charSequence8 != null) {
                vc5VarA.z = charSequence8;
            }
            CharSequence charSequence9 = wc5Var.B;
            if (charSequence9 != null) {
                vc5VarA.A = charSequence9;
            }
            CharSequence charSequence10 = wc5Var.C;
            if (charSequence10 != null) {
                vc5VarA.B = charSequence10;
            }
            Integer num11 = wc5Var.D;
            if (num11 != null) {
                vc5VarA.C = num11;
            }
            Integer num12 = wc5Var.E;
            if (num12 != null) {
                vc5VarA.D = num12;
            }
            CharSequence charSequence11 = wc5Var.F;
            if (charSequence11 != null) {
                vc5VarA.E = charSequence11;
            }
            CharSequence charSequence12 = wc5Var.G;
            if (charSequence12 != null) {
                vc5VarA.F = charSequence12;
            }
            CharSequence charSequence13 = wc5Var.H;
            if (charSequence13 != null) {
                vc5VarA.G = charSequence13;
            }
            Integer num13 = wc5Var.I;
            if (num13 != null) {
                vc5VarA.H = num13;
            }
            Bundle bundle = wc5Var.J;
            if (bundle != null) {
                vc5VarA.I = bundle;
            }
            if (!fm3Var.isEmpty()) {
                vc5VarA.J = fm3.k(fm3Var);
            }
        }
        return new wc5(vc5VarA);
    }

    @Override // defpackage.nh6
    public final void W(int i) {
        l1(i, -9223372036854775807L, false);
    }

    public final rm6 W0() {
        return new rm6(this.p, this.N);
    }

    @Override // defpackage.nh6
    public final long X() {
        B1();
        return this.l0;
    }

    public final ArrayList X0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.c((fc5) list.get(i)));
        }
        return arrayList;
    }

    @Override // defpackage.nh6
    public final long Y() {
        B1();
        return Y0(this.o0);
    }

    public final long Y0(ag6 ag6Var) {
        tf5 tf5Var = ag6Var.b;
        long j = ag6Var.c;
        la9 la9Var = ag6Var.a;
        if (!tf5Var.b()) {
            return ao9.Z(Z0(ag6Var));
        }
        Object obj = ag6Var.b.a;
        ia9 ia9Var = this.o;
        la9Var.g(obj, ia9Var);
        if (j == -9223372036854775807L) {
            return ao9.Z(la9Var.m(a1(ag6Var), this.a, 0L).j);
        }
        return ao9.Z(j) + ao9.Z(ia9Var.e);
    }

    @Override // defpackage.nh6
    public final void Z(int i, List list) {
        B1();
        ArrayList arrayListX0 = X0(list);
        B1();
        w02.A(i >= 0);
        int iMin = Math.min(i, this.p.size());
        if (!this.o0.a.p()) {
            z1(U0(this.o0, iMin, arrayListX0), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.p0 == -1;
        B1();
        p1(arrayListX0, -1, -9223372036854775807L, z);
    }

    public final long Z0(ag6 ag6Var) {
        if (ag6Var.a.p()) {
            return ao9.L(this.q0);
        }
        long jL = ag6Var.p ? ag6Var.l() : ag6Var.s;
        if (ag6Var.b.b()) {
            return jL;
        }
        la9 la9Var = ag6Var.a;
        Object obj = ag6Var.b.a;
        ia9 ia9Var = this.o;
        la9Var.g(obj, ia9Var);
        return jL + ia9Var.e;
    }

    @Override // defpackage.nh6
    public final fc5 a() {
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            return null;
        }
        return la9VarV0.m(m0(), this.a, 0L).b;
    }

    @Override // defpackage.nh6
    public final void a0() {
        B1();
        if (this.a0 == 0.0f) {
            float f = this.b0;
            if (f != 0.0f) {
                f(f);
            }
        }
    }

    public final int a1(ag6 ag6Var) {
        return ag6Var.a.p() ? this.p0 : ag6Var.a.g(ag6Var.b.a, this.o).c;
    }

    @Override // defpackage.nh6
    public final void b(cg6 cg6Var) {
        B1();
        if (cg6Var == null) {
            cg6Var = cg6.d;
        }
        if (this.o0.o.equals(cg6Var)) {
            return;
        }
        ag6 ag6VarG = this.o0.g(cg6Var);
        this.J++;
        this.l.l0.c(4, cg6Var).b();
        z1(ag6VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.nh6
    public final long b0() {
        B1();
        if (!m()) {
            return D0();
        }
        ag6 ag6Var = this.o0;
        return ag6Var.k.equals(ag6Var.b) ? ao9.Z(this.o0.q) : getDuration();
    }

    public final int b1() {
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            return -1;
        }
        int iM0 = m0();
        B1();
        int i = this.H;
        if (i == 1) {
            i = 0;
        }
        B1();
        return la9VarV0.e(iM0, i, this.I);
    }

    @Override // defpackage.nh6
    public final void c() {
        B1();
        ag6 ag6Var = this.o0;
        if (ag6Var.e != 1) {
            return;
        }
        ag6 ag6VarF = ag6Var.f(null);
        ag6 ag6VarE1 = e1(ag6VarF, ag6VarF.a.p() ? 4 : 2);
        this.J++;
        this.l.l0.a(29).b();
        z1(ag6VarE1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.nh6
    public final void c0() {
        int iB1 = b1();
        if (iB1 == -1) {
            B1();
        } else if (iB1 == m0()) {
            l1(m0(), -9223372036854775807L, true);
        } else {
            l1(iB1, -9223372036854775807L, false);
        }
    }

    public final Pair c1(la9 la9Var, rm6 rm6Var, int i, long j) {
        if (la9Var.p() || rm6Var.p()) {
            boolean z = !la9Var.p() && rm6Var.p();
            return g1(rm6Var, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair pairI = la9Var.i(this.a, this.o, i, ao9.L(j));
        Object obj = pairI.first;
        if (rm6Var.b(obj) != -1) {
            return pairI;
        }
        int iS = ol2.S(this.a, this.o, this.H, this.I, obj, la9Var, rm6Var);
        if (iS == -1) {
            return g1(rm6Var, -1, -9223372036854775807L);
        }
        ka9 ka9Var = this.a;
        rm6Var.m(iS, ka9Var, 0L);
        return g1(rm6Var, iS, ao9.Z(ka9Var.j));
    }

    @Override // defpackage.nh6
    public final cg6 d() {
        B1();
        return this.o0.o;
    }

    @Override // defpackage.nh6
    public final void d0(int i) {
        B1();
    }

    @Override // defpackage.nh6
    public final void e() {
        V(false);
    }

    @Override // defpackage.nh6
    public final id9 e0() {
        B1();
        return (id9) this.o0.i.i0;
    }

    @Override // defpackage.nh6
    public final void f(float f) {
        B1();
        float fG = ao9.g(f, 0.0f, 1.0f);
        float f2 = this.a0;
        if (f2 == fG) {
            return;
        }
        if (fG != 0.0f) {
            f2 = fG;
        }
        this.b0 = f2;
        this.a0 = fG;
        this.l.l0.c(32, Float.valueOf(fG)).b();
        this.m.g(22, new qk2(fG, (byte) 0));
    }

    @Override // defpackage.nh6
    public final boolean f0() {
        return b1() != -1;
    }

    public final ag6 f1(ag6 ag6Var, la9 la9Var, Pair pair) {
        List list;
        w02.A(la9Var.p() || pair != null);
        la9 la9Var2 = ag6Var.a;
        long jY0 = Y0(ag6Var);
        ag6 ag6VarJ = ag6Var.j(la9Var);
        if (la9Var.p()) {
            tf5 tf5Var = ag6.u;
            long jL = ao9.L(this.q0);
            tc9 tc9Var = tc9.d;
            cd9 cd9Var = this.b;
            xt2 xt2Var = fm3.Y;
            ag6 ag6VarC = ag6VarJ.d(tf5Var, jL, jL, jL, 0L, tc9Var, cd9Var, jd7.i0).c(tf5Var);
            ag6VarC.q = ag6VarC.s;
            return ag6VarC;
        }
        Object obj = ag6VarJ.b.a;
        String str = ao9.a;
        boolean zEquals = obj.equals(pair.first);
        tf5 tf5Var2 = !zEquals ? new tf5(pair.first) : ag6VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jL2 = ao9.L(jY0);
        if (!la9Var2.p()) {
            jL2 -= la9Var2.g(obj, this.o).e;
            if (zEquals && jL2 - jLongValue == 1 && jL2 == la9Var2.g(obj, this.o).d) {
                jL2--;
            }
        }
        if (!zEquals || jLongValue < jL2) {
            tf5 tf5Var3 = tf5Var2;
            w02.L(!tf5Var3.b());
            tc9 tc9Var2 = !zEquals ? tc9.d : ag6VarJ.h;
            cd9 cd9Var2 = !zEquals ? this.b : ag6VarJ.i;
            if (zEquals) {
                list = ag6VarJ.j;
            } else {
                xt2 xt2Var2 = fm3.Y;
                list = jd7.i0;
            }
            ag6 ag6VarC2 = ag6VarJ.d(tf5Var3, jLongValue, jLongValue, jLongValue, 0L, tc9Var2, cd9Var2, list).c(tf5Var3);
            ag6VarC2.q = jLongValue;
            return ag6VarC2;
        }
        if (jLongValue != jL2) {
            tf5 tf5Var4 = tf5Var2;
            w02.L(!tf5Var4.b());
            long jMax = Math.max(0L, ag6VarJ.r - (jLongValue - jL2));
            long j = ag6VarJ.q;
            if (ag6VarJ.k.equals(ag6VarJ.b)) {
                j = jLongValue + jMax;
            }
            ag6 ag6VarD = ag6VarJ.d(tf5Var4, jLongValue, jLongValue, jLongValue, jMax, ag6VarJ.h, ag6VarJ.i, ag6VarJ.j);
            ag6VarD.q = j;
            return ag6VarD;
        }
        int iB = la9Var.b(ag6VarJ.k.a);
        if (iB != -1 && la9Var.f(iB, this.o, false).c == la9Var.g(tf5Var2.a, this.o).c) {
            return ag6VarJ;
        }
        la9Var.g(tf5Var2.a, this.o);
        boolean zB = tf5Var2.b();
        ia9 ia9Var = this.o;
        long jA = zB ? ia9Var.a(tf5Var2.b, tf5Var2.c) : ia9Var.d;
        tf5 tf5Var5 = tf5Var2;
        ag6 ag6VarC3 = ag6VarJ.d(tf5Var5, ag6VarJ.s, ag6VarJ.s, ag6VarJ.d, jA - ag6VarJ.s, ag6VarJ.h, ag6VarJ.i, ag6VarJ.j).c(tf5Var5);
        ag6VarC3.q = jA;
        return ag6VarC3;
    }

    @Override // defpackage.nh6
    public final void g(float f) {
        b(new cg6(f, d().b));
    }

    @Override // defpackage.nh6
    public final wc5 g0() {
        B1();
        return this.R;
    }

    public final Pair g1(la9 la9Var, int i, long j) {
        if (la9Var.p()) {
            this.p0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.q0 = j;
            return null;
        }
        if (i == -1 || i >= la9Var.o()) {
            i = la9Var.a(this.I);
            j = ao9.Z(la9Var.m(i, this.a, 0L).j);
        }
        return la9Var.i(this.a, this.o, i, ao9.L(j));
    }

    @Override // defpackage.nh6
    public final long getDuration() {
        B1();
        if (!m()) {
            return y();
        }
        ag6 ag6Var = this.o0;
        tf5 tf5Var = ag6Var.b;
        la9 la9Var = ag6Var.a;
        Object obj = tf5Var.a;
        ia9 ia9Var = this.o;
        la9Var.g(obj, ia9Var);
        return ao9.Z(ia9Var.a(tf5Var.b, tf5Var.c));
    }

    @Override // defpackage.nh6
    public final boolean h() {
        B1();
        return this.o0.g;
    }

    @Override // defpackage.nh6
    public final boolean h0() {
        return i() == 3 && s() && t0() == 0;
    }

    public final void h1(int i, int i2) {
        d68 d68Var = this.Y;
        if (i == d68Var.a && i2 == d68Var.b) {
            return;
        }
        this.Y = new d68(i, i2);
        this.m.g(24, new sk2(i, i2, (byte) 0));
        o1(2, 14, new d68(i, i2));
    }

    @Override // defpackage.nh6
    public final int i() {
        B1();
        return this.o0.e;
    }

    @Override // defpackage.nh6
    public final lq1 i0() {
        B1();
        return this.d0;
    }

    public final void i1() {
        boolean zC;
        Context context;
        r55.V("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "] [" + gc5.b() + "]");
        B1();
        this.y.F(false);
        this.z.c(false);
        this.A.c(false);
        eq eqVar = this.E;
        if (eqVar != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) eqVar.Y).get()) != null) {
            context.unregisterDeviceIdChangeListener((cl2) eqVar.Z);
        }
        go0 go0Var = this.D;
        ((dx8) go0Var.g).a.removeCallbacksAndMessages(null);
        ((el2) go0Var.b).p0((rh6) go0Var.c);
        ol2 ol2Var = this.l;
        if (ol2Var.O0 || !ol2Var.n0.getThread().isAlive()) {
            zC = true;
        } else {
            ol2Var.O0 = true;
            ug1 ug1Var = new ug1(ol2Var.u0);
            ol2Var.l0.c(7, ug1Var).b();
            zC = ug1Var.c(ol2Var.z0);
        }
        byte b = 15;
        if (!zC) {
            this.m.g(10, new ju1(b));
        }
        this.m.e();
        this.j.a.removeCallbacksAndMessages(null);
        wu1 wu1Var = this.u;
        ku1 ku1Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = wu1Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            k90 k90Var = (k90) it.next();
            if (k90Var.b == ku1Var) {
                k90Var.c = true;
                copyOnWriteArrayList.remove(k90Var);
            }
        }
        ag6 ag6VarA = this.o0;
        if (ag6VarA.p) {
            ag6VarA = ag6VarA.a();
            this.o0 = ag6VarA;
        }
        ag6 ag6VarE1 = e1(ag6VarA, 1);
        this.o0 = ag6VarE1;
        ag6 ag6VarC = ag6VarE1.c(ag6VarE1.b);
        this.o0 = ag6VarC;
        ag6VarC.q = ag6VarC.s;
        this.o0.r = 0L;
        ku1 ku1Var2 = this.s;
        dx8 dx8Var = ku1Var2.l0;
        dx8Var.getClass();
        dx8Var.f(new x0(ku1Var2, b));
        k1();
        Surface surface = this.T;
        if (surface != null) {
            surface.release();
            this.T = null;
        }
        this.d0 = lq1.d;
        this.h0 = true;
    }

    @Override // defpackage.nh6
    public final void j() {
        V(true);
    }

    @Override // defpackage.nh6
    public final void j0(ty tyVar, boolean z) {
        B1();
        if (this.h0) {
            return;
        }
        boolean zEquals = Objects.equals(this.Z, tyVar);
        byte b = 0;
        mu2 mu2Var = this.m;
        if (!zEquals) {
            this.Z = tyVar;
            o1(1, 3, tyVar);
            mu2Var.d(20, new tk2(tyVar, b));
        }
        this.l.l0.d(this.Z, 31, z ? 1 : 0, 0).b();
        mu2Var.b();
    }

    public final ag6 j1(ag6 ag6Var, int i, int i2) {
        int iA1 = a1(ag6Var);
        long jY0 = Y0(ag6Var);
        la9 la9Var = ag6Var.a;
        this.J++;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.p.remove(i3);
        }
        this.N = this.N.a(i, i2);
        rm6 rm6VarW0 = W0();
        ag6 ag6VarF1 = f1(ag6Var, rm6VarW0, c1(la9Var, rm6VarW0, iA1, jY0));
        int i4 = ag6VarF1.e;
        if (i4 != 1 && i4 != 4 && iA1 >= i && iA1 < i2) {
            if (ol2.S(this.a, this.o, this.H, this.I, ag6Var.b.a, la9Var, rm6VarW0) == -1) {
                ag6VarF1 = e1(ag6VarF1, 4);
            }
        }
        this.l.l0.d(this.N, 20, i, i2).b();
        return ag6VarF1;
    }

    @Override // defpackage.nh6
    public final int k() {
        B1();
        return this.H;
    }

    @Override // defpackage.nh6
    public final void k0(wc5 wc5Var) {
        B1();
        wc5Var.getClass();
        if (wc5Var.equals(this.R)) {
            return;
        }
        this.R = wc5Var;
        this.m.g(15, new rk2(this, (byte) 0));
    }

    public final void k1() {
        TextureView textureView = this.W;
        yk2 yk2Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != yk2Var) {
                r55.p0("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.W.setSurfaceTextureListener(null);
            }
            this.W = null;
        }
        SurfaceHolder surfaceHolder = this.U;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(yk2Var);
            this.U = null;
        }
    }

    @Override // defpackage.nh6
    public final int l() {
        B1();
        return 0;
    }

    @Override // defpackage.nh6
    public final int l0() {
        B1();
        if (m()) {
            return this.o0.b.b;
        }
        return -1;
    }

    public final void l1(int i, long j, boolean z) {
        B1();
        if (i == -1) {
            return;
        }
        w02.A(i >= 0);
        la9 la9Var = this.o0.a;
        if (la9Var.p() || i < la9Var.o()) {
            ku1 ku1Var = this.s;
            if (!ku1Var.m0) {
                ye yeVarV = ku1Var.V();
                ku1Var.m0 = true;
                ku1Var.a0(yeVarV, -1, new k91((byte) 23));
            }
            this.J++;
            if (m()) {
                r55.p0("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ll2 ll2Var = new ll2(this.o0);
                ll2Var.a(1);
                el2 el2Var = this.k.Y;
                el2Var.j.f(new fb((Object) el2Var, (Object) ll2Var, (byte) 28));
                return;
            }
            ag6 ag6VarH = this.o0;
            int i2 = ag6VarH.e;
            if (i2 == 3 || (i2 == 4 && !la9Var.p())) {
                ag6VarH = this.o0.h(2);
            }
            int iM0 = m0();
            ag6 ag6VarF1 = f1(ag6VarH, la9Var, g1(la9Var, i, j));
            this.l.l0.c(3, new nl2(la9Var, i, ao9.L(j))).b();
            z1(ag6VarF1, 0, true, 1, Z0(ag6VarF1), iM0, z);
        }
    }

    @Override // defpackage.nh6
    public final boolean m() {
        B1();
        return this.o0.b.b();
    }

    @Override // defpackage.nh6
    public final int m0() {
        B1();
        int iA1 = a1(this.o0);
        if (iA1 == -1) {
            return 0;
        }
        return iA1;
    }

    public final void m1(long j) {
        l1(m0(), j, false);
    }

    @Override // defpackage.nh6
    public final long n() {
        la9 la9VarV0 = v0();
        if (!la9VarV0.p()) {
            int iM0 = m0();
            ka9 ka9Var = this.a;
            if (la9VarV0.m(iM0, ka9Var, 0L).d != -9223372036854775807L) {
                long j = ka9Var.e;
                return ((j == -9223372036854775807L ? System.currentTimeMillis() : j + SystemClock.elapsedRealtime()) - ka9Var.d) - Y();
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.nh6
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.l0.b(11, i, 0).b();
            fu1 fu1Var = new fu1(i, (byte) 1);
            mu2 mu2Var = this.m;
            mu2Var.d(8, fu1Var);
            x1();
            mu2Var.b();
        }
    }

    public final void n1() {
        int iK;
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            iK = -1;
        } else {
            int iM0 = m0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            iK = la9VarV0.k(iM0, i, this.I);
        }
        if (iK == -1) {
            B1();
        } else if (iK == m0()) {
            l1(m0(), -9223372036854775807L, true);
        } else {
            l1(iK, -9223372036854775807L, false);
        }
    }

    @Override // defpackage.nh6
    public final long o() {
        B1();
        return ao9.Z(this.o0.r);
    }

    @Override // defpackage.nh6
    public final void o0(boolean z) {
        B1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1(int i, int i2, Object obj) {
        ol2 ol2Var;
        ha0[] ha0VarArr = this.g;
        int length = ha0VarArr.length;
        int i3 = 0;
        while (true) {
            ol2Var = this.l;
            if (i3 >= length) {
                break;
            }
            ha0 ha0Var = ha0VarArr[i3];
            if (i == -1 || ha0Var.Y == i) {
                int iA1 = a1(this.o0);
                la9 la9Var = this.o0.a;
                if (iA1 == -1) {
                    iA1 = 0;
                }
                ni6 ni6Var = new ni6(ol2Var, ha0Var, la9Var, iA1, ol2Var.n0);
                w02.L(!ni6Var.f);
                ni6Var.c = i2;
                w02.L(!ni6Var.f);
                ni6Var.d = obj;
                ni6Var.b();
            }
            i3++;
        }
        for (ha0 ha0Var2 : this.h) {
            if (ha0Var2 != null && (i == -1 || ha0Var2.Y == i)) {
                int iA12 = a1(this.o0);
                la9 la9Var2 = this.o0.a;
                if (iA12 == -1) {
                    iA12 = 0;
                }
                ni6 ni6Var2 = new ni6(ol2Var, ha0Var2, la9Var2, iA12, ol2Var.n0);
                w02.L(!ni6Var2.f);
                ni6Var2.c = i2;
                w02.L(!ni6Var2.f);
                ni6Var2.d = obj;
                ni6Var2.b();
            }
        }
    }

    @Override // defpackage.nh6
    public final void p(int i, long j) {
        l1(i, j, false);
    }

    @Override // defpackage.nh6
    public final void p0(lh6 lh6Var) {
        B1();
        lh6Var.getClass();
        this.m.f(lh6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1(List list, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        int iA = i;
        int iA1 = a1(this.o0);
        long jK0 = K0();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            gg5 gg5Var = new gg5((ga0) list.get(i4), this.q);
            arrayList2.add(gg5Var);
            arrayList.add(i4, new al2(gg5Var.b, gg5Var.a));
        }
        this.N = this.N.b(arrayList2.size(), iA);
        rm6 rm6VarW0 = W0();
        int i5 = rm6VarW0.g;
        if (!rm6VarW0.p() && iA >= i5) {
            throw new ri3();
        }
        if (z) {
            iA = rm6VarW0.a(this.I);
            j2 = -9223372036854775807L;
        } else {
            if (iA == -1) {
                i2 = iA1;
                j2 = jK0;
                ag6 ag6VarF1 = f1(this.o0, rm6VarW0, g1(rm6VarW0, i2, j2));
                i3 = ag6VarF1.e;
                if (i3 != 1) {
                    i3 = 1;
                } else if (!rm6VarW0.p()) {
                    if (i2 != -1) {
                        i3 = i2 >= i5 ? 4 : 2;
                    }
                }
                ag6 ag6VarE1 = e1(ag6VarF1, i3);
                this.l.l0.c(17, new jl2(arrayList2, this.N, i2, ao9.L(j2))).b();
                z1(ag6VarE1, 0, this.o0.b.a.equals(ag6VarE1.b.a) && !this.o0.a.p(), 4, Z0(ag6VarE1), -1, false);
            }
            j2 = j;
        }
        i2 = iA;
        ag6 ag6VarF12 = f1(this.o0, rm6VarW0, g1(rm6VarW0, i2, j2));
        i3 = ag6VarF12.e;
        if (i3 != 1) {
        }
        ag6 ag6VarE12 = e1(ag6VarF12, i3);
        this.l.l0.c(17, new jl2(arrayList2, this.N, i2, ao9.L(j2))).b();
        z1(ag6VarE12, 0, this.o0.b.a.equals(ag6VarE12.b.a) && !this.o0.a.p(), 4, Z0(ag6VarE12), -1, false);
    }

    @Override // defpackage.nh6
    public final jh6 q() {
        B1();
        return this.P;
    }

    @Override // defpackage.nh6
    public final void q0(fc5 fc5Var) {
        J0(fm3.n(fc5Var));
    }

    public final void q1(boolean z) {
        B1();
        if (this.O == z) {
            return;
        }
        this.O = z;
        this.l.l0.b(23, z ? 1 : 0, 0).b();
    }

    @Override // defpackage.nh6
    public final void r(fc5 fc5Var, long j) {
        T(fm3.n(fc5Var), 0, j);
    }

    @Override // defpackage.nh6
    public final void r0(int i, int i2) {
        if (i != i2) {
            s0(i, i + 1, i2);
        }
    }

    public final void r1(t47 t47Var) {
        B1();
        w02.A(t47Var.a.length == this.p.size());
        this.N = t47Var;
        rm6 rm6VarW0 = W0();
        ag6 ag6VarF1 = f1(this.o0, rm6VarW0, g1(rm6VarW0, m0(), K0()));
        this.J++;
        this.l.l0.c(21, t47Var).b();
        z1(ag6VarF1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.nh6
    public final boolean s() {
        B1();
        return this.o0.l;
    }

    @Override // defpackage.nh6
    public final void s0(int i, int i2, int i3) {
        B1();
        w02.A(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int iMin = Math.min(i2, size);
        int iMin2 = Math.min(i3, size - (iMin - i));
        if (i >= size || i == iMin || i == iMin2) {
            return;
        }
        la9 la9VarV0 = v0();
        this.J++;
        ao9.K(arrayList, i, iMin, iMin2);
        this.N = this.N.h(i, iMin, iMin2);
        rm6 rm6VarW0 = W0();
        ag6 ag6Var = this.o0;
        ag6 ag6VarF1 = f1(ag6Var, rm6VarW0, c1(la9VarV0, rm6VarW0, a1(ag6Var), Y0(this.o0)));
        w38 w38Var = this.N;
        ol2 ol2Var = this.l;
        ol2Var.getClass();
        ol2Var.l0.c(19, new kl2(i, iMin, iMin2, w38Var)).b();
        z1(ag6VarF1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void s1(boolean z) {
        B1();
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        o1(1, 9, Boolean.valueOf(z));
        this.m.g(23, new pk2((byte) 0, z));
    }

    @Override // defpackage.nh6
    public final void stop() {
        B1();
        w1(null);
        xt2 xt2Var = fm3.Y;
        this.d0 = new lq1(jd7.i0, this.o0.s);
    }

    @Override // defpackage.nh6
    public final void t() {
        Q(0, Integer.MAX_VALUE);
    }

    @Override // defpackage.nh6
    public final int t0() {
        B1();
        return this.o0.n;
    }

    public final void t1(List list) throws NoSuchMethodException, SecurityException {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(cr9.class);
            o1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            throw new IllegalStateException("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override // defpackage.nh6
    public final void u(boolean z) {
        B1();
        if (this.I != z) {
            this.I = z;
            this.l.l0.b(12, z ? 1 : 0, 0).b();
            pk2 pk2Var = new pk2((byte) 1, z);
            mu2 mu2Var = this.m;
            mu2Var.d(9, pk2Var);
            x1();
            mu2Var.b();
        }
    }

    @Override // defpackage.nh6
    public final void u0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void u1(Surface surface) {
        Object obj = this.S;
        boolean zC = true;
        boolean z = (obj == null || obj == surface) ? false : true;
        long j = z ? this.B : -9223372036854775807L;
        ol2 ol2Var = this.l;
        if (!ol2Var.O0 && ol2Var.n0.getThread().isAlive()) {
            ug1 ug1Var = new ug1(ol2Var.u0);
            ol2Var.l0.c(30, new Pair(surface, ug1Var)).b();
            if (j != -9223372036854775807L) {
                zC = ug1Var.c(j);
            }
        }
        if (z) {
            Object obj2 = this.S;
            Surface surface2 = this.T;
            if (obj2 == surface2) {
                surface2.release();
                this.T = null;
            }
        }
        this.S = surface;
        if (zC) {
            return;
        }
        w1(new hk2(2, new pl2(3), 1003));
    }

    @Override // defpackage.nh6
    public final int v() {
        if (!Q0(16)) {
            return 0;
        }
        long jB0 = b0();
        long duration = getDuration();
        if (jB0 == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return ao9.h(ao9.O(jB0, duration), 0, 100);
    }

    @Override // defpackage.nh6
    public final la9 v0() {
        B1();
        return this.o0.a;
    }

    public final void v1(TextureView textureView) {
        B1();
        k1();
        this.W = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            r55.p0("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            u1(null);
            h1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            u1(surface);
            this.T = surface;
            h1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // defpackage.nh6
    public final long w() {
        B1();
        return this.m0;
    }

    @Override // defpackage.nh6
    public final boolean w0() {
        B1();
        return false;
    }

    public final void w1(hk2 hk2Var) {
        ag6 ag6Var = this.o0;
        ag6 ag6VarC = ag6Var.c(ag6Var.b);
        ag6VarC.q = ag6VarC.s;
        ag6VarC.r = 0L;
        ag6 ag6VarE1 = e1(ag6VarC, 1);
        if (hk2Var != null) {
            ag6VarE1 = ag6VarE1.f(hk2Var);
        }
        this.J++;
        this.l.l0.a(6).b();
        z1(ag6VarE1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.nh6
    public final void x(lh6 lh6Var) {
        lh6Var.getClass();
        this.m.a(lh6Var);
    }

    @Override // defpackage.nh6
    public final void x0(int i, fc5 fc5Var) {
        M(i, i + 1, fm3.n(fc5Var));
    }

    public final void x1() {
        jh6 jh6Var = this.P;
        String str = ao9.a;
        el2 el2Var = this.f;
        boolean zM = el2Var.m();
        boolean zP0 = el2Var.P0();
        boolean zJ = el2Var.J();
        boolean zF0 = el2Var.f0();
        boolean zT0 = el2Var.T0();
        boolean zR0 = el2Var.R0();
        boolean zP = el2Var.v0().p();
        as0 as0Var = new as0((byte) 2);
        as0Var.b(this.c.a);
        byte b = 4;
        if (!zM) {
            as0Var.a(4);
        }
        boolean z = false;
        if (zP0 && !zM) {
            as0Var.a(5);
        }
        if (zJ && !zM) {
            as0Var.a(6);
        }
        if (!zP && (zJ || !zT0 || zP0) && !zM) {
            as0Var.a(7);
        }
        if (zF0 && !zM) {
            as0Var.a(8);
        }
        if (!zP && (zF0 || (zT0 && zR0)) && !zM) {
            as0Var.a(9);
        }
        if (!zM) {
            as0Var.a(10);
        }
        if (zP0 && !zM) {
            as0Var.a(11);
        }
        if (zP0 && !zM) {
            z = true;
        }
        if (z) {
            as0Var.a(12);
        }
        jh6 jh6Var2 = new jh6(as0Var.d());
        this.P = jh6Var2;
        if (jh6Var2.equals(jh6Var)) {
            return;
        }
        this.m.d(13, new rk2(this, b));
    }

    @Override // defpackage.nh6
    public final long y() {
        la9 la9VarV0 = v0();
        if (la9VarV0.p()) {
            return -9223372036854775807L;
        }
        return ao9.Z(la9VarV0.m(m0(), this.a, 0L).k);
    }

    @Override // defpackage.nh6
    public final void y0() {
        B1();
        if (this.a0 != 0.0f) {
            f(0.0f);
        }
    }

    public final void y1(int i, boolean z) {
        ag6 ag6VarA = this.o0;
        int i2 = ag6VarA.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (ag6VarA.l == z && i2 == i3 && ag6VarA.m == i) {
            return;
        }
        this.J++;
        if (ag6VarA.p) {
            ag6VarA = ag6VarA.a();
        }
        ag6 ag6VarE = ag6VarA.e(i, i3, z);
        this.l.l0.b(1, z ? 1 : 0, i | (i3 << 4)).b();
        z1(ag6VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.nh6
    public final int z() {
        B1();
        if (!this.o0.a.p()) {
            ag6 ag6Var = this.o0;
            return ag6Var.a.b(ag6Var.b.a);
        }
        int i = this.p0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // defpackage.nh6
    public final void z0(fc5 fc5Var) {
        J0(fm3.n(fc5Var));
    }

    public final void z1(final ag6 ag6Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        fc5 fc5Var;
        boolean z3;
        boolean z4;
        boolean z5;
        final byte b;
        int i5;
        int i6;
        Object obj;
        fc5 fc5Var2;
        Object obj2;
        long j2;
        long j3;
        long jD1;
        long jD12;
        Object obj3;
        fc5 fc5Var3;
        Object obj4;
        ag6 ag6Var2 = this.o0;
        this.o0 = ag6Var;
        boolean zEquals = ag6Var2.a.equals(ag6Var.a);
        ka9 ka9Var = this.a;
        ia9 ia9Var = this.o;
        la9 la9Var = ag6Var2.a;
        tf5 tf5Var = ag6Var2.b;
        la9 la9Var2 = ag6Var.a;
        tf5 tf5Var2 = ag6Var.b;
        if (la9Var2.p() && la9Var.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (la9Var2.p() != la9Var.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (la9Var.m(la9Var.g(tf5Var.a, ia9Var).c, ka9Var, 0L).a.equals(la9Var2.m(la9Var2.g(tf5Var2.a, ia9Var).c, ka9Var, 0L).a)) {
            pair = (z && i2 == 0 && tf5Var.d < tf5Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    w57.m();
                    return;
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            fc5Var = !ag6Var.a.p() ? ag6Var.a.m(ag6Var.a.g(ag6Var.b.a, this.o).c, this.a, 0L).b : null;
            this.n0 = wc5.L;
        } else {
            fc5Var = null;
        }
        if (zBooleanValue || !ag6Var2.j.equals(ag6Var.j)) {
            vc5 vc5VarA = this.n0.a();
            List list = ag6Var.j;
            for (int i7 = 0; i7 < list.size(); i7++) {
                li5 li5Var = (li5) list.get(i7);
                int i8 = 0;
                while (true) {
                    ji5[] ji5VarArr = li5Var.a;
                    if (i8 < ji5VarArr.length) {
                        ji5VarArr[i8].b(vc5VarA);
                        i8++;
                    }
                }
            }
            this.n0 = new wc5(vc5VarA);
        }
        wc5 wc5VarV0 = V0();
        boolean zEquals2 = wc5VarV0.equals(this.Q);
        this.Q = wc5VarV0;
        boolean z6 = ag6Var2.l != ag6Var.l;
        boolean z7 = ag6Var2.e != ag6Var.e;
        if (z7 || z6) {
            A1();
        }
        boolean z8 = ag6Var2.g != ag6Var.g;
        if (!zEquals) {
            this.m.d(0, new sv1((Object) ag6Var, i, (byte) 1));
        }
        if (z) {
            ia9 ia9Var2 = new ia9();
            if (ag6Var2.a.p()) {
                z3 = zBooleanValue;
                z4 = zEquals2;
                z5 = z7;
                i5 = i3;
                i6 = i5;
                obj = null;
                fc5Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = ag6Var2.b.a;
                ag6Var2.a.g(obj5, ia9Var2);
                int i9 = ia9Var2.c;
                int iB = ag6Var2.a.b(obj5);
                z3 = zBooleanValue;
                z4 = zEquals2;
                z5 = z7;
                obj = ag6Var2.a.m(i9, this.a, 0L).a;
                fc5Var2 = this.a.b;
                obj2 = obj5;
                i5 = i9;
                i6 = iB;
            }
            tf5 tf5Var3 = ag6Var2.b;
            if (i2 == 0) {
                boolean zB = tf5Var3.b();
                tf5 tf5Var4 = ag6Var2.b;
                if (zB) {
                    jD1 = ia9Var2.a(tf5Var4.b, tf5Var4.c);
                    jD12 = d1(ag6Var2);
                } else if (tf5Var4.e != -1) {
                    jD1 = d1(this.o0);
                    jD12 = jD1;
                } else {
                    j2 = ia9Var2.e;
                    j3 = ia9Var2.d;
                    jD1 = j2 + j3;
                    jD12 = jD1;
                }
            } else if (tf5Var3.b()) {
                jD1 = ag6Var2.s;
                jD12 = d1(ag6Var2);
            } else {
                j2 = ia9Var2.e;
                j3 = ag6Var2.s;
                jD1 = j2 + j3;
                jD12 = jD1;
            }
            long jZ = ao9.Z(jD1);
            long jZ2 = ao9.Z(jD12);
            tf5 tf5Var5 = ag6Var2.b;
            mh6 mh6Var = new mh6(obj, i5, fc5Var2, obj2, i6, jZ, jZ2, tf5Var5.b, tf5Var5.c);
            ka9 ka9Var2 = this.a;
            int iM0 = m0();
            int iZ = z();
            if (this.o0.a.p()) {
                obj3 = null;
                fc5Var3 = null;
                obj4 = null;
            } else {
                ag6 ag6Var3 = this.o0;
                Object obj6 = ag6Var3.b.a;
                ag6Var3.a.g(obj6, this.o);
                iZ = this.o0.a.b(obj6);
                Object obj7 = this.o0.a.m(iM0, ka9Var2, 0L).a;
                fc5Var3 = ka9Var2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i10 = iZ;
            long jZ3 = ao9.Z(j);
            long jZ4 = this.o0.b.b() ? ao9.Z(d1(this.o0)) : jZ3;
            tf5 tf5Var6 = this.o0.b;
            this.m.d(11, new vk2(i2, mh6Var, new mh6(obj3, iM0, fc5Var3, obj4, i10, jZ3, jZ4, tf5Var6.b, tf5Var6.c)));
        } else {
            z3 = zBooleanValue;
            z4 = zEquals2;
            z5 = z7;
        }
        if (z3) {
            this.m.d(1, new rv1((Object) fc5Var, iIntValue, (byte) 1));
        }
        final byte b2 = 7;
        if (ag6Var2.f != ag6Var.f) {
            this.m.d(10, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj8) {
                    byte b3 = b2;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj8;
                    switch (b3) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
            if (ag6Var.f != null) {
                final byte b3 = 8;
                this.m.d(10, new bl4() { // from class: ok2
                    @Override // defpackage.bl4
                    public final void b(Object obj8) {
                        byte b32 = b3;
                        ag6 ag6Var4 = ag6Var;
                        lh6 lh6Var = (lh6) obj8;
                        switch (b32) {
                            case 0:
                                lh6Var.g(ag6Var4.g);
                                lh6Var.l(ag6Var4.g);
                                break;
                            case 1:
                                lh6Var.L(ag6Var4.e, ag6Var4.l);
                                break;
                            case 2:
                                lh6Var.s(ag6Var4.e);
                                break;
                            case 3:
                                lh6Var.n(ag6Var4.m, ag6Var4.l);
                                break;
                            case 4:
                                lh6Var.f(ag6Var4.n);
                                break;
                            case 5:
                                lh6Var.U(ag6Var4.m());
                                break;
                            case 6:
                                lh6Var.N(ag6Var4.o);
                                break;
                            case 7:
                                lh6Var.A(ag6Var4.f);
                                break;
                            case 8:
                                lh6Var.d(ag6Var4.f);
                                break;
                            default:
                                lh6Var.y((id9) ag6Var4.i.i0);
                                break;
                        }
                    }
                });
            }
        }
        cd9 cd9Var = ag6Var2.i;
        cd9 cd9Var2 = ag6Var.i;
        if (cd9Var != cd9Var2) {
            ty1 ty1Var = this.i;
            Object obj8 = cd9Var2.j0;
            ty1Var.getClass();
            final byte b4 = 9;
            this.m.d(2, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b4;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        if (z4) {
            b = 0;
        } else {
            b = 0;
            this.m.d(14, new nk2(this.Q, b));
        }
        if (z8) {
            this.m.d(3, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        if (z5 || z6) {
            final byte b5 = 1;
            this.m.d(-1, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b5;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        final byte b6 = 4;
        if (z5) {
            final byte b7 = 2;
            this.m.d(4, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b7;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        final byte b8 = 5;
        if (z6 || ag6Var2.m != ag6Var.m) {
            final byte b9 = 3;
            this.m.d(5, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b9;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        final byte b10 = 6;
        if (ag6Var2.n != ag6Var.n) {
            this.m.d(6, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b6;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        if (ag6Var2.m() != ag6Var.m()) {
            this.m.d(7, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b8;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        if (!ag6Var2.o.equals(ag6Var.o)) {
            this.m.d(12, new bl4() { // from class: ok2
                @Override // defpackage.bl4
                public final void b(Object obj82) {
                    byte b32 = b10;
                    ag6 ag6Var4 = ag6Var;
                    lh6 lh6Var = (lh6) obj82;
                    switch (b32) {
                        case 0:
                            lh6Var.g(ag6Var4.g);
                            lh6Var.l(ag6Var4.g);
                            break;
                        case 1:
                            lh6Var.L(ag6Var4.e, ag6Var4.l);
                            break;
                        case 2:
                            lh6Var.s(ag6Var4.e);
                            break;
                        case 3:
                            lh6Var.n(ag6Var4.m, ag6Var4.l);
                            break;
                        case 4:
                            lh6Var.f(ag6Var4.n);
                            break;
                        case 5:
                            lh6Var.U(ag6Var4.m());
                            break;
                        case 6:
                            lh6Var.N(ag6Var4.o);
                            break;
                        case 7:
                            lh6Var.A(ag6Var4.f);
                            break;
                        case 8:
                            lh6Var.d(ag6Var4.f);
                            break;
                        default:
                            lh6Var.y((id9) ag6Var4.i.i0);
                            break;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (ag6Var2.p != ag6Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((yk2) it.next()).a.A1();
            }
        }
    }
}
