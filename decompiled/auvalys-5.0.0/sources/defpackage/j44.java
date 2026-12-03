package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j44 extends sg7 implements x13 {
    public boolean Z;
    public /* synthetic */ cu1 h0;
    public final /* synthetic */ mo9 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j44(mo9 mo9Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.i0 = mo9Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        j44 j44Var = new j44(this.i0, (ek1) obj3);
        j44Var.h0 = (cu1) obj;
        return j44Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        mo9 mo9Var = this.i0;
        s1 s1Var = (s1) mo9Var.c;
        cu1 cu1Var = this.h0;
        boolean z = this.Z;
        if (!z) {
            x32.R(obj);
            byte bW = s1Var.w();
            if (bW == 1) {
                return mo9Var.f(true);
            }
            if (bW == 0) {
                return mo9Var.f(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return mo9Var.c();
                }
                s1.r(s1Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.h0 = null;
            this.Z = true;
            obj = mo9Var.d(cu1Var, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return (h34) obj;
    }
}
