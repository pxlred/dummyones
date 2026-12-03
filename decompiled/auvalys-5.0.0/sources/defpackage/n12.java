package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n12 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ o12 Y;

    public /* synthetic */ n12(o12 o12Var, byte b) {
        this.X = b;
        this.Y = o12Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        float f;
        long j;
        byte b = this.X;
        byte b2 = 1;
        o12 o12Var = this.Y;
        switch (b) {
            case 0:
                ni0 ni0Var = (ni0) obj;
                float fFloatValue = ((Number) o12Var.G0.a()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                float fFloatValue2 = ((Number) o12Var.H0.b(Float.valueOf(fFloatValue))).floatValue();
                f = fFloatValue2 >= 0.0f ? fFloatValue2 : 0.0f;
                o12Var.w1(f <= 1.0f ? f : 1.0f);
                return ni0Var.j(new n12(o12Var, b2));
            default:
                r74 r74Var = (r74) obj;
                um umVar = o12Var.D0;
                float fFloatValue3 = umVar != null ? ((Number) umVar.e()).floatValue() : 0.0f;
                fj4 fj4Var = o12Var.F0;
                lt0 lt0Var = r74Var.X;
                lt0 lt0Var2 = r74Var.X;
                fj4Var.a(lt0Var.b(), r74Var.D0(o12Var.z0), o12Var.y1(), fFloatValue3, fFloatValue3 > 0.0f ? o12Var.B0.h() : 0.0f, r74Var.D0(o12Var.y0), o12Var.w0, o12Var.x0);
                fj4 fj4Var2 = o12Var.F0;
                f = r74Var.getLayoutDirection() != y64.X ? 180.0f : 0.0f;
                long jP0 = lt0Var2.P0();
                eq eqVar = lt0Var2.Y;
                long jF = eqVar.F();
                eqVar.z().i();
                try {
                    ((n85) eqVar.Y).H(jP0, f);
                    n92.d1(r74Var, fj4Var2.l, o12Var.v0, 0.0f, o12Var.x0, 52);
                    sj[] sjVarArr = fj4Var2.m;
                    if (sjVarArr != null) {
                        int length = sjVarArr.length;
                        int i = 0;
                        while (i < length) {
                            int i2 = i;
                            n92.d1(r74Var, sjVarArr[i2], o12Var.u0, 0.0f, o12Var.w0, 52);
                            i = i2 + 1;
                        }
                    }
                    float f2 = o12Var.y1()[1];
                    long jB = lt0Var2.b();
                    float f3 = o12Var.I0;
                    float f4 = fj4Var2.n;
                    j = jF;
                    try {
                        l80.G(r74Var, f2, jB, f3, f4, o12Var.x0, o12Var.u0);
                        wl1.t(eqVar, j);
                        return dj9.a;
                    } catch (Throwable th) {
                        th = th;
                        wl1.t(eqVar, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jF;
                }
        }
    }
}
