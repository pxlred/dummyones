package defpackage;

import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r18 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ShareVideoActivity Y;

    public /* synthetic */ r18(ShareVideoActivity shareVideoActivity, byte b) {
        this.X = b;
        this.Y = shareVideoActivity;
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
                int i = ShareVideoActivity.A0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    i89.a(rw.Y(600896631, new r18(this.Y, b2), b33Var), b33Var, 6);
                    break;
                }
            default:
                int i2 = ShareVideoActivity.A0;
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ShareVideoActivity shareVideoActivity = this.Y;
                    a28 a28Var = (a28) shareVideoActivity.z0.getValue();
                    boolean zI = b33Var2.i(shareVideoActivity);
                    Object objP = b33Var2.P();
                    if (zI || objP == kf1.a) {
                        ir6 ir6Var = new ir6(0, shareVideoActivity, ShareVideoActivity.class, "finish", "finish()V", 0, (byte) 8);
                        b33Var2.k0(ir6Var);
                        objP = ir6Var;
                    }
                    s38.Y(a28Var, (f13) ((h23) objP), b33Var2, 0);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
