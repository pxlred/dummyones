package defpackage;

import android.os.Build;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm0 {
    public final a07 a;
    public final Object b;
    public final LinkedHashMap c;

    public fm0(or1 or1Var) {
        or1Var.getClass();
        this.a = or1Var;
        this.b = new Object();
        this.c = new LinkedHashMap();
    }

    public final void a(int i, String str, boolean z) {
        uv9 uv9Var;
        str.getClass();
        synchronized (this.b) {
            uv9Var = (uv9) this.c.get(new vo0(str));
        }
        if (uv9Var == null) {
            return;
        }
        uv9Var.b.a(new k63(i, z));
        if (i == 4) {
            kl0 kl0Var = (kl0) this.a.get();
            kl0Var.getClass();
            if (Build.VERSION.SDK_INT <= 36) {
                rr5.Y(kl0Var.f, null, null, new jl0(kl0Var, str, null), 3);
            }
        }
    }
}
