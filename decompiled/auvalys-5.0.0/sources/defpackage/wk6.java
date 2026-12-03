package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ h13 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wk6(h13 h13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((wk6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        h13 h13Var = this.l0;
        switch (b) {
            case 0:
                wk6 wk6Var = new wk6(h13Var, ek1Var, (byte) 0);
                wk6Var.k0 = obj;
                return wk6Var;
            case 1:
                wk6 wk6Var2 = new wk6(h13Var, ek1Var, (byte) 1);
                wk6Var2.k0 = obj;
                return wk6Var2;
            default:
                wk6 wk6Var3 = new wk6(h13Var, ek1Var, (byte) 2);
                wk6Var3.k0 = obj;
                return wk6Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        byte b = this.i0;
        h13 h13Var = this.l0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                dj9 dj9Var = dj9.a;
                try {
                    if (!z) {
                        x32.R(obj);
                        this.k0 = null;
                        this.j0 = true;
                        if (h13Var.b(this) == jm1Var) {
                        }
                    } else if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                    }
                    tg7Var = dj9Var;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysPlaylists", "YouTube playlist change failed", thA);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                try {
                } catch (Throwable th2) {
                    obj = new tg7(th2);
                }
                if (!z2) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    qg5 qg5Var = new qg5(h13Var, ek1Var, (byte) 5);
                    this.k0 = null;
                    this.j0 = true;
                    obj = rr5.x0(mw1Var, qg5Var, this);
                    if (obj == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (!(obj instanceof tg7)) {
                    break;
                }
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    if (((im1) this.k0).H().k0(jd9.Y) != null) {
                        this.j0 = true;
                        Object objB = h13Var.b(this);
                        if (objB == jm1Var) {
                            break;
                        }
                    } else {
                        qi0.p("Expected a TransactionElement in the CoroutineContext but none was found.");
                    }
                } else if (z3) {
                    x32.R(obj);
                    break;
                } else {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                }
                break;
        }
        return obj;
    }
}
