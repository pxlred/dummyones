package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sq2 {
    public final pb0 a;
    public final tb0 b;
    public qb0 c;
    public final int d;

    public sq2(rb0 rb0Var, tb0 tb0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = tb0Var;
        this.d = i;
        this.a = new pb0(rb0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int c(en2 en2Var, long j, nk nkVar) {
        if (j == en2Var.getPosition()) {
            return 0;
        }
        nkVar.a = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(en2 en2Var, nk nkVar) {
        while (true) {
            qb0 qb0Var = this.c;
            qb0Var.getClass();
            long j = qb0Var.f;
            long j2 = qb0Var.g;
            long j3 = qb0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            tb0 tb0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                tb0Var.O();
                return c(en2Var, j, nkVar);
            }
            long position = j3 - en2Var.getPosition();
            if (position < 0 || position > 262144) {
                break;
            }
            en2Var.w((int) position);
            en2Var.v();
            sb0 sb0VarB = tb0Var.b(en2Var, qb0Var.b);
            int i = sb0VarB.a;
            long j6 = sb0VarB.b;
            long j7 = sb0VarB.c;
            if (i == -3) {
                this.c = null;
                tb0Var.O();
                return c(en2Var, j3, nkVar);
            }
            if (i == -2) {
                qb0Var.d = j6;
                qb0Var.f = j7;
                qb0Var.h = qb0.a(qb0Var.b, j6, qb0Var.e, j7, qb0Var.g, qb0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        qi0.p("Invalid case");
                        return 0;
                    }
                    long position2 = j7 - en2Var.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        en2Var.w((int) position2);
                    }
                    this.c = null;
                    tb0Var.O();
                    return c(en2Var, j7, nkVar);
                }
                qb0Var.e = j6;
                qb0Var.g = j7;
                qb0Var.h = qb0.a(qb0Var.b, qb0Var.d, j6, qb0Var.f, j7, qb0Var.c);
            }
        }
    }

    public final void d(long j) {
        qb0 qb0Var = this.c;
        if (qb0Var == null || qb0Var.a != j) {
            pb0 pb0Var = this.a;
            this.c = new qb0(j, pb0Var.a.f(j), pb0Var.c, pb0Var.d, pb0Var.e, pb0Var.f);
        }
    }
}
