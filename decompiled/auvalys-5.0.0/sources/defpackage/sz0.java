package defpackage;

import android.content.Context;
import android.view.textclassifier.TextClassifier;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sz0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 2;
    public boolean j0;
    public final /* synthetic */ long k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(long j, vc7 vc7Var, z83 z83Var, lx8 lx8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = j;
        this.l0 = vc7Var;
        this.m0 = z83Var;
        this.n0 = lx8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((sz0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((sz0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((sz0) o((ek1) obj2, (TextClassifier) obj)).q(dj9Var);
            default:
                return ((sz0) o((ek1) obj2, (cr7) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new sz0((Context) this.l0, (bq) obj3, (rb8) obj2, this.k0, ek1Var);
            case 1:
                return new sz0(this.k0, (vc7) this.l0, (z83) obj3, (lx8) obj2, ek1Var);
            case 2:
                sz0 sz0Var = new sz0(this.k0, ek1Var, (ue6) obj3, (CharSequence) obj2);
                sz0Var.l0 = obj;
                return sz0Var;
            default:
                sz0 sz0Var2 = new sz0((er7) obj3, this.k0, (xc7) obj2, ek1Var);
                sz0Var2.l0 = obj;
                return sz0Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        long j = this.k0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.n0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    vz0 vz0Var = vz0.a;
                    Context applicationContext = ((Context) this.l0).getApplicationContext();
                    applicationContext.getClass();
                    this.j0 = true;
                    if (vz0Var.c(applicationContext, (bq) obj3, (rb8) obj2, this.k0, null, false, this) == jm1Var) {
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
                    this.j0 = true;
                    if (s38.z0(j, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ((vc7) this.l0).X = true;
                ((de6) ((z83) obj3)).a(0);
                ((lx8) obj2).a.a();
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    TextClassifier textClassifier = (TextClassifier) this.l0;
                    this.j0 = true;
                    if (((ue6) obj3).a((CharSequence) obj2, this.k0, textClassifier, this) == jm1Var) {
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
                er7 er7Var = (er7) obj3;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    cr7 cr7Var = (cr7) this.l0;
                    float fH = er7Var.h(j);
                    hx4 hx4Var = new hx4(obj2, (Object) er7Var, (Object) cr7Var, (byte) 20);
                    this.j0 = true;
                    if (ut8.d(0.0f, fH, null, hx4Var, this, 12) == jm1Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(long j, ek1 ek1Var, ue6 ue6Var, CharSequence charSequence) {
        super(2, ek1Var);
        this.m0 = ue6Var;
        this.n0 = charSequence;
        this.k0 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(er7 er7Var, long j, xc7 xc7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = er7Var;
        this.k0 = j;
        this.n0 = xc7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(Context context, bq bqVar, rb8 rb8Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = bqVar;
        this.n0 = rb8Var;
        this.k0 = j;
    }
}
