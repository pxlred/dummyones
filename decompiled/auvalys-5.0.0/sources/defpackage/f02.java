package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f02 extends e58 implements br8 {
    public final jr8 n;

    public f02(jr8 jr8Var) {
        super(new gr8[2], new ev0[2]);
        int i = this.g;
        ut1[] ut1VarArr = this.e;
        w02.L(i == ut1VarArr.length);
        for (ut1 ut1Var : ut1VarArr) {
            ut1Var.g(1024);
        }
        this.n = jr8Var;
    }

    @Override // defpackage.e58
    public final ut1 g() {
        return new gr8(1);
    }

    @Override // defpackage.e58
    public final vt1 h() {
        return new ev0(this);
    }

    @Override // defpackage.e58
    public final st1 i(Throwable th) {
        return new cr8("Unexpected decode error", th);
    }

    @Override // defpackage.e58
    public final st1 j(ut1 ut1Var, vt1 vt1Var, boolean z) {
        gr8 gr8Var = (gr8) ut1Var;
        ev0 ev0Var = (ev0) vt1Var;
        try {
            ByteBuffer byteBuffer = gr8Var.i0;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            jr8 jr8Var = this.n;
            if (z) {
                jr8Var.reset();
            }
            ar8 ar8VarM = jr8Var.m(bArrArray, 0, iLimit);
            long j = gr8Var.k0;
            long j2 = gr8Var.n0;
            ev0Var.Z = j;
            ev0Var.i0 = ar8VarM;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ev0Var.j0 = j;
            ev0Var.h0 = false;
            return null;
        } catch (cr8 e) {
            return e;
        }
    }

    @Override // defpackage.br8
    public final void c(long j) {
    }
}
