package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms {
    public final wr a;
    public final String b;
    public final String c;

    public ms(wr wrVar, String str, String str2) {
        this.a = wrVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms)) {
            return false;
        }
        ms msVar = (ms) obj;
        return this.a == msVar.a && this.b.equals(msVar.b) && this.c.equals(msVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppleRef(kind=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", storefront=");
        return u06.s(sb, this.c, ")");
    }
}
