package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i60 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ i60(long j, um umVar, f13 f13Var, float f) {
        this.Y = j;
        this.h0 = umVar;
        this.i0 = f13Var;
        this.Z = f;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        float f = this.Z;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                bq8 bq8Var = (bq8) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.d1(n92Var, (sj) obj3, p81.c(-72057594037927936L, 0.55f), 0.0f, null, 60);
                n92.X0(n92Var, p81.c(-4294967296L, 0.6f), (f / 2.0f) - (bq8Var.a / 2.0f), this.Y, 0.0f, bq8Var, 0, 104);
                break;
            default:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                n92.I0(n92Var2, this.Y, 0L, 0L, 0.0f, null, 0, 126);
                ot5.k(n92Var2, ((Number) ((um) obj3).e()).floatValue(), ((Number) ((f13) obj2).a()).floatValue(), f);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ i60(sj sjVar, float f, bq8 bq8Var, long j) {
        this.h0 = sjVar;
        this.Z = f;
        this.i0 = bq8Var;
        this.Y = j;
    }
}
