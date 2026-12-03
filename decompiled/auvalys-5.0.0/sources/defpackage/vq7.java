package defpackage;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vq7 extends t82 implements e54, ow7 {
    public final ju5 P0;
    public w0 Q0;
    public h3 R0;
    public ln5 S0;
    public gd9 T0;
    public final cw1 U0;
    public final er7 V0;
    public final as0 W0;
    public final sv2 X0;
    public final dj1 Y0;

    public vq7(hf0 hf0Var, tr2 tr2Var, aq5 aq5Var, q26 q26Var, i46 i46Var, wq7 wq7Var, boolean z, boolean z2) {
        super(k3.a, z, aq5Var, q26Var);
        this.P0 = new ju5();
        cw1 cw1Var = new cw1(new jt1(new tc7(k3.c)));
        this.U0 = cw1Var;
        er7 er7Var = new er7(wq7Var, i46Var, tr2Var == null ? cw1Var : tr2Var, q26Var, z2, this.P0, this, new tq7(this, (byte) 0));
        this.V0 = er7Var;
        as0 as0Var = new as0(er7Var, z);
        this.W0 = as0Var;
        sv2 sv2Var = new sv2(2, null, 10);
        r1(sv2Var);
        this.X0 = sv2Var;
        dj1 dj1Var = new dj1(q26Var, er7Var, z2, hf0Var, new tq7(this, (byte) 1));
        r1(dj1Var);
        this.Y0 = dj1Var;
        ju5 ju5Var = this.P0;
        ou5 ou5Var = pu5.a;
        r1(new nu5(as0Var, ju5Var));
        ef0 ef0Var = new ef0();
        ef0Var.s0 = dj1Var;
        r1(ef0Var);
    }

    @Override // defpackage.t82
    public final void B1(x72 x72Var) {
        if (this.r0) {
            rr5.Y(this.P0.c(), null, null, new ub7((Object) x72Var, (Object) this, (ek1) null, (byte) 6), 3);
        }
    }

    @Override // defpackage.t82
    public final boolean J1() {
        er7 er7Var = this.V0;
        if (er7Var.a.a()) {
            return true;
        }
        i46 i46Var = er7Var.b;
        return i46Var != null ? i46Var.d() : false;
    }

    public final void M1(hf0 hf0Var, tr2 tr2Var, aq5 aq5Var, q26 q26Var, i46 i46Var, wq7 wq7Var, boolean z, boolean z2) {
        boolean z3;
        if (this.w0 != z) {
            this.W0.X = z;
            this.Q0 = null;
            this.R0 = null;
            y32.L(this);
        }
        if (tr2Var == null) {
            tr2Var = this.U0;
        }
        er7 er7Var = this.V0;
        boolean z4 = true;
        if (tt3.o0(er7Var.a, wq7Var)) {
            z3 = false;
        } else {
            er7Var.a = wq7Var;
            z3 = true;
        }
        er7Var.b = i46Var;
        q26 q26Var2 = er7Var.d;
        if (q26Var2 != q26Var) {
            er7Var.d = q26Var;
            q26Var2 = q26Var;
            z3 = true;
        }
        if (er7Var.e != z2) {
            er7Var.e = z2;
        } else {
            z4 = z3;
        }
        er7Var.c = tr2Var;
        er7Var.f = this.P0;
        dj1 dj1Var = this.Y0;
        dj1Var.s0 = q26Var;
        dj1Var.u0 = z2;
        dj1Var.v0 = hf0Var;
        i3 i3Var = k3.a;
        q26 q26Var3 = q26.X;
        if (q26Var2 != q26Var3) {
            q26Var3 = q26.Y;
        }
        L1(i3Var, z, aq5Var, q26Var3, z4);
    }

    @Override // defpackage.t82, defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        vq7 vq7Var;
        int i;
        vq7 vq7Var2 = this;
        List list = jn6Var.a;
        int size = list.size();
        final byte b = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (((Boolean) vq7Var2.v0.b(new ao6(((rn6) list.get(i2)).i))).booleanValue()) {
                super.P(jn6Var, kn6Var, j);
                break;
            }
            i2++;
        }
        if (vq7Var2.w0) {
            if (vq7Var2.E0 == null) {
                w33 w33Var = new w33(vq7Var2);
                vq7Var2.r1(w33Var);
                vq7Var2.E0 = w33Var;
            }
            ek1 ek1Var = null;
            kn6 kn6Var2 = kn6.X;
            if (kn6Var == kn6Var2 && jn6Var.f == 6) {
                ln5 ln5Var = vq7Var2.S0;
                if (ln5Var == null) {
                    n85 n85Var = new n85(ViewConfiguration.get(l6a.z(vq7Var2).getContext()), (byte) 7);
                    be1 be1Var = new be1(2, vq7Var2, vq7.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4, (byte) 1);
                    r02 r02Var = eh9.A0(vq7Var2).C0;
                    final er7 er7Var = vq7Var2.V0;
                    vj1 vj1Var = new vj1(new f13() { // from class: mn5
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b2 = b;
                            q26 q26Var = q26.X;
                            er7 er7Var2 = er7Var;
                            switch (b2) {
                                case 0:
                                    return Boolean.valueOf(er7Var2.d == q26Var);
                                default:
                                    return Boolean.valueOf(er7Var2.d == q26Var);
                            }
                        }
                    });
                    ln5 ln5Var2 = new ln5(vj1Var, er7Var, n85Var, be1Var, r02Var, new nn5(er7Var, vj1Var, (byte) 0));
                    vq7Var2.S0 = ln5Var2;
                    vq7Var2 = vq7Var2;
                    ln5Var = ln5Var2;
                }
                im1 im1VarF1 = vq7Var2.f1();
                if (ln5Var.j == null) {
                    ln5Var.j = rr5.Y(im1VarF1, null, null, new d7((Object) ln5Var, ek1Var, (byte) 14), 3);
                }
            }
            ln5 ln5Var3 = vq7Var2.S0;
            if (ln5Var3 != null) {
                ln5Var3.n(jn6Var, kn6Var, j);
            }
            if (kn6Var == kn6Var2 && ((i = jn6Var.f) == 10 || i == 11 || i == 12)) {
                gd9 gd9Var = vq7Var2.T0;
                if (gd9Var == null) {
                    be1 be1Var2 = new be1(2, vq7Var2, vq7.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4, (byte) 2);
                    vq7Var = vq7Var2;
                    r02 r02Var2 = eh9.A0(vq7Var).C0;
                    final er7 er7Var2 = vq7Var.V0;
                    final byte b2 = 1;
                    vj1 vj1Var2 = new vj1(new f13() { // from class: mn5
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b22 = b2;
                            q26 q26Var = q26.X;
                            er7 er7Var22 = er7Var2;
                            switch (b22) {
                                case 0:
                                    return Boolean.valueOf(er7Var22.d == q26Var);
                                default:
                                    return Boolean.valueOf(er7Var22.d == q26Var);
                            }
                        }
                    });
                    gd9 gd9Var2 = new gd9(vj1Var2, er7Var2, be1Var2, r02Var2, new nn5(er7Var2, vj1Var2, (byte) 2));
                    vq7Var.T0 = gd9Var2;
                    gd9Var = gd9Var2;
                } else {
                    vq7Var = vq7Var2;
                }
                im1 im1VarF12 = vq7Var.f1();
                if (gd9Var.i == null) {
                    gd9Var.i = rr5.Y(im1VarF12, null, null, new dl8((Object) gd9Var, ek1Var, (byte) 5), 3);
                }
            } else {
                vq7Var = vq7Var2;
            }
            gd9 gd9Var3 = vq7Var.T0;
            if (gd9Var3 != null) {
                gd9Var3.n(jn6Var, kn6Var, j);
            }
        }
    }

    @Override // defpackage.e54
    public final boolean S(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        if (!this.w0 || ((!q42.u(i52.y(keyEvent), 399431958528L) && !q42.u(keyEvent.getKeyCode() << 32, 395136991232L)) || i52.D(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z = this.V0.d == q26.X;
        dj1 dj1Var = this.Y0;
        if (z) {
            int iS1 = (int) (dj1Var.s1() & 4294967295L);
            float f = q42.u(((long) keyEvent.getKeyCode()) << 32, 395136991232L) ? iS1 : -iS1;
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f) << 32;
            jFloatToRawIntBits2 = Float.floatToRawIntBits(f) & 4294967295L;
        } else {
            int iS12 = (int) (dj1Var.s1() >> 32);
            jFloatToRawIntBits = Float.floatToRawIntBits(q42.u(((long) keyEvent.getKeyCode()) << 32, 395136991232L) ? iS12 : -iS12) << 32;
            jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f) & 4294967295L;
        }
        rr5.Y(f1(), null, null, new h3(this, jFloatToRawIntBits | jFloatToRawIntBits2, null, (byte) 1), 3);
        return true;
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        if (this.w0 && (this.Q0 == null || this.R0 == null)) {
            this.Q0 = new w0(this, (byte) 1);
            this.R0 = new h3(this, null);
        }
        w0 w0Var = this.Q0;
        if (w0Var != null) {
            v44[] v44VarArr = uw7.a;
            ww7Var.a(kw7.d, new u3(null, w0Var));
        }
        h3 h3Var = this.R0;
        if (h3Var != null) {
            v44[] v44VarArr2 = uw7.a;
            ww7Var.a(kw7.e, h3Var);
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        ln5 ln5Var = this.S0;
        if (ln5Var != null) {
            ln5Var.d = eh9.A0(this).C0;
        }
        gd9 gd9Var = this.T0;
        if (gd9Var != null) {
            gd9Var.d = eh9.A0(this).C0;
        }
        if (this.r0) {
            r02 r02Var = eh9.A0(this).C0;
            cw1 cw1Var = this.U0;
            cw1Var.getClass();
            cw1Var.a = new jt1(new tc7(r02Var));
        }
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        Z();
        ln5 ln5Var = this.S0;
        if (ln5Var != null) {
            ln5Var.d = eh9.A0(this).C0;
        }
        gd9 gd9Var = this.T0;
        if (gd9Var != null) {
            gd9Var.d = eh9.A0(this).C0;
        }
        Z();
        if (this.r0) {
            r02 r02Var = eh9.A0(this).C0;
            cw1 cw1Var = this.U0;
            cw1Var.getClass();
            cw1Var.a = new jt1(new tc7(r02Var));
        }
    }

    @Override // defpackage.t82
    public final Object v1(yb ybVar, re reVar) {
        er7 er7Var = this.V0;
        Object objG = er7Var.g(fr5.Y, new ys5((Object) ybVar, (Object) er7Var, (ek1) null, (byte) 22), reVar);
        return objG == jm1.X ? objG : dj9.a;
    }

    @Override // defpackage.e54
    public final boolean z(KeyEvent keyEvent) {
        return false;
    }
}
