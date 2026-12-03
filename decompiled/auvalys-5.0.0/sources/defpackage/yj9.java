package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yj9 {
    public static final so f = new so(0.0f);
    public final uo9 a;
    public long b = Long.MIN_VALUE;
    public so c = f;
    public boolean d;
    public float e;

    public yj9(qo qoVar) {
        this.a = qoVar.a(mj7.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        if (defpackage.a52.H(r0).o0(r3, r8) == r12) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
      0x007e: PHI (r0v16 w13) = (r0v9 w13), (r0v17 w13) binds: [B:29:0x0076, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r2v5 f13) = (r2v3 f13), (r2v6 f13) binds: [B:29:0x0076, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r3v4 xj9) = (r3v2 xj9), (r3v5 xj9) binds: [B:29:0x0076, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:29:0x0076, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d9, B:20:0x004b, B:36:0x00aa, B:30:0x007e, B:33:0x008c, B:38:0x00b1, B:41:0x00bc), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d9, B:20:0x004b, B:36:0x00aa, B:30:0x007e, B:33:0x008c, B:38:0x00b1, B:41:0x00bc), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1 A[Catch: all -> 0x003a, PHI: r0 r2 r3
      0x00b1: PHI (r0v12 w13) = (r0v16 w13), (r0v17 w13) binds: [B:32:0x008b, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r2v4 f13) = (r2v5 f13), (r2v6 f13) binds: [B:32:0x008b, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r3v3 xj9) = (r3v4 xj9), (r3v5 xj9) binds: [B:32:0x008b, B:37:0x00af] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d9, B:20:0x004b, B:36:0x00aa, B:30:0x007e, B:33:0x008c, B:38:0x00b1, B:41:0x00bc), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d9, B:20:0x004b, B:36:0x00aa, B:30:0x007e, B:33:0x008c, B:38:0x00b1, B:41:0x00bc), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a7 -> B:36:0x00aa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(s4 s4Var, eb ebVar, fk1 fk1Var) {
        xj9 xj9Var;
        float f2;
        xj9 xj9Var2;
        w13 w13Var;
        f13 f13Var;
        if (fk1Var instanceof xj9) {
            xj9Var = (xj9) fk1Var;
            int i = xj9Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xj9Var.m0 = i - Integer.MIN_VALUE;
            } else {
                xj9Var = new xj9(this, fk1Var);
            }
        }
        Object obj = xj9Var.k0;
        int i2 = xj9Var.m0;
        so soVar = f;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f13Var = (f13) xj9Var.h0;
                    x32.R(obj);
                    f13Var.a();
                    this.b = Long.MIN_VALUE;
                    this.c = soVar;
                    this.d = false;
                    return dj9.a;
                }
                float f3 = xj9Var.j0;
                f13 f13Var2 = xj9Var.i0;
                w13 w13Var2 = (h13) xj9Var.h0;
                x32.R(obj);
                xj9Var2 = xj9Var;
                f13Var = f13Var2;
                f2 = f3;
                w13Var = w13Var2;
                f13Var.a();
                if (f2 != 0.0f) {
                    if (Math.abs(this.e) == 0.0f) {
                        rm8 rm8Var = new rm8((Object) this, (Object) w13Var, (byte) 23);
                        xj9Var2.h0 = f13Var;
                        xj9Var2.i0 = null;
                        xj9Var2.m0 = 2;
                        zl1 zl1Var = xj9Var2.Y;
                        zl1Var.getClass();
                    }
                } else if (Math.abs(this.e) < 0.01f) {
                    mh mhVar = new mh((Object) this, f2, (Object) w13Var, (byte) 6);
                    xj9Var2.h0 = w13Var;
                    xj9Var2.i0 = f13Var;
                    xj9Var2.j0 = f2;
                    xj9Var2.m0 = 1;
                    zl1 zl1Var2 = xj9Var2.Y;
                    zl1Var2.getClass();
                    if (a52.H(zl1Var2).o0(xj9Var2, mhVar) == jm1Var) {
                        return jm1Var;
                    }
                    f13Var.a();
                    if (f2 != 0.0f) {
                    }
                } else if (Math.abs(this.e) == 0.0f) {
                }
                this.b = Long.MIN_VALUE;
                this.c = soVar;
                this.d = false;
                return dj9.a;
            }
            x32.R(obj);
            if (this.d) {
                jq3.c("animateToZero called while previous animation is running");
            }
            zl1 zl1Var3 = xj9Var.Y;
            zl1Var3.getClass();
            mm5 mm5Var = (mm5) zl1Var3.k0(u02.K0);
            float fN = mm5Var != null ? mm5Var.N() : 1.0f;
            this.d = true;
            f2 = fN;
            xj9Var2 = xj9Var;
            w13Var = s4Var;
            f13Var = ebVar;
            if (Math.abs(this.e) < 0.01f) {
            }
        } catch (Throwable th) {
            this.b = Long.MIN_VALUE;
            this.c = soVar;
            this.d = false;
            throw th;
        }
    }
}
