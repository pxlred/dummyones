package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x48 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yc8 Y;

    public /* synthetic */ x48(yc8 yc8Var, byte b) {
        this.X = b;
        this.Y = yc8Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        yc8 yc8Var = this.Y;
        switch (b) {
            case 0:
                ht0 ht0Var = (ht0) obj;
                ht0Var.getClass();
                return Long.valueOf(zr8.d(yc8Var, ht0Var.e));
            default:
                xo3 xo3Var = (xo3) obj;
                xo3Var.getClass();
                return Long.valueOf(zr8.d(yc8Var, ((k67) xo3Var.b).a.e));
        }
    }
}
