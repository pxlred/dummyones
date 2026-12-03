package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qx8 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public qx8(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx8)) {
            return false;
        }
        qx8 qx8Var = (qx8) obj;
        if (!this.a.equals(qx8Var.a) || !this.b.equals(qx8Var.b) || !this.c.equals(qx8Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = qx8Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(ym8.l(i81.k1(this.b.values(), new sp7((byte) 12))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(ym8.l(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(ym8.l(set != null ? i81.k1(set, new sp7((byte) 13)) : ge2.X));
        sb.append("\n            |}\n        ");
        return tp8.B(sb.toString());
    }
}
