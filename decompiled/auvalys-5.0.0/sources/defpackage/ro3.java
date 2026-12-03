package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ro3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ so3 Y;

    public /* synthetic */ ro3(so3 so3Var, byte b) {
        this.X = b;
        this.Y = so3Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 1;
        so3 so3Var = this.Y;
        switch (b) {
            case 0:
                so3Var.w1(so3Var.K0);
                return ((ni0) obj).j(new ro3(so3Var, b2));
            default:
                r74 r74Var = (r74) obj;
                um umVar = so3Var.D0;
                float fFloatValue = umVar != null ? ((Number) umVar.e()).floatValue() : 0.0f;
                fj4 fj4Var = so3Var.F0;
                lt0 lt0Var = r74Var.X;
                lt0 lt0Var2 = r74Var.X;
                long jB = lt0Var.b();
                float fD0 = r74Var.D0(so3Var.z0);
                float[] fArr = so3Var.L0;
                fArr[0] = ((Number) so3Var.H0.a()).floatValue();
                fArr[1] = ((Number) so3Var.G0.a()).floatValue();
                fArr[2] = ((Number) so3Var.J0.a()).floatValue();
                fArr[3] = ((Number) so3Var.I0.a()).floatValue();
                fj4Var.a(jB, fD0, fArr, fFloatValue, fFloatValue > 0.0f ? so3Var.B0.h() : 0.0f, r74Var.D0(so3Var.y0), so3Var.w0, so3Var.x0);
                fj4 fj4Var2 = so3Var.F0;
                float f = r74Var.getLayoutDirection() != y64.X ? 180.0f : 0.0f;
                long jP0 = lt0Var2.P0();
                eq eqVar = lt0Var2.Y;
                long jF = eqVar.F();
                eqVar.z().i();
                try {
                    ((n85) eqVar.Y).H(jP0, f);
                    n92.d1(r74Var, fj4Var2.l, so3Var.v0, 0.0f, so3Var.x0, 52);
                    sj[] sjVarArr = fj4Var2.m;
                    if (sjVarArr != null) {
                        for (sj sjVar : sjVarArr) {
                            n92.d1(r74Var, sjVar, so3Var.u0, 0.0f, so3Var.w0, 52);
                        }
                    }
                    wl1.t(eqVar, jF);
                    return dj9.a;
                } catch (Throwable th) {
                    wl1.t(eqVar, jF);
                    throw th;
                }
        }
    }
}
