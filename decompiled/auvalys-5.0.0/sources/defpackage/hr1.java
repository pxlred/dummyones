package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public byte k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ boolean m0;
    public Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(ek1 ek1Var, h13 h13Var, lj7 lj7Var, boolean z, boolean z2) {
        super(2, ek1Var);
        this.j0 = z;
        this.m0 = z2;
        this.o0 = lj7Var;
        this.p0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((hr1) o((ek1) obj2, (md9) obj)).q(dj9Var);
            default:
                return ((hr1) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        switch (b) {
            case 0:
                h13 h13Var = (h13) obj2;
                hr1 hr1Var = new hr1(ek1Var, h13Var, (lj7) obj3, this.j0, this.m0);
                hr1Var.l0 = obj;
                return hr1Var;
            default:
                hr1 hr1Var2 = new hr1((bq) obj3, (zw5) obj2, this.m0, ek1Var);
                hr1Var2.l0 = obj;
                return hr1Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
    
        if (r13.f(r3, r1, r12) == r5) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018a  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        md9 md9Var;
        ld9 ld9Var;
        md9 md9Var2;
        md9 md9Var3;
        Object objD;
        md9 md9Var4;
        Object obj2;
        Object tg7Var;
        Throwable thA;
        zw5 zw5Var;
        boolean z;
        switch (this.i0) {
            case 0:
                h13 h13Var = (h13) this.p0;
                lj7 lj7Var = (lj7) this.o0;
                boolean z2 = this.m0;
                jm1 jm1Var = jm1.X;
                byte b = this.k0;
                if (b == 0) {
                    x32.R(obj);
                    md9Var = (md9) this.l0;
                    if (!this.j0) {
                        md9Var.getClass();
                        return h13Var.b(((n67) md9Var).c());
                    }
                    ld9Var = z2 ? ld9.X : ld9.Y;
                    if (z2) {
                        c7 c7Var = new c7(null, h13Var);
                        this.l0 = md9Var;
                        this.n0 = null;
                        this.k0 = (byte) 3;
                        objD = md9Var.d(ld9Var, c7Var, this);
                        if (objD != jm1Var) {
                        }
                    } else {
                        this.l0 = md9Var;
                        this.n0 = ld9Var;
                        this.k0 = (byte) 1;
                        Boolean boolB = md9Var.b(this);
                        if (boolB != jm1Var) {
                            md9Var2 = md9Var;
                            obj = boolB;
                        }
                    }
                    return jm1Var;
                }
                if (b != 1) {
                    if (b == 2) {
                        ld9Var = (ld9) this.n0;
                        md9Var3 = (md9) this.l0;
                        x32.R(obj);
                        md9Var = md9Var3;
                        c7 c7Var2 = new c7(null, h13Var);
                        this.l0 = md9Var;
                        this.n0 = null;
                        this.k0 = (byte) 3;
                        objD = md9Var.d(ld9Var, c7Var2, this);
                        if (objD != jm1Var) {
                            md9Var4 = md9Var;
                            obj = objD;
                            if (!z2) {
                            }
                        }
                        return jm1Var;
                    }
                    if (b == 3) {
                        md9Var4 = (md9) this.l0;
                        x32.R(obj);
                        if (!z2) {
                            return obj;
                        }
                        this.l0 = obj;
                        this.k0 = (byte) 4;
                        Boolean boolB2 = md9Var4.b(this);
                        if (boolB2 != jm1Var) {
                            obj2 = obj;
                            obj = boolB2;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        }
                        return jm1Var;
                    }
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj3 = this.l0;
                    x32.R(obj);
                    obj2 = obj3;
                    if (!((Boolean) obj).booleanValue()) {
                        return obj2;
                    }
                    gu3 gu3VarE = lj7Var.e();
                    if (((AtomicBoolean) gu3VarE.a.g.h0).get()) {
                        return obj2;
                    }
                    gu3VarE.b.h(gu3VarE.f, gu3VarE.g);
                    return obj2;
                }
                ld9Var = (ld9) this.n0;
                md9Var2 = (md9) this.l0;
                x32.R(obj);
                if (((Boolean) obj).booleanValue()) {
                    md9Var = md9Var2;
                    c7 c7Var22 = new c7(null, h13Var);
                    this.l0 = md9Var;
                    this.n0 = null;
                    this.k0 = (byte) 3;
                    objD = md9Var.d(ld9Var, c7Var22, this);
                    if (objD != jm1Var) {
                    }
                    return jm1Var;
                }
                gu3 gu3VarE2 = lj7Var.e();
                this.l0 = md9Var2;
                this.n0 = ld9Var;
                this.k0 = (byte) 2;
                i52.Y(gu3VarE2.a);
                Object objM = gu3VarE2.b.m(this);
                if (objM != jm1Var) {
                    objM = dj9.a;
                }
                if (objM != jm1Var) {
                    md9Var3 = md9Var2;
                    md9Var = md9Var3;
                    c7 c7Var222 = new c7(null, h13Var);
                    this.l0 = md9Var;
                    this.n0 = null;
                    this.k0 = (byte) 3;
                    objD = md9Var.d(ld9Var, c7Var222, this);
                    if (objD != jm1Var) {
                    }
                }
                return jm1Var;
            default:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.k0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b2 == 0) {
                    x32.R(obj);
                    bq bqVar = (bq) this.o0;
                    zw5 zw5Var2 = (zw5) this.p0;
                    boolean z3 = this.m0;
                    vb8 vb8VarA = bqVar.a().A();
                    String str = zw5Var2.a;
                    Long l = z3 ? new Long(System.currentTimeMillis()) : null;
                    this.l0 = null;
                    this.n0 = zw5Var2;
                    this.j0 = z3;
                    this.k0 = (byte) 1;
                    if (vb8VarA.h(str, l, this) == jm1Var2) {
                        return jm1Var2;
                    }
                    zw5Var = zw5Var2;
                    z = z3;
                } else {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        tg7Var = dj9Var;
                        thA = ug7.a(tg7Var);
                        if (thA != null) {
                            Log.w("AuvalysWidget", "like failed", thA);
                        }
                        return dj9Var;
                    }
                    z = this.j0;
                    zw5Var = (zw5) this.n0;
                    x32.R(obj);
                }
                if (!zp8.N(zw5Var.a, "local:", false)) {
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        String str2 = zw5Var.a;
                        this.l0 = null;
                        this.n0 = null;
                        this.k0 = (byte) 2;
                        break;
                    }
                }
                tg7Var = dj9Var;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(bq bqVar, zw5 zw5Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = bqVar;
        this.p0 = zw5Var;
        this.m0 = z;
    }
}
