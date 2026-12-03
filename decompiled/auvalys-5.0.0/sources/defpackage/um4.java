package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class um4 extends vt8 implements v13 {
    public float i0;
    public byte j0;
    public final /* synthetic */ wb4 k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ mx0 m0;
    public final /* synthetic */ String n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um4(wb4 wb4Var, int i, mx0 mx0Var, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = wb4Var;
        this.l0 = i;
        this.m0 = mx0Var;
        this.n0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((um4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new um4(this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cf, code lost:
    
        if (defpackage.um.b(r1, r1, r3, null, null, r19, 12) != r14) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038 A[PHI: r0
      0x0038: PHI (r0v8 float) = (r0v7 float), (r0v19 float) binds: [B:26:0x0090, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        float fI;
        um umVar;
        Float f;
        um umVar2;
        Float f2;
        zg9 zg9VarH0;
        float f3;
        byte b = this.j0;
        int i = this.l0;
        wb4 wb4Var = this.k0;
        mx0 mx0Var = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.j0 = (byte) 1;
            ya4 ya4Var = wb4.y;
            if (wb4Var.f(i, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else {
            if (b == 2) {
                fI = this.i0;
                x32.R(obj);
                mx0Var.d.setValue(this.n0);
                umVar = mx0Var.e;
                f = new Float(0.0f);
                this.i0 = fI;
                this.j0 = (byte) 3;
                if (umVar.g(this, f) != jm1Var) {
                    float f4 = fI;
                    umVar2 = mx0Var.e;
                    f2 = new Float(1.0f);
                    zg9VarH0 = rw.h0(180, 0, null, 6);
                    this.i0 = f4;
                    this.j0 = (byte) 4;
                    if (um.b(umVar2, f2, zg9VarH0, null, null, this, 12) != jm1Var) {
                    }
                }
                return jm1Var;
            }
            if (b == 3) {
                fI = this.i0;
                x32.R(obj);
                float f42 = fI;
                umVar2 = mx0Var.e;
                f2 = new Float(1.0f);
                zg9VarH0 = rw.h0(180, 0, null, 6);
                this.i0 = f42;
                this.j0 = (byte) 4;
                if (um.b(umVar2, f2, zg9VarH0, null, null, this, 12) != jm1Var) {
                    f3 = f42;
                    um umVar3 = mx0Var.e;
                    Float f5 = new Float(0.0f);
                    zg9 zg9VarH02 = rw.h0(900, 0, null, 6);
                    this.i0 = f3;
                    this.j0 = (byte) 5;
                }
                return jm1Var;
            }
            if (b != 4) {
                if (b != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                mx0Var.d.setValue(null);
                return dj9.a;
            }
            f3 = this.i0;
            x32.R(obj);
            um umVar32 = mx0Var.e;
            Float f52 = new Float(0.0f);
            zg9 zg9VarH022 = rw.h0(900, 0, null, 6);
            this.i0 = f3;
            this.j0 = (byte) 5;
        }
        fI = ((int) (wb4Var.j().i() & 4294967295L)) / 3.0f;
        if (i > 0) {
            this.i0 = fI;
            this.j0 = (byte) 2;
            if (n62.p(wb4Var, -fI, rw.f0(0.0f, 0.0f, null, 7), this) != jm1Var) {
            }
            return jm1Var;
        }
        mx0Var.d.setValue(this.n0);
        umVar = mx0Var.e;
        f = new Float(0.0f);
        this.i0 = fI;
        this.j0 = (byte) 3;
        if (umVar.g(this, f) != jm1Var) {
        }
        return jm1Var;
    }
}
