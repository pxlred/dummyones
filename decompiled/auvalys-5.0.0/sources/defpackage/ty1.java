package defpackage;

import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ty1 {
    public static final p26 k = new wc1(new tg((byte) 5));
    public ol2 a;
    public wu1 b;
    public final Object c;
    public final Context d;
    public final n69 e;
    public oy1 f;
    public Thread g;
    public eq2 h;
    public ty i;
    public Boolean j;

    public ty1(Context context) {
        n69 n69Var = new n69((byte) 14);
        oy1 oy1Var = oy1.F0;
        this.c = new Object();
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = n69Var;
        if (oy1Var != null) {
            this.f = oy1Var;
        } else {
            oy1Var.getClass();
            ny1 ny1Var = new ny1(oy1Var);
            ny1Var.d(oy1Var);
            oy1Var = new oy1(ny1Var);
            this.f = oy1Var;
        }
        this.i = ty.i;
        if (oy1Var.A0 && context == null) {
            r55.p0("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(j65 j65Var, oy1 oy1Var, ql2[] ql2VarArr) {
        int i = j65Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            tc9 tc9Var = j65Var.c[i2];
            Map map = (Map) oy1Var.D0.get(i2);
            if (map != null && map.containsKey(tc9Var)) {
                Map map2 = (Map) oy1Var.D0.get(i2);
                if (map2 != null && map2.get(tc9Var) != null) {
                    df5.b();
                    return;
                }
                ql2VarArr[i2] = null;
            }
        }
    }

    public static void b(j65 j65Var, oy1 oy1Var, ql2[] ql2VarArr) {
        for (int i = 0; i < j65Var.a; i++) {
            int i2 = j65Var.b[i];
            if (oy1Var.E0.get(i) || oy1Var.I.contains(Integer.valueOf(i2))) {
                ql2VarArr[i] = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(j65 j65Var, bd9 bd9Var, ql2[] ql2VarArr) {
        ql2 ql2Var;
        int i = j65Var.a;
        tc9[] tc9VarArr = j65Var.c;
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(tc9VarArr[i2], bd9Var, map);
        }
        d(j65Var.f, bd9Var, map);
        for (int i3 = 0; i3 < i; i3++) {
            xc9 xc9Var = (xc9) map.get(Integer.valueOf(j65Var.b[i3]));
            if (xc9Var != null) {
                sc9 sc9Var = xc9Var.a;
                fm3 fm3Var = xc9Var.b;
                if (fm3Var.isEmpty()) {
                    ql2Var = null;
                    ql2VarArr[i3] = ql2Var;
                } else {
                    int iIndexOf = tc9VarArr[i3].b.indexOf(sc9Var);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    if (iIndexOf != -1) {
                        ql2Var = new ql2(sc9Var, i52.Z(fm3Var));
                    }
                    ql2VarArr[i3] = ql2Var;
                }
            }
        }
    }

    public static void d(tc9 tc9Var, bd9 bd9Var, HashMap map) {
        for (int i = 0; i < tc9Var.a; i++) {
            xc9 xc9Var = (xc9) bd9Var.H.get(tc9Var.a(i));
            if (xc9Var != null) {
                int i2 = xc9Var.a.c;
                xc9 xc9Var2 = (xc9) map.get(Integer.valueOf(i2));
                if (xc9Var2 == null || (xc9Var2.b.isEmpty() && !xc9Var.b.isEmpty())) {
                    map.put(Integer.valueOf(i2), xc9Var);
                }
            }
        }
    }

    public static Pair e(ql2[] ql2VarArr, int i) {
        for (int i2 = 0; i2 < ql2VarArr.length; i2++) {
            ql2 ql2Var = ql2VarArr[i2];
            if (ql2Var != null && ql2Var.a.c == i) {
                return Pair.create(ql2Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(jx2 jx2Var, fm3 fm3Var) {
        for (int i = 0; i < fm3Var.size(); i++) {
            for (int i2 = 0; i2 < jx2Var.c.size(); i2++) {
                if (((b64) jx2Var.c.get(i2)).b.equals(fm3Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(jx2 jx2Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(jx2Var.d)) {
            return 4;
        }
        String strJ = j(str);
        String strJ2 = j(jx2Var.d);
        if (strJ2 == null || strJ == null) {
            return (z && strJ2 == null) ? 1 : 0;
        }
        if (strJ2.startsWith(strJ) || strJ.startsWith(strJ2)) {
            return 3;
        }
        String str2 = ao9.a;
        return strJ2.split("-", 2)[0].equals(strJ.split("-", 2)[0]) ? 2 : 0;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean l(oy1 oy1Var, int i, jx2 jx2Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        zc9 zc9Var = oy1Var.w;
        if (zc9Var.c && (i & 2048) == 0) {
            return false;
        }
        if (zc9Var.b) {
            boolean z = (jx2Var.J == 0 && jx2Var.K == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ql2 m(tc9 tc9Var, int[][] iArr, oy1 oy1Var) {
        if (oy1Var.w.a != 2) {
            int i = 0;
            sc9 sc9Var = null;
            my1 my1Var = null;
            for (int i2 = 0; i2 < tc9Var.a; i2++) {
                sc9 sc9VarA = tc9Var.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < sc9VarA.a; i3++) {
                    if (ha0.l(iArr2[i3], oy1Var.B0)) {
                        my1 my1Var2 = new my1(iArr2[i3], sc9VarA.d[i3]);
                        if (my1Var != null) {
                            if (ad1.a.d(my1Var2.Y, my1Var.Y).d(my1Var2.X, my1Var.X).f() > 0) {
                                sc9Var = sc9VarA;
                                i = i3;
                                my1Var = my1Var2;
                            }
                        }
                    }
                }
            }
            if (sc9Var != null) {
                return new ql2(sc9Var, i);
            }
        }
        return null;
    }

    public static Pair n(int i, j65 j65Var, int[][][] iArr, qy1 qy1Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessN;
        j65 j65Var2 = j65Var;
        ArrayList arrayList = new ArrayList();
        int i3 = j65Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == j65Var2.b[i4]) {
                tc9 tc9Var = j65Var2.c[i4];
                for (int i5 = 0; i5 < tc9Var.a; i5++) {
                    sc9 sc9VarA = tc9Var.a(i5);
                    jd7 jd7VarC = qy1Var.c(i4, sc9VarA, iArr[i4][i5]);
                    int i6 = sc9VarA.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        ry1 ry1Var = (ry1) jd7VarC.get(i7);
                        int iA = ry1Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessN = fm3.n(ry1Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(ry1Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    ry1 ry1Var2 = (ry1) jd7VarC.get(i8);
                                    int i9 = i3;
                                    if (ry1Var2.a() == 2 && ry1Var.b(ry1Var2)) {
                                        arrayList2.add(ry1Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessN = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessN);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            j65Var2 = j65Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((ry1) list.get(i10)).Z;
        }
        ry1 ry1Var3 = (ry1) list.get(0);
        return Pair.create(new ql2(ry1Var3.Y, iArr2), Integer.valueOf(ry1Var3.X));
    }

    public final oy1 h() {
        oy1 oy1Var;
        synchronized (this.c) {
            oy1Var = this.f;
        }
        return oy1Var;
    }

    public final void i() {
        boolean z;
        ol2 ol2Var;
        eq2 eq2Var;
        synchronized (this.c) {
            try {
                z = this.f.A0 && Build.VERSION.SDK_INT >= 32 && (eq2Var = this.h) != null && eq2Var.X;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (ol2Var = this.a) == null) {
            return;
        }
        ol2Var.l0.h(10);
    }

    public final void k() {
        eq2 eq2Var;
        ne8 ne8Var;
        synchronized (this.c) {
            try {
                Thread thread = this.g;
                if (thread != null) {
                    w02.K("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (eq2Var = this.h) != null) {
            Handler handler = (Handler) eq2Var.Z;
            Spatializer spatializer = (Spatializer) eq2Var.Y;
            if (spatializer != null && (ne8Var = (ne8) eq2Var.h0) != null && handler != null) {
                spatializer.removeOnSpatializerStateChangedListener(ne8Var);
                handler.removeCallbacksAndMessages(null);
            }
            this.h = null;
        }
        this.a = null;
        this.b = null;
    }

    public final void o(bd9 bd9Var) {
        if (bd9Var instanceof oy1) {
            p((oy1) bd9Var);
        }
        ny1 ny1Var = new ny1(h());
        ny1Var.d(bd9Var);
        p(new oy1(ny1Var));
    }

    public final void p(oy1 oy1Var) {
        boolean zEquals;
        synchronized (this.c) {
            zEquals = this.f.equals(oy1Var);
            this.f = oy1Var;
        }
        if (zEquals) {
            return;
        }
        if (oy1Var.A0 && this.d == null) {
            r55.p0("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        ol2 ol2Var = this.a;
        if (ol2Var != null) {
            ol2Var.l0.h(10);
        }
    }
}
