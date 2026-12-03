package defpackage;

import android.os.IBinder;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q85 implements IBinder.DeathRecipient {
    public final String a;
    public final int b;
    public final int c;
    public final te5 d;
    public final cj4 e;
    public final HashMap f = new HashMap();
    public final /* synthetic */ oc5 g;

    public q85(oc5 oc5Var, String str, int i, int i2, cj4 cj4Var) {
        this.g = oc5Var;
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = new te5(str, i, i2);
        this.e = cj4Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.g.k0.post(new og(this, (byte) 6));
    }
}
