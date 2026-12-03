package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uq implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ uq(lo1 lo1Var, boolean z, boolean z2, f13 f13Var, f13 f13Var2, int i) {
        this.h0 = lo1Var;
        this.Y = z;
        this.Z = z2;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                eh9.F((Activity) obj5, this.Y, (pj8) obj4, (ej6) obj3, this.Z, (lf1) obj, o42.t0(3457));
                break;
            case 1:
                ((Integer) obj2).getClass();
                sg0.f((lo1) obj5, this.Y, this.Z, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                i52.f(this.Y, (f13) obj5, (ll5) obj4, this.Z, (u57) obj3, (lf1) obj, o42.t0(1));
                break;
            case 3:
                aq5 aq5Var = (aq5) obj5;
                r49 r49Var = (r49) obj4;
                p08 p08Var = (p08) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    s57.N0.h(this.Y, this.Z, aq5Var, r49Var, p08Var, b33Var, 114822144);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                oz.n(this.Y, this.Z, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ uq(Activity activity, boolean z, pj8 pj8Var, ej6 ej6Var, boolean z2, int i) {
        this.h0 = activity;
        this.Y = z;
        this.i0 = pj8Var;
        this.j0 = ej6Var;
        this.Z = z2;
    }

    public /* synthetic */ uq(boolean z, f13 f13Var, ll5 ll5Var, boolean z2, u57 u57Var, int i) {
        this.Y = z;
        this.h0 = f13Var;
        this.i0 = ll5Var;
        this.Z = z2;
        this.j0 = u57Var;
    }

    public /* synthetic */ uq(boolean z, boolean z2, f13 f13Var, f13 f13Var2, f13 f13Var3, int i) {
        this.Y = z;
        this.Z = z2;
        this.h0 = f13Var;
        this.i0 = f13Var2;
        this.j0 = f13Var3;
    }

    public /* synthetic */ uq(boolean z, boolean z2, aq5 aq5Var, r49 r49Var, p08 p08Var) {
        this.Y = z;
        this.Z = z2;
        this.h0 = aq5Var;
        this.i0 = r49Var;
        this.j0 = p08Var;
    }
}
