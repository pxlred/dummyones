package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wl8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public zq5 k0;
    public final /* synthetic */ zq5 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ Context n0;
    public final /* synthetic */ zq5 o0;
    public final /* synthetic */ a86 p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ zq5 r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;
    public final /* synthetic */ b86 u0;
    public final /* synthetic */ Object v0;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wl8(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, Context context, zq5 zq5Var4, a86 a86Var, a86 a86Var2, zq5 zq5Var5, im1 im1Var, zq5 zq5Var6, b86 b86Var, zq5 zq5Var7, zq5 zq5Var8, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
        this.m0 = zq5Var3;
        this.n0 = context;
        this.o0 = zq5Var4;
        this.p0 = a86Var;
        this.q0 = a86Var2;
        this.r0 = zq5Var5;
        this.s0 = im1Var;
        this.t0 = zq5Var6;
        this.u0 = b86Var;
        this.v0 = zq5Var7;
        this.w0 = zq5Var8;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((wl8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.s0;
        Object obj3 = this.q0;
        Object obj4 = this.w0;
        Object obj5 = this.v0;
        Object obj6 = this.t0;
        switch (b) {
            case 0:
                return new wl8(this.k0, this.l0, this.m0, this.o0, this.n0, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj6, this.u0, (zq5) obj5, (zq5) obj4, ek1Var);
            case 1:
                return new wl8(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj6, this.u0, (zq5) obj5, (zq5) obj4, ek1Var, (byte) 1);
            case 2:
                return new wl8(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj6, this.u0, (zq5) obj5, (zq5) obj4, ek1Var, (byte) 2);
            default:
                String str = (String) obj2;
                zq5 zq5Var = this.o0;
                zq5 zq5Var2 = this.r0;
                return new wl8((pt9) obj6, (d18) obj5, this.l0, this.u0, this.p0, this.n0, (List) obj4, (String) obj3, str, this.m0, zq5Var, zq5Var2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        zq5 zq5Var;
        Object objX0;
        byte b = this.i0;
        Object obj2 = this.s0;
        Object obj3 = this.q0;
        Object obj4 = this.w0;
        jm1 jm1Var = jm1.X;
        Object obj5 = this.t0;
        Object obj6 = this.v0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    zq5 zq5Var2 = this.k0;
                    zq5 zq5Var3 = (zq5) obj4;
                    ar1 ar1Var = (ar1) zq5Var2.getValue();
                    this.j0 = true;
                    if (yd5.m(this.l0, this.m0, this.o0, this.n0, zq5Var2, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj5, this.u0, (zq5) obj6, zq5Var3, ar1Var, false, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    zq5 zq5Var4 = (zq5) obj4;
                    this.j0 = true;
                    if (yd5.m(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj5, this.u0, (zq5) obj6, zq5Var4, ar1.Y, false, this) == jm1Var) {
                        break;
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
                    zq5 zq5Var5 = (zq5) obj4;
                    this.j0 = true;
                    if (yd5.m(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (a86) obj3, this.r0, (im1) obj2, (zq5) obj5, this.u0, (zq5) obj6, zq5Var5, ar1.Y, false, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                d18 d18Var = (d18) obj6;
                pt9 pt9Var = (pt9) obj5;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    if (pt9Var != null && d18Var != null) {
                        y08 y08Var = (y08) this.l0.getValue();
                        dv2 dv2VarI = d6.i(pt9Var, d18Var, this.u0, this.p0);
                        px1 px1Var = w32.a;
                        y35 y35Var = new y35(this.n0, (List) obj4, (String) obj3, (String) obj2, y08Var, dv2VarI, this.m0, this.o0, null, (byte) 0);
                        zq5Var = this.r0;
                        this.k0 = zq5Var;
                        this.j0 = true;
                        objX0 = rr5.x0(px1Var, y35Var, this);
                        if (objX0 == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    zq5 zq5Var6 = this.k0;
                    x32.R(obj);
                    zq5Var = zq5Var6;
                    objX0 = obj;
                }
                zq5Var.setValue((Bitmap) objX0);
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl8(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, Context context, a86 a86Var, a86 a86Var2, zq5 zq5Var5, im1 im1Var, zq5 zq5Var6, b86 b86Var, zq5 zq5Var7, zq5 zq5Var8, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = zq5Var;
        this.l0 = zq5Var2;
        this.m0 = zq5Var3;
        this.o0 = zq5Var4;
        this.n0 = context;
        this.p0 = a86Var;
        this.q0 = a86Var2;
        this.r0 = zq5Var5;
        this.s0 = im1Var;
        this.t0 = zq5Var6;
        this.u0 = b86Var;
        this.v0 = zq5Var7;
        this.w0 = zq5Var8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl8(pt9 pt9Var, d18 d18Var, zq5 zq5Var, b86 b86Var, a86 a86Var, Context context, List list, String str, String str2, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.t0 = pt9Var;
        this.v0 = d18Var;
        this.l0 = zq5Var;
        this.u0 = b86Var;
        this.p0 = a86Var;
        this.n0 = context;
        this.w0 = list;
        this.q0 = str;
        this.s0 = str2;
        this.m0 = zq5Var2;
        this.o0 = zq5Var3;
        this.r0 = zq5Var4;
    }
}
