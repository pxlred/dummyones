package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x03 implements gu5 {
    public final /* synthetic */ j12 X;

    public x03(j12 j12Var) {
        this.X = j12Var;
    }

    @Override // defpackage.gu5
    public final Object X(long j, ek1 ek1Var) {
        return new gp9(((Boolean) this.X.getValue()).booleanValue() ? 0L : yr8.a(gp9.b(j), 0.0f));
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        if (((Boolean) this.X.getValue()).booleanValue()) {
            return 0L;
        }
        return (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f));
    }
}
