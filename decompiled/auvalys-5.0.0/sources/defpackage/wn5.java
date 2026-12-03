package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wn5 implements ht7 {
    public final long a;
    public final xn5[] b;
    public final int c;

    public wn5(long j, xn5[] xn5VarArr, int i) {
        this.a = j;
        this.b = xn5VarArr;
        this.c = i;
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    @Override // defpackage.ht7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gt7 e(long j) {
        long j2;
        long j3;
        long jMin;
        long j4;
        int i;
        int iB;
        xn5[] xn5VarArr = this.b;
        int length = xn5VarArr.length;
        jt7 jt7Var = jt7.c;
        if (length == 0) {
            return new gt7(jt7Var, jt7Var);
        }
        int i2 = this.c;
        if (i2 != -1) {
            wc9 wc9Var = xn5VarArr[i2].b;
            int iA = wc9Var.a(j);
            if (iA == -1) {
                iA = wc9Var.b(j);
            }
            long[] jArr = wc9Var.c;
            long[] jArr2 = wc9Var.f;
            if (iA == -1) {
                return new gt7(jt7Var, jt7Var);
            }
            j3 = jArr2[iA];
            j2 = jArr[iA];
            if (j3 < j && iA < wc9Var.b - 1 && (iB = wc9Var.b(j)) != -1 && iB != iA) {
                j4 = jArr2[iB];
                jMin = jArr[iB];
            }
            long jMin2 = j2;
            for (i = 0; i < xn5VarArr.length; i++) {
                if (i != i2) {
                    wc9 wc9Var2 = xn5VarArr[i].b;
                    long[] jArr3 = wc9Var2.c;
                    int iA2 = wc9Var2.a(j3);
                    if (iA2 == -1) {
                        iA2 = wc9Var2.b(j3);
                    }
                    if (iA2 != -1) {
                        jMin2 = Math.min(jArr3[iA2], jMin2);
                    }
                    if (j4 != -9223372036854775807L) {
                        int iA3 = wc9Var2.a(j4);
                        if (iA3 == -1) {
                            iA3 = wc9Var2.b(j4);
                        }
                        if (iA3 != -1) {
                            jMin = Math.min(jArr3[iA3], jMin);
                        }
                    }
                }
            }
            jt7 jt7Var2 = new jt7(j3, jMin2);
            return j4 != -9223372036854775807L ? new gt7(jt7Var2, jt7Var2) : new gt7(jt7Var2, new jt7(j4, jMin));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jMin = -1;
        j4 = -9223372036854775807L;
        long jMin22 = j2;
        while (i < xn5VarArr.length) {
        }
        jt7 jt7Var22 = new jt7(j3, jMin22);
        return j4 != -9223372036854775807L ? new gt7(jt7Var22, jt7Var22) : new gt7(jt7Var22, new jt7(j4, jMin));
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.a;
    }
}
