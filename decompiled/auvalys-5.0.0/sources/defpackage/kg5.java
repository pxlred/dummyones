package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kg5 {
    public static final ya4 a = new ya4("androidx.media3.session.MediaLibraryService", (Bundle) null);

    public static boolean a(sy7 sy7Var, sy7 sy7Var2) {
        mh6 mh6Var = sy7Var.a;
        int i = mh6Var.b;
        mh6 mh6Var2 = sy7Var2.a;
        return i == mh6Var2.b && mh6Var.e == mh6Var2.e && mh6Var.h == mh6Var2.h && mh6Var.i == mh6Var2.i;
    }

    public static int b(long j, long j2) {
        if (j == -9223372036854775807L || j2 == -9223372036854775807L) {
            return 0;
        }
        if (j2 == 0) {
            return 100;
        }
        return ao9.h(ao9.O(j, j2), 0, 100);
    }

    public static long c(zh6 zh6Var, long j, long j2, long j3) {
        sy7 sy7Var = zh6Var.c;
        boolean z = sy7Var.equals(sy7.l) || j2 < sy7Var.c;
        if (zh6Var.x) {
            if (z || j == -9223372036854775807L) {
                if (j3 == -9223372036854775807L) {
                    j3 = SystemClock.elapsedRealtime() - sy7Var.c;
                }
                long j4 = sy7Var.a.f + ((long) (j3 * zh6Var.g.a));
                long j5 = sy7Var.d;
                return j5 != -9223372036854775807L ? Math.min(j4, j5) : j4;
            }
        } else if (z || j == -9223372036854775807L) {
            return sy7Var.a.f;
        }
        return j;
    }

    public static jh6 d(jh6 jh6Var, jh6 jh6Var2) {
        if (jh6Var != null) {
            wq2 wq2Var = jh6Var.a;
            if (jh6Var2 != null) {
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i = 0; i < wq2Var.a.size(); i++) {
                    if (jh6Var2.a(wq2Var.b(i))) {
                        int iB = wq2Var.b(i);
                        w02.L(!false);
                        sparseBooleanArray.append(iB, true);
                    }
                }
                w02.L(!false);
                return new jh6(new wq2(sparseBooleanArray));
            }
        }
        return jh6.b;
    }

    public static zh6 e(zh6 zh6Var, zh6 zh6Var2, xh6 xh6Var, jh6 jh6Var, boolean z, zy7 zy7Var) {
        zh6 zh6VarB;
        id9 id9Var;
        boolean z2;
        if (xh6Var.a && jh6Var.a(17)) {
            la9 la9Var = zh6Var.j;
            d6.w("Invalid PlayerInfo update, old index: " + zh6Var.c.a.b + " (count=" + la9Var.o() + "), new index = " + zh6Var2.c.a.b + ", sent from " + zy7Var.a.g() + ", interface version=" + zy7Var.a.f(), la9Var.p() || zh6Var2.c.a.b < la9Var.o());
            zh6VarB = zh6Var2.l(la9Var);
        } else {
            zh6VarB = zh6Var2;
        }
        if (xh6Var.b && jh6Var.a(30)) {
            zh6VarB = zh6VarB.b(zh6Var.F);
        }
        if (!z || zh6Var2.n != 0.0f) {
            return zh6VarB;
        }
        float f = zh6Var.o;
        vf6 vf6Var = zh6VarB.a;
        int i = zh6VarB.b;
        sy7 sy7Var = zh6VarB.c;
        mh6 mh6Var = zh6VarB.d;
        mh6 mh6Var2 = zh6VarB.e;
        int i2 = zh6VarB.f;
        cg6 cg6Var = zh6VarB.g;
        int i3 = zh6VarB.h;
        boolean z3 = zh6VarB.i;
        la9 la9Var2 = zh6VarB.j;
        int i4 = zh6VarB.k;
        it9 it9Var = zh6VarB.l;
        wc5 wc5Var = zh6VarB.m;
        float f2 = zh6VarB.n;
        int i5 = zh6VarB.p;
        ty tyVar = zh6VarB.q;
        lq1 lq1Var = zh6VarB.r;
        q12 q12Var = zh6VarB.s;
        int i6 = zh6VarB.t;
        boolean z4 = zh6VarB.u;
        boolean z5 = zh6VarB.v;
        int i7 = zh6VarB.w;
        boolean z6 = zh6VarB.x;
        boolean z7 = zh6VarB.y;
        int i8 = zh6VarB.z;
        int i9 = zh6VarB.A;
        wc5 wc5Var2 = zh6VarB.B;
        long j = zh6VarB.C;
        long j2 = zh6VarB.D;
        long j3 = zh6VarB.E;
        id9 id9Var2 = zh6VarB.F;
        bd9 bd9Var = zh6VarB.G;
        if (!la9Var2.p()) {
            id9Var = id9Var2;
            if (sy7Var.a.b >= la9Var2.o()) {
                z2 = false;
            }
            w02.L(z2);
            return new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z3, it9Var, la9Var2, i4, wc5Var, f2, f, tyVar, i5, lq1Var, q12Var, i6, z4, z5, i7, i8, i9, z6, z7, wc5Var2, j, j2, j3, id9Var, bd9Var);
        }
        id9Var = id9Var2;
        z2 = true;
        w02.L(z2);
        return new zh6(vf6Var, i, sy7Var, mh6Var, mh6Var2, i2, cg6Var, i3, z3, it9Var, la9Var2, i4, wc5Var, f2, f, tyVar, i5, lq1Var, q12Var, i6, z4, z5, i7, i8, i9, z6, z7, wc5Var2, j, j2, j3, id9Var, bd9Var);
    }

    public static void f(nh6 nh6Var, nd5 nd5Var) {
        int i = nd5Var.b;
        long j = nd5Var.c;
        fm3 fm3Var = nd5Var.a;
        if (i == -1) {
            if (nh6Var.Q0(20)) {
                nh6Var.J0(fm3Var);
                return;
            } else {
                if (fm3Var.isEmpty()) {
                    return;
                }
                nh6Var.z0((fc5) fm3Var.get(0));
                return;
            }
        }
        if (nh6Var.Q0(20)) {
            nh6Var.T(fm3Var, nd5Var.b, j);
        } else {
            if (fm3Var.isEmpty()) {
                return;
            }
            nh6Var.r((fc5) fm3Var.get(0), j);
        }
    }

    public static ArrayList g(List list) {
        ArrayList arrayList = new ArrayList();
        Parcel parcelObtain = Parcel.obtain();
        for (int i = 0; i < list.size(); i++) {
            try {
                Parcelable parcelable = (Parcelable) list.get(i);
                parcelObtain.writeParcelable(parcelable, 0);
                if (parcelObtain.dataSize() >= 262144) {
                    break;
                }
                arrayList.add(parcelable);
            } finally {
                parcelObtain.recycle();
            }
        }
        return arrayList;
    }
}
