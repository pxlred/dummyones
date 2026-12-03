package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uu7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pv7 Y;

    public /* synthetic */ uu7(pv7 pv7Var, byte b) {
        this.X = b;
        this.Y = pv7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        fu7 fu7Var;
        fu7 fu7Var2;
        nu7 nu7VarH;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pv7 pv7Var = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                if (pv7Var.X.a().b(((Long) obj).longValue())) {
                    pv7Var.q0.setValue(dj9Var);
                    pv7Var.r();
                    pv7Var.t();
                    break;
                }
                break;
            case 2:
                if (pv7Var.X.a().b(((Long) obj).longValue())) {
                    pv7Var.l();
                    pv7Var.o(null);
                    break;
                }
                break;
            case 3:
                long jLongValue = ((Long) obj).longValue();
                nu7 nu7VarH2 = pv7Var.h();
                if (nu7VarH2 != null && (fu7Var2 = nu7VarH2.a) != null && jLongValue == fu7Var2.c) {
                    pv7Var.r0.setValue(null);
                }
                nu7 nu7VarH3 = pv7Var.h();
                if (nu7VarH3 != null && (fu7Var = nu7VarH3.b) != null && jLongValue == fu7Var.c) {
                    pv7Var.s0.setValue(null);
                }
                if (pv7Var.X.a().b(jLongValue)) {
                    pv7Var.t();
                }
                ta4 ta4Var = (ta4) pv7Var.z0.g(jLongValue);
                if (ta4Var != null) {
                    ta4Var.b();
                    break;
                }
                break;
            case 4:
                x64 x64Var = (x64) obj;
                qc7 qc7Var = (qc7) pv7Var.n0.getValue();
                if (qc7Var != null) {
                    x64 x64Var2 = pv7Var.p0;
                    if (x64Var2 == null) {
                        jq3.d("Required value was null.");
                        ju1.j();
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 5:
                x64 x64Var3 = (x64) obj;
                hw7 hw7Var = pv7Var.X;
                pv7Var.p0 = x64Var3;
                if (x64Var3 != null && x64Var3.N() && (nu7VarH = pv7Var.h()) != null && hw7Var.a().e == 0) {
                    ArrayList arrayListE = hw7Var.e(pv7Var.m());
                    if (!arrayListE.isEmpty()) {
                        hw7Var.k.setValue(o32.y(nu7VarH, arrayListE, new fs7((byte) 10), new hs7((byte) 3), new so5(nu7VarH, (byte) 1)));
                    }
                    kv2.a(pv7Var.l0);
                }
                if (((Boolean) pv7Var.m0.getValue()).booleanValue() && pv7Var.h() != null) {
                    dy5 dy5Var = x64Var3 != null ? new dy5(x64Var3.l(0L)) : null;
                    if (!tt3.o0(pv7Var.o0, dy5Var)) {
                        pv7Var.o0 = dy5Var;
                        pv7Var.r();
                        pv7Var.t();
                        break;
                    }
                }
                break;
            case 6:
                e86 e86Var = pv7Var.m0;
                ov2 ov2Var = (ov2) obj;
                if (!ov2Var.a() && ((Boolean) e86Var.getValue()).booleanValue()) {
                    pv7Var.l();
                }
                e86Var.setValue(Boolean.valueOf(ov2Var.a()));
                break;
            case 7:
                pv7Var.n(((Boolean) obj).booleanValue());
                break;
            default:
                pv7Var.o((nu7) obj);
                break;
        }
        return dj9Var;
    }
}
