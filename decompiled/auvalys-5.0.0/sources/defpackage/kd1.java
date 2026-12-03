package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ td1 Y;

    public /* synthetic */ kd1(td1 td1Var, byte b) {
        this.X = b;
        this.Y = td1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        td1 td1Var = this.Y;
        switch (b) {
            case 0:
                td1.h(td1Var);
                break;
            default:
                td1Var.invalidateOptionsMenu();
                break;
        }
    }
}
