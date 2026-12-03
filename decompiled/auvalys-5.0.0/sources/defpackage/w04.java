package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ fk6 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w04(bq bqVar, fk6 fk6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = fk6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((w04) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        fk6 fk6Var = this.l0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new w04(bqVar, fk6Var, ek1Var, (byte) 0);
            case 1:
                return new w04(bqVar, fk6Var, ek1Var, (byte) 1);
            case 2:
                return new w04(bqVar, fk6Var, ek1Var, (byte) 2);
            default:
                return new w04(bqVar, fk6Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        fk6 fk6Var = this.l0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    il6 il6Var = il6.a;
                    String str = fk6Var.a;
                    this.j0 = true;
                    if (il6Var.f(bqVar, str, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    il6 il6Var2 = il6.a;
                    String str2 = fk6Var.a;
                    this.j0 = true;
                    if (il6Var2.f(bqVar, str2, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    tj6 tj6VarW = bqVar.a().w();
                    String str3 = fk6Var.a;
                    this.j0 = true;
                    if (tj6VarW.b(str3, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    il6 il6Var3 = il6.a;
                    String str4 = fk6Var.a;
                    this.j0 = true;
                    if (il6Var3.f(bqVar, str4, this) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
