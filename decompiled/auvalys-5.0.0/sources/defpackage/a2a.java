package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a2a implements zx9 {
    public final xx9 X;

    public a2a(xx9 xx9Var) {
        xx9Var.getClass();
        this.X = xx9Var;
        i91.a("XYZ");
    }

    public final z1a a(Number number, Number number2, Number number3, Number number4) {
        return new z1a(number.floatValue(), number2.floatValue(), number3.floatValue(), number4.floatValue(), this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a2a) {
            return tt3.o0(this.X, ((a2a) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "XYZColorSpace(" + this.X + ')';
    }

    @Override // defpackage.zx9
    public final xx9 v() {
        throw null;
    }
}
