package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li9 extends qv6 {
    public static final li9 c = new li9(mi9.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        return ((ji9) obj).X.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        ki9 ki9Var = (ki9) obj;
        ki9Var.getClass();
        short sB = rf1Var.b(this.b, i).B();
        ki9Var.b(ki9Var.d() + 1);
        short[] sArr = ki9Var.a;
        int i2 = ki9Var.b;
        ki9Var.b = i2 + 1;
        sArr[i2] = sB;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        short[] sArr = ((ji9) obj).X;
        ki9 ki9Var = new ki9();
        ki9Var.a = sArr;
        ki9Var.b = sArr.length;
        ki9Var.b(10);
        return ki9Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new ji9(new short[0]);
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        short[] sArr = ((ji9) obj).X;
        ep8Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.l(this.b, i2).u(sArr[i2]);
        }
    }
}
