package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm implements zy9 {
    public final short a;
    public final String b;
    public final e86 c = n62.N(lr3.e);
    public final e86 d = n62.N(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public qm(int i, String str) {
        this.a = i;
        this.b = str;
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

    public final lr3 e() {
        return (lr3) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qm) {
            return this.a == ((qm) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(b0a b0aVar, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            this.c.setValue(b0aVar.a.i(s));
            f(b0aVar.a.u(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = e().a;
        int i2 = e().b;
        int i3 = e().c;
        int i4 = e().d;
        StringBuilder sb = new StringBuilder(this.b);
        sb.append("(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        wl1.s(i3, i4, ", ", ", ", sb);
        sb.append(")");
        return sb.toString();
    }
}
