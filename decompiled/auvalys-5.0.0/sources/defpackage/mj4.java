package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mj4 extends nj4 {
    public final String a;
    public final h79 b;
    public final tc c;

    public mj4(String str, h79 h79Var, tc tcVar) {
        this.a = str;
        this.b = h79Var;
        this.c = tcVar;
    }

    @Override // defpackage.nj4
    public final tc a() {
        return this.c;
    }

    @Override // defpackage.nj4
    public final h79 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj4)) {
            return false;
        }
        mj4 mj4Var = (mj4) obj;
        return tt3.o0(this.a, mj4Var.a) && tt3.o0(this.b, mj4Var.b) && tt3.o0(this.c, mj4Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        h79 h79Var = this.b;
        int iHashCode2 = (iHashCode + (h79Var != null ? h79Var.hashCode() : 0)) * 31;
        tc tcVar = this.c;
        return iHashCode2 + (tcVar != null ? tcVar.hashCode() : 0);
    }

    public final String toString() {
        return u06.n("LinkAnnotation.Url(url=", this.a, ")");
    }
}
