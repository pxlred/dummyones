package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tc9 {
    public static final tc9 d = new tc9(new sc9[0]);
    public static final String e;
    public final int a;
    public final jd7 b;
    public int c;

    static {
        String str = ao9.a;
        e = Integer.toString(0, 36);
    }

    public tc9(sc9... sc9VarArr) {
        jd7 jd7VarL = fm3.l(sc9VarArr);
        this.b = jd7VarL;
        this.a = sc9VarArr.length;
        int i = 0;
        while (i < jd7VarL.h0) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < jd7VarL.h0; i3++) {
                if (((sc9) jd7VarL.get(i)).equals(jd7VarL.get(i3))) {
                    r55.N("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final sc9 a(int i) {
        return (sc9) this.b.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tc9.class != obj.getClass()) {
            return false;
        }
        tc9 tc9Var = (tc9) obj;
        return this.a == tc9Var.a && this.b.equals(tc9Var.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
