package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class i2 extends d2 implements SortedMap {
    public SortedSet i0;
    public final /* synthetic */ bp5 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(bp5 bp5Var, SortedMap sortedMap) {
        super(bp5Var, sortedMap);
        this.j0 = bp5Var;
    }

    public SortedSet b() {
        return new j2(this.j0, d());
    }

    @Override // defpackage.d2, java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.i0;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.i0 = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.Z;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new i2(this.j0, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new i2(this.j0, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new i2(this.j0, d().tailMap(obj));
    }
}
