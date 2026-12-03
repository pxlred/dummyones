package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw0 extends tw0 {
    public final char X;
    public final char Y;

    public vw0(char c, char c2) {
        this.X = c;
        this.Y = c2;
    }

    @Override // defpackage.xw0
    public final boolean b(char c) {
        return c == this.X || c == this.Y;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + xw0.d(this.X) + xw0.d(this.Y) + "\")";
    }
}
