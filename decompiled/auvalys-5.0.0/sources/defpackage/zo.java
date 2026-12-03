package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zo {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public zo(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final bp a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            hq3.b("Item.end should be set first");
        }
        return new bp(this.a, this.b, i, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo)) {
            return false;
        }
        zo zoVar = (zo) obj;
        return tt3.o0(this.a, zoVar.a) && this.b == zoVar.b && this.c == zoVar.c && tt3.o0(this.d, zoVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + fo0.d(this.c, fo0.d(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }

    public /* synthetic */ zo(yo yoVar, int i, int i2, int i3) {
        this(yoVar, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, "");
    }
}
