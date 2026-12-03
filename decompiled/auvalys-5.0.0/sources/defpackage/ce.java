package defpackage;

import com.auvalys.music.feature.ambient.AmbientActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ AmbientActivity Y;

    public /* synthetic */ ce(AmbientActivity ambientActivity, byte b) {
        this.X = b;
        this.Y = ambientActivity;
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
                int i = AmbientActivity.A0;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i89.a(rw.Y(-2079490432, new ce(this.Y, b2), b33Var), b33Var, 6);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            default:
                int i2 = AmbientActivity.A0;
                b33 b33Var2 = (b33) lf1Var;
                if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    AmbientActivity ambientActivity = this.Y;
                    th6 th6Var = ambientActivity.z0;
                    if (th6Var == null) {
                        tt3.N0("player");
                        throw null;
                    }
                    boolean zI = b33Var2.i(ambientActivity);
                    Object objP = b33Var2.P();
                    if (zI || objP == kf1.a) {
                        de deVar = new de(0, ambientActivity, AmbientActivity.class, "finish", "finish()V", 0, (byte) 0);
                        b33Var2.k0(deVar);
                        objP = deVar;
                    }
                    r55.a(th6Var, (f13) ((h23) objP), b33Var2, 8);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
        }
    }
}
