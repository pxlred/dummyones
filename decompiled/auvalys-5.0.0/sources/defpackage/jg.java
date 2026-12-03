package defpackage;

import android.os.Build;
import android.os.DeadObjectException;
import android.view.SoundEffectConstants;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jg implements v13 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ jg(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                int i = ((du2) obj).a;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Integer numC = su2.c(i);
                if (numC != null) {
                    int iIntValue = numC.intValue();
                    try {
                        ((rg) obj3).playSoundEffect(Build.VERSION.SDK_INT >= 31 ? qp.b(iIntValue, zBooleanValue) : SoundEffectConstants.getContantForFocusDirection(iIntValue));
                        break;
                    } catch (DeadObjectException unused) {
                        break;
                    }
                }
                break;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ((ce1) obj3).d(il5.b, b33Var, 54);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                oc9 oc9Var = (oc9) obj3;
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean zI = b33Var2.i(oc9Var);
                    Object objP = b33Var2.P();
                    if (zI || objP == kf1.a) {
                        objP = new ow(oc9Var, (byte) 5);
                        b33Var2.k0(objP);
                    }
                    gf8.s(0, b33Var2, (f13) objP, false);
                    break;
                }
                break;
        }
        return dj9Var;
        return dj9Var;
    }
}
