package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class as3 implements bs3 {
    public final int X;
    public final long Y;

    public /* synthetic */ as3(int i, long j) {
        this.X = i;
        this.Y = j;
    }

    public static as3 a(en2 en2Var, i86 i86Var) {
        en2Var.z(i86Var.a, 0, 8);
        i86Var.N(0);
        return new as3(i86Var.m(), i86Var.r());
    }

    @Override // defpackage.bs3
    public yr3 toInstant() {
        yr3 yr3Var = yr3.Z;
        yr3 yr3Var2 = yr3.Z;
        long j = yr3Var2.X;
        long j2 = this.Y;
        if (j2 >= j) {
            yr3 yr3Var3 = yr3.h0;
            if (j2 <= yr3Var3.X) {
                long j3 = this.X;
                long j4 = j3 / 1000000000;
                if ((j3 ^ 1000000000) < 0 && j4 * 1000000000 != j3) {
                    j4--;
                }
                long j5 = j2 + j4;
                if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                    return j2 > 0 ? yr3Var3 : yr3Var2;
                }
                if (j5 >= -31557014167219200L) {
                    if (j5 <= 31556889864403199L) {
                        long j6 = j3 % 1000000000;
                        return new yr3(j5, (int) (j6 + ((((j6 ^ 1000000000) & ((-j6) | j6)) >> 63) & 1000000000)));
                    }
                }
            }
        }
        throw new zr3("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }

    public as3(long j, int i) {
        this.Y = j;
        this.X = i;
    }
}
