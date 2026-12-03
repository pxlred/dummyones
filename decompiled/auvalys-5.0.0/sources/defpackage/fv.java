package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fv {
    public static final ev Companion = new ev();
    public final String a;
    public final String b;

    public /* synthetic */ fv(String str, int i, String str2) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, dv.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fv)) {
            return false;
        }
        fv fvVar = (fv) obj;
        return tt3.o0(this.a, fvVar.a) && tt3.o0(this.b, fvVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u06.o("ArtistRef(name=", this.a, ", id=", this.b, ")");
    }

    public fv(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
