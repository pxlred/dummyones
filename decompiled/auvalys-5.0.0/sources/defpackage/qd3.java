package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public int k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd3(byte b, int i, ek1 ek1Var, Object obj) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = i;
        this.l0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qd3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new qd3((byte) 0, this.k0, ek1Var, (bq) obj2);
            case 1:
                return new qd3((byte) 1, this.k0, ek1Var, (um) obj2);
            case 2:
                return new qd3((byte) 2, this.k0, ek1Var, (zq5) obj2);
            default:
                return new qd3((ej6) obj2, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r0.f() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (((java.lang.Number) r0.f.getValue()).floatValue() < 0.0f) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (((java.lang.Number) r0.e()).floatValue() < (-0.001f)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        if (((java.lang.Number) r0.e()).floatValue() >= r4.d()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        r2 = new java.lang.Float(r4.d());
        r14.k0 = r3;
        r14.j0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r0.g(r14, r2) != r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b7, code lost:
    
        r0 = r3;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ArrayList arrayList;
        Object objR0;
        int i;
        byte b = this.i0;
        zl1 zl1Var = this.Y;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.l0;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                byte b3 = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                    arrayList = null;
                }
                if (b3 == 0) {
                    x32.R(obj);
                    aj0 aj0Var = ((bq) obj2).f;
                    this.j0 = (byte) 1;
                    objR0 = aj0Var.R0(this);
                    if (objR0 == jm1Var) {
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
                    objR0 = obj;
                }
                arrayList = new ArrayList();
                Iterator it = ((Iterable) objR0).iterator();
                while (it.hasNext()) {
                    n81.v0(arrayList, ((zl5) it.next()).b);
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    e86 e86Var = be3.a;
                    int i2 = this.k0;
                    px1 px1Var = w32.a;
                    q83 q83Var = q55.a;
                    nd3 nd3Var = new nd3(i2, null, arrayList, (byte) 1);
                    this.j0 = (byte) 2;
                    if (rr5.x0(q83Var, nd3Var, this) == jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9Var;
            case 1:
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    long j = this.k0 * 45;
                    this.j0 = (byte) 1;
                    if (s38.z0(j, this) == jm1Var) {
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
                Float f = new Float(1.0f);
                li8 li8VarF0 = rw.f0(0.74f, 280.0f, null, 4);
                this.j0 = (byte) 2;
                if (um.b((um) obj2, f, li8VarF0, null, null, this, 12) == jm1Var) {
                    return jm1Var;
                }
                return dj9Var;
            case 2:
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    lj5 lj5Var = new lj5((byte) 14);
                    this.j0 = (byte) 1;
                    zl1Var.getClass();
                    if (a52.H(zl1Var).o0(this, lj5Var) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        List list = ot5.a;
                        ((zt5) ((zq5) obj2).getValue()).e(this.k0);
                        return dj9Var;
                    }
                    x32.R(obj);
                }
                lj5 lj5Var2 = new lj5((byte) 15);
                this.j0 = (byte) 2;
                zl1Var.getClass();
                if (a52.H(zl1Var).o0(this, lj5Var2) == jm1Var) {
                    return jm1Var;
                }
                List list2 = ot5.a;
                ((zt5) ((zq5) obj2).getValue()).e(this.k0);
                return dj9Var;
            default:
                ej6 ej6Var = (ej6) obj2;
                um umVar = ej6Var.b;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    i = 0;
                } else {
                    if (b6 != 1) {
                        if (b6 != 2) {
                            if (b6 == 3) {
                                x32.R(obj);
                                return dj9Var;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i3 = this.k0;
                        x32.R(obj);
                        i = i3;
                        cj6 cj6Var = new cj6(ej6Var, ek1Var, b2);
                        this.k0 = i;
                        this.j0 = (byte) 3;
                        if (k02.u(this, cj6Var) == jm1Var) {
                            return jm1Var;
                        }
                        return dj9Var;
                    }
                    i = this.k0;
                    x32.R(obj);
                }
                while (true) {
                    if (ej6Var.g > 1.0f) {
                        break;
                    } else {
                        int i4 = i + 1;
                        if (i >= 5) {
                            i = i4;
                            break;
                        } else {
                            vg6 vg6Var = new vg6((byte) 12);
                            this.k0 = i4;
                            this.j0 = (byte) 1;
                            zl1Var.getClass();
                            if (a52.H(zl1Var).o0(this, vg6Var) == jm1Var) {
                                return jm1Var;
                            }
                            i = i4;
                        }
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd3(ej6 ej6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = ej6Var;
    }
}
