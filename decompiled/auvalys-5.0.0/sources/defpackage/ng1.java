package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ng1 extends xz6 {
    public final /* synthetic */ byte b = 1;
    public final og1 c;

    public ng1(h13 h13Var) {
        super(new gs0((byte) 29));
        this.c = new og1(h13Var);
    }

    @Override // defpackage.xz6
    public final zz6 a(Object obj) {
        switch (this.b) {
            case 0:
                return new zz6(this, obj, obj == null, null, null, true);
            default:
                return new zz6(this, obj, obj == null, null, null, false);
        }
    }

    @Override // defpackage.xz6
    public final jo9 b() {
        byte b = this.b;
        return this.c;
    }

    public ng1(aa1 aa1Var) {
        super(new zg8((byte) 3));
        this.c = new og1(aa1Var);
    }
}
