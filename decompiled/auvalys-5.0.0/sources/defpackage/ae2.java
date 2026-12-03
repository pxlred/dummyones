package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ae2 implements lo3 {
    public final boolean X;

    public ae2(boolean z) {
        this.X = z;
    }

    @Override // defpackage.lo3
    public final aw5 c() {
        return null;
    }

    @Override // defpackage.lo3
    public final boolean d() {
        return this.X;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.X ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
