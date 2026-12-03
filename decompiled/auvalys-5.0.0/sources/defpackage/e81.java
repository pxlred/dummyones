package defpackage;

import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e81 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Map Y;

    public /* synthetic */ e81(Map map, byte b) {
        this.X = b;
        this.Y = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        Map map = this.Y;
        switch (b) {
            case 0:
                Long l = (Long) map.get(((xb8) obj2).a);
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                Long l2 = (Long) map.get(((xb8) obj).a);
                return lValueOf.compareTo(Long.valueOf(l2 != null ? l2.longValue() : 0L));
            default:
                fk6 fk6Var = (fk6) obj;
                Integer num = (Integer) map.get(fk6Var.a);
                if (num == null && (num = fk6Var.k) == null) {
                    num = num;
                }
                fk6 fk6Var2 = (fk6) obj2;
                Integer num2 = (Integer) map.get(fk6Var2.a);
                return num.compareTo((num2 == null && (num2 = fk6Var2.k) == null) ? 0 : num2);
        }
    }
}
