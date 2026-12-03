package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ vq7 Y;

    public /* synthetic */ tq7(vq7 vq7Var, byte b) {
        this.X = b;
        this.Y = vq7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        vq7 vq7Var = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(vq7Var.r0);
            default:
                sv2 sv2Var = vq7Var.X0;
                if (!sv2Var.X.r0) {
                    return null;
                }
                ov2 ov2VarW1 = sv2Var.w1();
                if (!ov2VarW1.a()) {
                    return null;
                }
                if (ov2VarW1.b()) {
                    return sv2Var.u1(null);
                }
                sv2 sv2VarG = ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).g();
                if (sv2VarG != null) {
                    return sv2VarG.u1(eh9.z0(sv2Var));
                }
                return null;
        }
    }
}
