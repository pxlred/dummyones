package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yo5 {
    public final tq5 a;

    public static final Object a(tq5 tq5Var) {
        Object objG = tq5Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof lq5)) {
            tq5Var.k(null);
            return objG;
        }
        lq5 lq5Var = (lq5) objG;
        if (lq5Var.i()) {
            w57.n("List is empty.");
            return null;
        }
        int i = lq5Var.b - 1;
        Object objG2 = lq5Var.g(i);
        lq5Var.l(i);
        objG2.getClass();
        if (lq5Var.i()) {
            tq5Var.k(null);
        }
        if (lq5Var.b == 1) {
            tq5Var.m(null, lq5Var.f());
        }
        return objG2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final lq5 b(tq5 tq5Var) {
        if (tq5Var.i()) {
            lq5 lq5Var = kx5.b;
            lq5Var.getClass();
            return lq5Var;
        }
        lq5 lq5Var2 = new lq5();
        Object[] objArr = tq5Var.c;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof lq5) {
                                lq5Var2.b((lq5) obj);
                            } else {
                                obj.getClass();
                                lq5Var2.a(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return lq5Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yo5) {
            return this.a.equals(((yo5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
