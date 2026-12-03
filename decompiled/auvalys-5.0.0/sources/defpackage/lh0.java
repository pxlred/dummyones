package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lh0 extends qv6 {
    public static final lh0 c = new lh0(vh0.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        ih0 ih0Var = (ih0) obj;
        ih0Var.getClass();
        byte bI = rf1Var.i(this.b, i);
        ih0Var.b(ih0Var.d() + 1);
        byte[] bArr = ih0Var.a;
        int i2 = ih0Var.b;
        ih0Var.b = i2 + 1;
        bArr[i2] = bI;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        ih0 ih0Var = new ih0();
        ih0Var.a = bArr;
        ih0Var.b = bArr.length;
        ih0Var.b(10);
        return ih0Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new byte[0];
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        ep8Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            byte b = bArr[i2];
            ep8Var.h(this.b, i2);
            ep8Var.d(b);
        }
    }
}
