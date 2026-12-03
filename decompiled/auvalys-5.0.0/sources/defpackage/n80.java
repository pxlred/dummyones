package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n80 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ o80 Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ n80(o80 o80Var, Object obj, byte b) {
        this.X = b;
        this.Y = o80Var;
        this.Z = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Object obj = this.Z;
        o80 o80Var = this.Y;
        switch (b) {
            case 0:
                if (o80Var.a == 0) {
                    o80Var.g(obj);
                    break;
                }
                break;
            default:
                int i = o80Var.a - 1;
                o80Var.a = i;
                if (i == 0) {
                    o80Var.g(obj);
                    break;
                }
                break;
        }
    }
}
