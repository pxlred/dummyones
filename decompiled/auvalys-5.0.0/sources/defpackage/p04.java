package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ js2 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p04(js2 js2Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = js2Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((p04) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 1:
                return ((p04) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            default:
                return ((p04) o((ek1) obj2, (ks2) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                p04 p04Var = new p04(this.l0, ek1Var, (byte) 0);
                p04Var.k0 = obj;
                return p04Var;
            case 1:
                p04 p04Var2 = new p04(this.l0, ek1Var, (byte) 1);
                p04Var2.k0 = obj;
                return p04Var2;
            default:
                p04 p04Var3 = new p04(this.l0, ek1Var, (byte) 2);
                p04Var3.k0 = obj;
                return p04Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        js2 js2Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                fw6 fw6Var = (fw6) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    o04 o04Var = new o04(fw6Var, (byte) 0);
                    this.k0 = null;
                    this.j0 = true;
                    if (js2Var.a(o04Var, this) == jm1Var) {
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
                fw6 fw6Var2 = (fw6) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    o04 o04Var2 = new o04(fw6Var2, (byte) 1);
                    this.k0 = null;
                    this.j0 = true;
                    if (js2Var.a(o04Var2, this) == jm1Var) {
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
                ks2 ks2Var = (ks2) this.k0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    l6 l6Var = new l6(ks2Var, (byte) 18);
                    this.k0 = null;
                    this.j0 = true;
                    if (js2Var.a(l6Var, this) == jm1Var) {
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
