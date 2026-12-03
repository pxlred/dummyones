package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ze3 {
    public final v13 a;
    public final /* synthetic */ byte b;

    public ze3(v13 v13Var, byte b) {
        this.b = b;
        this.a = v13Var;
    }

    public final float a(float f, x64 x64Var, x64 x64Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (x64Var2.g0(x64Var, (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(((int) (x64Var.D() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                float fD = ((int) (x64Var.D() & 4294967295L)) / 2.0f;
                return Float.intBitsToFloat((int) (x64Var2.g0(x64Var, (Float.floatToRawIntBits(fD) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }
}
