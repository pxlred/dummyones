package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class so8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ ap8 k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so8(String str, ap8 ap8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.l0 = str;
        this.k0 = ap8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((so8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new so8(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new so8(this.k0, this.l0, ek1Var, (byte) 1);
            default:
                return new so8(this.l0, this.k0, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws qv5 {
        byte b = this.i0;
        ap8 ap8Var = this.k0;
        jm1 jm1Var = jm1.X;
        String str = this.l0;
        ek1 ek1Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z && !z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                while (ap8Var.h.get(str) == null) {
                    this.j0 = true;
                    if (s38.z0(40L, this) == jm1Var) {
                        return jm1Var;
                    }
                }
                return ap8Var.h.get(str);
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                this.j0 = true;
                Set set = ap8.p;
                Object objM = ap8Var.m(str, this);
                return objM == jm1Var ? jm1Var : objM;
            default:
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        so8 so8Var = new so8(ap8Var, str, ek1Var, b2);
                        this.j0 = true;
                        obj = c0a.w(90000L, so8Var, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return (mo8) obj;
                } catch (pa9 unused) {
                    throw new qv5(str, "the lookup took longer than 90 s", false);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so8(ap8 ap8Var, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = ap8Var;
        this.l0 = str;
    }
}
