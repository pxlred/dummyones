package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sr4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ zq5 k0;
    public final /* synthetic */ zq5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr4(boolean z, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.j0 = z;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((sr4) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                ((sr4) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((sr4) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.l0;
        zq5 zq5Var2 = this.k0;
        switch (b) {
            case 0:
                return new sr4(zq5Var2, zq5Var, ek1Var, (byte) 0);
            case 1:
                return new sr4(this.j0, zq5Var2, zq5Var, ek1Var);
            default:
                return new sr4(zq5Var2, zq5Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.l0;
        zq5 zq5Var2 = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    long jLongValue = ((Number) zq5Var2.getValue()).longValue();
                    rr4 rr4Var = rr4.a;
                    long jElapsedRealtime = jLongValue - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime > 0) {
                        zq5Var.setValue(Boolean.TRUE);
                        this.j0 = true;
                        if (s38.z0(jElapsedRealtime, this) == jm1Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 1:
                x32.R(obj);
                if (!this.j0) {
                    zq5Var2.setValue(ge2.X);
                    zq5Var.setValue(Boolean.FALSE);
                    break;
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                        this.j0 = true;
                        if (s38.z0(3000L, this) == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(Boolean.FALSE);
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr4(zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
    }
}
