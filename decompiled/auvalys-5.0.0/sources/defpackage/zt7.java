package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zt7 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final c79 f;

    public zt7(long j, int i, int i2, int i3, int i4, c79 c79Var) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = c79Var;
    }

    public final fu7 a(int i) {
        return new fu7(e32.x(i, this.f), i, this.a);
    }

    public final vp1 b() {
        int i = this.c;
        int i2 = this.d;
        return i < i2 ? vp1.Y : i > i2 ? vp1.X : vp1.Z;
    }

    public final nu7 c(int i, int i2) {
        return new nu7(a(i), a(i2), i > i2);
    }

    public final String toString() {
        int i = this.c;
        c79 c79Var = this.f;
        bg7 bg7VarX = e32.x(i, c79Var);
        int i2 = this.d;
        return "SelectionInfo(id=" + this.a + ", range=(" + i + "-" + bg7VarX + "," + i2 + "-" + e32.x(i2, c79Var) + "), prevOffset=" + this.e + ")";
    }
}
