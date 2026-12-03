package defpackage;

import android.util.SparseBooleanArray;
import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kd5 {
    public static final fy7 e;
    public static final jh6 f;
    public final fy7 a;
    public final jh6 b;
    public final fm3 c;
    public final fm3 d;

    static {
        HashSet hashSet = new HashSet();
        jd7 jd7Var = ey7.d;
        for (int i = 0; i < jd7Var.h0; i++) {
            hashSet.add(new ey7(((Integer) jd7Var.get(i)).intValue()));
        }
        new fy7(hashSet);
        HashSet hashSet2 = new HashSet();
        jd7 jd7Var2 = ey7.e;
        for (int i2 = 0; i2 < jd7Var2.h0; i2++) {
            hashSet2.add(new ey7(((Integer) jd7Var2.get(i2)).intValue()));
        }
        for (int i3 = 0; i3 < jd7Var.h0; i3++) {
            hashSet2.add(new ey7(((Integer) jd7Var.get(i3)).intValue()));
        }
        e = new fy7(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i4 : l80.t) {
            w02.L(!false);
            sparseBooleanArray.append(i4, true);
        }
        w02.L(!false);
        f = new jh6(new wq2(sparseBooleanArray));
    }

    public kd5(fy7 fy7Var, jh6 jh6Var, fm3 fm3Var, fm3 fm3Var2) {
        this.a = fy7Var;
        this.b = jh6Var;
        this.c = fm3Var;
        this.d = fm3Var2;
    }
}
