package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class et5 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ um j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ bu8 m0;
    public final /* synthetic */ float n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et5(um umVar, float f, um umVar2, bu8 bu8Var, float f2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = umVar;
        this.k0 = f;
        this.l0 = umVar2;
        this.m0 = bu8Var;
        this.n0 = f2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((et5) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new et5(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        if (r4.l0.g(r4, r5) == r3) goto L15;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            Float f = new Float(this.k0);
            this.i0 = (byte) 1;
            if (this.j0.g(this, f) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        float fD0 = this.m0.D0(4.0f);
        float f2 = this.n0;
        float fSignum = Math.signum(f2) * fD0;
        float fAbs = Math.abs(f2);
        List list = ot5.a;
        float f3 = 1.0f - fAbs;
        Float f4 = new Float((1.0f - (f3 * f3)) * fSignum);
        this.i0 = (byte) 2;
    }
}
