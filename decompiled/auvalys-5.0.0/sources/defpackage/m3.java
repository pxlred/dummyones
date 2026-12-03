package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class m3 {
    public n3[] X;
    public int Y;
    public int Z;
    public zq8 h0;

    public final n3 d() {
        n3 n3VarE;
        zq8 zq8Var;
        synchronized (this) {
            try {
                n3[] n3VarArrF = this.X;
                if (n3VarArrF == null) {
                    n3VarArrF = f();
                    this.X = n3VarArrF;
                } else if (this.Y >= n3VarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(n3VarArrF, n3VarArrF.length * 2);
                    this.X = (n3[]) objArrCopyOf;
                    n3VarArrF = (n3[]) objArrCopyOf;
                }
                int i = this.Z;
                do {
                    n3VarE = n3VarArrF[i];
                    if (n3VarE == null) {
                        n3VarE = e();
                        n3VarArrF[i] = n3VarE;
                    }
                    i++;
                    if (i >= n3VarArrF.length) {
                        i = 0;
                    }
                } while (!n3VarE.a(this));
                this.Z = i;
                this.Y++;
                zq8Var = this.h0;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zq8Var != null) {
            zq8Var.y(1);
        }
        return n3VarE;
    }

    public n3 e() {
        g28 g28Var = new g28();
        g28Var.a = -1L;
        return g28Var;
    }

    public n3[] f() {
        return new g28[2];
    }

    public final void j(n3 n3Var) {
        zq8 zq8Var;
        int i;
        ek1[] ek1VarArrB;
        synchronized (this) {
            try {
                int i2 = this.Y - 1;
                this.Y = i2;
                zq8Var = this.h0;
                if (i2 == 0) {
                    this.Z = 0;
                }
                n3Var.getClass();
                ek1VarArrB = n3Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ek1 ek1Var : ek1VarArrB) {
            if (ek1Var != null) {
                ek1Var.u(dj9.a);
            }
        }
        if (zq8Var != null) {
            zq8Var.y(-1);
        }
    }

    public final zq8 k() {
        zq8 zq8Var;
        synchronized (this) {
            zq8Var = this.h0;
            if (zq8Var == null) {
                int i = this.Y;
                zq8Var = new zq8(1, Integer.MAX_VALUE, xf0.Y);
                zq8Var.i(Integer.valueOf(i));
                this.h0 = zq8Var;
            }
        }
        return zq8Var;
    }
}
