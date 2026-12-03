package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eu6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ v13 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu6(v13 v13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = v13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((eu6) o((ek1) obj2, (qq5) obj)).q(dj9Var);
            case 1:
                return ((eu6) o((ek1) obj2, (qq5) obj)).q(dj9Var);
            default:
                return ((eu6) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        v13 v13Var = this.l0;
        switch (b) {
            case 0:
                eu6 eu6Var = new eu6(v13Var, ek1Var, (byte) 0);
                eu6Var.k0 = obj;
                return eu6Var;
            case 1:
                eu6 eu6Var2 = new eu6(v13Var, ek1Var, (byte) 1);
                eu6Var2.k0 = obj;
                return eu6Var2;
            default:
                eu6 eu6Var3 = new eu6(v13Var, ek1Var, (byte) 2);
                eu6Var3.k0 = obj;
                return eu6Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        v13 v13Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    qq5 qq5Var = (qq5) this.k0;
                    this.j0 = true;
                    obj = v13Var.l(qq5Var, this);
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
                qq5 qq5Var2 = (qq5) obj;
                qq5Var2.getClass();
                ((AtomicBoolean) qq5Var2.b.Y).set(true);
                return qq5Var2;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    qq5 qq5Var3 = new qq5(new LinkedHashMap(((qq5) this.k0).a()), false);
                    this.k0 = qq5Var3;
                    this.j0 = true;
                    return v13Var.l(qq5Var3, this) == jm1Var ? jm1Var : qq5Var3;
                }
                if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qq5 qq5Var4 = (qq5) this.k0;
                x32.R(obj);
                return qq5Var4;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    im1 im1Var = (im1) this.k0;
                    this.j0 = true;
                    if (v13Var.l(im1Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}
