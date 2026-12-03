package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kt5 extends vt8 implements h13 {
    public boolean i0;
    public final /* synthetic */ um j0;
    public final /* synthetic */ int k0;
    public final /* synthetic */ vc7 l0;
    public final /* synthetic */ long m0;
    public final /* synthetic */ zq5 n0;
    public final /* synthetic */ im1 o0;
    public final /* synthetic */ um p0;
    public final /* synthetic */ um q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ um s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt5(um umVar, int i, vc7 vc7Var, long j, zq5 zq5Var, im1 im1Var, um umVar2, um umVar3, um umVar4, um umVar5, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = umVar;
        this.k0 = i;
        this.l0 = vc7Var;
        this.m0 = j;
        this.n0 = zq5Var;
        this.o0 = im1Var;
        this.p0 = umVar2;
        this.q0 = umVar3;
        this.r0 = umVar4;
        this.s0 = umVar5;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        um umVar = this.r0;
        um umVar2 = this.s0;
        return new kt5(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, umVar, umVar2, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        Float f = new Float(this.k0);
        li8 li8Var = new li8(0.86f, 380.0f, new Float(0.001f));
        final vc7 vc7Var = this.l0;
        final int i = this.k0;
        final long j = this.m0;
        final zq5 zq5Var = this.n0;
        final im1 im1Var = this.o0;
        final um umVar = this.p0;
        final um umVar2 = this.q0;
        final um umVar3 = this.r0;
        final um umVar4 = this.s0;
        h13 h13Var = new h13() { // from class: jt5
            @Override // defpackage.h13
            public final Object b(Object obj2) {
                um umVar5 = (um) obj2;
                vc7 vc7Var2 = vc7Var;
                if (!vc7Var2.X && !ot5.f(zq5Var) && (Math.abs(((Number) umVar5.e()).floatValue() - i) < 0.35f || System.nanoTime() - j > 250000000)) {
                    vc7Var2.X = true;
                    ot5.g(im1Var, umVar, umVar2, umVar3, umVar4, false, false);
                }
                return dj9.a;
            }
        };
        this.i0 = true;
        Object objB = um.b(this.j0, f, li8Var, null, h13Var, this, 4);
        jm1 jm1Var = jm1.X;
        return objB == jm1Var ? jm1Var : objB;
    }
}
