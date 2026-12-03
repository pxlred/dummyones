package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class va1 extends s0 {
    public f13 O0;
    public boolean P0;
    public final eq5 Q0;
    public final eq5 R0;
    public rn6 S0;
    public yi8 T0;
    public yi8 U0;
    public boolean V0;
    public boolean W0;
    public long X0;
    public boolean Y0;
    public jp3 Z0;
    public yi8 a1;
    public yi8 b1;
    public boolean c1;
    public boolean d1;
    public long e1;
    public boolean f1;

    public va1(f13 f13Var, f13 f13Var2, ep3 ep3Var, aq5 aq5Var, zi7 zi7Var, String str, boolean z, boolean z2) {
        super(aq5Var, ep3Var, z, z2, str, zi7Var, f13Var);
        this.O0 = f13Var2;
        this.P0 = true;
        eq5 eq5Var = xx4.a;
        this.Q0 = new eq5();
        this.R0 = new eq5();
        this.X0 = -1L;
        this.e1 = -1L;
    }

    @Override // defpackage.s0
    public final void D1() {
        L1();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // defpackage.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E1(KeyEvent keyEvent) {
        boolean z;
        long jY = i52.y(keyEvent);
        ek1 ek1Var = null;
        if (this.O0 != null) {
            eq5 eq5Var = this.Q0;
            if (eq5Var.e(jY) == null) {
                eq5Var.i(jY, rr5.Y(f1(), null, null, new ua1(this, ek1Var, (byte) 2), 3));
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.rp3
    public final void F0() {
        I1(true);
    }

    @Override // defpackage.s0
    public final void F1(KeyEvent keyEvent) {
        long jY = i52.y(keyEvent);
        eq5 eq5Var = this.Q0;
        boolean z = false;
        if (eq5Var.e(jY) != null) {
            t14 t14Var = (t14) eq5Var.e(jY);
            if (t14Var != null) {
                if (t14Var.d()) {
                    t14Var.j(null);
                } else {
                    z = true;
                }
            }
            eq5Var.g(jY);
        }
        if (z) {
            return;
        }
        G1();
    }

    public final void I1(boolean z) {
        if (z) {
            this.Z0 = null;
            yi8 yi8Var = this.a1;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            this.a1 = null;
            yi8 yi8Var2 = this.b1;
            if (yi8Var2 != null) {
                yi8Var2.j(null);
            }
            this.b1 = null;
            this.c1 = false;
            this.d1 = false;
            this.e1 = -1L;
            this.f1 = false;
        } else {
            this.S0 = null;
            yi8 yi8Var3 = this.T0;
            if (yi8Var3 != null) {
                yi8Var3.j(null);
            }
            this.T0 = null;
            yi8 yi8Var4 = this.U0;
            if (yi8Var4 != null) {
                yi8Var4.j(null);
            }
            this.U0 = null;
            this.V0 = false;
            this.W0 = false;
            this.X0 = -1L;
            this.Y0 = false;
        }
        y1(z);
    }

    public final void J1(long j, jp3 jp3Var) {
        if (this.z0 && !this.f1) {
            z1(jp3Var.c, true);
            this.e1 = j;
            if (!this.d1 && !this.c1) {
                G1();
            }
        }
        this.Z0 = null;
        this.f1 = false;
        this.c1 = false;
        yi8 yi8Var = this.a1;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.a1 = null;
        this.d1 = false;
    }

    public final void K1(long j, rn6 rn6Var) {
        if (this.z0 && !this.Y0) {
            z1(rn6Var.c, false);
            this.X0 = j;
            if (!this.W0 && !this.V0) {
                G1();
            }
        }
        this.S0 = null;
        this.Y0 = false;
        this.V0 = false;
        yi8 yi8Var = this.T0;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.T0 = null;
        this.W0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1() {
        char c;
        long j;
        long j2;
        char c2;
        eq5 eq5Var = this.Q0;
        Object[] objArr = eq5Var.c;
        long[] jArr = eq5Var.a;
        int length = jArr.length - 2;
        char c3 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            c2 = c3;
                            ((t14) objArr[(i << 3) + i3]).j(null);
                        } else {
                            c2 = c3;
                        }
                        j3 >>= 8;
                        i3++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c3;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        eq5Var.a();
        eq5 eq5Var2 = this.R0;
        Object[] objArr2 = eq5Var2.c;
        long[] jArr2 = eq5Var2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((ta1) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 == length2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        eq5Var2.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s0, defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        super.P(jn6Var, kn6Var, j);
        Object[] objArr = 0;
        if (kn6Var != kn6.Y) {
            if (kn6Var != kn6.Z || this.S0 == null || this.W0) {
                return;
            }
            List list = jn6Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                rn6 rn6Var = (rn6) list.get(i);
                if (rn6Var.c() && rn6Var != this.S0) {
                    I1(false);
                    return;
                }
            }
            return;
        }
        ek1 ek1Var = null;
        if (this.S0 == null) {
            if (ly8.f(jn6Var, true, false)) {
                rn6 rn6Var2 = (rn6) jn6Var.a.get(0);
                rn6Var2.a();
                this.S0 = rn6Var2;
                if (this.z0) {
                    yi8 yi8Var = this.U0;
                    if (yi8Var != null && yi8Var.d()) {
                        if (rn6Var2.b - this.X0 < ((cu9) dt1.M(this, jg1.v)).b()) {
                            this.Y0 = true;
                            return;
                        }
                        this.V0 = true;
                        yi8 yi8Var2 = this.U0;
                        if (yi8Var2 != null) {
                            yi8Var2.j(null);
                        }
                        this.U0 = null;
                    }
                    this.W0 = false;
                    B1(rn6Var2);
                    if (this.O0 != null) {
                        this.T0 = rr5.Y(f1(), null, null, new ua1(this, ek1Var, objArr == true ? 1 : 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Object[] objArr2 = jn6Var.c == 2;
        List list2 = jn6Var.a;
        if (objArr2 != false && !this.W0 && this.z0 && this.O0 != null) {
            yi8 yi8Var3 = this.T0;
            if (yi8Var3 != null) {
                yi8Var3.j(null);
            }
            this.T0 = null;
            f13 f13Var = this.O0;
            if (f13Var != null) {
                f13Var.a();
            }
            if (this.P0) {
                ((de6) ((z83) dt1.M(this, jg1.m))).a(0);
            }
            this.W0 = true;
        }
        if (this.W0) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!s22.s((rn6) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((rn6) list2.get(i3)).a();
                    }
                    return;
                }
            }
            rn6 rn6Var3 = (rn6) list2.get(0);
            rn6Var3.a();
            long j2 = rn6Var3.b;
            rn6 rn6Var4 = this.S0;
            rn6Var4.getClass();
            K1(j2, rn6Var4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!s22.r((rn6) list2.get(i4))) {
                long jX1 = x1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    rn6 rn6Var5 = (rn6) list2.get(i5);
                    if (rn6Var5.c() || s22.P(rn6Var5, j, jX1)) {
                        I1(false);
                        return;
                    }
                }
                return;
            }
        }
        rn6 rn6Var6 = (rn6) list2.get(0);
        rn6Var6.a();
        long j3 = rn6Var6.b;
        rn6 rn6Var7 = this.S0;
        rn6Var7.getClass();
        K1(j3, rn6Var7);
    }

    @Override // defpackage.un6
    public final void Z() {
        ff3 ff3Var;
        aq5 aq5Var = this.u0;
        if (aq5Var != null && (ff3Var = this.H0) != null) {
            aq5Var.b(new gf3(ff3Var));
        }
        this.H0 = null;
        I1(false);
    }

    @Override // defpackage.kl5
    public final void l1() {
        L1();
    }

    @Override // defpackage.rp3
    public final void u0(yy2 yy2Var, kn6 kn6Var) {
        ArrayList arrayList = (ArrayList) yy2Var.Z;
        C1();
        if (this.z0 && this.D0 == null) {
            w33 w33Var = new w33(this);
            r1(w33Var);
            this.D0 = w33Var;
        }
        byte b = 1;
        int i = 0;
        if (kn6Var != kn6.Y) {
            if (kn6Var != kn6.Z || this.Z0 == null || this.d1) {
                return;
            }
            int size = arrayList.size();
            while (i < size) {
                jp3 jp3Var = (jp3) arrayList.get(i);
                if (jp3Var.j && jp3Var != this.Z0) {
                    I1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.Z0 == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                jp3 jp3Var2 = (jp3) arrayList.get(i2);
                if (!jp3Var2.h && jp3Var2.d) {
                    jp3 jp3Var3 = (jp3) arrayList.get(0);
                    jp3Var3.j = true;
                    this.Z0 = jp3Var3;
                    if (this.z0) {
                        yi8 yi8Var = this.b1;
                        ek1 ek1Var = null;
                        if (yi8Var != null && yi8Var.d()) {
                            if (jp3Var3.b - this.e1 < ((cu9) dt1.M(this, jg1.v)).b()) {
                                this.f1 = true;
                                return;
                            }
                            this.c1 = true;
                            yi8 yi8Var2 = this.b1;
                            if (yi8Var2 != null) {
                                yi8Var2.j(null);
                            }
                            this.b1 = null;
                        }
                        this.d1 = false;
                        A1(jp3Var3);
                        if (this.O0 != null) {
                            this.a1 = rr5.Y(f1(), null, null, new ua1(this, ek1Var, b), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.d1) {
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                jp3 jp3Var4 = (jp3) arrayList.get(i3);
                if (!jp3Var4.h || jp3Var4.d) {
                    int size4 = arrayList.size();
                    while (i < size4) {
                        ((jp3) arrayList.get(i)).j = true;
                        i++;
                    }
                    return;
                }
            }
            jp3 jp3Var5 = (jp3) arrayList.get(0);
            jp3Var5.j = true;
            long j = jp3Var5.b;
            jp3 jp3Var6 = this.Z0;
            jp3Var6.getClass();
            J1(j, jp3Var6);
            return;
        }
        int size5 = arrayList.size();
        for (int i4 = 0; i4 < size5; i4++) {
            jp3 jp3Var7 = (jp3) arrayList.get(i4);
            if (jp3Var7.j || !jp3Var7.h || jp3Var7.d) {
                float fG = ((cu9) dt1.M(this, jg1.v)).g();
                int size6 = arrayList.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    jp3 jp3Var8 = (jp3) arrayList.get(i5);
                    long j2 = jp3Var8.c;
                    jp3 jp3Var9 = this.Z0;
                    jp3Var9.getClass();
                    boolean z = Math.abs(dy5.d(dy5.e(j2, jp3Var9.c))) > fG;
                    if (jp3Var8.j || z) {
                        I1(true);
                        return;
                    }
                }
                return;
            }
        }
        jp3 jp3Var10 = (jp3) arrayList.get(0);
        jp3Var10.j = true;
        long j3 = jp3Var10.b;
        jp3 jp3Var11 = this.Z0;
        jp3Var11.getClass();
        J1(j3, jp3Var11);
    }

    @Override // defpackage.s0
    public final void u1(ww7 ww7Var) {
        if (this.O0 != null) {
            uw7.d(ww7Var, null, new x6(this, (byte) 25));
        }
    }
}
