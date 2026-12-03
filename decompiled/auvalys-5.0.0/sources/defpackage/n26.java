package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n26 extends yn8 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(i86 i86Var, byte[] bArr) {
        if (i86Var.a() < bArr.length) {
            return false;
        }
        int i = i86Var.b;
        byte[] bArr2 = new byte[bArr.length];
        i86Var.k(bArr2, 0, bArr.length);
        i86Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.yn8
    public final long b(i86 i86Var) {
        byte[] bArr = i86Var.a;
        return (this.i * a52.I(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.yn8
    public final boolean c(i86 i86Var, long j, ya4 ya4Var) {
        if (e(i86Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(i86Var.a, i86Var.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListN = a52.n(bArrCopyOf);
            if (((jx2) ya4Var.X) == null) {
                ix2 ix2Var = new ix2();
                ix2Var.m = tj5.k("audio/ogg");
                ix2Var.n = tj5.k("audio/opus");
                ix2Var.F = i;
                ix2Var.G = 48000;
                ix2Var.q = arrayListN;
                ya4Var.X = new jx2(ix2Var);
                return true;
            }
        } else {
            boolean zE = e(i86Var, p);
            jx2 jx2Var = (jx2) ya4Var.X;
            if (!zE) {
                jx2Var.getClass();
                return false;
            }
            jx2Var.getClass();
            if (!this.n) {
                this.n = true;
                i86Var.O(8);
                li5 li5VarM = ut8.m(fm3.l((String[]) ut8.o(i86Var, false, false).a));
                if (li5VarM != null) {
                    ix2 ix2VarA = ((jx2) ya4Var.X).a();
                    ix2VarA.k = li5VarM.b(((jx2) ya4Var.X).l);
                    ya4Var.X = new jx2(ix2VarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // defpackage.yn8
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
