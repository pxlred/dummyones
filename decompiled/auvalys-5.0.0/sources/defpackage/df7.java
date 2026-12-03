package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class df7 {
    public final zg3 a;
    public final String b;
    public final i93 c;
    public final l80 d;
    public final Map e;
    public gi0 f;

    public df7(zg3 zg3Var, String str, i93 i93Var, l80 l80Var, Map map) {
        zg3Var.getClass();
        str.getClass();
        this.a = zg3Var;
        this.b = str;
        this.c = i93Var;
        this.d = l80Var;
        this.e = map;
    }

    public final r81 a() {
        r81 r81Var = new r81();
        r81Var.i0 = new LinkedHashMap();
        r81Var.X = this.a;
        r81Var.Y = this.b;
        r81Var.h0 = this.d;
        Map map = this.e;
        r81Var.i0 = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        r81Var.Z = this.c.c();
        return r81Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        i93 i93Var = this.c;
        if (i93Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = i93Var.iterator();
            int i = 0;
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = u1Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    r55.l0();
                    throw null;
                }
                g76 g76Var = (g76) next;
                String str = (String) g76Var.X;
                String str2 = (String) g76Var.Y;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
