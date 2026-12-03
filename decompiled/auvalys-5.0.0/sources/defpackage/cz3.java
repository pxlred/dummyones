package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cz3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fk6 Y;
    public final /* synthetic */ bq Z;

    public /* synthetic */ cz3(fk6 fk6Var, bq bqVar) {
        this.X = (byte) 1;
        this.Y = fk6Var;
        this.Z = bqVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fk6 fk6Var = this.Y;
        bq bqVar = this.Z;
        switch (b) {
            case 0:
                rr5.Y(bqVar.b, null, null, new w04(bqVar, fk6Var, null, (byte) 1), 3);
                break;
            case 1:
                if (!fk6Var.f) {
                    rr5.Y(bqVar.b, null, null, new w04(bqVar, fk6Var, null, (byte) 2), 3);
                    break;
                }
                break;
            case 2:
                nl6 nl6Var = nl6.a;
                nl6.d(bqVar, fk6Var.a, true);
                break;
            default:
                nl6 nl6Var2 = nl6.a;
                nl6.d(bqVar, fk6Var.a, false);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ cz3(bq bqVar, fk6 fk6Var, byte b) {
        this.X = b;
        this.Z = bqVar;
        this.Y = fk6Var;
    }
}
