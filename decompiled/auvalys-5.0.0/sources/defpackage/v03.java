package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v03 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v66 Y;

    public /* synthetic */ v03(v66 v66Var, byte b) {
        this.X = b;
        this.Y = v66Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        int iIntValue;
        byte b = this.X;
        v66 v66Var = this.Y;
        switch (b) {
            case 0:
                iIntValue = ((Number) v66Var.s.getValue()).intValue();
                break;
            case 1:
                iIntValue = v66Var.k();
                break;
            case 2:
                iIntValue = v66Var.n();
                break;
            case 3:
                iIntValue = v66Var.n();
                break;
            case 4:
                return Integer.valueOf(v66Var.k.a() ? v66Var.r.h() : v66Var.k());
            default:
                iIntValue = v66Var.n();
                break;
        }
        return Integer.valueOf(iIntValue);
    }
}
