package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q88 extends vt8 implements v13 {
    public xc7 i0;
    public byte j0;
    public final /* synthetic */ t88 k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ h13 m0;
    public final /* synthetic */ kq7 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q88(t88 t88Var, float f, h13 h13Var, kq7 kq7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = t88Var;
        this.l0 = f;
        this.m0 = h13Var;
        this.n0 = kq7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((q88) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new q88(this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [p88] */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        final xc7 xc7Var;
        Object objD;
        t88 t88Var = this.k0;
        x88 x88Var = t88Var.a;
        byte b = this.j0;
        final byte b2 = 1;
        final h13 h13Var = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            jt1 jt1Var = t88Var.b;
            float f = this.l0;
            float fA = x88Var.a(f, s55.u(jt1Var, f));
            if (Float.isNaN(fA)) {
                jq3.c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            xc7Var = new xc7();
            float fSignum = Math.signum(f) * Math.abs(fA);
            xc7Var.X = fSignum;
            h13Var.b(new Float(fSignum));
            float f2 = xc7Var.X;
            final byte b3 = 0;
            ?? r4 = new h13() { // from class: p88
                @Override // defpackage.h13
                public final Object b(Object obj2) {
                    byte b4 = b3;
                    dj9 dj9Var = dj9.a;
                    h13 h13Var2 = h13Var;
                    xc7 xc7Var2 = xc7Var;
                    float fFloatValue = ((Float) obj2).floatValue();
                    switch (b4) {
                        case 0:
                            float f3 = xc7Var2.X - fFloatValue;
                            xc7Var2.X = f3;
                            h13Var2.b(Float.valueOf(f3));
                            break;
                        default:
                            float f4 = xc7Var2.X - fFloatValue;
                            xc7Var2.X = f4;
                            h13Var2.b(Float.valueOf(f4));
                            break;
                    }
                    return dj9Var;
                }
            };
            this.i0 = xc7Var;
            this.j0 = (byte) 1;
            objD = t88Var.d(this.n0, f2, this.l0, r4, this);
            if (objD != jm1Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xc7 xc7Var2 = this.i0;
        x32.R(obj);
        xc7Var = xc7Var2;
        objD = obj;
        ro roVar = (ro) objD;
        float fB = x88Var.b(((Number) roVar.a()).floatValue());
        if (Float.isNaN(fB)) {
            jq3.c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        xc7Var.X = fB;
        ro roVarF0 = oz.f0(roVar, 0.0f, 0.0f, 30);
        li8 li8Var = t88Var.c;
        h13 h13Var2 = new h13() { // from class: p88
            @Override // defpackage.h13
            public final Object b(Object obj2) {
                byte b4 = b2;
                dj9 dj9Var = dj9.a;
                h13 h13Var22 = h13Var;
                xc7 xc7Var22 = xc7Var;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b4) {
                    case 0:
                        float f3 = xc7Var22.X - fFloatValue;
                        xc7Var22.X = f3;
                        h13Var22.b(Float.valueOf(f3));
                        break;
                    default:
                        float f4 = xc7Var22.X - fFloatValue;
                        xc7Var22.X = f4;
                        h13Var22.b(Float.valueOf(f4));
                        break;
                }
                return dj9Var;
            }
        };
        this.i0 = null;
        this.j0 = (byte) 2;
        Object objL = y32.l(this.n0, fB, fB, roVarF0, li8Var, h13Var2, this);
        return objL == jm1Var ? jm1Var : objL;
    }
}
