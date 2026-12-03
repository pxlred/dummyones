package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ r81 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd3(int i, bq bqVar, r81 r81Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = i;
        this.l0 = bqVar;
        this.m0 = r81Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rd3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new rd3(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            case 1:
                return new rd3(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
            default:
                return new rd3(this.k0, this.l0, this.m0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        List list;
        List list2;
        List list3;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = this.k0;
        r81 r81Var = this.m0;
        bq bqVar = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                    list = null;
                }
                if (b2 == 0) {
                    x32.R(obj);
                    bd3 bd3Var = bd3.a;
                    this.j0 = (byte) 1;
                    obj = r55.G(new z20(bqVar, r81Var, (ek1) null, (byte) 1), this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                list = (List) obj;
                if (list == null) {
                    return dj9Var;
                }
                e86 e86Var = be3.a;
                px1 px1Var = w32.a;
                q83 q83Var = q55.a;
                nd3 nd3Var = new nd3(i, null, list, (byte) 2);
                this.j0 = (byte) 2;
                if (rr5.x0(q83Var, nd3Var, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
            case 1:
                byte b3 = this.j0;
                try {
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    fo0.B("home: ", e4.getClass().getSimpleName(), ": ", e4.getMessage(), "Auvalys");
                    list2 = null;
                }
                if (b3 == 0) {
                    x32.R(obj);
                    bd3 bd3Var2 = bd3.a;
                    this.j0 = (byte) 1;
                    obj = r55.G(new o50(bqVar, (Object) r81Var, (ek1) null, (byte) 4), this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                list2 = (List) obj;
                if (list2 == null) {
                    return dj9Var;
                }
                e86 e86Var2 = be3.a;
                px1 px1Var2 = w32.a;
                q83 q83Var2 = q55.a;
                nd3 nd3Var2 = new nd3(i, null, list2, (byte) 3);
                this.j0 = (byte) 2;
                if (rr5.x0(q83Var2, nd3Var2, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
            default:
                byte b4 = this.j0;
                try {
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    fo0.B("home: ", e6.getClass().getSimpleName(), ": ", e6.getMessage(), "Auvalys");
                    list3 = null;
                }
                if (b4 == 0) {
                    x32.R(obj);
                    bd3 bd3Var3 = bd3.a;
                    this.j0 = (byte) 1;
                    obj = r55.G(new qc3(bqVar, r81Var, null), this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                list3 = (List) obj;
                if (list3 == null) {
                    return dj9Var;
                }
                e86 e86Var3 = be3.a;
                px1 px1Var3 = w32.a;
                q83 q83Var3 = q55.a;
                nd3 nd3Var3 = new nd3(i, null, list3, (byte) 4);
                this.j0 = (byte) 2;
                if (rr5.x0(q83Var3, nd3Var3, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
        }
    }
}
