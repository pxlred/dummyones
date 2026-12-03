package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k14 implements Iterator {
    public static final k14 X;
    public static final /* synthetic */ k14[] Y;

    static {
        k14 k14Var = new k14("INSTANCE", 0);
        X = k14Var;
        Y = new k14[]{k14Var};
    }

    public static k14 valueOf(String str) {
        return (k14) Enum.valueOf(k14.class, str);
    }

    public static k14[] values() {
        return (k14[]) Y.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        w02.K("no calls to next() since the last call to remove()", false);
    }
}
