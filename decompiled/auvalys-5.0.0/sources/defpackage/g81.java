package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g81 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ long k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g81(long j, vc7 vc7Var, vc7 vc7Var2, z83 z83Var, lx8 lx8Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.k0 = j;
        this.l0 = vc7Var;
        this.m0 = vc7Var2;
        this.n0 = z83Var;
        this.o0 = lx8Var;
        this.p0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((g81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((g81) o((ek1) obj2, (cr7) obj)).q(dj9Var);
            case 2:
                return ((g81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((g81) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.m0;
        switch (b) {
            case 0:
                return new g81((v2a) this.l0, (String) obj5, this.k0, (Context) obj4, (Uri) obj3, (zq5) obj2, ek1Var, (byte) 0);
            case 1:
                g81 g81Var = new g81((yj9) obj5, (dj1) obj4, (hf0) obj3, this.k0, (t14) obj2, ek1Var);
                g81Var.l0 = obj;
                return g81Var;
            case 2:
                return new g81(this.k0, (vc7) this.l0, (vc7) obj5, (z83) obj4, (lx8) obj3, (zq5) obj2, ek1Var);
            default:
                return new g81((qe6) this.l0, (String) obj5, this.k0, (q79) obj4, (b69) obj3, (gy5) obj2, ek1Var, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        String str;
        byte b = this.i0;
        byte b2 = 14;
        long j = this.k0;
        byte b3 = 12;
        Object obj2 = this.n0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.o0;
        Object obj4 = this.m0;
        Object obj5 = this.p0;
        dj9 dj9Var = dj9.a;
        Object objX0 = null;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    v2a v2aVar = (v2a) this.l0;
                    String str2 = (String) obj4;
                    eb ebVar = new eb(b3, (Context) obj2, (Uri) obj3, str2);
                    q8 q8Var = new q8((zq5) obj5, b2);
                    this.j0 = true;
                    if (v2aVar.j(str2, this.k0, ebVar, q8Var, this) == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                hf0 hf0Var = (hf0) obj3;
                dj1 dj1Var = (dj1) obj2;
                yj9 yj9Var = (yj9) obj4;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    cr7 cr7Var = (cr7) this.l0;
                    yj9Var.e = dj1Var.r1(hf0Var, j);
                    s4 s4Var = new s4(dj1Var, yj9Var, (t14) obj5, cr7Var);
                    eb ebVar2 = new eb(dj1Var, yj9Var, hf0Var, b2);
                    this.j0 = true;
                    if (yj9Var.a(s4Var, ebVar2, this) == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(j, this) == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (!((vc7) this.l0).X && ot5.f((zq5) obj5)) {
                    ((vc7) obj4).X = true;
                    ((de6) ((z83) obj2)).a(0);
                    ((lx8) obj3).a.a();
                }
                break;
            default:
                gy5 gy5Var = (gy5) obj5;
                String str3 = (String) obj4;
                b69 b69Var = (b69) obj3;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    qe6 qe6Var = (qe6) this.l0;
                    this.j0 = true;
                    ue6 ue6Var = (ue6) qe6Var;
                    ue6Var.getClass();
                    if (str3.length() == 0) {
                        str = str3;
                        if (objX0 == jm1Var) {
                        }
                    } else {
                        long j2 = this.k0;
                        if (!q79.c(j2)) {
                            str = str3;
                            objX0 = rr5.x0(ue6Var.a, new re((Object) ue6Var, (Object) new te6(j2, null, ue6Var, str3), (ek1) (objArr == true ? 1 : 0), b3), this);
                        }
                        if (objX0 == jm1Var) {
                        }
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objX0 = obj;
                    str = str3;
                }
                q79 q79Var = (q79) objX0;
                if (q79Var != null) {
                    long j3 = q79Var.a;
                    long jA = or8.a(gy5Var.i((int) (j3 >> 32)), gy5Var.i((int) (j3 & 4294967295L)));
                    if (!q79.a(jA, (q79) obj2) && tt3.o0(b69Var.l().a.Y, str) && gy5Var == b69Var.b) {
                        b69Var.c.b(b69.b(b69Var.l().a, jA));
                        b69Var.v = new q79(jA);
                    }
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g81(yj9 yj9Var, dj1 dj1Var, hf0 hf0Var, long j, t14 t14Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.m0 = yj9Var;
        this.n0 = dj1Var;
        this.o0 = hf0Var;
        this.k0 = j;
        this.p0 = t14Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g81(Object obj, String str, long j, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = str;
        this.k0 = j;
        this.n0 = obj2;
        this.o0 = obj3;
        this.p0 = obj4;
    }
}
