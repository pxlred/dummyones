package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ad1 {
    public static final yc1 a = new yc1();
    public static final zc1 b = new zc1(-1);
    public static final zc1 c = new zc1(1);

    public ad1 a(int i, int i2) {
        return yc1.g(Integer.compare(i, i2));
    }

    public ad1 b(long j, long j2) {
        return yc1.g(Long.compare(j, j2));
    }

    public ad1 c(Object obj, Object obj2, Comparator comparator) {
        return yc1.g(comparator.compare(obj, obj2));
    }

    public ad1 d(boolean z, boolean z2) {
        return yc1.g(Boolean.compare(z, z2));
    }

    public ad1 e(boolean z, boolean z2) {
        return yc1.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}
