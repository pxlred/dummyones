package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c94 implements kq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ wq7 c;

    public /* synthetic */ c94(kq7 kq7Var, wq7 wq7Var, byte b) {
        this.a = b;
        this.c = wq7Var;
        this.b = kq7Var;
    }

    @Override // defpackage.kq7
    public final float a(float f) {
        switch (this.a) {
        }
        return this.b.a(f);
    }

    public final int b(int i) {
        Object obj;
        byte b = this.a;
        Integer numValueOf = null;
        Object obj2 = null;
        numValueOf = null;
        wq7 wq7Var = this.c;
        switch (b) {
            case 0:
                k94 k94Var = (k94) wq7Var;
                x84 x84VarI = k94Var.i();
                if (x84VarI.p.isEmpty()) {
                    return 0;
                }
                int iG = k94Var.g();
                if (i > e() || iG > i) {
                    int i2 = ((x84) k94Var.d.getValue()).j;
                    return (((((i2 - 1) * (i < k94Var.g() ? -1 : 1)) + (i - k94Var.g())) / i2) * x32.U(x84VarI)) - k94Var.h();
                }
                List list = x84VarI.p;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        obj = list.get(i3);
                        if (((y84) obj).a != i) {
                            i3++;
                        }
                    } else {
                        obj = null;
                    }
                }
                y84 y84Var = (y84) obj;
                if (x84VarI.t == q26.X) {
                    if (y84Var != null) {
                        numValueOf = Integer.valueOf((int) (y84Var.w & 4294967295L));
                    }
                } else if (y84Var != null) {
                    numValueOf = Integer.valueOf((int) (y84Var.w >> 32));
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            case 1:
                wb4 wb4Var = (wb4) wq7Var;
                qb4 qb4VarJ = wb4Var.j();
                if (qb4VarJ.l.isEmpty()) {
                    return 0;
                }
                int iH = wb4Var.h();
                if (i > e() || iH > i) {
                    return ((i - wb4Var.h()) * y12.x0(qb4VarJ)) - wb4Var.i();
                }
                List list2 = qb4VarJ.l;
                int size2 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        Object obj3 = list2.get(i4);
                        if (((rb4) obj3).a == i) {
                            obj2 = obj3;
                        } else {
                            i4++;
                        }
                    }
                }
                rb4 rb4Var = (rb4) obj2;
                if (rb4Var != null) {
                    return rb4Var.p;
                }
                return 0;
            default:
                v66 v66Var = (v66) wq7Var;
                return (int) (v62.C(t32.s(v66Var) + k75.m0(((v66Var.p() * (i - v66Var.k())) - (v66Var.l() * v66Var.p())) + 0.0f), v66Var.h, v66Var.g) - t32.s(v66Var));
        }
    }

    public final int c() {
        byte b = this.a;
        wq7 wq7Var = this.c;
        switch (b) {
            case 0:
                return ((k94) wq7Var).g();
            case 1:
                return ((wb4) wq7Var).h();
            default:
                return ((v66) wq7Var).e;
        }
    }

    public final int d() {
        byte b = this.a;
        wq7 wq7Var = this.c;
        switch (b) {
            case 0:
                return ((k94) wq7Var).h();
            case 1:
                return ((wb4) wq7Var).i();
            default:
                return ((v66) wq7Var).f;
        }
    }

    public final int e() {
        byte b = this.a;
        wq7 wq7Var = this.c;
        switch (b) {
            case 0:
                y84 y84Var = (y84) i81.S0(((k94) wq7Var).i().p);
                if (y84Var != null) {
                    return y84Var.a;
                }
                return 0;
            case 1:
                rb4 rb4Var = (rb4) i81.S0(((wb4) wq7Var).j().l);
                if (rb4Var != null) {
                    return rb4Var.a;
                }
                return 0;
            default:
                return ((f85) i81.R0(((v66) wq7Var).m().a)).a;
        }
    }

    public final void f(int i) {
        byte b = this.a;
        wq7 wq7Var = this.c;
        switch (b) {
            case 0:
                ((k94) wq7Var).k(i);
                break;
            case 1:
                ((wb4) wq7Var).m(i);
                break;
            default:
                v66 v66Var = (v66) wq7Var;
                float fP = v66Var.p();
                v66Var.u(fP != 0.0f ? 0.0f / fP : 0.0f, i, true);
                break;
        }
    }
}
