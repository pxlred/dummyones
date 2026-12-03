package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh9 extends qv6 {
    public static final wh9 c = new wh9(xh9.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        return ((uh9) obj).X.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        vh9 vh9Var = (vh9) obj;
        vh9Var.getClass();
        byte bZ = rf1Var.b(this.b, i).z();
        vh9Var.b(vh9Var.d() + 1);
        byte[] bArr = vh9Var.a;
        int i2 = vh9Var.b;
        vh9Var.b = i2 + 1;
        bArr[i2] = bZ;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        byte[] bArr = ((uh9) obj).X;
        vh9 vh9Var = new vh9();
        vh9Var.a = bArr;
        vh9Var.b = bArr.length;
        vh9Var.b(10);
        return vh9Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new uh9(new byte[0]);
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        byte[] bArr = ((uh9) obj).X;
        ep8Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.l(this.b, i2).d(bArr[i2]);
        }
    }
}
