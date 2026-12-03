package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t49 implements z81, f23 {
    public final /* synthetic */ r84 a;

    public t49(r84 r84Var) {
        this.a = r84Var;
    }

    @Override // defpackage.z81
    public final long a() {
        return ((p81) this.a.get()).a;
    }

    @Override // defpackage.f23
    public final w13 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z81) || !(obj instanceof f23)) {
            return false;
        }
        return this.a.equals(((f23) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
