package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jk0 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nk0 Y;

    public /* synthetic */ jk0(nk0 nk0Var, byte b) {
        this.X = b;
        this.Y = nk0Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z;
        byte b = this.X;
        nk0 nk0Var = this.Y;
        switch (b) {
            case 0:
                ((dj9) obj).getClass();
                synchronized (nk0Var.r) {
                    z = nk0Var.s;
                }
                return Boolean.valueOf(z);
            default:
                synchronized (nk0Var.r) {
                    nk0Var.t = tn0.L;
                    Log.d("CXCP", nk0Var + " is closed");
                }
                bk0 bk0Var = nk0Var.q;
                Log.d("CXCP", nk0Var + " finalized");
                synchronized (bk0Var.f) {
                    bk0Var.g.remove(nk0Var);
                }
                ed1 ed1Var = nk0Var.y;
                dj9 dj9Var = dj9.a;
                ed1Var.X(dj9Var);
                r55.B(nk0Var.c, null);
                return dj9Var;
        }
    }
}
