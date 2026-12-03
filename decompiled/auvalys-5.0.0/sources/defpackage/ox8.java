package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ox8 {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;

    public ox8(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox8)) {
            return false;
        }
        ox8 ox8Var = (ox8) obj;
        if (tt3.o0(this.a, ox8Var.a) && tt3.o0(this.b, ox8Var.b) && tt3.o0(this.c, ox8Var.c) && this.d.equals(ox8Var.d)) {
            return this.e.equals(ox8Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + um2.b(this.d, u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        return tp8.z(tp8.B("\n            |ForeignKey {\n            |   referenceTable = '" + this.a + "',\n            |   onDelete = '" + this.b + "',\n            |   onUpdate = '" + this.c + "',\n            |   columnNames = {" + ym8.t(i81.j1(this.d)) + "\n            |   referenceColumnNames = {" + ym8.s(i81.j1(this.e)) + "\n            |}\n        "));
    }
}
