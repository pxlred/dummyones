package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bp {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public bp(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        hq3.a("Reversed range is not supported");
    }

    public static bp a(bp bpVar, yo yoVar, int i, int i2) {
        Object obj = yoVar;
        if ((i2 & 1) != 0) {
            obj = bpVar.a;
        }
        int i3 = bpVar.b;
        if ((i2 & 4) != 0) {
            i = bpVar.c;
        }
        return new bp(obj, i3, i, bpVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp)) {
            return false;
        }
        bp bpVar = (bp) obj;
        return tt3.o0(this.a, bpVar.a) && this.b == bpVar.b && this.c == bpVar.c && tt3.o0(this.d, bpVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + fo0.d(this.c, fo0.d(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }

    public bp(int i, int i2, Object obj) {
        this(obj, i, i2, "");
    }
}
