package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed6 implements yo0, tj9 {
    public final sp0 X;
    public final rt3 Y;
    public final ap0 Z;
    public final sw8 h0;

    public ed6(sp0 sp0Var, rt3 rt3Var, ap0 ap0Var) {
        rt3Var.getClass();
        this.X = sp0Var;
        this.Y = rt3Var;
        this.Z = ap0Var;
        this.h0 = new sw8(new vy5(this, (byte) 6));
    }

    @Override // defpackage.yo0
    public final int A(int i) {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_ORIENTATION;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        objH.getClass();
        return s38.I0(s38.Y0(i), ((Number) objH).intValue(), 1 == t());
    }

    @Override // defpackage.yo0
    public final float I() {
        sp0 sp0Var = this.X;
        Float fA = this.Y.a(sp0Var.b);
        if (fA != null) {
            return fA.floatValue();
        }
        if (!o32.P(5, "CXCP")) {
            return 1.0f;
        }
        Log.w("CXCP", "Failed to calculate intrinsic zoom ratio for physical camera: ".concat(vo0.b(sp0Var.a.Y)));
        return 1.0f;
    }

    @Override // defpackage.yo0
    public final oq0 d() {
        eq eqVarW = eq.w(this.Z.d());
        eqVarW.Z = this.X.a.Y;
        d6.q("Cannot set both physical camera ID and lens category.", ((String) eqVarW.Z) == null || ((Integer) eqVarW.h0) == null);
        return new oq0((LinkedHashSet) eqVarW.Y, (String) eqVarW.Z, (Integer) eqVarW.h0);
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(sk0.class)) {
            sk0 sk0Var = (sk0) this.h0.getValue();
            sk0Var.getClass();
            return sk0Var;
        }
        boolean zEquals = cls.equals(sp0.class);
        sp0 sp0Var = this.X;
        if (zEquals) {
            return sp0Var;
        }
        boolean zEquals2 = cls.equals(lp0.class);
        lp0 lp0Var = sp0Var.b;
        if (!zEquals2) {
            return ((uk0) lp0Var).e(cls);
        }
        lp0Var.getClass();
        return lp0Var;
    }

    @Override // defpackage.yo0
    public final int f() {
        return A(0);
    }

    @Override // defpackage.yo0
    public final Set n() {
        return le2.X;
    }

    @Override // defpackage.yo0
    public final int t() {
        lp0 lp0Var = this.X.b;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        Object objH = ((uk0) lp0Var).h(key);
        objH.getClass();
        int iIntValue = ((Number) objH).intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        qi0.n(u06.l("The specified lens facing integer ", iIntValue, " can not be recognized."));
        return 0;
    }

    @Override // defpackage.yo0
    public final String x() {
        return this.Z.x();
    }
}
