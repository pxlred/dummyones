package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ eg5 Y;
    public final /* synthetic */ Pair Z;
    public final /* synthetic */ qu4 h0;
    public final /* synthetic */ uc5 i0;

    public /* synthetic */ cg5(eg5 eg5Var, Pair pair, qu4 qu4Var, uc5 uc5Var, byte b) {
        this.X = b;
        this.Y = eg5Var;
        this.Z = pair;
        this.h0 = qu4Var;
        this.i0 = uc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        uc5 uc5Var = this.i0;
        qu4 qu4Var = this.h0;
        Pair pair = this.Z;
        eg5 eg5Var = this.Y;
        switch (b) {
            case 0:
                eg5Var.Y.h.q(((Integer) pair.first).intValue(), (tf5) pair.second, qu4Var, uc5Var);
                break;
            default:
                eg5Var.Y.h.t(((Integer) pair.first).intValue(), (tf5) pair.second, qu4Var, uc5Var);
                break;
        }
    }
}
