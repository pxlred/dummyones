package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r47 extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ float j0;
    public final /* synthetic */ s47 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r47(float f, s47 s47Var, float f2, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = f;
        this.k0 = s47Var;
        this.l0 = f2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        s47 s47Var = this.k0;
        float f = this.l0;
        return new r47(this.j0, s47Var, f, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r14 == r12) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (r14 == r12) goto L19;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        if (b != 0) {
            if (b == 1) {
                x32.R(obj);
                return (oo) obj;
            }
            if (b == 2) {
                x32.R(obj);
                return (oo) obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        float f = this.j0;
        um umVar = this.k0.a;
        float f2 = this.l0;
        jm1 jm1Var = jm1.X;
        if (f >= 1.0f) {
            Float f3 = new Float(1.0f);
            li8 li8VarF0 = rw.f0(0.92f, 320.0f, null, 4);
            Float f4 = new Float(f2);
            this.i0 = (byte) 1;
            obj = um.b(umVar, f3, li8VarF0, f4, null, this, 8);
        } else {
            Float f5 = new Float(0.0f);
            li8 li8VarF02 = rw.f0(1.0f, 450.0f, null, 4);
            Float f6 = new Float(f2);
            this.i0 = (byte) 2;
            obj = um.b(umVar, f5, li8VarF02, f6, null, this, 8);
        }
        return jm1Var;
    }
}
