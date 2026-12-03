package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qw0 extends xw0 {
    public final xw0 X;
    public final xw0 Y;

    public qw0(xw0 xw0Var, xw0 xw0Var2) {
        this.X = xw0Var;
        xw0Var2.getClass();
        this.Y = xw0Var2;
    }

    @Override // defpackage.tt6
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    @Override // defpackage.xw0
    public final boolean b(char c) {
        return this.X.b(c) && this.Y.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.X + ", " + this.Y + ")";
    }
}
