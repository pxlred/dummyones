package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ol3 {
    public static final ol3 g = new ol3(false, 0, true, 1, 1, vw4.Z);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final vw4 f;

    public ol3(boolean z, int i, boolean z2, int i2, int i3, vw4 vw4Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = vw4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol3)) {
            return false;
        }
        ol3 ol3Var = (ol3) obj;
        return this.a == ol3Var.a && this.b == ol3Var.b && this.c == ol3Var.c && this.d == ol3Var.d && this.e == ol3Var.e && tt3.o0(this.f, ol3Var.f);
    }

    public final int hashCode() {
        return this.f.X.hashCode() + fo0.d(this.e, fo0.d(this.d, u06.d(fo0.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + j54.a(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + l54.a(this.d) + ", imeAction=" + nl3.a(this.e) + ", platformImeOptions=null, hintLocales=" + this.f + ")";
    }
}
