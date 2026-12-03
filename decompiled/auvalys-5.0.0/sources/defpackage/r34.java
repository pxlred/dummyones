package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r34 extends c44 {
    public final boolean X;
    public final String Y;

    public r34(Object obj, boolean z) {
        obj.getClass();
        this.X = z;
        this.Y = obj.toString();
    }

    @Override // defpackage.c44
    public final String a() {
        return this.Y;
    }

    @Override // defpackage.c44
    public final boolean b() {
        return this.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r34.class != obj.getClass()) {
            return false;
        }
        r34 r34Var = (r34) obj;
        return this.X == r34Var.X && tt3.o0(this.Y, r34Var.Y);
    }

    public final int hashCode() {
        return this.Y.hashCode() + (Boolean.hashCode(this.X) * 31);
    }

    @Override // defpackage.c44
    public final String toString() {
        boolean z = this.X;
        String str = this.Y;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        mp8.a(sb, str);
        return sb.toString();
    }
}
