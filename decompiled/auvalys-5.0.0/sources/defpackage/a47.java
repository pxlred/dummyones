package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a47 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ th6 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ a47(th6 th6Var, int i, byte b) {
        this.X = b;
        this.Y = th6Var;
        this.Z = i;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        th6 th6Var = this.Y;
        switch (b) {
            case 0:
                th6Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("index", i);
                bundle.putBoolean("next", true);
                th6.r(th6Var, "auvalys.ACCEPT_SUGGESTION", bundle, null, 4);
                break;
            default:
                th6Var.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("index", i);
                bundle2.putBoolean("next", false);
                th6.r(th6Var, "auvalys.ACCEPT_SUGGESTION", bundle2, null, 4);
                break;
        }
        return dj9Var;
    }
}
