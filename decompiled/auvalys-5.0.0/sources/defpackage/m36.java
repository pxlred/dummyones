package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m36 {
    public final Object a;

    public /* synthetic */ m36(Object obj) {
        this.a = obj;
    }

    public static final boolean a(Object obj) {
        return ((obj instanceof n36) || obj == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m36) {
            return tt3.o0(this.a, ((m36) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "OutputResult(result=" + this.a + ")";
    }
}
