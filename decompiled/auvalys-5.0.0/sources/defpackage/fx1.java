package defpackage;

import java.math.BigInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fx1 implements ht7 {
    public final /* synthetic */ gx1 a;

    public fx1(gx1 gx1Var) {
        this.a = gx1Var;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        gx1 gx1Var = this.a;
        long j2 = gx1Var.Y;
        BigInteger bigIntegerValueOf = BigInteger.valueOf((gx1Var.h0.i * j) / 1000000);
        long j3 = gx1Var.Z;
        jt7 jt7Var = new jt7(j, ao9.i((bigIntegerValueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(gx1Var.j0)).longValue() + j2) - 30000, gx1Var.Y, j3 - 1));
        return new gt7(jt7Var, jt7Var);
    }

    @Override // defpackage.ht7
    public final long g() {
        return (this.a.j0 * 1000000) / r5.h0.i;
    }
}
