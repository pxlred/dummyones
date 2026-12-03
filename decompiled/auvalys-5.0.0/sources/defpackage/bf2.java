package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bf2 {
    public static final sw8 a = new sw8(new un1((byte) 20));

    public static float a(fp6 fp6Var, int i, int i2, int i3, float f) {
        fp6Var.getClass();
        dd6 dd6Var = fp6Var.h;
        int i4 = (((dd6Var.d % 360) + 360) % 360) % 180;
        int i5 = i4 == 0 ? i : i2;
        if (i4 != 0) {
            i2 = i;
        }
        or6 or6Var = fp6Var.a;
        return (((Math.max(or6Var.X / i5, or6Var.Y / i2) * dd6Var.a) * i) / i3) * f;
    }

    public static float b(float f, int i, int i2) {
        if (f >= 1.1f) {
            float fMin = Math.min(f, Math.min(2.0f, (float) Math.sqrt(2400000.0f / (i * i2))));
            if (fMin >= 1.0f) {
                return fMin;
            }
        }
        return 1.0f;
    }
}
