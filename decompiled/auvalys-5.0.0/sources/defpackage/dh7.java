package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dh7 implements hh7 {
    public final yd a;

    public dh7(yd ydVar) {
        ydVar.getClass();
        this.a = ydVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dh7) && tt3.o0(this.a, ((dh7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "All(results=" + this.a + ")";
    }
}
