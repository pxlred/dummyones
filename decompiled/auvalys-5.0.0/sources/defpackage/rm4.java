package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm4 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ yp4 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rm4(yp4 yp4Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = yp4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        yp4 yp4Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new rm4(yp4Var, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new rm4(yp4Var, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new rm4(yp4Var, ek1Var, (byte) 2).q(dj9Var);
            default:
                return new rm4(yp4Var, ek1Var, (byte) 3).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        yp4 yp4Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    String str = yp4Var.c.a;
                    this.j0 = true;
                    Object objE = sl4Var.e(str, 0, "chat", this);
                    if (objE == jm1Var) {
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
                    sl4 sl4Var2 = sl4.a;
                    String str2 = yp4Var.c.a;
                    this.j0 = true;
                    Object objA = sl4Var2.a(new k52(str2, (byte) 13), this);
                    if (objA == jm1Var) {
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
                    sl4 sl4Var3 = sl4.a;
                    String str3 = yp4Var.c.a;
                    this.j0 = true;
                    Object objE2 = sl4Var3.e(str3, 60, "chat", this);
                    if (objE2 == jm1Var) {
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
                    sl4 sl4Var4 = sl4.a;
                    String str4 = yp4Var.c.a;
                    this.j0 = true;
                    Object objE3 = sl4Var4.e(str4, 1440, "chat", this);
                    if (objE3 == jm1Var) {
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
