package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f46 implements gu5 {
    public final /* synthetic */ um X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ b86 h0;
    public final /* synthetic */ um i0;
    public final /* synthetic */ um j0;
    public final /* synthetic */ zq5 k0;

    public f46(um umVar, im1 im1Var, zq5 zq5Var, b86 b86Var, um umVar2, um umVar3, zq5 zq5Var2) {
        this.X = umVar;
        this.Y = im1Var;
        this.Z = zq5Var;
        this.h0 = b86Var;
        this.i0 = umVar2;
        this.j0 = umVar3;
        this.k0 = zq5Var2;
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        if (((Boolean) this.Z.getValue()).booleanValue() || i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        rr5.Y(this.Y, null, null, new e46(this.X, j2, null, (byte) 0), 3);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        return (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // defpackage.gu5
    public final Object X(long j, ek1 ek1Var) {
        if (((Number) this.X.e()).floatValue() <= 0.0f) {
            return new gp9(0L);
        }
        w02.f(this.h0, this.X, this.Y, this.Z, this.i0, this.j0, this.k0, gp9.c(j));
        return new gp9(j);
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        if (((Boolean) this.Z.getValue()).booleanValue() || i != 1) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        um umVar = this.X;
        if (((Number) umVar.e()).floatValue() <= 0.0f) {
            return 0L;
        }
        rr5.Y(this.Y, null, null, new da0(umVar, Math.max(Float.intBitsToFloat(i2), -((Number) umVar.e()).floatValue()), null, (byte) 5), 3);
        return (Float.floatToRawIntBits(r6) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
