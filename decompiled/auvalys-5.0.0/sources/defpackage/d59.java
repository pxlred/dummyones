package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class d59 implements es2, f23 {
    public final /* synthetic */ f13 a;

    public d59(f13 f13Var) {
        this.a = f13Var;
    }

    @Override // defpackage.es2
    public final /* synthetic */ float a() {
        return ((Number) this.a.a()).floatValue();
    }

    @Override // defpackage.f23
    public final w13 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof es2) || !(obj instanceof f23)) {
            return false;
        }
        return tt3.o0(this.a, ((f23) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
