package defpackage;

import java.io.Closeable;
import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kg7 implements Closeable {
    public final df7 X;
    public final wz6 Y;
    public final String Z;
    public final int h0;
    public final w83 i0;
    public final i93 j0;
    public final t77 k0;
    public final kg7 l0;
    public final kg7 m0;
    public final kg7 n0;
    public final long o0;
    public final long p0;
    public final fl q0;

    public kg7(df7 df7Var, wz6 wz6Var, String str, int i, w83 w83Var, i93 i93Var, t77 t77Var, kg7 kg7Var, kg7 kg7Var2, kg7 kg7Var3, long j, long j2, fl flVar) {
        df7Var.getClass();
        wz6Var.getClass();
        str.getClass();
        this.X = df7Var;
        this.Y = wz6Var;
        this.Z = str;
        this.h0 = i;
        this.i0 = w83Var;
        this.j0 = i93Var;
        this.k0 = t77Var;
        this.l0 = kg7Var;
        this.m0 = kg7Var2;
        this.n0 = kg7Var3;
        this.o0 = j;
        this.p0 = j2;
        this.q0 = flVar;
    }

    public static String d(kg7 kg7Var, String str) {
        kg7Var.getClass();
        String strA = kg7Var.j0.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        t77 t77Var = this.k0;
        if (t77Var != null) {
            t77Var.close();
        } else {
            qi0.p("response is not eligible for a body and must not be closed");
        }
    }

    public final boolean j() {
        int i = this.h0;
        return 200 <= i && i < 300;
    }

    public final jg7 l() {
        jg7 jg7Var = new jg7();
        jg7Var.a = this.X;
        jg7Var.b = this.Y;
        jg7Var.c = this.h0;
        jg7Var.d = this.Z;
        jg7Var.e = this.i0;
        jg7Var.f = this.j0.c();
        jg7Var.g = this.k0;
        jg7Var.h = this.l0;
        jg7Var.i = this.m0;
        jg7Var.j = this.n0;
        jg7Var.k = this.o0;
        jg7Var.l = this.p0;
        jg7Var.m = this.q0;
        return jg7Var;
    }

    public final t77 p() throws EOFException {
        t77 t77Var = this.k0;
        t77Var.getClass();
        a77 a77VarPeek = t77Var.s0().peek();
        tf0 tf0Var = new tf0();
        a77VarPeek.Z(4096L);
        long jMin = Math.min(4096L, a77VarPeek.Y.Y);
        while (jMin > 0) {
            long jM = a77VarPeek.M(tf0Var, jMin);
            if (jM == -1) {
                throw new EOFException();
            }
            jMin -= jM;
        }
        return new t77(t77Var.p(), tf0Var.Y, tf0Var, (byte) 1);
    }

    public final String toString() {
        return "Response{protocol=" + this.Y + ", code=" + this.h0 + ", message=" + this.Z + ", url=" + this.X.a + '}';
    }
}
