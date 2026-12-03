package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bp5 extends z1 {
    public transient ap5 k0;

    @Override // defpackage.o2, defpackage.t2
    public final Map e() {
        Map map = this.i0;
        return map instanceof NavigableMap ? new f2(this, (NavigableMap) map) : map instanceof SortedMap ? new i2(this, (SortedMap) map) : new d2(this, map);
    }

    @Override // defpackage.o2, defpackage.t2
    public final Set g() {
        Map map = this.i0;
        return map instanceof NavigableMap ? new g2(this, (NavigableMap) map) : map instanceof SortedMap ? new j2(this, (SortedMap) map) : new e2(this, map);
    }

    @Override // defpackage.o2
    public final Collection n() {
        return (List) this.k0.get();
    }
}
