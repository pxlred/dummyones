package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ty3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ fk6 h0;

    public /* synthetic */ ty3(bq bqVar, f13 f13Var, fk6 fk6Var, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.Z = f13Var;
        this.h0 = fk6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fk6 fk6Var = this.h0;
        f13 f13Var = this.Z;
        bq bqVar = this.Y;
        switch (b) {
            case 0:
                rr5.Y(bqVar.b, null, null, new w04(bqVar, fk6Var, null, (byte) 0), 3);
                f13Var.a();
                break;
            default:
                rr5.Y(bqVar.b, null, null, new w04(bqVar, fk6Var, null, (byte) 3), 3);
                f13Var.a();
                break;
        }
        return dj9Var;
    }
}
