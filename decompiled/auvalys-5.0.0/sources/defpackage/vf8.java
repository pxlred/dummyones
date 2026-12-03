package defpackage;

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vf8 {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final jt1 a(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        boolean zD = b33Var.d(r02Var.a());
        Object objP = b33Var.P();
        if (zD || objP == kf1.a) {
            objP = new jt1(new tc7(r02Var));
            b33Var.k0(objP);
        }
        return (jt1) objP;
    }
}
