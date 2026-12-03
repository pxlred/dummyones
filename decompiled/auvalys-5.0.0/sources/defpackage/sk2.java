package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sk2 implements bl4, lb5, ee5, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ sk2(int i, int i2, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        switch (this.X) {
            case 4:
                ((jj6) obj).I(this.Y, this.Z);
                break;
            default:
                ((jj6) obj).r0(this.Y, this.Z);
                break;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        switch (this.X) {
            case 0:
                ((lh6) obj).R(this.Y, this.Z);
                break;
            default:
                ((lh6) obj).R(this.Y, this.Z);
                break;
        }
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        db5Var.p1(this.Y, this.Z);
    }

    @Override // defpackage.ee5
    public void d(ld5 ld5Var, int i) {
        ld5Var.d(i, this.Y, this.Z);
    }
}
