package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ux {
    public final Object a;
    public final jx b;
    public final p77 c;

    public ux(Object obj, jx jxVar, p77 p77Var) {
        this.a = obj;
        this.b = jxVar;
        this.c = p77Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ux)) {
            return false;
        }
        ux uxVar = (ux) obj;
        jx jxVar = uxVar.b;
        jx jxVar2 = this.b;
        return tt3.o0(jxVar2, jxVar) && jxVar2.a(this.a, uxVar.a) && this.c == uxVar.c;
    }

    public final int hashCode() {
        jx jxVar = this.b;
        return this.c.hashCode() + ((jxVar.b(this.a) + (jxVar.hashCode() * 31)) * 31);
    }
}
