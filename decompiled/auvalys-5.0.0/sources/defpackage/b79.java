package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b79 {
    public final cp a;
    public final b89 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final r02 g;
    public final y64 h;
    public final zv2 i;
    public final long j;

    public b79(cp cpVar, b89 b89Var, List list, int i, boolean z, int i2, r02 r02Var, y64 y64Var, zv2 zv2Var, long j) {
        this.a = cpVar;
        this.b = b89Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = r02Var;
        this.h = y64Var;
        this.i = zv2Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b79)) {
            return false;
        }
        b79 b79Var = (b79) obj;
        return tt3.o0(this.a, b79Var.a) && tt3.o0(this.b, b79Var.b) && tt3.o0(this.c, b79Var.c) && this.d == b79Var.d && this.e == b79Var.e && this.f == b79Var.f && tt3.o0(this.g, b79Var.g) && this.h == b79Var.h && tt3.o0(this.i, b79Var.i) && qi1.b(this.j, b79Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + fo0.d(this.f, u06.d((fo0.f(u06.e(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + sp8.x(this.f) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + qi1.l(this.j) + ")";
    }
}
