package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ct2 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public ks2 j0;
    public byte k0;
    public /* synthetic */ ks2 l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ w13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct2(ek1 ek1Var, w13 w13Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.n0 = w13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        w13 w13Var = this.n0;
        ks2 ks2Var = (ks2) obj;
        switch (b) {
            case 0:
                ct2 ct2Var = new ct2(w13Var, (ek1) obj3, (byte) 0);
                ct2Var.l0 = ks2Var;
                ct2Var.m0 = obj2;
                return ct2Var.q(dj9Var);
            case 1:
                ct2 ct2Var2 = new ct2((ek1) obj3, w13Var, (byte) 1);
                ct2Var2.l0 = ks2Var;
                ct2Var2.m0 = (Object[]) obj2;
                return ct2Var2.q(dj9Var);
            case 2:
                ct2 ct2Var3 = new ct2((ek1) obj3, w13Var, (byte) 2);
                ct2Var3.l0 = ks2Var;
                ct2Var3.m0 = (Object[]) obj2;
                return ct2Var3.q(dj9Var);
            case 3:
                ct2 ct2Var4 = new ct2((ek1) obj3, w13Var, (byte) 3);
                ct2Var4.l0 = ks2Var;
                ct2Var4.m0 = (Object[]) obj2;
                return ct2Var4.q(dj9Var);
            default:
                ct2 ct2Var5 = new ct2(w13Var, (ek1) obj3, (byte) 4);
                ct2Var5.l0 = ks2Var;
                ct2Var5.m0 = (Object[]) obj2;
                return ct2Var5.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objL;
        Object objJ;
        Object objM;
        Object objN;
        Object objD;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        w13 w13Var = this.n0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                ks2 ks2Var = this.l0;
                Object obj2 = this.m0;
                byte b2 = this.k0;
                if (b2 == 0) {
                    x32.R(obj);
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = ks2Var;
                    this.k0 = (byte) 1;
                    objL = ((v13) w13Var).l(obj2, this);
                    if (objL != jm1Var) {
                    }
                    break;
                } else if (b2 == 1) {
                    ks2Var = this.j0;
                    x32.R(obj);
                    objL = obj;
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.l0 = null;
                this.m0 = null;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (ks2Var.h(objL, this) != jm1Var) {
                }
                break;
            case 1:
                ks2 ks2Var2 = this.l0;
                Object[] objArr = (Object[]) this.m0;
                byte b3 = this.k0;
                if (b3 == 0) {
                    x32.R(obj);
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    Object obj5 = objArr[2];
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = ks2Var2;
                    this.k0 = (byte) 1;
                    objJ = ((y13) w13Var).j(obj3, obj4, obj5, this);
                    if (objJ != jm1Var) {
                    }
                    break;
                } else if (b3 == 1) {
                    ks2Var2 = this.j0;
                    x32.R(obj);
                    objJ = obj;
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.l0 = null;
                this.m0 = null;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (ks2Var2.h(objJ, this) != jm1Var) {
                }
                break;
            case 2:
                ks2 ks2Var3 = this.l0;
                Object[] objArr2 = (Object[]) this.m0;
                byte b4 = this.k0;
                if (b4 == 0) {
                    x32.R(obj);
                    z13 z13Var = (z13) w13Var;
                    Object obj6 = objArr2[0];
                    Object obj7 = objArr2[1];
                    Object obj8 = objArr2[2];
                    Object obj9 = objArr2[3];
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = ks2Var3;
                    this.k0 = (byte) 1;
                    objM = z13Var.m(obj6, obj7, obj8, obj9, this);
                    if (objM != jm1Var) {
                    }
                    break;
                } else if (b4 == 1) {
                    ks2Var3 = this.j0;
                    x32.R(obj);
                    objM = obj;
                } else if (b4 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.l0 = null;
                this.m0 = null;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (ks2Var3.h(objM, this) != jm1Var) {
                }
                break;
            case 3:
                ks2 ks2Var4 = this.l0;
                Object[] objArr3 = (Object[]) this.m0;
                byte b5 = this.k0;
                if (b5 == 0) {
                    x32.R(obj);
                    a23 a23Var = (a23) w13Var;
                    Object obj10 = objArr3[0];
                    Object obj11 = objArr3[1];
                    Object obj12 = objArr3[2];
                    Object obj13 = objArr3[3];
                    Object obj14 = objArr3[4];
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = ks2Var4;
                    this.k0 = (byte) 1;
                    objN = a23Var.n(obj10, obj11, obj12, obj13, obj14, this);
                    if (objN != jm1Var) {
                    }
                    break;
                } else if (b5 == 1) {
                    ks2Var4 = this.j0;
                    x32.R(obj);
                    objN = obj;
                } else if (b5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.l0 = null;
                this.m0 = null;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (ks2Var4.h(objN, this) != jm1Var) {
                }
                break;
            default:
                ks2 ks2Var5 = this.l0;
                Object[] objArr4 = (Object[]) this.m0;
                byte b6 = this.k0;
                if (b6 == 0) {
                    x32.R(obj);
                    Object obj15 = objArr4[0];
                    Object obj16 = objArr4[1];
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = ks2Var5;
                    this.k0 = (byte) 1;
                    objD = ((x13) w13Var).d(obj15, obj16, this);
                    if (objD != jm1Var) {
                    }
                    break;
                } else if (b6 == 1) {
                    ks2Var5 = this.j0;
                    x32.R(obj);
                    objD = obj;
                } else if (b6 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.l0 = null;
                this.m0 = null;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (ks2Var5.h(objD, this) != jm1Var) {
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct2(w13 w13Var, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.n0 = w13Var;
    }
}
