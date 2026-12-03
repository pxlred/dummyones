package defpackage;

import android.content.Context;
import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d48 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d48(bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((d48) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new d48(bqVar, ek1Var, (byte) 0);
            case 1:
                return new d48(bqVar, ek1Var, (byte) 1);
            case 2:
                return new d48(bqVar, ek1Var, (byte) 2);
            case 3:
                return new d48(bqVar, ek1Var, (byte) 3);
            case 4:
                return new d48(bqVar, ek1Var, (byte) 4);
            case 5:
                return new d48(bqVar, ek1Var, (byte) 5);
            case 6:
                return new d48(bqVar, ek1Var, (byte) 6);
            case 7:
                return new d48(bqVar, ek1Var, (byte) 7);
            case 8:
                return new d48(bqVar, ek1Var, (byte) 8);
            case 9:
                return new d48(bqVar, ek1Var, (byte) 9);
            default:
                return new d48(bqVar, ek1Var, (byte) 10);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    aj0 aj0Var = bqVar.f;
                    this.j0 = true;
                    Serializable serializableB0 = aj0Var.b0(this);
                    if (serializableB0 == jm1Var) {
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
                    if (oz.J0(bqVar, this) == jm1Var) {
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
                    aj0 aj0Var2 = bqVar.f;
                    this.j0 = true;
                    Object objJ = aj0Var2.J(this);
                    if (objJ == jm1Var) {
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
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    js2 js2VarQ0 = bqVar.e.q0(r62.b);
                    a7 a7Var = a7.r0;
                    this.j0 = true;
                    if (js2VarQ0.a(a7Var, this) == jm1Var) {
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
            case 4:
                aj0 aj0Var3 = bqVar.e;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    js2 js2VarQ02 = aj0Var3.q0(xd8.d);
                    js2 js2VarQ03 = aj0Var3.q0(xd8.f);
                    pr prVar = new pr(3, null, (byte) 8);
                    a7 a7Var2 = a7.t0;
                    this.j0 = true;
                    Object objS = y76.s(this, a7Var2, i40.i0, new ct2((w13) prVar, ek1Var, (byte) 4), new js2[]{js2VarQ02, js2VarQ03});
                    if (objS != jm1Var) {
                        objS = dj9Var;
                    }
                    if (objS == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    js2 js2VarQ04 = bqVar.e.q0(xd8.a);
                    a7 a7Var3 = a7.u0;
                    this.j0 = true;
                    if (js2VarQ04.a(a7Var3, this) == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    js2 js2VarQ05 = bqVar.e.q0(xd8.e);
                    a7 a7Var4 = a7.v0;
                    this.j0 = true;
                    if (js2VarQ05.a(a7Var4, this) == jm1Var) {
                        break;
                    }
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 7:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    cn8 cn8Var = cn8.a;
                    cn8.d(bqVar);
                    s57 s57Var = s57.E0;
                    this.j0 = true;
                    if (s57Var.x(bqVar, false, this) == jm1Var) {
                        break;
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    Object obj2 = ((ug7) obj).X;
                    break;
                }
                break;
            case 8:
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    this.j0 = true;
                    if (n29Var.l(bqVar, this) == jm1Var) {
                        break;
                    }
                } else if (!z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 9:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    n29 n29Var2 = n29.a;
                    Context context = bqVar.a;
                    this.j0 = true;
                    if (n29Var2.j(context, this) == jm1Var) {
                        break;
                    }
                } else if (!z10) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    s57 s57Var2 = s57.E0;
                    this.j0 = true;
                    if (s57Var2.x(bqVar, false, this) == jm1Var) {
                        break;
                    }
                } else if (!z11) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    Object obj3 = ((ug7) obj).X;
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
