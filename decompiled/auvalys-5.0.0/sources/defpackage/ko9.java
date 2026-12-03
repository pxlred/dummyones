package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ko9 implements zy9 {
    public final String a;
    public final e86 b;

    public ko9(ur3 ur3Var, String str) {
        this.a = str;
        this.b = n62.N(ur3Var);
    }

    @Override // defpackage.zy9
    public final int a(r02 r02Var) {
        return e().b;
    }

    @Override // defpackage.zy9
    public final int b(r02 r02Var, y64 y64Var) {
        return e().c;
    }

    @Override // defpackage.zy9
    public final int c(r02 r02Var) {
        return e().d;
    }

    @Override // defpackage.zy9
    public final int d(r02 r02Var, y64 y64Var) {
        return e().a;
    }

    public final ur3 e() {
        return (ur3) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ko9) {
            return tt3.o0(e(), ((ko9) obj).e());
        }
        return false;
    }

    public final void f(ur3 ur3Var) {
        this.b.setValue(ur3Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        int i = e().a;
        int i2 = e().b;
        int i3 = e().c;
        int i4 = e().d;
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(left=");
        sb.append(i);
        sb.append(", top=");
        sb.append(i2);
        wl1.s(i3, i4, ", right=", ", bottom=", sb);
        sb.append(")");
        return sb.toString();
    }
}
