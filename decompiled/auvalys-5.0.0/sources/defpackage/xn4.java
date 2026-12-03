package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xn4 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ pr4 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn4(String str, pr4 pr4Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = str;
        this.l0 = pr4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        pr4 pr4Var = this.l0;
        String str = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new xn4(str, pr4Var, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new xn4(str, pr4Var, ek1Var, (byte) 1).q(dj9Var);
            default:
                return new xn4(str, pr4Var, ek1Var, (byte) 2).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        String str;
        byte b = this.i0;
        pr4 pr4Var = this.l0;
        String str2 = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    String str3 = (String) i81.L0(pr4Var.c);
                    str = str3 != null ? str3 : "report";
                    this.j0 = true;
                    Object objE = sl4Var.e(str2, 60, str, this);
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
                    String str4 = (String) i81.L0(pr4Var.c);
                    str = str4 != null ? str4 : "report";
                    this.j0 = true;
                    Object objE2 = sl4Var2.e(str2, 1440, str, this);
                    if (objE2 == jm1Var) {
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
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    sl4 sl4Var3 = sl4.a;
                    String str5 = (String) i81.L0(pr4Var.c);
                    str = str5 != null ? str5 : "report";
                    this.j0 = true;
                    Object objE3 = sl4Var3.e(str2, 0, str, this);
                    if (objE3 == jm1Var) {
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
        }
        return jm1Var;
    }
}
