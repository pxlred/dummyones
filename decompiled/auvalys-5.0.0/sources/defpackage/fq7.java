package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fq7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public final /* synthetic */ float j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(sm8 sm8Var, pr8 pr8Var, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = sm8Var;
        this.l0 = pr8Var;
        this.j0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((fq7) o((ek1) obj2, (kq7) obj)).q(dj9Var);
                break;
            default:
                ((fq7) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        float f = this.j0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                fq7 fq7Var = new fq7((xc7) obj2, f, ek1Var);
                fq7Var.k0 = obj;
                return fq7Var;
            default:
                return new fq7((sm8) this.k0, (pr8) obj2, f, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                x32.R(obj);
                kq7 kq7Var = (kq7) this.k0;
                ((xc7) this.l0).X = kq7Var.a(this.j0);
                break;
            default:
                x32.R(obj);
                pr8 pr8Var = ((sm8) this.k0).l;
                pr8 pr8Var2 = (pr8) this.l0;
                if (pr8Var == pr8Var2 && !pr8Var2.a) {
                    ((sm8) this.k0).d(new Float(this.j0));
                }
                break;
        }
        return dj9.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(xc7 xc7Var, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = xc7Var;
        this.j0 = f;
    }
}
