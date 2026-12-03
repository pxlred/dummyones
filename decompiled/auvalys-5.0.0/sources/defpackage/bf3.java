package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bf3 implements p08 {
    public static final bf3 b = new bf3(0);
    public static final bf3 c = new bf3(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ bf3(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.p08
    public final m52 a(long j, y64 y64Var, r02 r02Var) {
        switch (this.a) {
            case 0:
                float fM0 = r02Var.M0(30.0f);
                return new u26(new qc7(0.0f, -fM0, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fM0));
            case 1:
                float fM02 = r02Var.M0(30.0f);
                return new u26(new qc7(-fM02, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fM02, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new u26(n62.k(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
