package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m41 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m41(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.m0;
        switch (b) {
            case 0:
                m41 m41Var = new m41((bq) obj4, (ek1) obj3);
                m41Var.k0 = (ks2) obj;
                m41Var.l0 = obj2;
                return m41Var.q(dj9Var);
            case 1:
                long j = ((dy5) obj2).a;
                m41 m41Var2 = new m41((im1) this.l0, (um) obj4, (ek1) obj3, (byte) 1);
                m41Var2.k0 = (ev6) obj;
                return m41Var2.q(dj9Var);
            default:
                m41 m41Var3 = new m41((fv9) this.l0, (zq5) obj4, (ek1) obj3, (byte) 2);
                m41Var3.k0 = (kv9) obj2;
                return m41Var3.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        js2 js2VarD;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                ks2 ks2Var = (ks2) this.k0;
                Object obj3 = this.l0;
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (((String) obj3) == null) {
                    js2VarD = new m6(ek1Var, (byte) 4);
                } else {
                    q41 q41Var = q41.a;
                    js2VarD = q41.d((bq) obj2);
                }
                this.k0 = null;
                this.l0 = null;
                this.j0 = true;
                return k02.s(ks2Var, js2VarD, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                im1 im1Var = (im1) this.l0;
                um umVar = (um) obj2;
                ev6 ev6Var = (ev6) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var, (byte) 16), 3);
                    this.k0 = null;
                    this.j0 = true;
                    if (ev6Var.u(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                rr5.Y(im1Var, null, null, new o60(umVar, ek1Var, (byte) 17), 3);
                return dj9Var;
            default:
                kv9 kv9Var = (kv9) this.k0;
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ((zq5) obj2).setValue(Boolean.TRUE);
                fv9 fv9Var = (fv9) this.l0;
                this.k0 = null;
                this.j0 = true;
                return fv9Var.a(kv9Var, this) == jm1Var ? jm1Var : dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(bq bqVar, ek1 ek1Var) {
        super(3, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = bqVar;
    }
}
