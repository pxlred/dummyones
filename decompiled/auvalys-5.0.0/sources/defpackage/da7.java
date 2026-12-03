package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class da7 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ um j0;
    public final /* synthetic */ short k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public da7(um umVar, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = umVar;
        this.k0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((da7) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new da7(this.j0, this.k0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (defpackage.um.b(r12.j0, r6, r7, null, null, r12, 12) != r4) goto L18;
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
            if (((Number) this.j0.e()).floatValue() < 1.0f) {
                long j = this.k0;
                this.i0 = (byte) 1;
                if (s38.z0(j, this) != jm1Var) {
                    Float f = new Float(1.0f);
                    zg9 zg9VarH0 = rw.h0(420, 0, sa7.a, 2);
                    this.i0 = (byte) 2;
                }
                return jm1Var;
            }
            return dj9.a;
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
        Float f2 = new Float(1.0f);
        zg9 zg9VarH02 = rw.h0(420, 0, sa7.a, 2);
        this.i0 = (byte) 2;
    }
}
