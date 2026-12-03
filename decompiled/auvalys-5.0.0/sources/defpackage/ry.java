package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ry implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ ry(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        String str = this.Y;
        switch (b) {
            case 0:
                hl3 hl3VarX = n62.x(str);
                return hl3VarX == null ? tq1.t : hl3VarX;
            default:
                return str;
        }
    }
}
