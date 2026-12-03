package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class id9 {
    public static final id9 b;
    public static final String c;
    public final fm3 a;

    static {
        xt2 xt2Var = fm3.Y;
        b = new id9(jd7.i0);
        String str = ao9.a;
        c = Integer.toString(0, 36);
    }

    public id9(jd7 jd7Var) {
        this.a = fm3.k(jd7Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            fm3 fm3Var = this.a;
            if (i2 >= fm3Var.size()) {
                return false;
            }
            hd9 hd9Var = (hd9) fm3Var.get(i2);
            boolean[] zArr = hd9Var.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (hd9Var.b.c == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || id9.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((id9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
