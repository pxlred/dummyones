package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kx {
    public final p77 a;
    public final yk3 b;
    public final jx c;

    public kx(p77 p77Var, yk3 yk3Var, jx jxVar) {
        this.a = p77Var;
        this.b = yk3Var;
        this.c = jxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx)) {
            return false;
        }
        kx kxVar = (kx) obj;
        if (this.a != kxVar.a) {
            return false;
        }
        jx jxVar = kxVar.c;
        jx jxVar2 = this.c;
        return tt3.o0(jxVar2, jxVar) && jxVar2.a(this.b, kxVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jx jxVar = this.c;
        return jxVar.b(this.b) + ((jxVar.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.a + ", request=" + this.b + ", modelEqualityDelegate=" + this.c + ")";
    }
}
