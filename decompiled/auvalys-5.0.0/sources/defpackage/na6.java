package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class na6 {
    public static final int[] i = {0, 1, 3, 6};
    public static final int[] j = {2, 3, 6, 9};
    public static final int[] k = {4, 7, 14, 21, 28, 35, 42};
    public final int a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Cloneable h;

    /* JADX WARN: Type inference failed for: r3v4, types: [double[][], java.lang.Cloneable] */
    public na6(int i2) {
        this.a = i2;
        this.c = new qr1(46, i2);
        this.d = new qr1(85, i2);
        this.e = new double[i2];
        this.f = new EnumMap(p48.class);
        this.g = new double[7][];
        this.h = new double[7][];
    }

    public na6() {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = Collections.EMPTY_LIST;
        this.g = null;
        this.a = 0;
        this.b = 0;
        this.h = Bundle.EMPTY;
    }

    public na6(l78 l78Var, zg6 zg6Var, xc5 xc5Var, List list, CharSequence charSequence, int i2, int i3, Bundle bundle) {
        this.c = l78Var;
        this.d = zg6Var;
        this.e = xc5Var;
        list.getClass();
        this.f = list;
        this.g = charSequence;
        this.a = i2;
        this.b = i3;
        this.h = bundle == null ? Bundle.EMPTY : bundle;
    }
}
