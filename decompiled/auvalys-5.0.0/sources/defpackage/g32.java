package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g32 implements vc9 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.vc9
    public final void b(i86 i86Var, int i, int i2) {
        i86Var.O(i);
    }

    @Override // defpackage.vc9
    public final int f(wr1 wr1Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = wr1Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.vc9
    public final void g(jx2 jx2Var) {
    }

    @Override // defpackage.vc9
    public final void a(long j, int i, int i2, int i3, uc9 uc9Var) {
    }
}
