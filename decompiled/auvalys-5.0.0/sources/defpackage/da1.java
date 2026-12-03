package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class da1 implements l69 {
    public final long a;

    public da1(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        hq3.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.l69
    public final long a() {
        return this.a;
    }

    @Override // defpackage.l69
    public final nf0 b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof da1) && di9.a(this.a, ((da1) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return u06.n("ColorStyle(value=", p81.i(this.a), ")");
    }

    @Override // defpackage.l69
    public final float u() {
        return p81.d(this.a);
    }
}
