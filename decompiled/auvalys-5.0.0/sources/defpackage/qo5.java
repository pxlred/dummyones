package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qo5 implements r02 {
    public c79 X;
    public final /* synthetic */ ro5 Y;

    public qo5(ro5 ro5Var) {
        this.Y = ro5Var;
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        if (!e89.d(j)) {
            return a() * Q(j);
        }
        ro5 ro5Var = this.Y;
        if (e89.d(ro5Var.l.a.b)) {
            qi0.p("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return 0.0f;
        }
        if (e89.a(ro5Var.l.a.b, hk8.m(0L, Float.NaN))) {
            qi0.p("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            return 0.0f;
        }
        return e89.c(j) * W0(ro5Var.l.a.b);
    }

    @Override // defpackage.r02
    public final float a() {
        r02 r02Var = this.Y.k;
        r02Var.getClass();
        return r02Var.a();
    }

    public final c79 d(long j, long j2) {
        long jH;
        ro5 ro5Var = this.Y;
        b89 b89Var = ro5Var.l;
        long jR = e89.d(j2) ? w22.R(ro5Var.l.a.b, j2) : j2;
        if (!e89.a(jR, ro5Var.l.a.b)) {
            ro5Var.f(b89.a(ro5Var.l, 0L, jR, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213));
        }
        if (ro5Var.f > 1) {
            y64 y64Var = ro5Var.n;
            y64Var.getClass();
            jH = ro5Var.h(j, y64Var);
        } else {
            jH = j;
        }
        y64 y64Var2 = ro5Var.n;
        y64Var2.getClass();
        oo5 oo5VarB = ro5Var.b(jH, y64Var2);
        y64 y64Var3 = ro5Var.n;
        y64Var3.getClass();
        c79 c79VarG = ro5Var.g(y64Var3, jH, oo5VarB);
        this.X = c79VarG;
        ro5Var.f(b89Var);
        return c79VarG;
    }

    @Override // defpackage.r02
    public final float w0() {
        r02 r02Var = this.Y.k;
        r02Var.getClass();
        return r02Var.w0();
    }
}
