package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qa1 extends vt8 implements v13 {
    public Object[] i0;
    public rv0 j0;
    public byte[] k0;
    public int l0;
    public int m0;
    public int n0;
    public byte o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ js2[] q0;
    public final /* synthetic */ f13 r0;
    public final /* synthetic */ x13 s0;
    public final /* synthetic */ ks2 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(ek1 ek1Var, ks2 ks2Var, f13 f13Var, x13 x13Var, js2[] js2VarArr) {
        super(2, ek1Var);
        this.q0 = js2VarArr;
        this.r0 = f13Var;
        this.s0 = x13Var;
        this.t0 = ks2Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((qa1) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        qa1 qa1Var = new qa1(ek1Var, this.t0, this.r0, this.s0, this.q0);
        qa1Var.p0 = obj;
        return qa1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0133, code lost:
    
        if (r15.d(r14, r7, r19) == r9) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce A[LOOP:0: B:29:0x00ce->B:37:0x00ef, LOOP_START, PHI: r3 r14
      0x00ce: PHI (r3v4 int) = (r3v3 int), (r3v5 int) binds: [B:26:0x00c9, B:37:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r14v6 xo3) = (r14v5 xo3), (r14v10 xo3) binds: [B:26:0x00c9, B:37:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0133 -> B:8:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0138 -> B:44:0x0118). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int length;
        byte[] bArr;
        byte b;
        Object[] objArr;
        rv0 rv0Var;
        int i;
        Object objO;
        int i2;
        int i3;
        xo3 xo3Var;
        ln0 ln0Var = sd0.l;
        im1 im1Var = (im1) this.p0;
        byte b2 = this.o0;
        byte b3 = 2;
        byte b4 = 1;
        jm1 jm1Var = jm1.X;
        if (b2 == 0) {
            x32.R(obj);
            length = this.q0.length;
            if (length != 0) {
                Object[] objArr2 = new Object[length];
                rt.F0(0, length, ln0Var, objArr2);
                hg0 hg0VarC = rr5.c(length, null, null, 6);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i4 = 0; i4 < length; i4++) {
                    rr5.Y(im1Var, null, null, new pa1(this.q0, i4, atomicInteger, hg0VarC, (ek1) null), 3);
                }
                bArr = new byte[length];
                b = 0;
                objArr = objArr2;
                rv0Var = hg0VarC;
                i = length;
                b = (byte) (b + b4);
                this.p0 = null;
                this.i0 = objArr;
                this.j0 = rv0Var;
                this.k0 = bArr;
                this.l0 = length;
                this.m0 = i;
                this.n0 = b;
                this.o0 = b4;
                objO = rv0Var.o(this);
                if (objO != jm1Var) {
                }
                return jm1Var;
            }
            return dj9.a;
        }
        if (b2 == 1) {
            ?? r2 = this.n0;
            i3 = this.m0;
            i2 = this.l0;
            byte[] bArr2 = this.k0;
            rv0Var = this.j0;
            Object[] objArr3 = this.i0;
            x32.R(obj);
            objO = ((iw0) obj).a;
            b = r2;
            bArr = bArr2;
            objArr = objArr3;
            xo3Var = (xo3) iw0.a(objO);
            if (xo3Var != null) {
            }
            return dj9.a;
        }
        if (b2 == 2) {
            ?? r22 = this.n0;
            int i5 = this.m0;
            int i6 = this.l0;
            byte[] bArr3 = this.k0;
            rv0Var = this.j0;
            Object[] objArr4 = this.i0;
            x32.R(obj);
            b = r22;
            bArr = bArr3;
            objArr = objArr4;
            i = i5;
            length = i6;
            b4 = 1;
            b = (byte) (b + b4);
            this.p0 = null;
            this.i0 = objArr;
            this.j0 = rv0Var;
            this.k0 = bArr;
            this.l0 = length;
            this.m0 = i;
            this.n0 = b;
            this.o0 = b4;
            objO = rv0Var.o(this);
            if (objO != jm1Var) {
            }
            return jm1Var;
        }
        if (b2 != 3) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ?? r23 = this.n0;
        i3 = this.m0;
        i2 = this.l0;
        byte[] bArr4 = this.k0;
        rv0Var = this.j0;
        Object[] objArr5 = this.i0;
        x32.R(obj);
        b = r23;
        bArr = bArr4;
        objArr = objArr5;
        int i7 = i2;
        i = i3;
        length = i7;
        b3 = 2;
        b4 = 1;
        b = (byte) (b + b4);
        this.p0 = null;
        this.i0 = objArr;
        this.j0 = rv0Var;
        this.k0 = bArr;
        this.l0 = length;
        this.m0 = i;
        this.n0 = b;
        this.o0 = b4;
        objO = rv0Var.o(this);
        if (objO != jm1Var) {
            int i8 = i;
            i2 = length;
            i3 = i8;
            xo3Var = (xo3) iw0.a(objO);
            if (xo3Var != null) {
                do {
                    int i9 = xo3Var.a;
                    Object obj2 = objArr[i9];
                    objArr[i9] = xo3Var.b;
                    if (obj2 == ln0Var) {
                        i3--;
                    }
                    if (bArr[i9] == b) {
                        break;
                    }
                    bArr[i9] = b;
                    xo3Var = (xo3) iw0.a(rv0Var.m());
                } while (xo3Var != null);
                if (i3 == 0) {
                    Object[] objArr6 = (Object[]) this.r0.a();
                    ks2 ks2Var = this.t0;
                    x13 x13Var = this.s0;
                    if (objArr6 == null) {
                        this.p0 = null;
                        this.i0 = objArr;
                        this.j0 = rv0Var;
                        this.k0 = bArr;
                        this.l0 = i2;
                        this.m0 = i3;
                        this.n0 = b;
                        this.o0 = b3;
                        if (x13Var.d(ks2Var, objArr, this) != jm1Var) {
                            int i10 = i2;
                            i = i3;
                            length = i10;
                        }
                    } else {
                        rt.B0(0, 0, 14, objArr, objArr6);
                        this.p0 = null;
                        this.i0 = objArr;
                        this.j0 = rv0Var;
                        this.k0 = bArr;
                        this.l0 = i2;
                        this.m0 = i3;
                        this.n0 = b;
                        this.o0 = (byte) 3;
                    }
                } else {
                    int i11 = i2;
                    i = i3;
                    length = i11;
                }
                b4 = 1;
                b = (byte) (b + b4);
                this.p0 = null;
                this.i0 = objArr;
                this.j0 = rv0Var;
                this.k0 = bArr;
                this.l0 = length;
                this.m0 = i;
                this.n0 = b;
                this.o0 = b4;
                objO = rv0Var.o(this);
                if (objO != jm1Var) {
                }
            }
            return dj9.a;
        }
        return jm1Var;
    }
}
