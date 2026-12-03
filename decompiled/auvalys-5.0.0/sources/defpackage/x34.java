package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x34 extends h34 implements Map<String, h34>, o44 {
    public static final w34 Companion = new w34();
    public final Map X;

    public x34(Map map) {
        map.getClass();
        this.X = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 compute(String str, BiFunction<? super String, ? super h34, ? extends h34> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 computeIfAbsent(String str, Function<? super String, ? extends h34> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 computeIfPresent(String str, BiFunction<? super String, ? super h34, ? extends h34> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.X.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof h34)) {
            return false;
        }
        return this.X.containsValue((h34) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, h34>> entrySet() {
        return this.X.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return tt3.o0(this.X, obj);
    }

    @Override // java.util.Map
    public final h34 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (h34) this.X.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.X.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.X.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.X.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 merge(String str, h34 h34Var, BiFunction<? super h34, ? super h34, ? extends h34> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 put(String str, h34 h34Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends h34> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 putIfAbsent(String str, h34 h34Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final h34 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ h34 replace(String str, h34 h34Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super h34, ? extends h34> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.X.size();
    }

    public final String toString() {
        return i81.Q0(this.X.entrySet(), ",", "{", "}", new ov3((byte) 17), 24);
    }

    @Override // java.util.Map
    public final Collection<h34> values() {
        return this.X.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, h34 h34Var, h34 h34Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
