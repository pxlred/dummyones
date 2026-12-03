package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qx1 implements kq7 {
    public final /* synthetic */ rx1 a;

    public qx1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // defpackage.kq7
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        rx1 rx1Var = this.a;
        float fFloatValue = ((Number) rx1Var.a.b(Float.valueOf(f))).floatValue();
        rx1Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        rx1Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
