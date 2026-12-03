package defpackage;

import com.materialkolor.DynamicMaterialExpressiveThemeKt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb2 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ mb2(aj0 aj0Var, du6 du6Var, int i, x31 x31Var, h13 h13Var, Float f, hl3 hl3Var, boolean z, int i2) {
        this.i0 = aj0Var;
        this.j0 = du6Var;
        this.Y = i;
        this.k0 = x31Var;
        this.l0 = h13Var;
        this.m0 = f;
        this.n0 = hl3Var;
        this.Z = z;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        Object obj8 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(this.Y | 1);
                DynamicMaterialExpressiveThemeKt.DynamicMaterialExpressiveTheme((qb2) obj8, (en5) obj7, (u08) obj6, (rh9) obj5, this.Z, (hq2) obj4, (v13) obj3, (lf1) obj, iT0, this.h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(this.h0 | 1);
                am7.o((aj0) obj8, (du6) obj7, this.Y, (x31) obj6, (h13) obj5, (Float) obj4, (hl3) obj3, this.Z, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ mb2(qb2 qb2Var, en5 en5Var, u08 u08Var, rh9 rh9Var, boolean z, hq2 hq2Var, v13 v13Var, int i, int i2) {
        this.i0 = qb2Var;
        this.j0 = en5Var;
        this.k0 = u08Var;
        this.l0 = rh9Var;
        this.Z = z;
        this.m0 = hq2Var;
        this.n0 = v13Var;
        this.Y = i;
        this.h0 = i2;
    }
}
