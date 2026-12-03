package defpackage;

import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rq2 implements tb0 {
    public final vq2 X;
    public final int Y;
    public final nk Z = new nk();

    public rq2(vq2 vq2Var, int i) {
        this.X = vq2Var;
        this.Y = i;
    }

    public final long a(en2 en2Var) {
        nk nkVar;
        vq2 vq2Var;
        int iT;
        while (true) {
            long jM = en2Var.m();
            long jF = en2Var.f() - 6;
            nkVar = this.Z;
            vq2Var = this.X;
            if (jM >= jF) {
                break;
            }
            long jM2 = en2Var.m();
            i86 i86Var = new i86(17);
            int i = 0;
            boolean zM = false;
            en2Var.z(i86Var.a, 0, 2);
            char cG = i86Var.g(0, ByteOrder.BIG_ENDIAN);
            int i2 = this.Y;
            if (cG != i2) {
                en2Var.v();
                en2Var.n((int) (jM2 - en2Var.getPosition()));
            } else {
                byte[] bArr = i86Var.a;
                while (i < 15 && (iT = en2Var.t(bArr, 2 + i, 15 - i)) != -1) {
                    i += iT;
                }
                i86Var.M(i + 2);
                en2Var.v();
                en2Var.n((int) (jM2 - en2Var.getPosition()));
                zM = i52.m(i86Var, vq2Var, i2, nkVar);
            }
            if (zM) {
                break;
            }
            en2Var.n(1);
        }
        if (en2Var.m() < en2Var.f() - 6) {
            return nkVar.a;
        }
        en2Var.n((int) (en2Var.f() - en2Var.m()));
        return vq2Var.j;
    }

    @Override // defpackage.tb0
    public final sb0 b(en2 en2Var, long j) {
        long position = en2Var.getPosition();
        long jA = a(en2Var);
        long jM = en2Var.m();
        en2Var.n(Math.max(6, this.X.c));
        long jA2 = a(en2Var);
        return (jA > j || jA2 <= j) ? jA2 <= j ? new sb0(jA2, en2Var.m(), -2) : new sb0(jA, position, -1) : new sb0(-9223372036854775807L, jM, 0);
    }
}
