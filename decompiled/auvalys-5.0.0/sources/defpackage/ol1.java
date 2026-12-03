package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ol1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ vn6 k0;
    public final /* synthetic */ o49 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ol1(vn6 vn6Var, o49 o49Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = vn6Var;
        this.l0 = o49Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ol1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ol1(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new ol1(this.k0, this.l0, ek1Var, (byte) 1);
            default:
                return new ol1(this.k0, this.l0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        vn6 vn6Var = this.k0;
        final o49 o49Var = this.l0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        final byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    if (o42.N(vn6Var, o49Var, this) == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objK = n72.k(vn6Var, new fx2(o49Var, null), this);
                    if (objK != jm1Var) {
                        objK = dj9Var;
                    }
                    if (objK == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    final byte b3 = 0;
                    Object objS = kz7.S(this.k0, new ly4(o49Var, (byte) 0), new f13() { // from class: my4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b3;
                            dj9 dj9Var2 = dj9.a;
                            o49 o49Var2 = o49Var;
                            switch (b4) {
                                case 0:
                                    o49Var2.b();
                                    break;
                                default:
                                    o49Var2.onCancel();
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, new f13() { // from class: my4
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = b2;
                            dj9 dj9Var2 = dj9.a;
                            o49 o49Var2 = o49Var;
                            switch (b4) {
                                case 0:
                                    o49Var2.b();
                                    break;
                                default:
                                    o49Var2.onCancel();
                                    break;
                            }
                            return dj9Var2;
                        }
                    }, new w0(o49Var, (byte) 28), this);
                    if (objS != jm1Var) {
                        objS = dj9Var;
                    }
                    if (objS == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return dj9Var;
    }
}
