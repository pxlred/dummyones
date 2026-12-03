package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t37 extends vt8 implements v13 {
    public int i0;
    public int j0;
    public boolean k0;
    public final /* synthetic */ r02 l0;
    public final /* synthetic */ s47 m0;
    public final /* synthetic */ b86 n0;
    public final /* synthetic */ int[] o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t37(r02 r02Var, s47 s47Var, b86 b86Var, int[] iArr, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = r02Var;
        this.m0 = s47Var;
        this.n0 = b86Var;
        this.o0 = iArr;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((t37) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new t37(this.l0, this.m0, this.n0, this.o0, ek1Var);
    }

    /* JADX WARN: Path cross not found for [B:14:0x0054, B:20:0x006e], limit reached: 30 */
    /* JADX WARN: Path cross not found for [B:20:0x006e, B:14:0x0054], limit reached: 30 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003f -> B:12:0x0042). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int iM0;
        int i;
        Object objO0;
        jm1 jm1Var;
        boolean z;
        b86 b86Var;
        int i2;
        boolean z2 = this.k0;
        if (!z2) {
            x32.R(obj);
            iM0 = this.l0.M0(192.0f);
            i = 0;
            n07 n07Var = new n07((byte) 6);
            this.i0 = iM0;
            this.j0 = i;
            this.k0 = true;
            zl1 zl1Var = this.Y;
            zl1Var.getClass();
            objO0 = a52.H(zl1Var).o0(this, n07Var);
            jm1Var = jm1.X;
            if (objO0 == jm1Var) {
            }
            s47 s47Var = this.m0;
            e86 e86Var = s47Var.e;
            um umVar = s47Var.a;
            if (((Boolean) e86Var.getValue()).booleanValue()) {
            }
            b86Var = this.n0;
            int iH = b86Var.h() + iM0;
            if (z) {
            }
            b86Var.i(Integer.MAX_VALUE);
            return dj9.a;
        }
        if (!z2) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = this.j0;
        iM0 = this.i0;
        x32.R(obj);
        s47 s47Var2 = this.m0;
        e86 e86Var2 = s47Var2.e;
        um umVar2 = s47Var2.a;
        z = !((Boolean) e86Var2.getValue()).booleanValue() || ((Number) umVar2.e()).floatValue() > 5.0E-4f || umVar2.f();
        b86Var = this.n0;
        int iH2 = b86Var.h() + iM0;
        if (!z || ((1 <= (i2 = this.o0[0]) && i2 <= iH2) || (i = i + 1) > 30)) {
            b86Var.i(Integer.MAX_VALUE);
            return dj9.a;
        }
        b86Var.i(iH2);
        n07 n07Var2 = new n07((byte) 6);
        this.i0 = iM0;
        this.j0 = i;
        this.k0 = true;
        zl1 zl1Var2 = this.Y;
        zl1Var2.getClass();
        objO0 = a52.H(zl1Var2).o0(this, n07Var2);
        jm1Var = jm1.X;
        if (objO0 == jm1Var) {
            return jm1Var;
        }
        s47 s47Var22 = this.m0;
        e86 e86Var22 = s47Var22.e;
        um umVar22 = s47Var22.a;
        if (((Boolean) e86Var22.getValue()).booleanValue()) {
        }
        b86Var = this.n0;
        int iH22 = b86Var.h() + iM0;
        if (z) {
        }
        b86Var.i(Integer.MAX_VALUE);
        return dj9.a;
    }
}
