package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class me implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ boolean Z;

    public /* synthetic */ me(f13 f13Var, boolean z) {
        this.Y = f13Var;
        this.Z = z;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    hl3 hl3Var = tq1.e;
                    e86 e86Var = di3.a;
                    r55.i(wl1.f(hl3Var, "close"), un9.i(R.string.ambient_close, b33Var), 44.0f, 20.0f, this.Z, true, this.Y, b33Var, 224640);
                } else {
                    b33Var.V();
                }
                return dj9.a;
            default:
                ll5 ll5Var = (ll5) obj;
                ((Integer) obj3).getClass();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(-196777734);
                long j = ((t79) b33Var2.k(u79.a)).a;
                boolean zF = b33Var2.f(j);
                f13 f13Var = this.Y;
                boolean zG = zF | b33Var2.g(f13Var);
                boolean z = this.Z;
                boolean zH = zG | b33Var2.h(z);
                Object objP = b33Var2.P();
                if (zH || objP == kf1.a) {
                    objP = new al(j, f13Var, z);
                    b33Var2.k0(objP);
                }
                ll5 ll5VarL = y06.L(ll5Var, (h13) objP);
                b33Var2.q(false);
                return ll5VarL;
        }
    }

    public /* synthetic */ me(boolean z, f13 f13Var) {
        this.Z = z;
        this.Y = f13Var;
    }
}
