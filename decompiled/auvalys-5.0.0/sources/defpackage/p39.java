package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p39 {
    public final cp a;
    public cp b;
    public boolean c = false;
    public ro5 d = null;

    public p39(cp cpVar, cp cpVar2) {
        this.a = cpVar;
        this.b = cpVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p39)) {
            return false;
        }
        p39 p39Var = (p39) obj;
        return tt3.o0(this.a, p39Var.a) && tt3.o0(this.b, p39Var.b) && this.c == p39Var.c && tt3.o0(this.d, p39Var.d);
    }

    public final int hashCode() {
        int iD = u06.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        ro5 ro5Var = this.d;
        return iD + (ro5Var == null ? 0 : ro5Var.hashCode());
    }

    public final String toString() {
        cp cpVar = this.b;
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) cpVar) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ")";
    }
}
