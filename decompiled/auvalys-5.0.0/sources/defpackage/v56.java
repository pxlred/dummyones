package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v56 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ v56(boolean z, long j, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                long j = this.Z;
                if (!z) {
                    n92.I0(n92Var, j, 0L, 0L, 0.0f, null, 0, 126);
                    break;
                } else {
                    n92.T0(n92Var, n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(j, 0.86f))), new g76(Float.valueOf(0.65f), new p81(p81.c(j, 0.58f))), new g76(Float.valueOf(1.0f), new p81(p81.c(j, 0.0f)))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
                    break;
                }
            default:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                r74Var.d();
                if (z) {
                    float fB = (f68.b(lt0Var.b()) / 2.0f) - r74Var.D0(0.5f);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L)) / 2.0f;
                    n92.X0(r74Var, this.Z, fB, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), 0.0f, new bq8(r74Var.D0(1.0f), 0.0f, 0, 0, null, 30), 0, 104);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
