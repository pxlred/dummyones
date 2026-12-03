package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mr9 {
    public final xd5 a;
    public final fr9 b;
    public final gr9 g;
    public long l;
    public final ge0 c = new ge0();
    public final n86 d = new n86();
    public final n86 e = new n86();
    public final xc2 f = new xc2();
    public long h = -9223372036854775807L;
    public it9 k = it9.d;
    public long i = -9223372036854775807L;
    public long j = -9223372036854775807L;

    public mr9(xd5 xd5Var, fr9 fr9Var, gr9 gr9Var) {
        this.a = xd5Var;
        this.b = fr9Var;
        this.g = gr9Var;
    }

    public final void a(long j, long j2) {
        final xd5 xd5Var = this.a;
        lz1 lz1Var = (lz1) xd5Var.Z;
        while (true) {
            xc2 xc2Var = this.f;
            if (xc2Var.d == 0) {
                return;
            }
            long jC = xc2Var.c();
            Long l = (Long) this.e.n(jC);
            fr9 fr9Var = this.b;
            if (l != null && l.longValue() != this.l) {
                this.l = l.longValue();
                fr9Var.e(2);
            }
            long j3 = this.l;
            fr9 fr9Var2 = this.b;
            ge0 ge0Var = this.c;
            int iA = fr9Var2.a(jC, j, j2, j3, false, false, ge0Var);
            if (iA != 5 && iA != 4) {
                this.g.a(jC, ge0Var.a);
            }
            if (iA == 0 || iA == 1) {
                this.i = jC;
                final byte b = 0;
                boolean z = iA == 0;
                long jF = xc2Var.f();
                it9 it9Var = (it9) this.d.n(jF);
                if (it9Var != null && !it9Var.equals(it9.d) && !it9Var.equals(this.k)) {
                    this.k = it9Var;
                    ix2 ix2Var = new ix2();
                    ix2Var.u = it9Var.a;
                    ix2Var.v = it9Var.b;
                    ix2Var.n = tj5.k("video/raw");
                    xd5Var.Y = new jx2(ix2Var);
                    lz1Var.i.execute(new fb(xd5Var, it9Var, (byte) 24));
                }
                long jNanoTime = z ? System.nanoTime() : ge0Var.b;
                b = fr9Var.e == 3 ? (byte) 0 : (byte) 1;
                fr9Var.e = 3;
                fr9Var.l.getClass();
                fr9Var.g = ao9.L(SystemClock.elapsedRealtime());
                if (b != 0 && lz1Var.e != null) {
                    lz1Var.i.execute(new Runnable() { // from class: kz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            xd5 xd5Var2 = xd5Var;
                            switch (b2) {
                                case 0:
                                    ((lz1) xd5Var2.Z).h.b();
                                    break;
                                default:
                                    ((lz1) xd5Var2.Z).h.c();
                                    break;
                            }
                        }
                    });
                }
                jx2 jx2Var = (jx2) xd5Var.Y;
                lz1Var.j.b(jF, jNanoTime, jx2Var == null ? new jx2(new ix2()) : jx2Var, null);
                ((ft9) lz1Var.d.remove()).a(jNanoTime);
            } else if (iA == 2 || iA == 3) {
                this.i = jC;
                xc2Var.f();
                lz1Var.i.execute(new Runnable() { // from class: kz1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        xd5 xd5Var2 = xd5Var;
                        switch (b2) {
                            case 0:
                                ((lz1) xd5Var2.Z).h.b();
                                break;
                            default:
                                ((lz1) xd5Var2.Z).h.c();
                                break;
                        }
                    }
                });
                ((ft9) lz1Var.d.remove()).b();
            } else {
                if (iA != 4) {
                    if (iA == 5) {
                        return;
                    }
                    qi0.p(String.valueOf(iA));
                    return;
                }
                this.i = jC;
            }
        }
    }
}
