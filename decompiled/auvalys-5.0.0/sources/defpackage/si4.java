package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class si4 implements zy9 {
    public final zy9 a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public si4(zy9 zy9Var, int i) {
        this.a = zy9Var;
        this.b = i;
    }

    @Override // defpackage.zy9
    public final int a(r02 r02Var) {
        if ((this.b & 16) != 0) {
            return this.a.a(r02Var);
        }
        return 0;
    }

    @Override // defpackage.zy9
    public final int b(r02 r02Var, y64 y64Var) {
        if (((y64Var == y64.X ? (byte) 4 : (byte) 1) & this.b) != 0) {
            return this.a.b(r02Var, y64Var);
        }
        return 0;
    }

    @Override // defpackage.zy9
    public final int c(r02 r02Var) {
        if ((this.b & 32) != 0) {
            return this.a.c(r02Var);
        }
        return 0;
    }

    @Override // defpackage.zy9
    public final int d(r02 r02Var, y64 y64Var) {
        if (((y64Var == y64.X ? (byte) 8 : (byte) 2) & this.b) != 0) {
            return this.a.d(r02Var, y64Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si4)) {
            return false;
        }
        si4 si4Var = (si4) obj;
        return tt3.o0(this.a, si4Var.a) && this.b == si4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        byte b = this.b;
        if ((b & 9) == 9) {
            un9.l(sb, "Start");
        }
        if ((b & 10) == 10) {
            un9.l(sb, "Left");
        }
        if ((b & 16) == 16) {
            un9.l(sb, "Top");
        }
        if ((b & 6) == 6) {
            un9.l(sb, "End");
        }
        if ((b & 5) == 5) {
            un9.l(sb, "Right");
        }
        if ((b & 32) == 32) {
            un9.l(sb, "Bottom");
        }
        return "(" + this.a + " only " + u06.n("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
