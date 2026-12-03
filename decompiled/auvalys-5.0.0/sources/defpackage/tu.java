package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tu implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ tu(h13 h13Var, String str, String str2, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = str;
        this.h0 = str2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.h0;
        String str2 = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(new kk7("artist.songs", q65.i0(new g76("id", str2), new g76("title", str))));
                break;
            default:
                h13Var.b(new kk7("artist.albums", q65.i0(new g76("id", str2), new g76("title", str))));
                break;
        }
        return dj9Var;
    }
}
