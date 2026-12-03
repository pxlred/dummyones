package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n31 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ q31 k0;
    public final /* synthetic */ dy5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n31(q31 q31Var, dy5 dy5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = q31Var;
        this.l0 = dy5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((n31) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        dy5 dy5Var = this.l0;
        q31 q31Var = this.k0;
        switch (b) {
            case 0:
                return new n31(q31Var, dy5Var, ek1Var, (byte) 0);
            default:
                return new n31(q31Var, dy5Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        q31 q31Var = this.k0;
        dy5 dy5Var = this.l0;
        switch (b) {
            case 0:
                e86 e86Var = q31Var.A0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    q31Var.y0 = Float.intBitsToFloat((int) (dy5Var.a >> 32)) + q31Var.y0;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (dy5Var.a & 4294967295L)) + q31Var.z0;
                    q31Var.z0 = fIntBitsToFloat;
                    xe xeVar = q31Var.u0;
                    float f = q31Var.y0 - ((int) (((ms3) e86Var.getValue()).a >> 32));
                    xp5 xp5Var = aa9.a;
                    float fAtan2 = ((float) Math.atan2(fIntBitsToFloat - ((int) (4294967295L & ((ms3) e86Var.getValue()).a)), f)) - 1.5707964f;
                    if (fAtan2 < 0.0f) {
                        fAtan2 += 6.2831855f;
                    }
                    qo qoVar = q31Var.x0;
                    this.j0 = true;
                    xeVar.Y.a = Boolean.FALSE;
                    Object objG = r55.G(new pv((Object) fr5.Y, (Object) xeVar.p0, (Object) new we(xeVar, fAtan2, false, qoVar, null), (ek1) null, (byte) 5), this);
                    if (objG != jm1Var) {
                        objG = dj9Var;
                    }
                    if (objG == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                aa9.u(q31Var.u0, q31Var.y0, q31Var.z0, q31Var.u1(), ((ms3) e86Var.getValue()).a);
                return dj9Var;
            default:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                xe xeVar2 = q31Var.u0;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dy5Var.a >> 32));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & dy5Var.a));
                float fU1 = q31Var.u1();
                boolean z3 = q31Var.v0;
                long j = ((ms3) q31Var.A0.getValue()).a;
                qo qoVar2 = q31Var.x0;
                this.j0 = true;
                return aa9.w(xeVar2, fIntBitsToFloat2, fIntBitsToFloat3, fU1, z3, j, qoVar2, this) == jm1Var ? jm1Var : dj9Var;
        }
    }
}
