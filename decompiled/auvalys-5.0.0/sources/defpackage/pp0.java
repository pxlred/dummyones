package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pp0 {
    public final Context a;
    public final rp0 b;
    public final n85 c;
    public final op0 d;
    public final qp0 e;
    public final ng5 f;

    public pp0(Context context, rp0 rp0Var, op0 op0Var, qp0 qp0Var) {
        n85 n85Var = new n85((byte) 18);
        ng5 ng5Var = new ng5();
        this.a = context;
        this.b = rp0Var;
        this.c = n85Var;
        this.d = op0Var;
        this.e = qp0Var;
        this.f = ng5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pp0) {
            pp0 pp0Var = (pp0) obj;
            if (this.a.equals(pp0Var.a) && this.b.equals(pp0Var.b) && this.c == pp0Var.c && this.d.equals(pp0Var.d) && this.e.equals(pp0Var.e) && this.f.equals(pp0Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + u06.d((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 961, 961, false);
    }

    public final String toString() {
        return "Config(appContext=" + this.a + ", threadConfig=" + this.b + ", cameraBackendConfig=" + this.c + ", cameraInteropConfig=" + this.d + ", imageSources=null, flags=" + this.e + ", platformApiCompat=null, memoryEstimator=" + this.f + ")";
    }
}
