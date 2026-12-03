package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class an1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ float k0;
    public Object l0;
    public pj8 m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an1(String str, Context context, float f, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = str;
        this.o0 = context;
        this.k0 = f;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((an1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                return new an1((String) obj3, (Context) obj2, this.k0, (zq5) this.m0, ek1Var);
            default:
                return new an1(this.k0, (cw1) obj3, (ar7) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        zq5 zq5Var;
        xc7 xc7Var;
        ro roVar;
        jt1 jt1Var;
        s4 s4Var;
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        jm1 jm1Var = jm1.X;
        float f = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                dj9 dj9Var = dj9.a;
                if (!z) {
                    x32.R(obj);
                    String str = (String) obj3;
                    if (str != null) {
                        zq5 zq5Var2 = (zq5) this.m0;
                        this.l0 = zq5Var2;
                        this.j0 = true;
                        Object objG = ym1.a.g((Context) obj2, str, f, this);
                        if (objG == jm1Var) {
                            return jm1Var;
                        }
                        obj = objG;
                        zq5Var = zq5Var2;
                    }
                    return dj9Var;
                }
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5Var = (zq5) this.l0;
                x32.R(obj);
                zq5Var.setValue((Float) obj);
                return dj9Var;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    if (Math.abs(f) > 1.0f) {
                        xc7 xc7Var2 = new xc7();
                        xc7Var2.X = f;
                        xc7 xc7Var3 = new xc7();
                        ro roVarE = oz.e(0.0f, f, 28);
                        try {
                            cw1 cw1Var = (cw1) obj3;
                            jt1Var = cw1Var.a;
                            s4Var = new s4(xc7Var3, (ar7) obj2, xc7Var2, cw1Var);
                            this.l0 = xc7Var2;
                            this.m0 = roVarE;
                            this.j0 = true;
                        } catch (CancellationException unused) {
                            xc7Var = xc7Var2;
                            roVar = roVarE;
                            xc7Var.X = ((Number) roVar.a()).floatValue();
                            f = xc7Var.X;
                            return new Float(f);
                        }
                        if (ut8.e(roVarE, jt1Var, false, s4Var, this) == jm1Var) {
                            return jm1Var;
                        }
                        xc7Var = xc7Var2;
                        f = xc7Var.X;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    roVar = (ro) this.m0;
                    xc7Var = (xc7) this.l0;
                    try {
                        x32.R(obj);
                    } catch (CancellationException unused2) {
                        xc7Var.X = ((Number) roVar.a()).floatValue();
                        f = xc7Var.X;
                        return new Float(f);
                    }
                    f = xc7Var.X;
                }
                return new Float(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an1(float f, cw1 cw1Var, ar7 ar7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = f;
        this.n0 = cw1Var;
        this.o0 = ar7Var;
    }
}
