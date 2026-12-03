package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rv9 implements en0 {
    public final en0 X;
    public final rx8 Y;
    public final long Z;

    public rv9(en0 en0Var, rx8 rx8Var, long j) {
        this.X = en0Var;
        this.Y = rx8Var;
        this.Z = j;
    }

    @Override // defpackage.en0
    public final rx8 d() {
        return this.Y;
    }

    @Override // defpackage.en0
    public final int f() {
        en0 en0Var = this.X;
        if (en0Var != null) {
            return en0Var.f();
        }
        return 1;
    }

    @Override // defpackage.en0
    public final long g() {
        en0 en0Var = this.X;
        if (en0Var != null) {
            return en0Var.g();
        }
        long j = this.Z;
        if (j != -1) {
            return j;
        }
        qi0.p("No timestamp is available.");
        return 0L;
    }

    @Override // defpackage.en0
    public final dn0 h() {
        en0 en0Var = this.X;
        return en0Var != null ? en0Var.h() : dn0.X;
    }

    @Override // defpackage.en0
    public final bn0 i() {
        en0 en0Var = this.X;
        return en0Var != null ? en0Var.i() : bn0.X;
    }

    @Override // defpackage.en0
    public final cn0 n() {
        en0 en0Var = this.X;
        return en0Var != null ? en0Var.n() : cn0.X;
    }
}
