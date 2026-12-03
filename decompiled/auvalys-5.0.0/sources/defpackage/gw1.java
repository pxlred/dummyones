package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gw1 implements yr1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public gw1() {
        this.a = (byte) 0;
        this.b = new yq3((byte) 25);
    }

    @Override // defpackage.yr1
    public final as1 a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new jw1((yq3) obj);
            default:
                ty5 ty5Var = (ty5) obj;
                return new b67(new uy5(ty5Var.b, ty5Var.c, ty5Var.a));
        }
    }

    public gw1(ty5 ty5Var) {
        this.a = (byte) 1;
        this.b = ty5Var;
    }
}
