package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ug7 implements Serializable {
    public final Object X;

    public /* synthetic */ ug7(Object obj) {
        this.X = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof tg7) {
            return ((tg7) obj).X;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ug7) {
            return tt3.o0(this.X, ((ug7) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.X;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.X;
        if (obj instanceof tg7) {
            return ((tg7) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
