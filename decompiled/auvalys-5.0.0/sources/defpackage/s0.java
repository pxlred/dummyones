package defpackage;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s0 extends c02 implements un6, e54, ow7, gg1, sx5, rp3, v33 {
    public f13 A0;
    public final xv2 B0;
    public ep3 C0;
    public w33 D0;
    public String E0 = "idle";
    public b02 F0;
    public gv6 G0;
    public ff3 H0;
    public final eq5 I0;
    public long J0;
    public gv6 K0;
    public aq5 L0;
    public boolean M0;
    public yi8 N0;
    public aq5 u0;
    public ep3 v0;
    public boolean w0;
    public String x0;
    public zi7 y0;
    public boolean z0;

    public s0(aq5 aq5Var, ep3 ep3Var, boolean z, boolean z2, String str, zi7 zi7Var, f13 f13Var) {
        this.u0 = aq5Var;
        this.v0 = ep3Var;
        this.w0 = z;
        this.x0 = str;
        this.y0 = zi7Var;
        this.z0 = z2;
        this.A0 = f13Var;
        this.B0 = new xv2(aq5Var, 0, new l0(1, this, s0.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        eq5 eq5Var = xx4.a;
        this.I0 = new eq5();
        this.J0 = 0L;
        aq5 aq5Var2 = this.u0;
        this.L0 = aq5Var2;
        this.M0 = aq5Var2 == null;
    }

    public final void A1(jp3 jp3Var) {
        aq5 aq5Var = this.u0;
        if (aq5Var != null) {
            gv6 gv6Var = new gv6(jp3Var.c);
            ek1 ek1Var = null;
            if (v1()) {
                this.N0 = rr5.Y(f1(), null, null, new p0(aq5Var, gv6Var, this, ek1Var, (byte) 0), 3);
            } else {
                this.K0 = gv6Var;
                rr5.Y(f1(), null, null, new o0(aq5Var, gv6Var, ek1Var, (byte) 1), 3);
            }
        }
    }

    public final void B1(rn6 rn6Var) {
        aq5 aq5Var = this.u0;
        if (aq5Var != null) {
            gv6 gv6Var = new gv6(rn6Var.c);
            ek1 ek1Var = null;
            if (v1()) {
                this.N0 = rr5.Y(f1(), null, null, new p0(aq5Var, gv6Var, this, ek1Var, (byte) 1), 3);
            } else {
                this.G0 = gv6Var;
                rr5.Y(f1(), null, null, new o0(aq5Var, gv6Var, ek1Var, (byte) 2), 3);
            }
        }
    }

    public final void C1() {
        if (this.F0 != null) {
            return;
        }
        ep3 ep3Var = this.w0 ? this.C0 : this.v0;
        if (ep3Var != null) {
            aq5 aq5Var = this.u0;
            if (aq5Var == null) {
                aq5Var = new aq5();
                this.u0 = aq5Var;
            }
            this.B0.v1(aq5Var);
            aq5 aq5Var2 = this.u0;
            aq5Var2.getClass();
            b02 b02VarA = ep3Var.a(aq5Var2);
            r1(b02VarA);
            this.F0 = b02VarA;
        }
    }

    public boolean E1(KeyEvent keyEvent) {
        return false;
    }

    public void F1(KeyEvent keyEvent) {
        G1();
    }

    public final void G1() {
        ud8 ud8Var = (ud8) dt1.M(this, jg1.x);
        if (ud8Var != null) {
            ud8Var.a();
        }
        this.A0.a();
    }

    public final void H1(aq5 aq5Var, ep3 ep3Var, boolean z, boolean z2, String str, zi7 zi7Var, f13 f13Var) {
        boolean z3;
        boolean z4;
        b02 b02Var;
        boolean z5 = true;
        if (tt3.o0(this.L0, aq5Var)) {
            z3 = false;
        } else {
            w1();
            this.L0 = aq5Var;
            this.u0 = aq5Var;
            z3 = true;
        }
        if (!tt3.o0(this.v0, ep3Var)) {
            this.v0 = ep3Var;
            z3 = true;
        }
        if (this.w0 != z) {
            this.w0 = z;
            if (z) {
                J0();
            }
            z3 = true;
        }
        boolean z6 = this.z0;
        xv2 xv2Var = this.B0;
        if (z6 != z2) {
            if (z2) {
                r1(xv2Var);
            } else {
                s1(xv2Var);
                w1();
            }
            y32.L(this);
            if (!z2) {
                b02 b02Var2 = this.D0;
                if (b02Var2 != null) {
                    s1(b02Var2);
                }
                this.D0 = null;
                this.E0 = "idle";
            }
            this.z0 = z2;
        }
        if (!tt3.o0(this.x0, str)) {
            this.x0 = str;
            y32.L(this);
        }
        if (!tt3.o0(this.y0, zi7Var)) {
            this.y0 = zi7Var;
            y32.L(this);
        }
        this.A0 = f13Var;
        boolean z7 = this.M0;
        aq5 aq5Var2 = this.L0;
        if (z7 == (aq5Var2 == null)) {
            z5 = z3;
            z4 = z7;
        } else {
            z4 = aq5Var2 == null;
            this.M0 = z4;
            if (z4 || this.F0 != null) {
                z7 = z4;
                z5 = z3;
                z4 = z7;
            }
        }
        if (z5 && ((b02Var = this.F0) != null || !z4)) {
            if (b02Var != null) {
                s1(b02Var);
            }
            this.F0 = null;
            C1();
        }
        xv2Var.v1(this.u0);
    }

    @Override // defpackage.sx5
    public final void J0() {
        if (this.w0) {
            f72.P(this, new j0(this, (byte) 0));
        }
    }

    @Override // defpackage.un6
    public void P(jn6 jn6Var, kn6 kn6Var, long j) {
        long jC = y32.C(j);
        this.J0 = (Float.floatToRawIntBits((int) (jC & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (jC >> 32)) << 32);
        C1();
        if (this.z0) {
            if (this.D0 == null) {
                w33 w33Var = new w33(this);
                r1(w33Var);
                this.D0 = w33Var;
            }
            if (kn6Var == kn6.Y) {
                int i = jn6Var.f;
                ek1 ek1Var = null;
                if (i == 4) {
                    rr5.Y(f1(), null, null, new r0(this, ek1Var, (byte) 0), 3);
                } else if (i == 5) {
                    rr5.Y(f1(), null, null, new r0(this, ek1Var, (byte) 1), 3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0077 A[RETURN] */
    @Override // defpackage.e54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S(KeyEvent keyEvent) {
        boolean z;
        C1();
        long jY = i52.y(keyEvent);
        boolean z2 = this.z0;
        byte b = 3;
        ek1 ek1Var = null;
        eq5 eq5Var = this.I0;
        if (z2) {
            byte b2 = 2;
            if (i52.D(keyEvent) == 2 && eh9.m0(keyEvent)) {
                if (eq5Var.b(jY)) {
                    z = false;
                } else {
                    gv6 gv6Var = new gv6(this.J0);
                    eq5Var.i(jY, gv6Var);
                    if (this.u0 != null) {
                        rr5.Y(f1(), null, null, new q0(this, gv6Var, ek1Var, b2), 3);
                    }
                    z = true;
                }
                return E1(keyEvent) || z;
            }
        }
        if (this.z0 && i52.D(keyEvent) == 1 && eh9.m0(keyEvent)) {
            gv6 gv6Var2 = (gv6) eq5Var.g(jY);
            if (gv6Var2 != null) {
                if (this.u0 != null) {
                    rr5.Y(f1(), null, null, new q0(this, gv6Var2, ek1Var, b), 3);
                }
                F1(keyEvent);
            }
            if (gv6Var2 != null) {
            }
        }
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        zi7 zi7Var = this.y0;
        if (zi7Var != null) {
            uw7.l(ww7Var, zi7Var.a);
        }
        String str = this.x0;
        j0 j0Var = new j0(this, (byte) 1);
        v44[] v44VarArr = uw7.a;
        ww7Var.a(kw7.b, new u3(str, j0Var));
        if (this.z0) {
            this.B0.Z0(ww7Var);
        } else {
            ww7Var.a(tw7.j, dj9.a);
        }
        u1(ww7Var);
    }

    @Override // defpackage.ow7
    public final boolean a1() {
        return true;
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.v33
    public final String i0() {
        return this.E0;
    }

    @Override // defpackage.kl5
    public final void j1() {
        J0();
        if (!this.M0) {
            C1();
        }
        if (this.z0) {
            r1(this.B0);
        }
    }

    @Override // defpackage.kl5
    public final void k1() {
        w1();
        if (this.L0 == null) {
            this.u0 = null;
        }
        b02 b02Var = this.F0;
        if (b02Var != null) {
            s1(b02Var);
        }
        this.F0 = null;
        w33 w33Var = this.D0;
        if (w33Var != null) {
            s1(w33Var);
        }
        this.D0 = null;
    }

    public final boolean v1() {
        ad7 ad7Var = new ad7();
        zl8.h(this, w33.t0, new mi0(new eg(ad7Var, (byte) 1), (byte) 6));
        if (ad7Var.X == null) {
            int i = u21.b;
            ViewParent parent = l6a.z(this).getParent();
            while (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (!viewGroup.shouldDelayChildPressedState()) {
                    parent = viewGroup.getParent();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w1() {
        aq5 aq5Var = this.u0;
        eq5 eq5Var = this.I0;
        if (aq5Var != null) {
            gv6 gv6Var = this.G0;
            if (gv6Var != null) {
                aq5Var.b(new fv6(gv6Var));
            }
            gv6 gv6Var2 = this.K0;
            if (gv6Var2 != null) {
                aq5Var.b(new fv6(gv6Var2));
            }
            ff3 ff3Var = this.H0;
            if (ff3Var != null) {
                aq5Var.b(new gf3(ff3Var));
            }
            Object[] objArr = eq5Var.c;
            long[] jArr = eq5Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                aq5Var.b(new fv6((gv6) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.G0 = null;
        this.K0 = null;
        this.H0 = null;
        eq5Var.a();
    }

    public final long x1(long j) {
        long jS0 = eh9.A0(this).C0.S0(((cu9) dt1.M(this, jg1.v)).e());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jS0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (jS0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    public final void y1(boolean z) {
        aq5 aq5Var = this.u0;
        if (aq5Var != null) {
            yi8 yi8Var = this.N0;
            ek1 ek1Var = null;
            if (yi8Var == null || !yi8Var.d()) {
                gv6 gv6Var = z ? this.K0 : this.G0;
                if (gv6Var != null) {
                    fv6 fv6Var = new fv6(gv6Var);
                    t14 t14Var = (t14) ((ck1) f1()).X.k0(u02.t0);
                    rr5.Y(f1(), null, null, new m0((Object) aq5Var, (Object) fv6Var, (Object) (t14Var != null ? t14Var.n0(new y(aq5Var, fv6Var, (byte) 2)) : null), ek1Var, (byte) 0), 3);
                }
            } else {
                yi8 yi8Var2 = this.N0;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
            }
            if (z) {
                this.K0 = null;
            } else {
                this.G0 = null;
            }
        }
    }

    @Override // defpackage.e54
    public final boolean z(KeyEvent keyEvent) {
        return false;
    }

    public final void z1(long j, boolean z) {
        aq5 aq5Var = this.u0;
        if (aq5Var != null) {
            yi8 yi8Var = this.N0;
            if (yi8Var == null || !yi8Var.d()) {
                gv6 gv6Var = z ? this.K0 : this.G0;
                if (gv6Var != null) {
                    rr5.Y(f1(), null, null, new o0(gv6Var, aq5Var, null), 3);
                }
            } else {
                yi8Var.j(null);
                rr5.Y(f1(), null, null, new n0((Object) yi8Var, j, aq5Var, (ek1) null, (byte) 0), 3);
            }
            if (z) {
                this.K0 = null;
            } else {
                this.G0 = null;
            }
        }
    }

    public void D1() {
    }

    public void u1(ww7 ww7Var) {
    }
}
