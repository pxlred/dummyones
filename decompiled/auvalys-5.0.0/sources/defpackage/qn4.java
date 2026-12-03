package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qn4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ qn4(String str, f13 f13Var, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = f13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Z;
        String str = this.Y;
        ww7 ww7Var = (ww7) obj;
        switch (b) {
            case 0:
                ww7Var.getClass();
                uw7.f(ww7Var, str);
                uw7.l(ww7Var, 0);
                ww7Var.a(kw7.b, new u3(null, new u50(f13Var, (byte) 6)));
                break;
            default:
                ww7Var.getClass();
                uw7.f(ww7Var, str);
                uw7.l(ww7Var, 0);
                ww7Var.a(kw7.b, new u3(null, new u50(f13Var, (byte) 9)));
                break;
        }
        return dj9Var;
    }
}
