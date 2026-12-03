package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ph implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ j22 Y;

    public /* synthetic */ ph(j22 j22Var, byte b) {
        this.X = b;
        this.Y = j22Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        j22 j22Var = this.Y;
        switch (b) {
            case 0:
                j22Var.show();
                return new ca(j22Var, (byte) 1);
            default:
                if (j22Var.j0.a) {
                    j22Var.i0.a();
                }
                return dj9.a;
        }
    }
}
