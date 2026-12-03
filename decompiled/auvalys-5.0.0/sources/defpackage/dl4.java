package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl4 {
    public final Object a;
    public as0 b = new as0((byte) 2);
    public boolean c;
    public boolean d;

    public dl4(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dl4.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dl4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
