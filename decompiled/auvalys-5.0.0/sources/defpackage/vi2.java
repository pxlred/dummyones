package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vi2 {
    public final rm9 a;
    public final gb1 b;
    public final Range c;
    public final boolean d;
    public final Rational e;
    public ed1 f;
    public ui2 g;

    public vi2(sp0 sp0Var, rm9 rm9Var, gb1 gb1Var) {
        Integer num;
        Rational rational;
        sp0Var.getClass();
        rm9Var.getClass();
        gb1Var.getClass();
        this.a = rm9Var;
        this.b = gb1Var;
        lp0 lp0Var = sp0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE;
        key.getClass();
        Object obj = si2.a;
        uk0 uk0Var = (uk0) lp0Var;
        uk0Var.getClass();
        Object objH = uk0Var.h(key);
        obj = objH != null ? objH : obj;
        obj.getClass();
        Range range = (Range) obj;
        this.c = range;
        Integer num2 = (Integer) range.getUpper();
        boolean z = (num2 == null || num2.intValue() != 0) && ((num = (Integer) range.getLower()) == null || num.intValue() != 0);
        this.d = z;
        if (z) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
            key2.getClass();
            Object objH2 = uk0Var.h(key2);
            objH2.getClass();
            rational = (Rational) objH2;
        } else {
            rational = Rational.ZERO;
            rational.getClass();
        }
        this.e = rational;
    }
}
