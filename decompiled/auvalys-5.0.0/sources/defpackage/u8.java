package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ u8(wp7 wp7Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                wp7Var.e.b(new kk7(((j5a) zq5Var.getValue()) != null ? "account.page" : "account.signin"));
                break;
            case 1:
                zq5Var.setValue(Boolean.FALSE);
                um2.t("equalizer_autoeq", wp7Var.e);
                break;
            case 2:
                kk7 kk7Var = new kk7(((js4) zq5Var.getValue()) != null ? "live.room" : "live");
                l0 l0Var = wp7Var.e;
                u6 u6Var = u6.a;
                u6.c(wp7Var.a, new sn4(l0Var, kk7Var, (byte) 0), true);
                break;
            case 3:
                zq5Var.setValue(Boolean.FALSE);
                um2.t("live.reports", wp7Var.e);
                break;
            case 4:
                zq5Var.setValue(Boolean.FALSE);
                um2.t("crash.admin", wp7Var.e);
                break;
            case 5:
                if (((zo4) zq5Var.getValue()) == zo4.Y) {
                    wp7Var.f.a();
                    break;
                }
                break;
            case 6:
                if (((zo4) zq5Var.getValue()) == zo4.Z) {
                    wp7Var.f.a();
                    break;
                }
                break;
            case 7:
                if (((zo4) zq5Var.getValue()) == zo4.h0) {
                    wp7Var.f.a();
                    break;
                }
                break;
            case 8:
                wp7Var.a.e.c1(l7.d, Boolean.TRUE);
                zq5Var.setValue(Boolean.FALSE);
                break;
            default:
                wp7Var.a.e.c1(jz2.a, Boolean.TRUE);
                zq5Var.setValue(Boolean.FALSE);
                break;
        }
        return dj9Var;
    }
}
