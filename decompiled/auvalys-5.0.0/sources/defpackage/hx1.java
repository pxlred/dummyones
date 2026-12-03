package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hx1 implements hf0 {
    public final v66 b;
    public final hf0 c;
    public final y64 d;

    public hx1(v66 v66Var, hf0 hf0Var, y64 y64Var) {
        this.b = v66Var;
        this.c = hf0Var;
        this.d = y64Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // defpackage.hf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f, float f2, float f3) {
        int iP;
        int iP2;
        int iP3;
        float fA = this.c.a(f, f2, f3);
        boolean z = false;
        if (f <= 0.0f) {
            float f4 = f + f2;
            Map map = vv9.a;
            if (f4 <= 1.0f) {
            }
        } else if (f + f2 > f3) {
            z = true;
        }
        float fAbs = Math.abs(fA);
        y64 y64Var = y64.Y;
        q26 q26Var = q26.Y;
        y64 y64Var2 = this.d;
        v66 v66Var = this.b;
        if (fAbs != 0.0f && z) {
            if (y64Var2 == y64Var && v66Var.m().e == q26Var) {
                iP3 = v66Var.p() + (-v66Var.f);
            } else {
                iP3 = v66Var.f;
            }
            float fP = iP3 * (-1.0f);
            while (fA > 0.0f && fP < fA) {
                fP += v66Var.p();
            }
            while (fA < 0.0f && fP > fA) {
                fP -= v66Var.p();
            }
            return fP;
        }
        int i = v66Var.f;
        e86 e86Var = v66Var.E;
        if (Math.abs(i) < 1.0E-6d) {
            return 0.0f;
        }
        if (y64Var2 == y64Var && v66Var.m().e == q26Var) {
            iP = v66Var.p() + (-v66Var.f);
        } else {
            iP = v66Var.f;
        }
        float f5 = iP * (-1.0f);
        if (y64Var2 == y64Var && v66Var.m().e == q26Var) {
            if (!((Boolean) e86Var.getValue()).booleanValue()) {
                iP2 = v66Var.p();
                f5 += iP2;
            }
        } else if (((Boolean) e86Var.getValue()).booleanValue()) {
            iP2 = v66Var.p();
            f5 += iP2;
        }
        return v62.A(f5, -f3, f3);
    }
}
