package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tg7 implements Serializable {
    public final Throwable X;

    public tg7(Throwable th) {
        th.getClass();
        this.X = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tg7) {
            return tt3.o0(this.X, ((tg7) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.X + ')';
    }
}
