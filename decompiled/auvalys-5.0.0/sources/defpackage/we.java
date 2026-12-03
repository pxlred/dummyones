package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class we extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ xe j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ qo m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(xe xeVar, float f, boolean z, qo qoVar, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = xeVar;
        this.k0 = f;
        this.l0 = z;
        this.m0 = qoVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z = this.l0;
        qo qoVar = this.m0;
        return new we(this.j0, this.k0, z, qoVar, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        if (r0.g(r15, r1) == r9) goto L34;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        xe xeVar = this.j0;
        ca9 ca9Var = xeVar.X;
        byte b = this.i0;
        if (b == 0) {
            x32.R(obj);
            int iJ = ca9Var.j();
            float f = this.k0;
            if (iJ == 0) {
                float f2 = ((((int) ((f + 1.8325957218792777d) / 0.5235987901687622d)) % 12) % 12) * 0.5235988f;
                xeVar.m0 = f2;
                ca9Var.h(((((int) ((f2 + 1.8325957218792777d) / 0.5235987901687622d)) % 12) % 12) + (aa9.s(xeVar) ? 12 : 0));
            } else {
                float f3 = (((int) ((f + 1.6231562058117728d) / 0.10471975803375244d)) % 60) * 0.10471976f;
                xeVar.n0 = f3;
                ca9Var.a(((int) ((f3 + 1.6231562058117728d) / 0.10471975803375244d)) % 60);
            }
            boolean z = this.l0;
            jm1 jm1Var = jm1.X;
            if (z) {
                float f4 = f + 1.5707964f;
                if (f4 < 0.0f) {
                    f4 += 6.2831855f;
                }
                float fN = xeVar.n(f4);
                um umVar = xeVar.o0;
                Float f5 = new Float(fN);
                this.i0 = (byte) 2;
                Object objB = um.b(umVar, f5, this.m0, null, null, this, 12);
                if (objB != jm1Var) {
                    return objB;
                }
            } else {
                um umVar2 = xeVar.o0;
                float f6 = f + 1.5707964f;
                if (f6 < 0.0f) {
                    f6 += 6.2831855f;
                }
                Float f7 = new Float(f6);
                this.i0 = (byte) 1;
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        return dj9.a;
    }
}
