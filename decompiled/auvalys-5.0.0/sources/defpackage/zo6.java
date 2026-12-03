package defpackage;

import com.auvalys.music.feature.poster.PosterActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zo6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ PosterActivity Y;

    public /* synthetic */ zo6(PosterActivity posterActivity, byte b) {
        this.X = b;
        this.Y = posterActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = PosterActivity.A0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    i89.a(rw.Y(-707367057, new zo6(this.Y, b2), b33Var), b33Var, 6);
                    break;
                }
            default:
                int i2 = PosterActivity.A0;
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    PosterActivity posterActivity = this.Y;
                    it6 it6VarI = posterActivity.i();
                    boolean zI = b33Var2.i(posterActivity);
                    Object objP = b33Var2.P();
                    if (zI || objP == kf1.a) {
                        de deVar = new de(0, posterActivity, PosterActivity.class, "leave", "leave()V", 0, (byte) 18);
                        b33Var2.k0(deVar);
                        objP = deVar;
                    }
                    tt3.K(it6VarI, (f13) ((h23) objP), b33Var2, 8);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
