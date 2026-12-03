package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qz {
    public static final qz d = new pz().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public qz(pz pzVar) {
        this.a = pzVar.a;
        this.b = pzVar.b;
        this.c = pzVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qz.class != obj.getClass()) {
            return false;
        }
        qz qzVar = (qz) obj;
        return this.a == qzVar.a && this.b == qzVar.b && this.c == qzVar.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
