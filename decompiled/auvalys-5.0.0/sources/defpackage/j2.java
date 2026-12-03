package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class j2 extends e2 implements SortedSet {
    public final /* synthetic */ bp5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(bp5 bp5Var, SortedMap sortedMap) {
        super(bp5Var, sortedMap);
        this.h0 = bp5Var;
    }

    public SortedMap a() {
        return (SortedMap) this.Y;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new j2(this.h0, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new j2(this.h0, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new j2(this.h0, a().tailMap(obj));
    }
}
