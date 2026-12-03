package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c47 implements gu5 {
    public final /* synthetic */ im1 X;
    public final /* synthetic */ s47 Y;

    public c47(im1 im1Var, s47 s47Var) {
        this.X = im1Var;
        this.Y = s47Var;
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        rr5.Y(this.X, null, null, new b47(this.Y, j2, null, (byte) 0), 3);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        return (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // defpackage.gu5
    public final Object X(long j, ek1 ek1Var) {
        s47 s47Var = this.Y;
        if (((Number) s47Var.a.e()).floatValue() >= 0.995f) {
            return new gp9(0L);
        }
        rr5.Y(this.X, null, null, new b47(s47Var, j, null, (byte) 1), 3);
        return new gp9(j);
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        s47 s47Var = this.Y;
        if (((Number) s47Var.a.e()).floatValue() >= 0.995f) {
            return 0L;
        }
        rr5.Y(this.X, null, null, new b47(s47Var, j, null, (byte) 2), 3);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
    }
}
