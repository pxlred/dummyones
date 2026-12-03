package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t66 extends vt8 implements v13 {
    public boolean i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ v66 k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ float m0;
    public final /* synthetic */ qo n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t66(v66 v66Var, int i, float f, qo qoVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = v66Var;
        this.l0 = i;
        this.m0 = f;
        this.n0 = qoVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((t66) o((ek1) obj2, (kq7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        t66 t66Var = new t66(this.k0, this.l0, this.m0, this.n0, ek1Var);
        t66Var.j0 = obj;
        return t66Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i;
        boolean z = this.i0;
        dj9 dj9Var = dj9.a;
        if (z) {
            if (z) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        v66 v66Var = this.k0;
        c94 c94Var = new c94((kq7) this.j0, v66Var, (byte) 2);
        this.i0 = true;
        j3 j3Var = w66.a;
        int i2 = this.l0;
        v66Var.q.i(v66Var.j(new Integer(i2).intValue()));
        boolean z2 = i2 > v66Var.e;
        int iE = (c94Var.e() - v66Var.e) + 1;
        if (((z2 && i2 > c94Var.e()) || (!z2 && i2 < v66Var.e)) && Math.abs(i2 - v66Var.e) >= 3) {
            if (z2) {
                i = i2 - iE;
                int i3 = v66Var.e;
                if (i < i3) {
                    i = i3;
                }
            } else {
                int i4 = iE + i2;
                i = v66Var.e;
                if (i4 <= i) {
                    i = i4;
                }
            }
            c94Var.f(i);
        }
        Object objD = ut8.d(0.0f, c94Var.b(i2) + this.m0, this.n0, new bo4(new xc7(), c94Var, (byte) 19), this, 4);
        jm1 jm1Var = jm1.X;
        if (objD != jm1Var) {
            objD = dj9Var;
        }
        return objD == jm1Var ? jm1Var : dj9Var;
    }
}
