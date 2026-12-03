package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q58 implements tu4 {
    public final hs1 a;
    public final kk8 b;
    public byte[] c;

    public q58(hs1 hs1Var, as1 as1Var) {
        qu4.f.getAndIncrement();
        this.a = hs1Var;
        this.b = new kk8(as1Var);
    }

    @Override // defpackage.tu4
    public final void a() {
        kk8 kk8Var = this.b;
        kk8Var.Y = 0L;
        try {
            kk8Var.j(this.a);
            int i = 0;
            while (i != -1) {
                int i2 = (int) kk8Var.Y;
                byte[] bArrCopyOf = this.c;
                if (bArrCopyOf == null) {
                    bArrCopyOf = new byte[1024];
                    this.c = bArrCopyOf;
                } else if (i2 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                    this.c = bArrCopyOf;
                }
                i = kk8Var.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
            }
            bi1.m(kk8Var);
        } catch (Throwable th) {
            bi1.m(kk8Var);
            throw th;
        }
    }

    @Override // defpackage.tu4
    public final void b() {
    }
}
