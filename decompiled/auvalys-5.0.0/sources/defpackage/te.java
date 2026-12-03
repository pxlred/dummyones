package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class te extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ zq5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ te(zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 1:
                ((te) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((te) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.k0;
        switch (b) {
            case 0:
                return new te(zq5Var, ek1Var, (byte) 0);
            case 1:
                return new te(zq5Var, ek1Var, (byte) 1);
            case 2:
                return new te(zq5Var, ek1Var, (byte) 2);
            case 3:
                return new te(zq5Var, ek1Var, (byte) 3);
            case 4:
                return new te(zq5Var, ek1Var, (byte) 4);
            case 5:
                return new te(zq5Var, ek1Var, (byte) 5);
            case 6:
                return new te(zq5Var, ek1Var, (byte) 6);
            default:
                return new te(zq5Var, ek1Var, (byte) 7);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        long jLongValue;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.k0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        this.j0 = true;
                        if (s38.z0(5000L, this) == jm1Var) {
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
                boolean z2 = this.j0;
                if (z2 && !z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    do {
                        zq5Var.setValue(Long.valueOf(System.currentTimeMillis()));
                        jLongValue = 60050 - (((Number) zq5Var.getValue()).longValue() % 60000);
                        this.j0 = true;
                    } while (s38.z0(jLongValue, this) != jm1Var);
                }
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    if (((g76) zq5Var.getValue()) != null) {
                        this.j0 = true;
                        if (s38.z0(1000L, this) == jm1Var) {
                            break;
                        }
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(null);
                break;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new aq4(zq5Var, (byte) 0));
                    b7 b7Var = new b7(2, ek1Var, (byte) 12);
                    this.j0 = true;
                    Object objV = y12.V(m6VarO, b7Var, this);
                    if (objV == jm1Var) {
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
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(10000L, this) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    rb2 rb2Var = o47.a;
                    if (((p27) zq5Var.getValue()) != null) {
                        this.j0 = true;
                        if (s38.z0(4000L, this) == jm1Var) {
                            break;
                        }
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                rb2 rb2Var2 = o47.a;
                zq5Var.setValue(null);
                break;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(450L, this) == jm1Var) {
                        break;
                    }
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ArrayList arrayList = kn8.a;
                zq5Var.setValue(Boolean.TRUE);
                break;
            default:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(450L, this) == jm1Var) {
                        break;
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ArrayList arrayList2 = kn8.a;
                zq5Var.setValue(Boolean.TRUE);
                break;
        }
        return dj9Var;
    }
}
