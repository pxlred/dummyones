package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u43 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ u43(long j, f13 f13Var) {
        this.X = (byte) 0;
        this.Z = j;
        this.Y = f13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        long j = this.Z;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                break;
            case 1:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = ((Number) f13Var.a()).floatValue();
                if (fFloatValue > 0.0f) {
                    n92.I0(n92Var, p81.c(j, fFloatValue * 0.12f), 0L, 0L, 0.0f, null, 0, 126);
                    break;
                }
                break;
            default:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                float fFloatValue2 = ((Number) f13Var.a()).floatValue();
                n92.I0(n92Var2, this.Z, 0L, 0L, 1.0f - fFloatValue2, null, 0, 118);
                n92.I0(n92Var2, p81.c(-72057594037927936L, fFloatValue2 * 0.03f), 0L, 0L, 0.0f, null, 0, 126);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ u43(f13 f13Var, long j, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = j;
    }
}
