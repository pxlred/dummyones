package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh6 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ et9 Y;

    public /* synthetic */ dh6(et9 et9Var, byte b) {
        this.X = b;
        this.Y = et9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        et9 et9Var = this.Y;
        switch (b) {
            case 0:
                et9Var.e();
                break;
            case 1:
                et9Var.c();
                break;
            default:
                et9Var.b();
                break;
        }
    }
}
