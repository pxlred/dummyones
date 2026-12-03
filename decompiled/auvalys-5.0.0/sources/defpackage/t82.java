package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t82 extends c02 implements un6, rp3, gg1, z82 {
    public boolean A0;
    public boolean B0;
    public q72 C0;
    public w33 E0;
    public w33 F0;
    public t72 G0;
    public s72 H0;
    public r72 I0;
    public w02 J0;
    public jp9 K0;
    public uy0 N0;
    public qp3 O0;
    public q26 u0;
    public h13 v0;
    public boolean w0;
    public aq5 x0;
    public hg0 y0;
    public w82 z0;
    public long D0 = 0;
    public long L0 = 0;
    public long M0 = 9205357640488583168L;

    public t82(h13 h13Var, boolean z, aq5 aq5Var, q26 q26Var) {
        this.u0 = q26Var;
        this.v0 = h13Var;
        this.w0 = z;
        this.x0 = aq5Var;
    }

    public static void y1(t82 t82Var, rn6 rn6Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        s72 s72Var = t82Var.H0;
        if (s72Var == null) {
            s72Var = new s72((byte) 1);
            s72Var.k0 = null;
            s72Var.l0 = Long.MAX_VALUE;
            s72Var.m0 = false;
            t82Var.H0 = s72Var;
        }
        s72Var.k0 = rn6Var;
        s72Var.l0 = j;
        uy0 uy0Var = t82Var.N0;
        q26 q26Var = t82Var.u0;
        if (uy0Var == null) {
            t82Var.N0 = new uy0(q26Var, 2);
        } else {
            uy0Var.Y = q26Var;
            uy0Var.X = j2;
        }
        s72Var.m0 = false;
        t82Var.J0 = s72Var;
    }

    public abstract void B1(x72 x72Var);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C1(fk1 fk1Var) throws Throwable {
        q82 q82Var;
        if (fk1Var instanceof q82) {
            q82Var = (q82) fk1Var;
            int i = q82Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q82Var.j0 = i - Integer.MIN_VALUE;
            } else {
                q82Var = new q82(this, fk1Var);
            }
        }
        Object obj = q82Var.h0;
        int i2 = q82Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            w82 w82Var = this.z0;
            if (w82Var != null) {
                aq5 aq5Var = this.x0;
                if (aq5Var != null) {
                    v82 v82Var = new v82(w82Var);
                    q82Var.j0 = 1;
                    Object objA = aq5Var.a(v82Var, q82Var);
                    jm1 jm1Var = jm1.X;
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                }
            }
            B1(new x72(0L, false));
            return dj9.a;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        this.z0 = null;
        B1(new x72(0L, false));
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D1(w72 w72Var, fk1 fk1Var) {
        r82 r82Var;
        aq5 aq5Var;
        w82 w82Var;
        w72 w72Var2;
        w82 w82Var2;
        if (fk1Var instanceof r82) {
            r82Var = (r82) fk1Var;
            int i = r82Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                r82Var.l0 = i - Integer.MIN_VALUE;
            } else {
                r82Var = new r82(this, fk1Var);
            }
        }
        Object obj = r82Var.j0;
        int i2 = r82Var.l0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            w82 w82Var3 = this.z0;
            if (w82Var3 != null && (aq5Var = this.x0) != null) {
                v82 v82Var = new v82(w82Var3);
                r82Var.h0 = w72Var;
                r82Var.l0 = 1;
                if (aq5Var.a(v82Var, r82Var) != jm1Var) {
                }
                return jm1Var;
            }
            this.z0 = w82Var;
            A1(w72Var.a);
            return dj9.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w82Var2 = r82Var.i0;
            w72Var2 = r82Var.h0;
            x32.R(obj);
            w82Var = w82Var2;
            w72Var = w72Var2;
            this.z0 = w82Var;
            A1(w72Var.a);
            return dj9.a;
        }
        w72Var = r82Var.h0;
        x32.R(obj);
        w82Var = new w82();
        aq5 aq5Var2 = this.x0;
        if (aq5Var2 != null) {
            r82Var.h0 = w72Var;
            r82Var.i0 = w82Var;
            r82Var.l0 = 2;
            if (aq5Var2.a(w82Var, r82Var) != jm1Var) {
                w72Var2 = w72Var;
                w82Var2 = w82Var;
                w82Var = w82Var2;
                w72Var = w72Var2;
            }
            return jm1Var;
        }
        this.z0 = w82Var;
        A1(w72Var.a);
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E1(x72 x72Var, fk1 fk1Var) throws Throwable {
        s82 s82Var;
        if (fk1Var instanceof s82) {
            s82Var = (s82) fk1Var;
            int i = s82Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                s82Var.k0 = i - Integer.MIN_VALUE;
            } else {
                s82Var = new s82(this, fk1Var);
            }
        }
        Object obj = s82Var.i0;
        int i2 = s82Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            w82 w82Var = this.z0;
            if (w82Var != null) {
                aq5 aq5Var = this.x0;
                if (aq5Var != null) {
                    x82 x82Var = new x82(w82Var);
                    s82Var.h0 = x72Var;
                    s82Var.k0 = 1;
                    Object objA = aq5Var.a(x82Var, s82Var);
                    jm1 jm1Var = jm1.X;
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                }
            }
            B1(x72Var);
            return dj9.a;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x72Var = s82Var.h0;
        x32.R(obj);
        this.z0 = null;
        B1(x72Var);
        return dj9.a;
    }

    @Override // defpackage.rp3
    public final void F0() {
        qp3 qp3Var = this.O0;
        if (qp3Var != null) {
            qp3Var.a();
            t82 t82Var = qp3Var.X;
            if (t82Var.A0) {
                t82Var.z1(u72.a);
            }
            qp3Var.k0 = null;
        }
    }

    public final rv0 F1() {
        hg0 hg0Var = this.y0;
        if (hg0Var != null) {
            return hg0Var;
        }
        qi0.n("Events channel not initialized.");
        return null;
    }

    public final jp9 G1() {
        jp9 jp9Var = this.K0;
        if (jp9Var != null) {
            return jp9Var;
        }
        qi0.n("Velocity Tracker not initialized.");
        return null;
    }

    public final void H1(long j, rn6 rn6Var) {
        this.D0 = dy5.f(this.D0, j);
        long jR = w02.T(eh9.z0(this)).R(0L);
        if (!dy5.c(this.M0, 9205357640488583168L) && !dy5.c(jR, this.M0)) {
            this.L0 = dy5.f(this.L0, dy5.e(jR, this.M0));
        }
        this.M0 = jR;
        ut8.b(G1(), rn6Var, this.L0);
        F1().b(new v72(j, false));
    }

    public final void I1(rn6 rn6Var, rn6 rn6Var2, long j) {
        if (this.K0 == null) {
            this.K0 = new jp9();
        }
        ut8.b(G1(), rn6Var, 0L);
        long jE = dy5.e(rn6Var2.c, j);
        this.L0 = 0L;
        if (((Boolean) this.v0.b(new ao6(rn6Var.i))).booleanValue()) {
            if (!this.A0) {
                if (this.y0 == null) {
                    this.y0 = rr5.c(Integer.MAX_VALUE, null, null, 6);
                }
                K1();
            }
            this.M0 = w02.T(eh9.z0(this)).R(0L);
            F1().b(new w72(jE));
        }
    }

    public boolean J1() {
        return false;
    }

    public final void K1() {
        this.A0 = true;
        ek1 ek1Var = null;
        if (this.y0 == null) {
            this.y0 = rr5.c(Integer.MAX_VALUE, null, null, 6);
        }
        rr5.Y(f1(), null, null, new re((Object) this, ek1Var, (byte) 4), 3);
    }

    public final void L1(h13 h13Var, boolean z, aq5 aq5Var, q26 q26Var, boolean z2) {
        this.v0 = h13Var;
        boolean z3 = true;
        if (this.w0 != z) {
            this.w0 = z;
            if (!z) {
                w33 w33Var = this.F0;
                if (w33Var != null) {
                    s1(w33Var);
                }
                w33 w33Var2 = this.E0;
                if (w33Var2 != null) {
                    s1(w33Var2);
                }
                this.F0 = null;
                this.E0 = null;
                u1();
                this.O0 = null;
            }
            z2 = true;
        }
        if (!tt3.o0(this.x0, aq5Var)) {
            u1();
            this.x0 = aq5Var;
        }
        if (this.u0 != q26Var) {
            this.u0 = q26Var;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.B0;
            u72 u72Var = u72.a;
            if (z4) {
                w1();
                if (this.A0) {
                    F1().b(u72Var);
                }
                this.K0 = null;
            }
            qp3 qp3Var = this.O0;
            if (qp3Var != null) {
                qp3Var.a();
                t82 t82Var = qp3Var.X;
                if (t82Var.A0) {
                    t82Var.z1(u72Var);
                }
                qp3Var.k0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [b02, c02, gg1, t82, v33] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    @Override // defpackage.un6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void P(jn6 jn6Var, kn6 kn6Var, long j) {
        Object obj;
        Object obj2;
        boolean z;
        rn6 rn6Var;
        boolean z2;
        t72 t72Var;
        rn6 rn6Var2;
        rn6 rn6Var3;
        rn6 rn6Var4;
        byte b = 1;
        this.B0 = true;
        if (this.w0) {
            if (this.E0 == null) {
                w33 w33Var = new w33(this);
                r1(w33Var);
                this.E0 = w33Var;
            }
            w02 w02Var = this.J0;
            byte b2 = 0;
            int i = 0;
            w02 w02Var2 = w02Var;
            if (w02Var == null) {
                q72 q72Var = this.C0;
                q72 q72Var2 = q72Var;
                if (q72Var == null) {
                    q72 q72Var3 = new q72(b);
                    q72Var3.k0 = p72.Z;
                    q72Var3.l0 = false;
                    q72Var3.m0 = false;
                    this.C0 = q72Var3;
                    q72Var2 = q72Var3;
                }
                this.J0 = q72Var2;
                w02Var2 = q72Var2;
            }
            boolean z3 = w02Var2 instanceof q72;
            kn6 kn6Var2 = kn6.X;
            kn6 kn6Var3 = kn6.Y;
            if (z3) {
                q72 q72Var4 = (q72) w02Var2;
                if (jn6Var.a.isEmpty()) {
                    return;
                }
                List list = jn6Var.a;
                int size = list.size();
                while (true) {
                    if (i >= size) {
                        rn6Var4 = null;
                        break;
                    }
                    ?? r14 = list.get(i);
                    if (s22.q((rn6) r14)) {
                        rn6Var4 = r14;
                        break;
                    }
                    i++;
                }
                rn6 rn6Var5 = rn6Var4;
                if (rn6Var5 == null) {
                    return;
                }
                int i2 = p82.a[q72Var4.k0.ordinal()];
                p72 p72Var = p72.Y;
                p72 p72Var2 = p72.X;
                p72 p72Var3 = i2 == 1 ? !J1() ? p72Var2 : p72Var : q72Var4.k0;
                q72Var4.k0 = p72Var3;
                if (kn6Var == kn6Var2) {
                    if (p72Var3 == p72Var) {
                        rn6Var5.a();
                        q72Var4.l0 = true;
                    }
                    q72Var4.m0 = true;
                }
                if (kn6Var == kn6Var3) {
                    if (p72Var3 == p72Var2) {
                        y1(this, rn6Var5, rn6Var5.a, 0L, 12);
                        return;
                    }
                    if (q72Var4.l0) {
                        I1(rn6Var5, rn6Var5, 0L);
                        H1(0L, rn6Var5);
                        long j2 = rn6Var5.a;
                        t72 t72Var2 = this.G0;
                        if (t72Var2 == null) {
                            t72Var2 = new t72(b);
                            t72Var2.k0 = Long.MAX_VALUE;
                            this.G0 = t72Var2;
                        }
                        t72Var2.k0 = j2;
                        this.J0 = t72Var2;
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z4 = w02Var2 instanceof s72;
            kn6 kn6Var4 = kn6.Z;
            if (!z4) {
                if (w02Var2 instanceof r72) {
                    r72 r72Var = (r72) w02Var2;
                    if (kn6Var != kn6Var4) {
                        return;
                    }
                    List list2 = jn6Var.a;
                    int size2 = list2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            z = true;
                            break;
                        } else {
                            if (((rn6) list2.get(i3)).c()) {
                                z = false;
                                break;
                            }
                            i3++;
                        }
                    }
                    int size3 = list2.size();
                    while (true) {
                        if (b2 >= size3) {
                            break;
                        }
                        if (!((rn6) list2.get(b2)).d) {
                            b2++;
                        } else if (!list2.isEmpty()) {
                            if (z) {
                                long j3 = ((rn6) i81.J0(list2)).c;
                                rn6 rn6Var6 = r72Var.k0;
                                rn6Var6.getClass();
                                long jE = dy5.e(j3, rn6Var6.c);
                                rn6 rn6Var7 = r72Var.k0;
                                if (rn6Var7 != null) {
                                    y1(this, rn6Var7, r72Var.l0, jE, 8);
                                    return;
                                } else {
                                    qi0.n("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    w1();
                    return;
                }
                if (!(w02Var2 instanceof t72)) {
                    k91.d();
                    return;
                }
                t72 t72Var3 = (t72) w02Var2;
                if (kn6Var != kn6Var3) {
                    return;
                }
                long j4 = t72Var3.k0;
                List list3 = jn6Var.a;
                int size4 = list3.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        obj = null;
                        break;
                    }
                    obj = list3.get(i4);
                    if (qn6.a(((rn6) obj).a, j4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                rn6 rn6Var8 = (rn6) obj;
                if (rn6Var8 == null) {
                    return;
                }
                boolean zS = s22.s(rn6Var8);
                u72 u72Var = u72.a;
                if (!zS) {
                    if (rn6Var8.c()) {
                        F1().b(u72Var);
                        return;
                    } else {
                        H1(s22.Y(rn6Var8, false), rn6Var8);
                        rn6Var8.a();
                        return;
                    }
                }
                List list4 = jn6Var.a;
                int size5 = list4.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list4.get(i5);
                    if (((rn6) obj2).d) {
                        break;
                    } else {
                        i5++;
                    }
                }
                rn6 rn6Var9 = (rn6) obj2;
                if (rn6Var9 != null) {
                    t72Var3.k0 = rn6Var9.a;
                    return;
                }
                if (rn6Var8.c() || !s22.s(rn6Var8)) {
                    F1().b(u72Var);
                } else {
                    float f = ((cu9) dt1.M(this, jg1.v)).f();
                    ut8.b(G1(), rn6Var8, 0L);
                    long jC = G1().c(yr8.a(f, f));
                    yp ypVar = G1().a;
                    ip9 ip9Var = (ip9) ypVar.Y;
                    vr1[] vr1VarArr = ip9Var.d;
                    rt.F0(0, vr1VarArr.length, null, vr1VarArr);
                    ip9Var.e = 0;
                    ip9 ip9Var2 = (ip9) ypVar.Z;
                    vr1[] vr1VarArr2 = ip9Var2.d;
                    rt.F0(0, vr1VarArr2.length, null, vr1VarArr2);
                    ip9Var2.e = 0;
                    ypVar.X = 0L;
                    F1().b(new x72(b92.c(jC), false));
                    this.B0 = false;
                }
                w1();
                return;
            }
            s72 s72Var = (s72) w02Var2;
            if (kn6Var == kn6Var2) {
                return;
            }
            List list5 = jn6Var.a;
            int size6 = list5.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size6) {
                    rn6Var = null;
                    break;
                }
                ?? r11 = list5.get(i6);
                if (qn6.a(((rn6) r11).a, s72Var.l0)) {
                    rn6Var = r11;
                    break;
                }
                i6++;
            }
            rn6 rn6Var10 = rn6Var;
            if (rn6Var10 == null) {
                int size7 = list5.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size7) {
                        rn6Var3 = 0;
                        break;
                    }
                    rn6Var3 = list5.get(i7);
                    if (((rn6) rn6Var3).d) {
                        break;
                    } else {
                        i7++;
                    }
                }
                rn6Var10 = rn6Var3;
                if (rn6Var10 == null) {
                    w1();
                    return;
                }
                s72Var.l0 = rn6Var10.a;
            }
            if (kn6Var == kn6Var3) {
                if (rn6Var10.c()) {
                    rn6 rn6Var11 = s72Var.k0;
                    if (rn6Var11 == null) {
                        qi0.n("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = s72Var.l0;
                    uy0 uy0Var = this.N0;
                    if (uy0Var == null) {
                        qi0.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    x1(rn6Var11, j5, uy0Var);
                } else if (s22.s(rn6Var10)) {
                    int size8 = list5.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size8) {
                            rn6Var2 = null;
                            break;
                        }
                        ?? r9 = list5.get(i8);
                        if (((rn6) r9).d) {
                            rn6Var2 = r9;
                            break;
                        }
                        i8++;
                    }
                    rn6 rn6Var12 = rn6Var2;
                    if (rn6Var12 == null) {
                        w1();
                    } else {
                        s72Var.l0 = rn6Var12.a;
                    }
                } else {
                    float fU0 = kz7.u0((cu9) dt1.M(this, jg1.v), rn6Var10.i);
                    uy0 uy0Var2 = this.N0;
                    if (uy0Var2 == null) {
                        qi0.n("Touch slop detector not initialized.");
                        return;
                    }
                    long jB = uy0.B(uy0Var2, s22.Y(rn6Var10, true), fU0);
                    if ((9223372034707292159L & jB) != 9205357640488583168L) {
                        this.D0 = dy5.f(this.D0, s22.Y(rn6Var10, false));
                        float fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.D0 & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (r3 >> 32))))) * 57.29578f;
                        q26 q26Var = this.u0;
                        if (q26Var == null) {
                            z2 = true;
                            vc7 vc7Var = new vc7();
                            o82 o82Var = new o82(fAtan2, vc7Var, b2);
                            a92 a92Var = b92.a;
                            zl8.h(this, w33.t0, new mi0(new x41((Object) o82Var, (byte) 10), (byte) 6));
                            if (z2 && vc7Var.X) {
                                s72Var = s72Var;
                                s72Var.m0 = true;
                            } else {
                                s72Var = s72Var;
                                rn6Var10.a();
                                rn6 rn6Var13 = s72Var.k0;
                                rn6Var13.getClass();
                                I1(rn6Var13, rn6Var10, jB);
                                H1(jB, rn6Var10);
                                long j6 = rn6Var10.a;
                                t72Var = this.G0;
                                if (t72Var == null) {
                                    t72Var = new t72((byte) 1);
                                    t72Var.k0 = Long.MAX_VALUE;
                                    this.G0 = t72Var;
                                }
                                t72Var.k0 = j6;
                                this.J0 = t72Var;
                            }
                        } else {
                            a92 a92Var2 = b92.a;
                            if (q26Var != q26.Y ? fAtan2 <= 30.0f || fAtan2 > 90.0f : fAtan2 > 30.0f) {
                                z2 = false;
                            }
                            vc7 vc7Var2 = new vc7();
                            o82 o82Var2 = new o82(fAtan2, vc7Var2, b2);
                            a92 a92Var3 = b92.a;
                            zl8.h(this, w33.t0, new mi0(new x41((Object) o82Var2, (byte) 10), (byte) 6));
                            if (z2) {
                                s72Var = s72Var;
                                rn6Var10.a();
                                rn6 rn6Var132 = s72Var.k0;
                                rn6Var132.getClass();
                                I1(rn6Var132, rn6Var10, jB);
                                H1(jB, rn6Var10);
                                long j62 = rn6Var10.a;
                                t72Var = this.G0;
                                if (t72Var == null) {
                                }
                                t72Var.k0 = j62;
                                this.J0 = t72Var;
                            }
                        }
                    } else {
                        s72Var.m0 = true;
                        this.D0 = dy5.f(this.D0, s22.Y(rn6Var10, true));
                    }
                }
            }
            if (kn6Var == kn6Var4 && s72Var.m0) {
                if (!rn6Var10.c()) {
                    s72Var.m0 = false;
                    return;
                }
                rn6 rn6Var14 = s72Var.k0;
                if (rn6Var14 == null) {
                    qi0.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j7 = s72Var.l0;
                uy0 uy0Var3 = this.N0;
                if (uy0Var3 != null) {
                    x1(rn6Var14, j7, uy0Var3);
                } else {
                    qi0.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }

    @Override // defpackage.un6
    public final void Z() {
        if (this.B0) {
            w1();
            if (this.A0) {
                F1().b(u72.a);
            }
            this.K0 = null;
        }
        this.B0 = false;
    }

    @Override // defpackage.v33
    public final String i0() {
        if (!this.w0) {
            return "idle";
        }
        w02 w02Var = this.J0;
        return w02Var instanceof q72 ? ((q72) w02Var).m0 ? "waiting" : "idle" : ((w02Var instanceof s72) || (w02Var instanceof r72)) ? "waiting" : w02Var instanceof t72 ? "recognized" : "idle";
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.A0 = false;
        u1();
        this.L0 = 0L;
        w33 w33Var = this.F0;
        if (w33Var != null) {
            s1(w33Var);
        }
        w33 w33Var2 = this.E0;
        if (w33Var2 != null) {
            s1(w33Var2);
        }
        this.F0 = null;
        this.E0 = null;
    }

    @Override // defpackage.z82
    public final q26 s0() {
        return this.u0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [c02, t82] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    @Override // defpackage.rp3
    public final void u0(yy2 yy2Var, kn6 kn6Var) {
        Object obj;
        Object obj2;
        kn6 kn6Var2;
        Object obj3;
        jp3 jp3Var;
        jp3 jp3Var2;
        int i = yy2Var.Y;
        ArrayList arrayList = (ArrayList) yy2Var.Z;
        if (this.w0) {
            qp3 qp3Var = this.O0;
            if (qp3Var == null) {
                qp3Var = new qp3(this);
                this.O0 = qp3Var;
            }
            if (this.F0 == null) {
                w33 w33Var = new w33(qp3Var);
                r1(w33Var);
                this.F0 = w33Var;
            }
            qp3 qp3Var2 = this.O0;
            if (qp3Var2 != null) {
                t82 t82Var = qp3Var2.X;
                f72 f72Var = qp3Var2.j0;
                int i2 = 0;
                f72 f72Var2 = f72Var;
                if (f72Var == null) {
                    lp3 lp3Var = qp3Var2.Y;
                    lp3 lp3Var2 = lp3Var;
                    if (lp3Var == null) {
                        lp3 lp3Var3 = new lp3();
                        lp3Var3.f = kp3.Z;
                        lp3Var3.g = false;
                        lp3Var3.h = false;
                        qp3Var2.Y = lp3Var3;
                        lp3Var2 = lp3Var3;
                    }
                    qp3Var2.j0 = lp3Var2;
                    f72Var2 = lp3Var2;
                }
                boolean z = f72Var2 instanceof lp3;
                kn6 kn6Var3 = kn6.X;
                kn6 kn6Var4 = kn6.Y;
                boolean z2 = true;
                if (z) {
                    lp3 lp3Var4 = (lp3) f72Var2;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    while (i2 < size) {
                        jp3 jp3Var3 = (jp3) arrayList.get(i2);
                        if (jp3Var3.h || !jp3Var3.d) {
                            return;
                        } else {
                            i2++;
                        }
                    }
                    jp3 jp3Var4 = (jp3) i81.J0(arrayList);
                    int i3 = pp3.a[lp3Var4.f.ordinal()];
                    kp3 kp3Var = kp3.Y;
                    kp3 kp3Var2 = kp3.X;
                    kp3 kp3Var3 = i3 == 1 ? !t82Var.J1() ? kp3Var2 : kp3Var : lp3Var4.f;
                    lp3Var4.f = kp3Var3;
                    if (kn6Var == kn6Var3) {
                        if (kp3Var3 == kp3Var) {
                            jp3Var4.j = true;
                            lp3Var4.g = true;
                        }
                        lp3Var4.h = true;
                    }
                    if (kn6Var == kn6Var4) {
                        if (kp3Var3 == kp3Var2) {
                            qp3.c(qp3Var2, jp3Var4, jp3Var4.a, 0L, 12);
                            return;
                        }
                        if (lp3Var4.g) {
                            qp3Var2.f(jp3Var4, jp3Var4, new ip3(i), 0L);
                            qp3Var2.e(jp3Var4, new ip3(i), 0L);
                            long j = jp3Var4.a;
                            op3 op3Var = qp3Var2.Z;
                            if (op3Var == null) {
                                op3Var = new op3();
                                op3Var.f = Long.MAX_VALUE;
                                qp3Var2.Z = op3Var;
                            }
                            op3Var.f = j;
                            qp3Var2.j0 = op3Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean z3 = f72Var2 instanceof np3;
                kn6 kn6Var5 = kn6.Z;
                if (z3) {
                    np3 np3Var = (np3) f72Var2;
                    if (kn6Var == kn6Var3) {
                        return;
                    }
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            kn6Var2 = kn6Var5;
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayList.get(i4);
                        kn6Var2 = kn6Var5;
                        if (qn6.a(((jp3) obj3).a, np3Var.g)) {
                            break;
                        }
                        i4++;
                        kn6Var5 = kn6Var2;
                    }
                    jp3 jp3Var5 = (jp3) obj3;
                    if (jp3Var5 == null) {
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                jp3Var2 = 0;
                                break;
                            }
                            jp3Var2 = arrayList.get(i5);
                            if (((jp3) jp3Var2).d) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        jp3Var5 = jp3Var2;
                        if (jp3Var5 == null) {
                            qp3Var2.a();
                            return;
                        }
                        np3Var.g = jp3Var5.a;
                    }
                    jp3 jp3Var6 = jp3Var5;
                    if (kn6Var == kn6Var4) {
                        if (jp3Var6.j) {
                            jp3 jp3Var7 = np3Var.f;
                            if (jp3Var7 == null) {
                                qi0.n("AwaitTouchSlop.initialDown was not initialized");
                                return;
                            }
                            long j2 = np3Var.g;
                            uy0 uy0Var = qp3Var2.n0;
                            if (uy0Var == null) {
                                qi0.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                                return;
                            }
                            qp3Var2.b(jp3Var7, j2, uy0Var);
                        } else if (!jp3Var6.h || jp3Var6.d) {
                            float fG = ((cu9) dt1.M(t82Var, jg1.v)).g();
                            uy0 uy0Var2 = qp3Var2.n0;
                            if (uy0Var2 == null) {
                                qi0.n("Touch slop detector not initialized.");
                                return;
                            }
                            long jB = uy0.B(uy0Var2, n72.P(jp3Var6, t82Var.u0, new ip3(i), true), fG);
                            if ((9223372034707292159L & jB) != 9205357640488583168L) {
                                jp3Var6.j = true;
                                jp3 jp3Var8 = np3Var.f;
                                jp3Var8.getClass();
                                qp3Var2.f(jp3Var8, jp3Var6, new ip3(i), jB);
                                qp3Var2.e(jp3Var6, new ip3(i), jB);
                                long j3 = jp3Var6.a;
                                op3 op3Var2 = qp3Var2.Z;
                                if (op3Var2 == null) {
                                    op3Var2 = new op3();
                                    op3Var2.f = Long.MAX_VALUE;
                                    qp3Var2.Z = op3Var2;
                                }
                                op3Var2.f = j3;
                                qp3Var2.j0 = op3Var2;
                            } else {
                                np3Var.h = true;
                            }
                        } else {
                            int size4 = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size4) {
                                    jp3Var = null;
                                    break;
                                }
                                ?? r7 = arrayList.get(i6);
                                if (((jp3) r7).d) {
                                    jp3Var = r7;
                                    break;
                                }
                                i6++;
                            }
                            jp3 jp3Var9 = jp3Var;
                            if (jp3Var9 == null) {
                                qp3Var2.a();
                            } else {
                                np3Var.g = jp3Var9.a;
                            }
                        }
                    }
                    if (kn6Var == kn6Var2 && np3Var.h) {
                        if (!jp3Var6.j) {
                            np3Var.h = false;
                            return;
                        }
                        jp3 jp3Var10 = np3Var.f;
                        if (jp3Var10 == null) {
                            qi0.n("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j4 = np3Var.g;
                        uy0 uy0Var3 = qp3Var2.n0;
                        if (uy0Var3 != null) {
                            qp3Var2.b(jp3Var10, j4, uy0Var3);
                            return;
                        } else {
                            qi0.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                    }
                    return;
                }
                if (f72Var2 instanceof mp3) {
                    mp3 mp3Var = (mp3) f72Var2;
                    if (kn6Var != kn6Var5) {
                        return;
                    }
                    int size5 = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size5) {
                            break;
                        }
                        if (((jp3) arrayList.get(i7)).j) {
                            z2 = false;
                            break;
                        }
                        i7++;
                    }
                    int size6 = arrayList.size();
                    while (true) {
                        if (i2 >= size6) {
                            break;
                        }
                        if (!((jp3) arrayList.get(i2)).d) {
                            i2++;
                        } else if (!arrayList.isEmpty()) {
                            if (z2) {
                                long jQ = n72.Q((jp3) i81.J0(arrayList), t82Var.u0, new ip3(i));
                                jp3 jp3Var11 = mp3Var.f;
                                jp3Var11.getClass();
                                long jE = dy5.e(jQ, n72.Q(jp3Var11, t82Var.u0, new ip3(i)));
                                jp3 jp3Var12 = mp3Var.f;
                                if (jp3Var12 != null) {
                                    qp3.c(qp3Var2, jp3Var12, mp3Var.g, jE, 8);
                                    return;
                                } else {
                                    qi0.n("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    qp3Var2.a();
                    return;
                }
                if (!(f72Var2 instanceof op3)) {
                    k91.d();
                    return;
                }
                op3 op3Var3 = (op3) f72Var2;
                if (kn6Var != kn6Var4) {
                    return;
                }
                long j5 = op3Var3.f;
                int size7 = arrayList.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i8);
                    if (qn6.a(((jp3) obj).a, j5)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                jp3 jp3Var13 = (jp3) obj;
                if (jp3Var13 == null) {
                    return;
                }
                boolean z4 = jp3Var13.d;
                boolean z5 = jp3Var13.h;
                u72 u72Var = u72.a;
                if (!z5 || z4) {
                    if (jp3Var13.j) {
                        t82Var.z1(u72Var);
                        return;
                    } else {
                        qp3Var2.e(jp3Var13, new ip3(i), n72.P(jp3Var13, t82Var.u0, new ip3(i), false));
                        jp3Var13.j = true;
                        return;
                    }
                }
                int size8 = arrayList.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i9);
                    if (((jp3) obj2).d) {
                        break;
                    } else {
                        i9++;
                    }
                }
                jp3 jp3Var14 = (jp3) obj2;
                if (jp3Var14 != null) {
                    op3Var3.f = jp3Var14.a;
                    return;
                }
                if (jp3Var13.j || !z5 || z4) {
                    t82Var.z1(u72Var);
                } else {
                    qp3Var2.d().a(jp3Var13.b, dy5.f(n72.Q(jp3Var13, t82Var.u0, new ip3(i)), qp3Var2.l0));
                    float f = ((cu9) dt1.M(t82Var, jg1.v)).f();
                    long jC = qp3Var2.d().c(yr8.a(f, f));
                    yp ypVar = qp3Var2.d().a;
                    ip9 ip9Var = (ip9) ypVar.Y;
                    vr1[] vr1VarArr = ip9Var.d;
                    rt.F0(0, vr1VarArr.length, null, vr1VarArr);
                    ip9Var.e = 0;
                    ip9 ip9Var2 = (ip9) ypVar.Z;
                    vr1[] vr1VarArr2 = ip9Var2.d;
                    rt.F0(0, vr1VarArr2.length, null, vr1VarArr2);
                    ip9Var2.e = 0;
                    ypVar.X = 0L;
                    t82Var.z1(new x72(b92.c(jC), true));
                }
                qp3Var2.a();
            }
        }
    }

    public final void u1() {
        w82 w82Var = this.z0;
        if (w82Var != null) {
            aq5 aq5Var = this.x0;
            if (aq5Var != null) {
                aq5Var.b(new v82(w82Var));
            }
            this.z0 = null;
        }
    }

    public abstract Object v1(yb ybVar, re reVar);

    public final void w1() {
        this.D0 = 0L;
        q72 q72Var = this.C0;
        p72 p72Var = p72.Z;
        if (q72Var == null) {
            q72Var = new q72((byte) 1);
            q72Var.k0 = p72Var;
            q72Var.l0 = false;
            q72Var.m0 = false;
            this.C0 = q72Var;
        }
        q72Var.k0 = p72Var;
        q72Var.l0 = false;
        q72Var.m0 = false;
        this.J0 = q72Var;
    }

    public final void x1(rn6 rn6Var, long j, uy0 uy0Var) {
        r72 r72Var = this.I0;
        if (r72Var == null) {
            r72Var = new r72((byte) 1);
            r72Var.k0 = null;
            r72Var.l0 = Long.MAX_VALUE;
            this.I0 = r72Var;
        }
        r72Var.k0 = rn6Var;
        r72Var.l0 = j;
        uy0Var.X = 0L;
        this.J0 = r72Var;
    }

    public final void z1(y72 y72Var) {
        if ((y72Var instanceof w72) && !this.A0) {
            this.A0 = true;
            K1();
        }
        F1().b(y72Var);
    }

    public void A1(long j) {
    }
}
