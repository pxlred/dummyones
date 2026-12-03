package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uq2 extends yn8 {
    public vq2 n;
    public ie0 o;

    @Override // defpackage.yn8
    public final boolean c(i86 i86Var, long j, ya4 ya4Var) {
        byte[] bArr = i86Var.a;
        vq2 vq2Var = this.n;
        if (vq2Var == null) {
            vq2 vq2Var2 = new vq2(17, bArr);
            this.n = vq2Var2;
            ix2 ix2VarA = vq2Var2.c(Arrays.copyOfRange(bArr, 9, i86Var.c), null).a();
            ix2VarA.m = tj5.k("audio/ogg");
            ya4Var.X = new jx2(ix2VarA);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            ie0 ie0Var = this.o;
            if (ie0Var != null) {
                ie0Var.X = j;
                ya4Var.Y = ie0Var;
            }
            ((jx2) ya4Var.X).getClass();
            return false;
        }
        xd5 xd5VarL = m52.L(i86Var);
        vq2 vq2Var3 = new vq2(vq2Var.a, vq2Var.b, vq2Var.c, vq2Var.d, vq2Var.e, vq2Var.g, vq2Var.h, vq2Var.j, xd5VarL, vq2Var.l);
        this.n = vq2Var3;
        ie0 ie0Var2 = new ie0();
        ie0Var2.Z = vq2Var3;
        ie0Var2.h0 = xd5VarL;
        ie0Var2.X = -1L;
        ie0Var2.Y = -1L;
        this.o = ie0Var2;
        return true;
    }

    @Override // defpackage.yn8
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
