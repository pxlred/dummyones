package defpackage;

import com.auvalys.music.MainActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o55 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ MainActivity Y;

    public /* synthetic */ o55(MainActivity mainActivity, byte b) {
        this.X = b;
        this.Y = mainActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        MainActivity mainActivity = this.Y;
        byte b2 = 2;
        byte b3 = 1;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = MainActivity.B0;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i89.a(rw.Y(-254561928, new o55(mainActivity, b3), b33Var), b33Var, 6);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                int i2 = MainActivity.B0;
                b33 b33Var2 = (b33) lf1Var;
                if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rf8.a.a(rw.Y(1029412384, new o55(mainActivity, b2), b33Var2), b33Var2, 54);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            default:
                int i3 = MainActivity.B0;
                b33 b33Var3 = (b33) lf1Var;
                if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = b33Var3.i(mainActivity);
                    Object objP = b33Var3.P();
                    ek1 ek1Var = null;
                    zh0 zh0Var = kf1.a;
                    if (zI || objP == zh0Var) {
                        objP = new j9(mainActivity, ek1Var, (byte) 26);
                        b33Var3.k0(objP);
                    }
                    mj7.W(b33Var3, (v13) objP, dj9Var);
                    bq bqVarD = y76.D(mainActivity);
                    th6 th6Var = mainActivity.z0;
                    if (th6Var == null) {
                        tt3.N0("player");
                        throw null;
                    }
                    boolean zI2 = b33Var3.i(mainActivity);
                    Object objP2 = b33Var3.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new il1(mainActivity, (byte) 24);
                        b33Var3.k0(objP2);
                    }
                    eh9.a(bqVarD, th6Var, (f13) objP2, b33Var3, 72);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
        }
    }
}
