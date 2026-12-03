package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e90 extends kl5 implements h74, m92, ow7, un6, nl5, g86, v64, d53, eu2, iv2, mv2, q46, og0 {
    public jl5 s0;

    @Override // defpackage.d53
    public final void A0(yv5 yv5Var) {
        this.s0.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f74) jl5Var).j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, h85.X, i85.Y, (byte) 1), ri1.b(0, i, 0, 0, 13)).a();
    }

    @Override // defpackage.q46
    public final boolean K() {
        return this.r0;
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        r74Var.d();
    }

    @Override // defpackage.g86
    public final Object N(r02 r02Var, Object obj) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f86) jl5Var).d();
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f74) jl5Var).j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, h85.X, i85.X, (byte) 1), ri1.b(0, 0, 0, i, 7)).b();
    }

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        aj0 aj0Var = ((yn6) jl5Var).e;
        yn6 yn6Var = (yn6) aj0Var.h0;
        List list = jn6Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            rn6 rn6Var = (rn6) list.get(i);
            if (s22.q(rn6Var) || s22.s(rn6Var)) {
                z = false;
                break;
            }
        }
        z = true;
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((rn6) list.get(i2)).c()) {
                z2 = false;
                break;
            }
        }
        z2 = true;
        if (yn6Var.d) {
            z3 = true;
        } else {
            int size3 = list.size();
            int i3 = 0;
            while (true) {
                if (i3 < size3) {
                    rn6 rn6Var2 = (rn6) list.get(i3);
                    if (s22.q(rn6Var2) || s22.s(rn6Var2)) {
                        break;
                    } else {
                        i3++;
                    }
                } else if (z2) {
                    break;
                } else {
                    z3 = false;
                }
            }
            z3 = true;
        }
        wn6 wn6Var = (wn6) aj0Var.Y;
        wn6 wn6Var2 = wn6.Z;
        kn6 kn6Var2 = kn6.Z;
        if (wn6Var != wn6Var2) {
            if (kn6Var == kn6.X && z3) {
                aj0Var.Z = jn6Var;
                aj0Var.j0(jn6Var, !z || yn6Var.d);
            }
            if (kn6Var == kn6.Y && z && jn6Var == ((jn6) aj0Var.Z) && yn6Var.d) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((rn6) list.get(i4)).a();
                }
            }
            if (kn6Var == kn6Var2 && !z3 && jn6Var != ((jn6) aj0Var.Z)) {
                aj0Var.j0(jn6Var, true);
            }
        }
        if (kn6Var == kn6Var2) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    aj0Var.Y = wn6.X;
                    ((yn6) aj0Var.h0).d = false;
                    aj0Var.Z = null;
                    break;
                } else if (!s22.s((rn6) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (jn6Var == ((jn6) aj0Var.Z) && z) {
                int size6 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        break;
                    }
                    if (!((rn6) list.get(i6)).c()) {
                        i6++;
                    } else if (!yn6Var.d) {
                        aj0Var.w1(jn6Var);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((rn6) list.get(i7)).a();
                }
            }
        }
    }

    @Override // defpackage.un6
    public final boolean Q0() {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        ((yn6) jl5Var).e.getClass();
        return true;
    }

    @Override // defpackage.iv2
    public final void R(ev2 ev2Var) {
        jl5 jl5Var = this.s0;
        gq3.b("applyFocusProperties called on wrong node");
        jl5Var.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.eu2
    public final void U(ov2 ov2Var) {
        jl5 jl5Var = this.s0;
        gq3.b("onFocusEvent called on wrong node");
        jl5Var.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.un6
    public final void Z() {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        aj0 aj0Var = ((yn6) jl5Var).e;
        wn6 wn6Var = (wn6) aj0Var.Y;
        yn6 yn6Var = (yn6) aj0Var.h0;
        if (wn6Var == wn6.Y) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            ((fm) yn6Var.e()).b(motionEventObtain);
            motionEventObtain.recycle();
            aj0Var.Y = wn6.X;
            yn6Var.d = false;
            aj0Var.Z = null;
        }
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        lw7 lw7VarF = ((mw7) jl5Var).f();
        ww7Var.getClass();
        lw7 lw7Var = (lw7) ww7Var;
        tq5 tq5Var = lw7Var.X;
        if (lw7VarF.Z) {
            lw7Var.Z = true;
        }
        if (lw7VarF.h0) {
            lw7Var.h0 = true;
        }
        tq5 tq5Var2 = lw7VarF.X;
        Object[] objArr = tq5Var2.b;
        Object[] objArr2 = tq5Var2.c;
        long[] jArr = tq5Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        vw7 vw7Var = (vw7) obj;
                        if (!tq5Var.b(vw7Var)) {
                            tq5Var.m(vw7Var, obj2);
                        } else if (obj2 instanceof u3) {
                            Object objG = tq5Var.g(vw7Var);
                            objG.getClass();
                            u3 u3Var = (u3) objG;
                            String str = u3Var.a;
                            if (str == null) {
                                str = ((u3) obj2).a;
                            }
                            w13 w13Var = u3Var.b;
                            if (w13Var == null) {
                                w13Var = ((u3) obj2).b;
                            }
                            tq5Var.m(vw7Var, new u3(str, w13Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.og0
    public final r02 a() {
        return eh9.A0(this).C0;
    }

    @Override // defpackage.og0
    public final long b() {
        return y32.e0(eh9.x0(this, 128).Z);
    }

    @Override // defpackage.m92
    public final void f0() {
        y12.i0(this);
    }

    @Override // defpackage.un6
    public final void g0() {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        ((yn6) jl5Var).e.getClass();
    }

    @Override // defpackage.og0
    public final y64 getLayoutDirection() {
        return eh9.A0(this).D0;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f74) jl5Var).j(e85Var, x75Var, j);
    }

    @Override // defpackage.kl5
    public final void j1() {
        r1(true);
    }

    @Override // defpackage.kl5
    public final void k1() {
        if (!this.r0) {
            gq3.b("unInitializeModifier called on unattached node");
        }
        if ((this.Z & 8) != 0) {
            ((rg) eh9.B0(this)).y();
        }
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        if (this.s0 instanceof yn6) {
            Z();
        }
    }

    @Override // defpackage.nl5
    public final q42 r0() {
        return ie2.k0;
    }

    public final void r1(boolean z) {
        if (!this.r0) {
            gq3.b("initializeModifier called on unattached node");
        }
        jl5 jl5Var = this.s0;
        if ((this.Z & 4) != 0 && !z) {
            eh9.x0(this, 2).I1();
        }
        if ((this.Z & 2) != 0) {
            wx8 wx8Var = (wx8) eh9.A0(this).J0.f;
            wx8Var.getClass();
            if (wx8Var.s0) {
                yv5 yv5Var = this.l0;
                yv5Var.getClass();
                ((j74) yv5Var).e2(this);
                o46 o46Var = yv5Var.X0;
                if (o46Var != null) {
                    ((y63) o46Var).c();
                }
            }
            if (!z) {
                eh9.x0(this, 2).I1();
                eh9.A0(this).E();
            }
        }
        if (jl5Var instanceof i94) {
            i94 i94Var = (i94) jl5Var;
            p74 p74VarA0 = eh9.A0(this);
            switch (i94Var.b) {
                case 0:
                    ((k94) i94Var.c).i = p74VarA0;
                    break;
                case 1:
                    ((wb4) i94Var.c).l = p74VarA0;
                    break;
                default:
                    ((v66) i94Var.c).x.setValue(p74VarA0);
                    break;
            }
        }
        int i = this.Z;
        if ((i & 16) != 0 && (jl5Var instanceof yn6)) {
            ((yn6) jl5Var).e.X = this.l0;
        }
        if ((i & 8) != 0) {
            ((rg) eh9.B0(this)).y();
        }
    }

    public final String toString() {
        return this.s0.toString();
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f74) jl5Var).j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, h85.Y, i85.X, (byte) 1), ri1.b(0, 0, 0, i, 7)).b();
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        jl5 jl5Var = this.s0;
        jl5Var.getClass();
        return ((f74) jl5Var).j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, h85.Y, i85.Y, (byte) 1), ri1.b(0, i, 0, 0, 13)).a();
    }

    @Override // defpackage.v64
    public final void D(x64 x64Var) {
    }

    @Override // defpackage.v64, defpackage.g85
    public final void d(long j) {
    }
}
