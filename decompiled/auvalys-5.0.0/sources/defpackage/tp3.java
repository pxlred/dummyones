package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tp3 implements qo {
    public final ua2 a;
    public final ve7 b;
    public final long c;

    public tp3(ua2 ua2Var, ve7 ve7Var, long j) {
        this.a = ua2Var;
        this.b = ve7Var;
        this.c = j;
        if (ua2Var instanceof zg9) {
            zg9 zg9Var = (zg9) ua2Var;
            if (zg9Var.a != 0 || zg9Var.b != 0) {
                return;
            }
        } else if (ua2Var instanceof y88) {
            if (((y88) ua2Var).a != 0) {
                return;
            }
        } else if (!(ua2Var instanceof o54) || ((o54) ua2Var).a.a != 0) {
            return;
        }
        qi0.n("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // defpackage.qo
    public final uo9 a(bh9 bh9Var) {
        wo9 wo9VarA = this.a.a(bh9Var);
        ie0 ie0Var = new ie0();
        ie0Var.Z = wo9VarA;
        ie0Var.h0 = this.b;
        ie0Var.X = (wo9VarA.z() + wo9VarA.x()) * 1000000;
        ie0Var.Y = this.c * 1000000;
        return ie0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tp3) {
            tp3 tp3Var = (tp3) obj;
            if (tp3Var.a.equals(this.a) && tp3Var.b == this.b && tp3Var.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
