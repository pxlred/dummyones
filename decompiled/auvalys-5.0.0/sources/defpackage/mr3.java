package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nr3 Y;

    public /* synthetic */ mr3(nr3 nr3Var, byte b) {
        this.X = b;
        this.Y = nr3Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        nr3 nr3Var = this.Y;
        of9 of9Var = (of9) obj;
        switch (b) {
            case 0:
                of9Var.getClass();
                nr3 nr3Var2 = (nr3) of9Var;
                zy9 zy9Var = nr3Var.t0;
                if (!tt3.o0(nr3Var2.s0, zy9Var)) {
                    nr3Var2.s0 = zy9Var;
                    nr3Var2.r1();
                }
                return nf9.Y;
            default:
                of9Var.getClass();
                nr3Var.s0 = ((nr3) of9Var).t0;
                return Boolean.FALSE;
        }
    }
}
