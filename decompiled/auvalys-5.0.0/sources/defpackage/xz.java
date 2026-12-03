package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xz {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final ty g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public xz(wz wzVar) {
        this.a = wzVar.a;
        this.b = wzVar.b;
        this.c = wzVar.c;
        this.d = wzVar.d;
        this.e = wzVar.e;
        this.f = wzVar.f;
        this.g = wzVar.g;
        this.h = wzVar.h;
        this.i = wzVar.i;
        this.j = wzVar.j;
        this.k = wzVar.k;
    }

    public final wz a() {
        wz wzVar = new wz();
        wzVar.a = this.a;
        wzVar.b = this.b;
        wzVar.c = this.c;
        wzVar.d = this.d;
        wzVar.e = this.e;
        wzVar.f = this.f;
        wzVar.g = this.g;
        wzVar.h = this.h;
        wzVar.i = this.i;
        wzVar.j = this.j;
        wzVar.k = this.k;
        return wzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xz.class != obj.getClass()) {
            return false;
        }
        xz xzVar = (xz) obj;
        return this.a == xzVar.a && this.b == xzVar.b && this.c == xzVar.c && this.d == xzVar.d && this.e == xzVar.e && this.f == xzVar.f && this.h == xzVar.h && this.i == xzVar.i && this.j == xzVar.j && this.k == xzVar.k && this.g.equals(xzVar.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
