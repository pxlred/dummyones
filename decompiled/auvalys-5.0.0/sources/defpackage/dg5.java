package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ eg5 Y;
    public final /* synthetic */ Pair Z;

    public /* synthetic */ dg5(eg5 eg5Var, Pair pair, byte b) {
        this.X = b;
        this.Y = eg5Var;
        this.Z = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Pair pair = this.Z;
        eg5 eg5Var = this.Y;
        switch (b) {
            case 0:
                eg5Var.Y.h.M(((Integer) pair.first).intValue(), (tf5) pair.second);
                break;
            default:
                eg5Var.Y.h.x(((Integer) pair.first).intValue(), (tf5) pair.second);
                break;
        }
    }
}
