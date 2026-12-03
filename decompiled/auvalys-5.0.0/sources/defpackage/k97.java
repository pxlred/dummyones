package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k97 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ long i0;
    public final /* synthetic */ float j0;

    public /* synthetic */ k97(f13 f13Var, int i, int i2, long j, float f, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = i;
        this.h0 = i2;
        this.i0 = j;
        this.j0 = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        switch (this.X) {
            case 0:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                return ni0Var.d(new k97(this.Y, this.Z, this.h0, this.i0, this.j0, (byte) 1));
            default:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fA = v62.A(this.j0, 0.0f, 1.0f) * Float.intBitsToFloat((int) (n92Var.b() >> 32)) * um2.a((this.Z + 1.0f) * ((Number) this.Y.a()).floatValue(), this.h0, 2.0f, 0.0f, 1.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                n92.I0(n92Var, this.i0, 0L, (Float.floatToRawIntBits(fA) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, 0, 122);
                return dj9.a;
        }
    }
}
