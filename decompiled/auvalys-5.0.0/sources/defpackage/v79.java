package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v79 extends pl5 {
    public final String b;
    public final b89 c;
    public final zv2 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;

    public v79(String str, b89 b89Var, zv2 zv2Var, int i, boolean z, int i2, int i3) {
        this.b = str;
        this.c = b89Var;
        this.d = zv2Var;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        y79 y79Var = new y79();
        y79Var.s0 = this.b;
        y79Var.t0 = this.c;
        y79Var.u0 = this.d;
        y79Var.v0 = this.e;
        y79Var.w0 = this.f;
        y79Var.x0 = this.g;
        y79Var.y0 = this.h;
        return y79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v79)) {
            return false;
        }
        v79 v79Var = (v79) obj;
        return tt3.o0(this.b, v79Var.b) && tt3.o0(this.c, v79Var.c) && tt3.o0(this.d, v79Var.d) && this.e == v79Var.e && this.f == v79Var.f && this.g == v79Var.g && this.h == v79Var.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.pl5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(kl5 kl5Var) {
        boolean z;
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        zv2 zv2Var;
        zv2 zv2Var2;
        int i5;
        int i6;
        y79 y79Var = (y79) kl5Var;
        y79Var.getClass();
        b89 b89Var = y79Var.t0;
        boolean z4 = false;
        boolean z5 = true;
        b89 b89Var2 = this.c;
        if (b89Var2 != b89Var) {
            if (!b89Var2.a.b(b89Var.a)) {
                z = true;
            }
            str = y79Var.s0;
            str2 = this.b;
            if (!tt3.o0(str, str2)) {
                y79Var.s0 = str2;
                y79Var.C0 = null;
                z4 = true;
            }
            boolean z6 = !y79Var.t0.c(b89Var2);
            y79Var.t0 = b89Var2;
            i = y79Var.y0;
            i2 = this.h;
            if (i != i2) {
                y79Var.y0 = i2;
                z6 = true;
            }
            i3 = y79Var.x0;
            i4 = this.g;
            if (i3 != i4) {
                y79Var.x0 = i4;
                z6 = true;
            }
            z2 = y79Var.w0;
            z3 = this.f;
            if (z2 != z3) {
                y79Var.w0 = z3;
                z6 = true;
            }
            zv2Var = y79Var.u0;
            zv2Var2 = this.d;
            if (!tt3.o0(zv2Var, zv2Var2)) {
                y79Var.u0 = zv2Var2;
                z6 = true;
            }
            i5 = y79Var.v0;
            i6 = this.e;
            if (i5 != i6) {
                z5 = z6;
            } else {
                y79Var.v0 = i6;
            }
            if (!z4 || z5) {
                r76 r76VarR1 = y79Var.r1();
                String str3 = y79Var.s0;
                b89 b89Var3 = y79Var.t0;
                zv2 zv2Var3 = y79Var.u0;
                int i7 = y79Var.v0;
                boolean z7 = y79Var.w0;
                int i8 = y79Var.x0;
                int i9 = y79Var.y0;
                r76VarR1.a = str3;
                r76VarR1.b = b89Var3;
                r76VarR1.c = zv2Var3;
                r76VarR1.d = i7;
                r76VarR1.e = z7;
                r76VarR1.f = i8;
                r76VarR1.g = i9;
                r76VarR1.s = (r76VarR1.s << 2) | 2;
                r76VarR1.c();
            }
            if (y79Var.r0) {
                return;
            }
            if (z4 || (z && y79Var.B0 != null)) {
                y32.L(y79Var);
            }
            if (z4 || z5) {
                d6.O(y79Var);
                y12.i0(y79Var);
            }
            if (z) {
                y12.i0(y79Var);
                return;
            }
            return;
        }
        b89Var2.getClass();
        z = false;
        str = y79Var.s0;
        str2 = this.b;
        if (!tt3.o0(str, str2)) {
        }
        boolean z62 = !y79Var.t0.c(b89Var2);
        y79Var.t0 = b89Var2;
        i = y79Var.y0;
        i2 = this.h;
        if (i != i2) {
        }
        i3 = y79Var.x0;
        i4 = this.g;
        if (i3 != i4) {
        }
        z2 = y79Var.w0;
        z3 = this.f;
        if (z2 != z3) {
        }
        zv2Var = y79Var.u0;
        zv2Var2 = this.d;
        if (!tt3.o0(zv2Var, zv2Var2)) {
        }
        i5 = y79Var.v0;
        i6 = this.e;
        if (i5 != i6) {
        }
        if (!z4) {
            r76 r76VarR12 = y79Var.r1();
            String str32 = y79Var.s0;
            b89 b89Var32 = y79Var.t0;
            zv2 zv2Var32 = y79Var.u0;
            int i72 = y79Var.v0;
            boolean z72 = y79Var.w0;
            int i82 = y79Var.x0;
            int i92 = y79Var.y0;
            r76VarR12.a = str32;
            r76VarR12.b = b89Var32;
            r76VarR12.c = zv2Var32;
            r76VarR12.d = i72;
            r76VarR12.e = z72;
            r76VarR12.f = i82;
            r76VarR12.g = i92;
            r76VarR12.s = (r76VarR12.s << 2) | 2;
            r76VarR12.c();
        }
        if (y79Var.r0) {
        }
    }

    public final int hashCode() {
        return (((u06.d(fo0.d(this.e, (this.d.hashCode() + u06.e(this.c, this.b.hashCode() * 31, 31)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
    }
}
