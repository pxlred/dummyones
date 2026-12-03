package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qf8 extends vt8 implements v13 {
    public long i0;
    public long j0;
    public int k0;
    public byte l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ a86 n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ f13 p0;
    public final /* synthetic */ um q0;
    public final /* synthetic */ f13 r0;
    public final /* synthetic */ zq5 s0;
    public final /* synthetic */ zq5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf8(boolean z, a86 a86Var, float f, f13 f13Var, um umVar, f13 f13Var2, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = z;
        this.n0 = a86Var;
        this.o0 = f;
        this.p0 = f13Var;
        this.q0 = umVar;
        this.r0 = f13Var2;
        this.s0 = zq5Var;
        this.t0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((qf8) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new qf8(this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
    
        if (r0 == r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009d, code lost:
    
        if (r12 == r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0113, code lost:
    
        if (r6 == r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0151, code lost:
    
        if (defpackage.s38.z0(600, r19) == r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0180, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, null, r19, 12) != r7) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009d -> B:25:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0113 -> B:40:0x0117). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objO0;
        long jLongValue;
        int i;
        long j;
        Object objO02;
        long j2;
        Object objO03;
        long j3;
        long jLongValue2;
        Object objO04;
        jm1 jm1Var = jm1.X;
        switch (this.l0) {
            case 0:
                x32.R(obj);
                rf8 rf8Var = rf8.a;
                rf8.b = true;
                if (!this.m0) {
                    r46 r46Var = new r46((byte) 16);
                    this.l0 = (byte) 1;
                    zl1 zl1Var = this.Y;
                    zl1Var.getClass();
                    objO0 = a52.H(zl1Var).o0(this, r46Var);
                    break;
                } else {
                    this.p0.a();
                    if (!this.m0) {
                        long j4 = (long) (120.0f * this.o0);
                        this.l0 = (byte) 6;
                        if (s38.z0(j4, this) != jm1Var) {
                            um umVar = this.q0;
                            Float f = new Float(1.0f);
                            zg9 zg9VarH0 = rw.h0(220, 0, rf8.f, 2);
                            this.l0 = (byte) 7;
                            break;
                        }
                    } else {
                        this.l0 = (byte) 5;
                        break;
                    }
                }
                return jm1Var;
            case 1:
                x32.R(obj);
                objO0 = obj;
                jLongValue = ((Number) objO0).longValue();
                i = 0;
                j = jLongValue;
                if (i >= 3 && jLongValue - j < 500000000) {
                    r46 r46Var2 = new r46((byte) 16);
                    this.i0 = j;
                    this.j0 = jLongValue;
                    this.k0 = i;
                    this.l0 = (byte) 2;
                    zl1 zl1Var2 = this.Y;
                    zl1Var2.getClass();
                    objO03 = a52.H(zl1Var2).o0(this, r46Var2);
                    break;
                } else {
                    this.n0.i(0.0f);
                    zq5 zq5Var = this.s0;
                    rf8 rf8Var2 = rf8.a;
                    zq5Var.setValue(Boolean.FALSE);
                    r46 r46Var3 = new r46((byte) 16);
                    this.i0 = j;
                    this.j0 = jLongValue;
                    this.k0 = i;
                    this.l0 = (byte) 3;
                    zl1 zl1Var3 = this.Y;
                    zl1Var3.getClass();
                    objO02 = a52.H(zl1Var3).o0(this, r46Var3);
                    if (objO02 != jm1Var) {
                        j2 = j;
                        j3 = j2;
                        jLongValue2 = ((Number) objO02).longValue();
                        if (this.n0.h() >= 1060.0f) {
                            r46 r46Var4 = new r46((byte) 16);
                            this.i0 = j3;
                            this.j0 = jLongValue2;
                            this.k0 = i;
                            this.l0 = (byte) 4;
                            zl1 zl1Var4 = this.Y;
                            zl1Var4.getClass();
                            objO04 = a52.H(zl1Var4).o0(this, r46Var4);
                            break;
                        }
                    }
                }
                return jm1Var;
            case 2:
                i = this.k0;
                jLongValue = this.j0;
                j = this.i0;
                x32.R(obj);
                objO03 = obj;
                long jLongValue3 = ((Number) objO03).longValue();
                i = jLongValue3 - jLongValue <= 25000000 ? i + 1 : 0;
                jLongValue = jLongValue3;
                if (i >= 3) {
                    this.n0.i(0.0f);
                    zq5 zq5Var2 = this.s0;
                    rf8 rf8Var22 = rf8.a;
                    zq5Var2.setValue(Boolean.FALSE);
                    r46 r46Var32 = new r46((byte) 16);
                    this.i0 = j;
                    this.j0 = jLongValue;
                    this.k0 = i;
                    this.l0 = (byte) 3;
                    zl1 zl1Var32 = this.Y;
                    zl1Var32.getClass();
                    objO02 = a52.H(zl1Var32).o0(this, r46Var32);
                    if (objO02 != jm1Var) {
                    }
                    return jm1Var;
                }
                if (this.n0.h() >= 1060.0f) {
                }
                return jm1Var;
            case 3:
                i = this.k0;
                j2 = this.i0;
                x32.R(obj);
                objO02 = obj;
                j3 = j2;
                jLongValue2 = ((Number) objO02).longValue();
                if (this.n0.h() >= 1060.0f) {
                }
                return jm1Var;
            case 4:
                i = this.k0;
                jLongValue2 = this.j0;
                j3 = this.i0;
                x32.R(obj);
                objO04 = obj;
                long jLongValue4 = ((Number) objO04).longValue();
                float f2 = (jLongValue4 - jLongValue2) / 1000000.0f;
                if (f2 > 34.0f) {
                    f2 = 34.0f;
                }
                float f3 = f2 / this.o0;
                a86 a86Var = this.n0;
                float fH = a86Var.h() + f3;
                if (fH > 1060.0f) {
                    fH = 1060.0f;
                }
                a86Var.i(fH);
                jLongValue2 = jLongValue4;
                if (this.n0.h() >= 1060.0f) {
                }
                return jm1Var;
            case 5:
            case 7:
                x32.R(obj);
                zq5 zq5Var3 = this.t0;
                rf8 rf8Var3 = rf8.a;
                zq5Var3.setValue(Boolean.FALSE);
                this.r0.a();
                return dj9.a;
            case 6:
                x32.R(obj);
                um umVar2 = this.q0;
                Float f4 = new Float(1.0f);
                zg9 zg9VarH02 = rw.h0(220, 0, rf8.f, 2);
                this.l0 = (byte) 7;
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
