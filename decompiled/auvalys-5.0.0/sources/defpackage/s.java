package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yz7 Y;

    public /* synthetic */ s(yz7 yz7Var, byte b) {
        this.X = b;
        this.Y = yz7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        yz7 yz7Var = this.Y;
        switch (b) {
            case 0:
                yz7Var.a.e.b(new pk7("about_licences", 2));
                break;
            case 1:
                yz7Var.a.e.b(new pk7("look_theme", 2));
                break;
            case 2:
                yz7Var.a.e.b(new pk7("performance", 2));
                break;
            case 3:
                yz7Var.a.e.b(new pk7("lyrics_translation", 2));
                break;
            case 4:
                yz7Var.a.e.b(new pk7("lyrics_romanization", 2));
                break;
            default:
                yz7Var.a.e.b(wd8.b);
                break;
        }
        return dj9Var;
    }
}
