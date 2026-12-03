package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gp1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lq7 Y;

    public /* synthetic */ gp1(lq7 lq7Var, byte b) {
        this.X = b;
        this.Y = lq7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        lq7 lq7Var = this.Y;
        switch (b) {
            case 0:
                return Integer.valueOf(lq7Var.f.h());
            case 1:
                return Boolean.valueOf(lq7Var.a.h() < lq7Var.f.h());
            default:
                return Boolean.valueOf(lq7Var.a.h() > 0);
        }
    }
}
