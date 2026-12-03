package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j58 extends q42 {
    public final e86 k0 = n62.N(null);

    @Override // defpackage.q42
    public final boolean r(ww6 ww6Var) {
        return ww6Var == r55.l;
    }

    @Override // defpackage.q42
    public final Object w() {
        if (tt3.b != r55.l) {
            gq3.b("Check failed.");
        }
        Object value = this.k0.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}
