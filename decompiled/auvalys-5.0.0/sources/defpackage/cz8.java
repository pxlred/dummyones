package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cz8 {
    public static final bz8 Companion = new bz8();
    public static final g84[] d = {null, null, q42.I(fc4.X, new zg8((byte) 16))};
    public final String a;
    public final int b;
    public final List c;

    public /* synthetic */ cz8(int i, String str, int i2, List list) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, az8.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 1;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = ge2.X;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz8)) {
            return false;
        }
        cz8 cz8Var = (cz8) obj;
        return tt3.o0(this.a, cz8Var.a) && this.b == cz8Var.b && tt3.o0(this.c, cz8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TasteArtist(n=" + this.a + ", w=" + this.b + ", nb=" + this.c + ")";
    }

    public cz8(int i, String str, List list) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = list;
    }
}
