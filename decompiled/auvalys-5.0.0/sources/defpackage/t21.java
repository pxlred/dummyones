package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class t21 extends s0 {
    public rn6 O0;
    public jp3 P0;

    @Override // defpackage.rp3
    public final void F0() {
        I1(true);
    }

    public final void I1(boolean z) {
        if (z) {
            this.P0 = null;
        } else {
            this.O0 = null;
        }
        y1(z);
        this.E0 = "idle";
    }

    @Override // defpackage.s0, defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        super.P(jn6Var, kn6Var, j);
        if (kn6Var != kn6.Y) {
            if (kn6Var == kn6.Z) {
                if (this.O0 != null) {
                    List list = jn6Var.a;
                    int size = list.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        rn6 rn6Var = (rn6) list.get(i);
                        if (rn6Var.c() && rn6Var != this.O0) {
                            I1(false);
                            break;
                        }
                        i++;
                    }
                }
                if (tt3.o0(this.E0, "recognized")) {
                    this.E0 = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.O0 == null) {
            if (ly8.f(jn6Var, true, false)) {
                rn6 rn6Var2 = (rn6) jn6Var.a.get(0);
                rn6Var2.a();
                this.O0 = rn6Var2;
                if (this.z0) {
                    this.E0 = "waiting";
                    B1(rn6Var2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = jn6Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!s22.r((rn6) list2.get(i2))) {
                long jX1 = x1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    rn6 rn6Var3 = (rn6) list2.get(i3);
                    if (rn6Var3.c() || s22.P(rn6Var3, j, jX1)) {
                        I1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((rn6) list2.get(0)).a();
        if (this.z0) {
            this.E0 = "recognized";
            rn6 rn6Var4 = this.O0;
            rn6Var4.getClass();
            z1(rn6Var4.c, false);
            G1();
        }
        this.O0 = null;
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

    @Override // defpackage.rp3
    public final void u0(yy2 yy2Var, kn6 kn6Var) {
        ArrayList arrayList = (ArrayList) yy2Var.Z;
        C1();
        if (this.z0 && this.D0 == null) {
            w33 w33Var = new w33(this);
            r1(w33Var);
            this.D0 = w33Var;
        }
        int i = 0;
        if (kn6Var != kn6.Y) {
            if (kn6Var == kn6.Z) {
                if (this.P0 != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        jp3 jp3Var = (jp3) arrayList.get(i);
                        if (jp3Var.j && jp3Var != this.P0) {
                            I1(true);
                            break;
                        }
                        i++;
                    }
                }
                if (tt3.o0(this.E0, "recognized")) {
                    this.E0 = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.P0 == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                jp3 jp3Var2 = (jp3) arrayList.get(i2);
                if (!jp3Var2.h && jp3Var2.d) {
                    jp3 jp3Var3 = (jp3) arrayList.get(0);
                    jp3Var3.j = true;
                    this.P0 = jp3Var3;
                    if (this.z0) {
                        this.E0 = "waiting";
                        A1(jp3Var3);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            jp3 jp3Var4 = (jp3) arrayList.get(i3);
            if (jp3Var4.j || !jp3Var4.h || jp3Var4.d) {
                float fG = ((cu9) dt1.M(this, jg1.v)).g();
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    jp3 jp3Var5 = (jp3) arrayList.get(i4);
                    long j = jp3Var5.c;
                    jp3 jp3Var6 = this.P0;
                    jp3Var6.getClass();
                    boolean z = Math.abs(dy5.d(dy5.e(j, jp3Var6.c))) > fG;
                    if (jp3Var5.j || z) {
                        I1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((jp3) arrayList.get(0)).j = true;
        if (this.z0) {
            this.E0 = "recognized";
            jp3 jp3Var7 = this.P0;
            jp3Var7.getClass();
            z1(jp3Var7.c, true);
            G1();
        }
        this.P0 = null;
    }
}
