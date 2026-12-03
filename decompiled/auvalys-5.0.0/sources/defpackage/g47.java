package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g47 extends vt8 implements v13 {
    public float i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ s47 l0;
    public final /* synthetic */ im1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g47(s47 s47Var, im1 im1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = s47Var;
        this.m0 = im1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((g47) o((ek1) obj2, (js2) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        g47 g47Var = new g47(this.l0, this.m0, ek1Var);
        g47Var.k0 = obj;
        return g47Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r9 == r6) goto L24;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        float f;
        js2 js2Var = (js2) this.k0;
        byte b = this.j0;
        byte b2 = 2;
        byte b3 = 1;
        ek1 ek1Var = null;
        s47 s47Var = this.l0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                float fFloatValue = ((Number) s47Var.a.e()).floatValue();
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                b13 b13Var = new b13(s47Var, fFloatValue, b3);
                this.k0 = null;
                this.i0 = fFloatValue;
                this.j0 = (byte) 1;
                if (js2Var.a(b13Var, this) == jm1Var) {
                    return jm1Var;
                }
                f = fFloatValue;
            } else {
                if (b != 1) {
                    if (b != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    return dj9.a;
                }
                f = this.i0;
                x32.R(obj);
            }
            this.k0 = null;
            this.i0 = f;
            this.j0 = (byte) 2;
            s47Var.getClass();
            obj = k02.u(this, new p47(s47Var, ek1Var, (byte) 0));
        } catch (CancellationException e) {
            rr5.Y(this.m0, null, null, new f47(s47Var, ek1Var, b2), 3);
            throw e;
        }
    }
}
