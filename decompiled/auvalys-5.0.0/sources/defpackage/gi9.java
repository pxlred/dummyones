package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gi9 extends qv6 {
    public static final gi9 c = new gi9(hi9.a);

    @Override // defpackage.v0
    public final int h(Object obj) {
        return ((ei9) obj).X.length;
    }

    @Override // defpackage.l71, defpackage.v0
    public final void j(rf1 rf1Var, int i, Object obj) {
        fi9 fi9Var = (fi9) obj;
        fi9Var.getClass();
        long jU = rf1Var.b(this.b, i).u();
        fi9Var.b(fi9Var.d() + 1);
        long[] jArr = fi9Var.a;
        int i2 = fi9Var.b;
        fi9Var.b = i2 + 1;
        jArr[i2] = jU;
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        long[] jArr = ((ei9) obj).X;
        fi9 fi9Var = new fi9();
        fi9Var.a = jArr;
        fi9Var.b = jArr.length;
        fi9Var.b(10);
        return fi9Var;
    }

    @Override // defpackage.qv6
    public final Object n() {
        return new ei9(new long[0]);
    }

    @Override // defpackage.qv6
    public final void o(ep8 ep8Var, Object obj, int i) {
        long[] jArr = ((ei9) obj).X;
        ep8Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ep8Var.l(this.b, i2).o(jArr[i2]);
        }
    }
}
