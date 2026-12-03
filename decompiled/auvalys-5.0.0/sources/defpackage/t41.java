package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t41 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yy2 Y;
    public final /* synthetic */ yc7 Z;

    public /* synthetic */ t41(yy2 yy2Var, yc7 yc7Var, byte b) {
        this.X = b;
        this.Y = yy2Var;
        this.Z = yc7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        yc7 yc7Var = this.Z;
        yy2 yy2Var = this.Y;
        switch (b) {
            case 0:
                bu buVar = (bu) obj;
                buVar.getClass();
                if (buVar.e != null && !rp8.e0(buVar.a)) {
                    yy2Var.x(new t0(buVar, (byte) 29), "artist");
                    yc7Var.X++;
                    break;
                }
                break;
            case 1:
                dc dcVar = (dc) obj;
                dcVar.getClass();
                if (dcVar.i != null && !rp8.e0(dcVar.a)) {
                    yy2Var.x(new t0(dcVar, (byte) 26), "album");
                    yc7Var.X++;
                    break;
                }
                break;
            default:
                wm6 wm6Var = (wm6) obj;
                wm6Var.getClass();
                if (wm6Var.f != null && !rp8.e0(wm6Var.a)) {
                    yy2Var.x(new t0(wm6Var, (byte) 28), "podcast");
                    yc7Var.X++;
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
