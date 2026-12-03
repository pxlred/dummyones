package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(um umVar, boolean z, qo qoVar, f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = umVar;
        this.k0 = z;
        this.m0 = qoVar;
        this.n0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((r04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((r04) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 2:
                return ((r04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((r04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((r04) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        boolean z = this.k0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new r04((wp7) this.l0, (oc9) obj3, this.k0, (Context) obj2, ek1Var);
            case 1:
                r04 r04Var = new r04((k35) obj3, (fc5) obj2, z, ek1Var);
                r04Var.l0 = obj;
                return r04Var;
            case 2:
                return new r04(z, (bq) obj3, (zq5) obj2, ek1Var);
            case 3:
                return new r04((um) this.l0, this.k0, (qo) obj3, (f13) obj2, ek1Var);
            default:
                return new r04((zq5) obj3, z, (aq5) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objX0;
        zq5 zq5Var;
        Object objX02;
        byte b = this.i0;
        byte b2 = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.n0;
        boolean z = this.k0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.m0;
        ek1 ek1Var = null;
        byte b3 = 1;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    wp7 wp7Var = (wp7) this.l0;
                    String str = ((oc9) obj3).a;
                    this.j0 = true;
                    objX0 = kz7.x0(wp7Var, str, z, this);
                    if (objX0 == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objX0 = obj;
                }
                boolean zBooleanValue = ((Boolean) objX0).booleanValue();
                Handler handler = io5.a;
                io5.a((Context) obj2, zBooleanValue ? R.string.menus_msg_refetched : R.string.menus_msg_refetch_failed, new Object[0], false);
                break;
            case 1:
                fc5 fc5Var = (fc5) obj2;
                k35 k35Var = (k35) obj3;
                gw6 gw6Var = (gw6) this.l0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    String str2 = fc5Var.a;
                    str2.getClass();
                    sj8 sj8VarO = k35Var.o(str2);
                    if (z) {
                        rr5.Y(gw6Var, null, null, new g25(k35Var, fc5Var, ek1Var, b3), 3);
                    }
                    a15 a15VarB = k35Var.b();
                    String str3 = fc5Var.a;
                    str3.getClass();
                    a15VarB.getClass();
                    js2 js2VarU = w02.U(l80.F(new lt2(t32.r(a15VarB.a, new String[]{"lyrics"}, new k52(str3, (byte) 29)), sj8VarO, new kg4(k35Var, ek1Var, b3), b2)), w32.a);
                    os2 os2Var = new os2(gw6Var, (byte) 1);
                    this.l0 = null;
                    this.j0 = true;
                    if (js2VarU.a(os2Var, this) == jm1Var) {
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
            case 2:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    if (z) {
                        zq5Var = (zq5) obj2;
                        List list = i32.a;
                        this.l0 = zq5Var;
                        this.j0 = true;
                        px1 px1Var = w32.a;
                        objX02 = rr5.x0(mw1.Z, new h32((bq) obj3, null), this);
                        if (objX02 == jm1Var) {
                            break;
                        }
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var = (zq5) this.l0;
                    x32.R(obj);
                    objX02 = obj;
                }
                Map map = ps7.a;
                zq5Var.setValue((j32) objX02);
                break;
            case 3:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    um umVar = (um) this.l0;
                    float f = z ? 1.0f : 0.0f;
                    this.j0 = true;
                    if (um.b(umVar, new Float(f), (qo) obj3, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ((f13) obj2).a();
                break;
            default:
                zq5 zq5Var2 = (zq5) obj3;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    gv6 gv6Var = (gv6) zq5Var2.getValue();
                    if (gv6Var != null) {
                        aq5 aq5Var = (aq5) obj2;
                        ws3 hv6Var = z ? new hv6(gv6Var) : new fv6(gv6Var);
                        if (aq5Var != null) {
                            this.l0 = zq5Var2;
                            this.j0 = true;
                            if (aq5Var.a(hv6Var, this) == jm1Var) {
                                break;
                            }
                        }
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5Var2 = (zq5) this.l0;
                    x32.R(obj);
                }
                zq5Var2.setValue(null);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(k35 k35Var, fc5 fc5Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = k35Var;
        this.n0 = fc5Var;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(zq5 zq5Var, boolean z, aq5 aq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = zq5Var;
        this.k0 = z;
        this.n0 = aq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(wp7 wp7Var, oc9 oc9Var, boolean z, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = wp7Var;
        this.m0 = oc9Var;
        this.k0 = z;
        this.n0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(boolean z, bq bqVar, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.m0 = bqVar;
        this.n0 = zq5Var;
    }
}
