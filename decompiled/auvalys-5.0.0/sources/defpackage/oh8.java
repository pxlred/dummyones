package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ qh8 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh8(qh8 qh8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = qh8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((oh8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        qh8 qh8Var = this.k0;
        switch (b) {
            case 0:
                return new oh8(qh8Var, ek1Var, (byte) 0);
            case 1:
                return new oh8(qh8Var, ek1Var, (byte) 1);
            default:
                return new oh8(qh8Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    qh8 qh8Var = this.k0;
                    this.j0 = true;
                    if (qh8Var.d(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    qh8 qh8Var2 = this.k0;
                    this.j0 = true;
                    if (qh8Var2.f(this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                try {
                    try {
                        try {
                            if (!z3) {
                                x32.R(obj);
                                ig8 ig8Var = k.e;
                                if (ig8Var == null) {
                                    throw new IllegalStateException("Spotify not started");
                                }
                                m6 m6Var = new m6(new z20((Object) this.k0.c, (Object) ig8Var, ek1Var, (byte) 2), (byte) 8);
                                bj bjVar = new bj((Object) this.k0, (byte) 13);
                                this.j0 = true;
                                if (m6Var.a(bjVar, this) == jm1Var3) {
                                    return jm1Var3;
                                }
                            } else {
                                if (!z3) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                x32.R(obj);
                            }
                        } catch (Exception e) {
                            if (this.k0.o.isEmpty()) {
                                qh8 qh8Var3 = this.k0;
                                sh8.Z.getClass();
                                qh8Var3.l.setValue(ww6.p(e));
                            }
                        }
                        return dj9.a;
                    } catch (CancellationException e2) {
                        throw e2;
                    }
                } finally {
                    this.k0.k.setValue(Boolean.FALSE);
                    this.k0.q = true;
                }
        }
    }
}
