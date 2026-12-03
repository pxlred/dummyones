package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq0 {
    public final lu1 a;
    public final ScheduledExecutorService b;

    public gq0(lu1 lu1Var, ScheduledExecutorService scheduledExecutorService) {
        this.a = lu1Var;
        this.b = scheduledExecutorService;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gq0) {
            gq0 gq0Var = (gq0) obj;
            if (this.a == gq0Var.a && this.b.equals(gq0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ListenerWrapper(listener=" + this.a + ", executor=" + this.b + ")";
    }
}
