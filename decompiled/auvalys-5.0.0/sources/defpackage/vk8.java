package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vk8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;

    public /* synthetic */ vk8(f13 f13Var, byte b) {
        this.X = b;
        this.Y = f13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sp8.a(0, b33Var, f13Var, null, un9.i(R.string.you_stats, b33Var));
                } else {
                    b33Var.V();
                }
                return dj9.a;
            default:
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                qi1 qi1Var = (qi1) obj3;
                float f = ((d72) f13Var.a()).X;
                ud6 ud6VarS = x75Var.S(qi1.a(0, 0, ri1.f(d72.b(f, Float.NaN) ? 0 : e85Var.M0(f), qi1Var.a), 0, 11, qi1Var.a));
                return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 24));
        }
    }
}
