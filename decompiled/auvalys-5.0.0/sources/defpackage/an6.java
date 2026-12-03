package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class an6 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zm6 Y;
    public final /* synthetic */ fn6 Z;
    public final /* synthetic */ h13 h0;
    public final /* synthetic */ pj8 i0;

    public /* synthetic */ an6(zm6 zm6Var, fn6 fn6Var, h13 h13Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = zm6Var;
        this.Z = fn6Var;
        this.h0 = h13Var;
        this.i0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    zm6 zm6Var = this.Y;
                    nj6 nj6Var = zm6Var.a;
                    a66.h(nj6Var.d, nj6Var.b, 1080, rw.Y(601932631, new an6(zm6Var, this.Z, this.h0, this.i0, (byte) 1), b33Var), b33Var, 3456, 0);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    nj6 nj6Var2 = this.Y.a;
                    fv fvVar = nj6Var2.c;
                    String strH = null;
                    if (fvVar == null || (str = fvVar.a) == null || rp8.e0(str)) {
                        str = null;
                    }
                    if (str == null) {
                        b33Var2.b0(686639780);
                    } else {
                        b33Var2.b0(686639781);
                        y76.i(str, 1, b33Var2, 48);
                    }
                    b33Var2.q(false);
                    Integer num = nj6Var2.g;
                    fn6 fn6Var = this.Z;
                    int iIntValue3 = num != null ? num.intValue() : fn6Var.e.size();
                    String str2 = nj6Var2.e;
                    if (str2 != null && !rp8.e0(str2)) {
                        strH = str2;
                    }
                    if (strH == null) {
                        b33Var2.b0(-1363315762);
                        strH = un9.h(R.plurals.podcasts_episodes, iIntValue3, new Object[]{Integer.valueOf(iIntValue3)}, b33Var2);
                    } else {
                        b33Var2.b0(-1363317405);
                    }
                    b33Var2.q(false);
                    a66.k(strH, b33Var2, 0);
                    a66.f(rw.Y(-649743993, new z6((Object) fn6Var, (Object) this.h0, (Object) this.i0, (byte) 23), b33Var2), b33Var2, 6);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
