package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q32 extends s32 implements km1, ek1 {
    public static final /* synthetic */ long l0 = vt.a.objectFieldOffset(q32.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final bm1 h0;
    public final fk1 i0;
    public Object j0;
    public final Object k0;

    public q32(bm1 bm1Var, fk1 fk1Var) {
        super(-1);
        this.h0 = bm1Var;
        this.i0 = fk1Var;
        this.j0 = k75.r;
        this.k0 = r55.j0(fk1Var.z());
    }

    @Override // defpackage.km1
    public final km1 e() {
        return this.i0;
    }

    @Override // defpackage.s32
    public final Object h() {
        Object obj = this.j0;
        this.j0 = k75.r;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.h0 + ", " + dt1.o0(this.i0) + ']';
    }

    @Override // defpackage.ek1
    public final void u(Object obj) throws p32 {
        Throwable thA = ug7.a(obj);
        Object hd1Var = thA == null ? obj : new hd1(thA, false);
        fk1 fk1Var = this.i0;
        zl1 zl1VarZ = fk1Var.z();
        bm1 bm1Var = this.h0;
        if (k75.p0(bm1Var, zl1VarZ)) {
            this.j0 = hd1Var;
            this.Z = 0;
            k75.o0(bm1Var, fk1Var.z(), this);
            return;
        }
        yi2 yi2VarA = q89.a();
        if (yi2VarA.Z >= 4294967296L) {
            this.j0 = hd1Var;
            this.Z = 0;
            yi2VarA.H0(this);
            return;
        }
        yi2VarA.I0(true);
        try {
            zl1 zl1VarZ2 = fk1Var.z();
            Object objO0 = r55.o0(zl1VarZ2, this.k0);
            try {
                fk1Var.u(obj);
                while (yi2VarA.K0()) {
                }
            } finally {
                r55.g0(zl1VarZ2, objO0);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return this.i0.z();
    }

    @Override // defpackage.s32
    public final ek1 c() {
        return this;
    }
}
