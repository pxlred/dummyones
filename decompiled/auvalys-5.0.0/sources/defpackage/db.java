package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db {
    public static final cb Companion = new cb();
    public static final g84[] c = {null, q42.I(fc4.X, new w6(3))};
    public final int a;
    public final List b;

    public /* synthetic */ db(int i, int i2, List list) {
        this.a = (i & 1) == 0 ? 1 : i2;
        if ((i & 2) == 0) {
            this.b = ge2.X;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return this.a == dbVar.a && tt3.o0(this.b, dbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AlarmFile(version=" + this.a + ", alarms=" + this.b + ")";
    }

    public db(List list) {
        list.getClass();
        this.a = 1;
        this.b = list;
    }
}
