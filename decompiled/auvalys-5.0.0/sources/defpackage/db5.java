package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class db5 implements x95 {
    public Surface A;
    public SurfaceHolder B;
    public ph3 D;
    public MediaController E;
    public long F;
    public long G;
    public zh6 H;
    public Bundle I;
    public final y95 a;
    public final ar5 b;
    public final mb5 c;
    public final Context d;
    public final zy7 e;
    public final Bundle f;
    public final wa5 g;
    public final cb5 h;
    public final mu2 i;
    public final ya4 j;
    public final qt k;
    public final SparseArray l;
    public final Handler m;
    public zy7 n;
    public bb5 o;
    public boolean p;
    public PendingIntent r;
    public fm3 s;
    public fm3 t;
    public jd7 u;
    public jd7 v;
    public jh6 x;
    public jh6 y;
    public jh6 z;
    public zh6 q = zh6.H;
    public d68 C = d68.c;
    public fy7 w = fy7.b;

    /* JADX WARN: Type inference failed for: r4v4, types: [wa5] */
    public db5(Context context, y95 y95Var, zy7 zy7Var, Bundle bundle, Looper looper) {
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.s = jd7Var;
        this.t = jd7Var;
        this.u = jd7Var;
        this.v = jd7Var;
        jh6 jh6Var = jh6.b;
        this.x = jh6Var;
        this.y = jh6Var;
        this.z = W0(jh6Var, jh6Var);
        this.i = new mu2(looper, zw8.a, new ga5(this, (byte) 7));
        this.m = new Handler(looper);
        this.a = y95Var;
        w02.F("token must not be null", zy7Var);
        this.d = context;
        this.b = new ar5();
        this.c = new mb5(this);
        this.k = new qt(0);
        this.e = zy7Var;
        this.f = bundle;
        this.g = new IBinder.DeathRecipient() { // from class: wa5
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                y95 y95Var2 = this.a.a;
                Objects.requireNonNull(y95Var2);
                y95Var2.X0(new ma5(y95Var2));
            }
        };
        this.h = new cb5(this);
        this.I = Bundle.EMPTY;
        this.o = zy7Var.a.getType() == 0 ? null : new bb5(this, bundle);
        ya4 ya4Var = new ya4();
        ya4Var.Y = this;
        ya4Var.X = new Handler(looper, new al4(ya4Var, (byte) 1));
        this.j = ya4Var;
        this.F = -9223372036854775807L;
        this.G = -9223372036854775807L;
        this.l = new SparseArray();
    }

    public static ja9 X0(ArrayList arrayList, ArrayList arrayList2) {
        cm3 cm3Var = new cm3(4);
        cm3Var.d(arrayList);
        jd7 jd7VarF = cm3Var.f();
        cm3 cm3Var2 = new cm3(4);
        cm3Var2.d(arrayList2);
        jd7 jd7VarF2 = cm3Var2.f();
        int size = arrayList.size();
        ya4 ya4Var = kg5.a;
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        return new ja9(jd7VarF, jd7VarF2, iArr);
    }

    public static int c1(zh6 zh6Var) {
        return zh6Var.c.a.b;
    }

    public static zh6 i1(zh6 zh6Var, int i, List list, long j, long j2) {
        int size;
        la9 la9Var = zh6Var.j;
        sy7 sy7Var = zh6Var.c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = 0;
        for (int i2 = 0; i2 < la9Var.o(); i2++) {
            arrayList.add(la9Var.m(i2, new ka9(), 0L));
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            fc5 fc5Var = (fc5) list.get(i3);
            ka9 ka9Var = new ka9();
            ka9Var.b(0, fc5Var, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i3 + i, ka9Var);
        }
        q1(la9Var, arrayList, arrayList2);
        ja9 ja9VarX0 = X0(arrayList, arrayList2);
        if (zh6Var.j.p()) {
            size = 0;
        } else {
            int i4 = sy7Var.a.b;
            size2 = i4 >= i ? list.size() + i4 : i4;
            int i5 = sy7Var.a.e;
            size = i5 >= i ? list.size() + i5 : i5;
        }
        return k1(zh6Var, ja9VarX0, size2, size, j, j2, 5);
    }

    public static zh6 j1(zh6 zh6Var, int i, int i2, boolean z, long j, long j2) {
        int i3;
        int iA;
        int i4;
        zh6 zh6VarK1;
        la9 la9Var = zh6Var.j;
        boolean z2 = zh6Var.i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i5 = 0; i5 < la9Var.o(); i5++) {
            if (i5 < i || i5 >= i2) {
                arrayList.add(la9Var.m(i5, new ka9(), 0L));
            }
        }
        q1(la9Var, arrayList, arrayList2);
        ja9 ja9VarX0 = X0(arrayList, arrayList2);
        mh6 mh6Var = zh6Var.c.a;
        int i6 = mh6Var.b;
        int i7 = mh6Var.e;
        ka9 ka9Var = new ka9();
        boolean z3 = i6 >= i && i6 < i2;
        if (ja9VarX0.p()) {
            i7 = 0;
            iA = -1;
            i3 = 1;
        } else {
            if (z3) {
                int i8 = zh6Var.h;
                int iO = la9Var.o();
                iA = i6;
                i3 = 1;
                for (int i9 = 0; i9 < iO; i9++) {
                    iA = la9Var.e(iA, i8, z2);
                    if (iA == -1) {
                        break;
                    }
                    if (iA < i || iA >= i2) {
                        break;
                    }
                }
                iA = -1;
                if (iA == -1) {
                    iA = ja9VarX0.a(z2);
                } else if (iA >= i2) {
                    iA -= i2 - i;
                }
                ja9VarX0.m(iA, ka9Var, 0L);
                i4 = ka9Var.l;
            } else {
                i3 = 1;
                if (i6 >= i2) {
                    iA = i6 - (i2 - i);
                    if (i7 != -1) {
                        for (int i10 = i; i10 < i2; i10++) {
                            ka9 ka9Var2 = new ka9();
                            la9Var.n(i10, ka9Var2);
                            i7 -= (ka9Var2.m - ka9Var2.l) + 1;
                        }
                    }
                    i4 = i7;
                } else {
                    iA = i6;
                }
            }
            i7 = i4;
        }
        if (!z3) {
            zh6VarK1 = k1(zh6Var, ja9VarX0, iA, i7, j, j2, 4);
        } else if (iA == -1) {
            zh6VarK1 = l1(zh6Var, ja9VarX0, sy7.k, sy7.l, 4);
        } else if (z) {
            zh6VarK1 = k1(zh6Var, ja9VarX0, iA, i7, j, j2, 4);
        } else {
            int i11 = iA;
            ka9 ka9Var3 = new ka9();
            ja9VarX0.m(i11, ka9Var3, 0L);
            long jZ = ao9.Z(ka9Var3.j);
            long jZ2 = ao9.Z(ka9Var3.k);
            mh6 mh6Var2 = new mh6(null, i11, ka9Var3.b, null, i7, jZ, jZ, -1, -1);
            zh6VarK1 = l1(zh6Var, ja9VarX0, mh6Var2, new sy7(mh6Var2, false, SystemClock.elapsedRealtime(), jZ2, jZ, kg5.b(jZ, jZ2), 0L, -9223372036854775807L, jZ2, jZ), 4);
        }
        int i12 = zh6VarK1.A;
        return (i12 == i3 || i12 == 4 || i >= i2 || i2 != la9Var.o() || i6 < i) ? zh6VarK1 : zh6VarK1.f(4, null);
    }

    public static zh6 k1(zh6 zh6Var, ja9 ja9Var, int i, int i2, long j, long j2, int i3) {
        ka9 ka9Var = new ka9();
        ja9Var.m(i, ka9Var, 0L);
        fc5 fc5Var = ka9Var.b;
        mh6 mh6Var = zh6Var.c.a;
        mh6 mh6Var2 = new mh6(null, i, fc5Var, null, i2, j, j2, mh6Var.h, mh6Var.i);
        sy7 sy7Var = zh6Var.c;
        return l1(zh6Var, ja9Var, mh6Var2, new sy7(mh6Var2, sy7Var.b, SystemClock.elapsedRealtime(), sy7Var.d, sy7Var.e, sy7Var.f, sy7Var.g, sy7Var.h, sy7Var.i, sy7Var.j), i3);
    }

    public static zh6 l1(zh6 zh6Var, la9 la9Var, mh6 mh6Var, sy7 sy7Var, int i) {
        sy7 sy7Var2;
        bd9 bd9Var;
        id9 id9Var;
        boolean z;
        vf6 vf6Var = zh6Var.a;
        int i2 = zh6Var.b;
        sy7 sy7Var3 = zh6Var.c;
        cg6 cg6Var = zh6Var.g;
        int i3 = zh6Var.h;
        boolean z2 = zh6Var.i;
        int i4 = zh6Var.k;
        it9 it9Var = zh6Var.l;
        wc5 wc5Var = zh6Var.m;
        float f = zh6Var.n;
        float f2 = zh6Var.o;
        int i5 = zh6Var.p;
        ty tyVar = zh6Var.q;
        lq1 lq1Var = zh6Var.r;
        q12 q12Var = zh6Var.s;
        int i6 = zh6Var.t;
        boolean z3 = zh6Var.u;
        boolean z4 = zh6Var.v;
        int i7 = zh6Var.w;
        boolean z5 = zh6Var.x;
        boolean z6 = zh6Var.y;
        int i8 = zh6Var.z;
        int i9 = zh6Var.A;
        wc5 wc5Var2 = zh6Var.B;
        long j = zh6Var.C;
        long j2 = zh6Var.D;
        long j3 = zh6Var.E;
        id9 id9Var2 = zh6Var.F;
        bd9 bd9Var2 = zh6Var.G;
        mh6 mh6Var2 = sy7Var3.a;
        if (!la9Var.p()) {
            sy7Var2 = sy7Var;
            bd9Var = bd9Var2;
            id9Var = id9Var2;
            if (sy7Var2.a.b >= la9Var.o()) {
                z = false;
            }
            w02.L(z);
            return new zh6(vf6Var, i2, sy7Var2, mh6Var2, mh6Var, i, cg6Var, i3, z2, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z3, z4, i7, i8, i9, z5, z6, wc5Var2, j, j2, j3, id9Var, bd9Var);
        }
        sy7Var2 = sy7Var;
        bd9Var = bd9Var2;
        id9Var = id9Var2;
        z = true;
        w02.L(z);
        return new zh6(vf6Var, i2, sy7Var2, mh6Var2, mh6Var, i, cg6Var, i3, z2, it9Var, la9Var, i4, wc5Var, f, f2, tyVar, i5, lq1Var, q12Var, i6, z3, z4, i7, i8, i9, z5, z6, wc5Var2, j, j2, j3, id9Var, bd9Var);
    }

    public static void q1(la9 la9Var, ArrayList arrayList, ArrayList arrayList2) {
        for (int i = 0; i < arrayList.size(); i++) {
            ka9 ka9Var = (ka9) arrayList.get(i);
            int i2 = ka9Var.l;
            int i3 = ka9Var.m;
            if (i2 == -1 || i3 == -1) {
                ka9Var.l = arrayList2.size();
                ka9Var.m = arrayList2.size();
                ia9 ia9Var = new ia9();
                ia9Var.i(null, null, i, -9223372036854775807L, 0L, ga.f, true);
                arrayList2.add(ia9Var);
            } else {
                ka9Var.l = arrayList2.size();
                ka9Var.m = (i3 - i2) + arrayList2.size();
                while (i2 <= i3) {
                    ia9 ia9Var2 = new ia9();
                    la9Var.f(i2, ia9Var2, false);
                    ia9Var2.c = i;
                    arrayList2.add(ia9Var2);
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jd7 t1(List list, List list2, Bundle bundle, fy7 fy7Var, jh6 jh6Var, int i) {
        boolean z;
        if (!list2.isEmpty()) {
            return ib1.f(list2, fy7Var, jh6Var);
        }
        boolean z2 = false;
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            z = !jh6Var.a.a(6, 7);
        }
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            if (!jh6Var.a.a(8, 9)) {
                z2 = true;
            }
        }
        return ib1.i(list, z, z2, i);
    }

    public static jd7 u1(List list, List list2, fy7 fy7Var, jh6 jh6Var, Bundle bundle) {
        if (list.isEmpty()) {
            list = ib1.j(list2, jh6Var, bundle);
        }
        return ib1.f(list, fy7Var, jh6Var);
    }

    @Override // defpackage.x95
    public final it9 A() {
        return this.q.l;
    }

    @Override // defpackage.x95
    public final void A0() {
        if (h1(26)) {
            Z0(new ga5(this, (byte) 10));
            zh6 zh6Var = this.q;
            int i = zh6Var.t + 1;
            int i2 = zh6Var.s.c;
            if (i2 == 0 || i <= i2) {
                this.q = zh6Var.c(i, zh6Var.u);
                ka5 ka5Var = new ka5(this, i, (byte) 3);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    public final void A1(Surface surface, int i, int i2) {
        if (Q0()) {
            if (g1() >= 8) {
                a1(new ia5((byte) 1, i, i2, this, surface));
            } else {
                a1(new tc((Object) this, (Object) surface, (byte) 13));
            }
        }
    }

    @Override // defpackage.x95
    public final void B() {
        if (h1(6)) {
            Z0(new ga5(this, (byte) 17));
            if (f1() != -1) {
                v1(f1(), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.x95
    public final boolean B0() {
        return this.q.i;
    }

    public final void B1(zh6 zh6Var, Integer num, Integer num2, Integer num3, Integer num4) {
        zh6 zh6Var2 = this.q;
        this.q = zh6Var;
        n1(zh6Var2, zh6Var, num, num2, num3, num4);
    }

    @Override // defpackage.x95
    public final float C() {
        return this.q.n;
    }

    @Override // defpackage.x95
    public final bd9 C0() {
        return this.q.G;
    }

    @Override // defpackage.x95
    public final void D() {
        if (h1(4)) {
            Z0(new ga5(this, (byte) 4));
            v1(c1(this.q), -9223372036854775807L);
        }
    }

    @Override // defpackage.x95
    public final long D0() {
        return this.q.c.j;
    }

    @Override // defpackage.x95
    public final ty E() {
        return this.q.q;
    }

    @Override // defpackage.x95
    public final void E0(int i) {
        if (h1(25)) {
            Z0(new ka5(this, i, (byte) 7));
            zh6 zh6Var = this.q;
            q12 q12Var = zh6Var.s;
            if (zh6Var.t == i || q12Var.b > i) {
                return;
            }
            int i2 = q12Var.c;
            if (i2 == 0 || i <= i2) {
                this.q = zh6Var.c(i, zh6Var.u);
                ka5 ka5Var = new ka5(this, i, (byte) 8);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final void F(final int i, final boolean z) {
        if (h1(34)) {
            Z0(new ab5() { // from class: ta5
                @Override // defpackage.ab5
                public final void d(ph3 ph3Var, int i2) {
                    ph3Var.u0(this.X.c, i2, z, i);
                }
            });
            zh6 zh6Var = this.q;
            if (zh6Var.u != z) {
                this.q = zh6Var.c(zh6Var.t, z);
                ua5 ua5Var = new ua5(this, z, (byte) 0);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ua5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final void F0() {
        if (h1(9)) {
            Z0(new ga5(this, (byte) 0));
            la9 la9Var = this.q.j;
            if (la9Var.p() || m()) {
                return;
            }
            if (f0()) {
                v1(d1(), -9223372036854775807L);
                return;
            }
            ka9 ka9VarM = la9Var.m(c1(this.q), new ka9(), 0L);
            if (ka9VarM.g && ka9VarM.a()) {
                v1(c1(this.q), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.x95
    public final q12 G() {
        return this.q.s;
    }

    @Override // defpackage.x95
    public final void G0() {
        if (h1(12)) {
            Z0(new ga5(this, (byte) 3));
            w1(this.q.D);
        }
    }

    @Override // defpackage.x95
    public final void H() {
        if (h1(26)) {
            Z0(new ga5(this, (byte) 16));
            zh6 zh6Var = this.q;
            int i = zh6Var.t - 1;
            if (i >= zh6Var.s.b) {
                this.q = zh6Var.c(i, zh6Var.u);
                ka5 ka5Var = new ka5(this, i, (byte) 9);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final void H0() {
        if (h1(11)) {
            Z0(new ga5(this, (byte) 9));
            w1(-this.q.C);
        }
    }

    @Override // defpackage.x95
    public final void I(int i, int i2) {
        if (h1(33)) {
            Z0(new qa5(this, i, i2, (byte) 0));
            zh6 zh6Var = this.q;
            q12 q12Var = zh6Var.s;
            if (zh6Var.t == i || q12Var.b > i) {
                return;
            }
            int i3 = q12Var.c;
            if (i3 == 0 || i <= i3) {
                this.q = zh6Var.c(i, zh6Var.u);
                ka5 ka5Var = new ka5(this, i, (byte) 2);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final wc5 I0() {
        return this.q.B;
    }

    @Override // defpackage.x95
    public final boolean J() {
        return f1() != -1;
    }

    @Override // defpackage.x95
    public final void J0(List list) {
        if (h1(20)) {
            Z0(new tc((Object) this, list, (byte) 11));
            y1(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.x95
    public final void K(int i) {
        if (h1(34)) {
            Z0(new ka5(this, i, (byte) 4));
            zh6 zh6Var = this.q;
            int i2 = zh6Var.t + 1;
            int i3 = zh6Var.s.c;
            if (i3 == 0 || i2 <= i3) {
                this.q = zh6Var.c(i2, zh6Var.u);
                ka5 ka5Var = new ka5(this, i2, (byte) 5);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final long K0() {
        long jC = kg5.c(this.q, this.F, this.G, this.a.f);
        this.F = jC;
        return jC;
    }

    @Override // defpackage.x95
    public final int L() {
        return this.q.c.a.i;
    }

    @Override // defpackage.x95
    public final long L0() {
        return this.q.C;
    }

    @Override // defpackage.x95
    public final void M(int i, int i2, List list) {
        if (h1(20)) {
            w02.A(i >= 0 && i <= i2);
            Z0(new ia5((byte) 0, i, i2, this, list));
            s1(i, i2, list);
        }
    }

    @Override // defpackage.x95
    public final fy7 M0() {
        return this.w;
    }

    @Override // defpackage.x95
    public final void N(bd9 bd9Var) {
        if (h1(29)) {
            Z0(new tc((Object) this, (Object) bd9Var, (byte) 16));
            zh6 zh6Var = this.q;
            if (bd9Var != zh6Var.G) {
                this.q = zh6Var.o(bd9Var);
                uk2 uk2Var = new uk2(bd9Var, (byte) 1);
                mu2 mu2Var = this.i;
                mu2Var.d(19, uk2Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final fm3 N0() {
        return this.u;
    }

    @Override // defpackage.x95
    public final void O(int i) {
        if (h1(20)) {
            w02.A(i >= 0);
            Z0(new ka5(this, i, (byte) 11));
            r1(i, i + 1);
        }
    }

    @Override // defpackage.x95
    public final Bundle O0() {
        return this.I;
    }

    @Override // defpackage.x95
    public final void P(long j) {
        if (h1(5)) {
            Z0(new mh0(j, this));
            v1(c1(this.q), j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [ph3] */
    @Override // defpackage.x95
    public final void P0() {
        nh3 nh3Var;
        zy7 zy7Var = this.e;
        yy7 yy7Var = zy7Var.a;
        yy7 yy7Var2 = zy7Var.a;
        int type = yy7Var.getType();
        y95 y95Var = this.a;
        Context context = this.d;
        Bundle bundle = this.f;
        if (type == 0) {
            this.o = null;
            Object objC = yy7Var2.c();
            objC.getClass();
            IBinder iBinder = (IBinder) objC;
            int i = rf5.n;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ph3)) {
                nh3 nh3Var2 = new nh3();
                nh3Var2.g = iBinder;
                nh3Var = nh3Var2;
            } else {
                nh3Var = (ph3) iInterfaceQueryLocalInterface;
            }
            int iD = this.b.d();
            String packageName = context.getPackageName();
            int iMyPid = Process.myPid();
            y95Var.getClass();
            try {
                nh3Var.l0(this.c, iD, new mh1(packageName, iMyPid, bundle).b());
                return;
            } catch (RemoteException e) {
                r55.q0("MCImplBase", "Failed to call connection request.", e);
            }
        } else {
            this.o = new bb5(this, bundle);
            int i2 = Build.VERSION.SDK_INT >= 29 ? 4097 : 1;
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(yy7Var2.g(), yy7Var2.d());
            try {
                if (context.bindService(intent, this.o, i2)) {
                    return;
                }
                r55.p0("MCImplBase", "bind to " + zy7Var + " failed");
            } catch (SecurityException e2) {
                r55.q0("MCImplBase", "bind to " + zy7Var + " not allowed", e2);
            }
        }
        Objects.requireNonNull(y95Var);
        y95Var.X0(new ma5(y95Var));
    }

    @Override // defpackage.x95
    public final void Q(int i, int i2) {
        if (h1(20)) {
            w02.A(i >= 0 && i2 >= i);
            Z0(new qa5(this, i, i2, (byte) 2));
            r1(i, i2);
        }
    }

    @Override // defpackage.x95
    public final boolean Q0() {
        return this.D != null;
    }

    @Override // defpackage.x95
    public final void R(SurfaceHolder surfaceHolder) {
        if (h1(27)) {
            if (surfaceHolder == null) {
                if (h1(27)) {
                    V0();
                    A1(null, 0, 0);
                    p1(0, 0);
                    return;
                }
                return;
            }
            if (this.B == surfaceHolder) {
                return;
            }
            V0();
            this.B = surfaceHolder;
            surfaceHolder.addCallback(this.h);
            Surface surface = surfaceHolder.getSurface();
            if (surface == null || !surface.isValid()) {
                this.A = null;
                A1(null, 0, 0);
                p1(0, 0);
            } else {
                this.A = surface;
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                A1(surface, surfaceFrame.width(), surfaceFrame.height());
                p1(surfaceFrame.width(), surfaceFrame.height());
            }
        }
    }

    @Override // defpackage.x95
    public final Bundle R0() {
        return this.f;
    }

    @Override // defpackage.x95
    public final void S() {
        if (h1(7)) {
            Z0(new ga5(this, (byte) 5));
            la9 la9Var = this.q.j;
            if (la9Var.p() || m()) {
                return;
            }
            boolean zJ = J();
            ka9 ka9VarM = la9Var.m(c1(this.q), new ka9(), 0L);
            if (ka9VarM.g && ka9VarM.a()) {
                if (zJ) {
                    v1(f1(), -9223372036854775807L);
                }
            } else if (!zJ || K0() > this.q.E) {
                v1(c1(this.q), 0L);
            } else {
                v1(f1(), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.x95
    public final tk4 S0(final ey7 ey7Var, final Bundle bundle) {
        if (g1() < 7) {
            final byte b = 0;
            return b1(ey7Var, new ab5(this) { // from class: na5
                public final /* synthetic */ db5 Y;

                {
                    this.Y = this;
                }

                @Override // defpackage.ab5
                public final void d(ph3 ph3Var, int i) {
                    byte b2 = b;
                    ey7 ey7Var2 = ey7Var;
                    db5 db5Var = this.Y;
                    switch (b2) {
                        case 0:
                            ph3Var.r0(db5Var.c, i, ey7Var2.b(), bundle);
                            break;
                        default:
                            ph3Var.r(db5Var.c, i, ey7Var2.b(), bundle, false);
                            break;
                    }
                }
            });
        }
        if (g1() < 7) {
            return S0(ey7Var, bundle);
        }
        final byte b2 = 1;
        return b1(ey7Var, new ab5(this) { // from class: na5
            public final /* synthetic */ db5 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.ab5
            public final void d(ph3 ph3Var, int i) {
                byte b22 = b2;
                ey7 ey7Var2 = ey7Var;
                db5 db5Var = this.Y;
                switch (b22) {
                    case 0:
                        ph3Var.r0(db5Var.c, i, ey7Var2.b(), bundle);
                        break;
                    default:
                        ph3Var.r(db5Var.c, i, ey7Var2.b(), bundle, false);
                        break;
                }
            }
        });
    }

    @Override // defpackage.x95
    public final void T(final List list, final int i, final long j) {
        if (h1(20)) {
            Z0(new ab5() { // from class: za5
                @Override // defpackage.ab5
                public final void d(ph3 ph3Var, int i2) {
                    db5 db5Var = this.X;
                    mb5 mb5Var = db5Var.c;
                    cm3 cm3VarJ = fm3.j();
                    int i3 = 0;
                    while (true) {
                        List list2 = list;
                        if (i3 >= list2.size()) {
                            ph3Var.t(mb5Var, i2, new tg0(cm3VarJ.f()), i, j);
                            return;
                        } else {
                            cm3VarJ.c(((fc5) list2.get(i3)).c(db5Var.g1(), true));
                            i3++;
                        }
                    }
                }
            });
            y1(list, i, j, false);
        }
    }

    @Override // defpackage.x95
    public final void T0(List list) {
        if (h1(20)) {
            Z0(new ja5(this, list, (byte) 1));
            y1(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.x95
    public final vf6 U() {
        return this.q.a;
    }

    public final void U0(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.q.j.p()) {
            y1(list, -1, -9223372036854775807L, false);
        } else {
            B1(i1(this.q, Math.min(i, this.q.j.o()), list, K0(), Y()), 0, null, null, this.q.j.p() ? 3 : null);
        }
    }

    @Override // defpackage.x95
    public final void V(boolean z) {
        if (h1(1)) {
            Z0(new ua5(this, z, (byte) 4));
            z1(z);
        } else if (z) {
            r55.p0("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    public final void V0() {
        SurfaceHolder surfaceHolder = this.B;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.h);
            this.B = null;
        }
        if (this.A != null) {
            this.A = null;
        }
    }

    @Override // defpackage.x95
    public final void W(int i) {
        if (h1(10)) {
            w02.A(i >= 0);
            Z0(new ka5(this, i, (byte) 10));
            v1(i, -9223372036854775807L);
        }
    }

    public final jh6 W0(jh6 jh6Var, jh6 jh6Var2) {
        jh6 jh6VarD = kg5.d(jh6Var, jh6Var2);
        boolean z = this.q.s.a == 0;
        boolean zA = jh6VarD.a(32);
        wq2 wq2Var = jh6VarD.a;
        if (zA && (!z || !wq2Var.a(25, 33, 26, 34))) {
            return jh6VarD;
        }
        as0 as0Var = new as0((byte) 2);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) as0Var.Y;
        as0Var.b(wq2Var);
        as0Var.a(32);
        if (z) {
            w02.L(!as0Var.X);
            sparseBooleanArray.delete(25);
        }
        if (z) {
            w02.L(!as0Var.X);
            sparseBooleanArray.delete(33);
        }
        if (z) {
            w02.L(!as0Var.X);
            sparseBooleanArray.delete(26);
        }
        if (z) {
            w02.L(!as0Var.X);
            sparseBooleanArray.delete(34);
        }
        return new jh6(as0Var.d());
    }

    @Override // defpackage.x95
    public final long X() {
        return this.q.D;
    }

    @Override // defpackage.x95
    public final long Y() {
        sy7 sy7Var = this.q.c;
        return !sy7Var.b ? K0() : sy7Var.a.g;
    }

    public final tk4 Y0(ph3 ph3Var, ab5 ab5Var, boolean z) {
        MediaController mediaController;
        if (ph3Var == null) {
            return new tl3(new uy7(-4));
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.E) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        uy7 uy7Var = new uy7(1);
        ar5 ar5Var = this.b;
        mx7 mx7VarC = ar5Var.c(uy7Var);
        int i = mx7VarC.l0;
        qt qtVar = this.k;
        if (z) {
            if (qtVar.isEmpty()) {
                this.H = this.q;
            }
            qtVar.add(Integer.valueOf(i));
        }
        try {
            ab5Var.d(ph3Var, i);
            return mx7VarC;
        } catch (RemoteException e) {
            r55.q0("MCImplBase", "Cannot connect to the service or the session is gone", e);
            qtVar.remove(Integer.valueOf(i));
            ar5Var.f(i, new uy7(-100));
            return mx7VarC;
        }
    }

    @Override // defpackage.x95
    public final void Z(int i, List list) {
        if (h1(20)) {
            w02.A(i >= 0);
            Z0(new vk2((Object) this, i, (Object) list, (byte) 1));
            U0(i, list);
        }
    }

    public final void Z0(ab5 ab5Var) {
        ya4 ya4Var = this.j;
        Handler handler = (Handler) ya4Var.X;
        if (((db5) ya4Var.Y).D != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        Y0(this.D, ab5Var, true);
    }

    @Override // defpackage.x95
    public final void a() {
        ph3 ph3Var = this.D;
        if (this.p) {
            return;
        }
        this.p = true;
        this.n = null;
        this.m.removeCallbacksAndMessages(null);
        V0();
        ya4 ya4Var = this.j;
        Handler handler = (Handler) ya4Var.X;
        if (handler.hasMessages(1)) {
            ya4Var.I();
        }
        handler.removeCallbacksAndMessages(null);
        this.D = null;
        byte b = 0;
        if (ph3Var != null && ph3Var.asBinder().isBinderAlive()) {
            int iD = this.b.d();
            try {
                ph3Var.asBinder().unlinkToDeath(this.g, 0);
                ph3Var.h0(this.c, iD);
            } catch (RemoteException unused) {
            }
        }
        this.i.e();
        ar5 ar5Var = this.b;
        sa5 sa5Var = new sa5(this, b);
        synchronized (ar5Var.c) {
            try {
                Handler handlerM = ao9.m(null);
                ar5Var.f = handlerM;
                ar5Var.e = sa5Var;
                if (((ot) ar5Var.d).isEmpty()) {
                    ar5Var.e();
                } else {
                    handlerM.postDelayed(new zm2((Object) ar5Var, (byte) 25), 30000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x95
    public final void a0() {
        if (h1(24)) {
            float f = this.q.o;
            byte b = 2;
            Z0(new ra5(this, f, b));
            zh6 zh6Var = this.q;
            float f2 = zh6Var.n;
            if (f2 == zh6Var.o || f2 != 0.0f) {
                return;
            }
            this.q = zh6Var.p(f);
            qk2 qk2Var = new qk2(f, b);
            mu2 mu2Var = this.i;
            mu2Var.d(22, qk2Var);
            mu2Var.b();
        }
    }

    public final void a1(ab5 ab5Var) {
        ya4 ya4Var = this.j;
        Handler handler = (Handler) ya4Var.X;
        if (((db5) ya4Var.Y).D != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        tk4 tk4VarY0 = Y0(this.D, ab5Var, true);
        try {
            lc4.v(tk4VarY0);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        } catch (TimeoutException e2) {
            if (tk4VarY0 instanceof mx7) {
                int i = ((mx7) tk4VarY0).l0;
                this.k.remove(Integer.valueOf(i));
                this.b.f(i, new uy7(-1));
            }
            r55.q0("MCImplBase", "Synchronous command takes too long on the session side.", e2);
        }
    }

    @Override // defpackage.x95
    public final void b(cg6 cg6Var) {
        if (h1(13)) {
            Z0(new tc((Object) this, (Object) cg6Var, (byte) 12));
            if (this.q.g.equals(cg6Var)) {
                return;
            }
            this.q = this.q.e(cg6Var);
            la5 la5Var = new la5(cg6Var, (byte) 0);
            mu2 mu2Var = this.i;
            mu2Var.d(12, la5Var);
            mu2Var.b();
        }
    }

    @Override // defpackage.x95
    public final long b0() {
        return this.q.c.e;
    }

    public final tk4 b1(ey7 ey7Var, ab5 ab5Var) {
        ph3 ph3Var;
        int i = ey7Var.a;
        String str = ey7Var.b;
        w02.A(i == 0);
        if (this.w.a.contains(ey7Var) || ib1.m(str)) {
            ph3Var = this.D;
        } else {
            r55.p0("MCImplBase", "Controller isn't allowed to call custom session command:".concat(str));
            ph3Var = null;
        }
        return Y0(ph3Var, ab5Var, false);
    }

    @Override // defpackage.x95
    public final void c() {
        if (h1(2)) {
            Z0(new ga5(this, (byte) 14));
            zh6 zh6Var = this.q;
            if (zh6Var.A == 1) {
                B1(zh6Var.f(zh6Var.j.p() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // defpackage.x95
    public final void c0() {
        if (h1(8)) {
            Z0(new ga5(this, (byte) 15));
            if (d1() != -1) {
                v1(d1(), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.x95
    public final cg6 d() {
        return this.q.g;
    }

    @Override // defpackage.x95
    public final void d0(int i) {
        if (h1(34)) {
            Z0(new ka5(this, i, (byte) 0));
            zh6 zh6Var = this.q;
            byte b = 1;
            int i2 = zh6Var.t - 1;
            if (i2 >= zh6Var.s.b) {
                this.q = zh6Var.c(i2, zh6Var.u);
                ka5 ka5Var = new ka5(this, i2, b);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ka5Var);
                mu2Var.b();
            }
        }
    }

    public final int d1() {
        if (this.q.j.p()) {
            return -1;
        }
        zh6 zh6Var = this.q;
        la9 la9Var = zh6Var.j;
        int iC1 = c1(zh6Var);
        zh6 zh6Var2 = this.q;
        int i = zh6Var2.h;
        if (i == 1) {
            i = 0;
        }
        return la9Var.e(iC1, i, zh6Var2.i);
    }

    @Override // defpackage.x95
    public final void e() {
        if (h1(1)) {
            Z0(new ga5(this, (byte) 6));
            z1(false);
        }
    }

    @Override // defpackage.x95
    public final id9 e0() {
        return this.q.F;
    }

    public final as3 e1(la9 la9Var, int i, long j) {
        if (la9Var.p()) {
            return null;
        }
        ka9 ka9Var = new ka9();
        ia9 ia9Var = new ia9();
        if (i == -1 || i >= la9Var.o()) {
            i = la9Var.a(this.q.i);
            j = ao9.Z(la9Var.m(i, ka9Var, 0L).j);
        }
        long jL = ao9.L(j);
        w02.D(i, la9Var.o());
        la9Var.n(i, ka9Var);
        if (jL == -9223372036854775807L) {
            jL = ka9Var.j;
            if (jL == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = ka9Var.l;
        la9Var.f(i2, ia9Var, false);
        while (i2 < ka9Var.m && ia9Var.e != jL) {
            int i3 = i2 + 1;
            if (la9Var.f(i3, ia9Var, false).e > jL) {
                break;
            }
            i2 = i3;
        }
        la9Var.f(i2, ia9Var, false);
        return new as3(i2, jL - ia9Var.e);
    }

    @Override // defpackage.x95
    public final void f(float f) {
        if (h1(24)) {
            byte b = 1;
            Z0(new ra5(this, f, b));
            zh6 zh6Var = this.q;
            if (zh6Var.n != f) {
                this.q = zh6Var.p(f);
                qk2 qk2Var = new qk2(f, b);
                mu2 mu2Var = this.i;
                mu2Var.d(22, qk2Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final boolean f0() {
        return d1() != -1;
    }

    public final int f1() {
        if (this.q.j.p()) {
            return -1;
        }
        zh6 zh6Var = this.q;
        la9 la9Var = zh6Var.j;
        int iC1 = c1(zh6Var);
        zh6 zh6Var2 = this.q;
        int i = zh6Var2.h;
        if (i == 1) {
            i = 0;
        }
        return la9Var.k(iC1, i, zh6Var2.i);
    }

    @Override // defpackage.x95
    public final void g(float f) {
        if (h1(13)) {
            Z0(new ra5(this, f, (byte) 0));
            cg6 cg6Var = this.q.g;
            if (cg6Var.a != f) {
                cg6 cg6Var2 = new cg6(f, cg6Var.b);
                this.q = this.q.e(cg6Var2);
                la5 la5Var = new la5(cg6Var2, (byte) 1);
                mu2 mu2Var = this.i;
                mu2Var.d(12, la5Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final wc5 g0() {
        return this.q.m;
    }

    public final int g1() {
        zy7 zy7Var = this.n;
        zy7Var.getClass();
        return zy7Var.a.f();
    }

    @Override // defpackage.x95
    public final long getDuration() {
        return this.q.c.d;
    }

    @Override // defpackage.x95
    public final boolean h() {
        return this.q.y;
    }

    @Override // defpackage.x95
    public final boolean h0() {
        return this.q.x;
    }

    public final boolean h1(int i) {
        if (this.z.a(i)) {
            return true;
        }
        wl1.z("Controller isn't allowed to call command= ", i, "MCImplBase");
        return false;
    }

    @Override // defpackage.x95
    public final int i() {
        return this.q.A;
    }

    @Override // defpackage.x95
    public final lq1 i0() {
        return this.q.r;
    }

    @Override // defpackage.x95
    public final void j() {
        if (!h1(1)) {
            r55.p0("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            Z0(new ga5(this, (byte) 12));
            z1(true);
        }
    }

    @Override // defpackage.x95
    public final void j0(ty tyVar, boolean z) {
        if (h1(35)) {
            Z0(new xa5(this, tyVar, z));
            if (this.q.q.equals(tyVar)) {
                return;
            }
            this.q = this.q.a(tyVar);
            tk2 tk2Var = new tk2(tyVar, (byte) 1);
            mu2 mu2Var = this.i;
            mu2Var.d(20, tk2Var);
            mu2Var.b();
        }
    }

    @Override // defpackage.x95
    public final int k() {
        return this.q.h;
    }

    @Override // defpackage.x95
    public final void k0(wc5 wc5Var) {
        if (h1(19)) {
            Z0(new tc((Object) this, (Object) wc5Var, (byte) 14));
            if (this.q.m.equals(wc5Var)) {
                return;
            }
            this.q = this.q.g(wc5Var);
            nk2 nk2Var = new nk2(wc5Var, (byte) 1);
            mu2 mu2Var = this.i;
            mu2Var.d(15, nk2Var);
            mu2Var.b();
        }
    }

    @Override // defpackage.x95
    public final int l() {
        return this.q.t;
    }

    @Override // defpackage.x95
    public final int l0() {
        return this.q.c.a.h;
    }

    @Override // defpackage.x95
    public final boolean m() {
        return this.q.c.b;
    }

    @Override // defpackage.x95
    public final int m0() {
        return c1(this.q);
    }

    public final void m1(int i, int i2, int i3) {
        int i4;
        int i5;
        la9 la9Var = this.q.j;
        int iO = la9Var.o();
        int iMin = Math.min(i2, iO);
        int i6 = iMin - i;
        int iMin2 = Math.min(i3, iO - i6);
        if (i >= iO || i == iMin || i == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < iO; i7++) {
            arrayList.add(la9Var.m(i7, new ka9(), 0L));
        }
        ao9.K(arrayList, i, iMin, iMin2);
        q1(la9Var, arrayList, arrayList2);
        ja9 ja9VarX0 = X0(arrayList, arrayList2);
        if (ja9VarX0.p()) {
            return;
        }
        int iC1 = c1(this.q);
        if (iC1 >= i && iC1 < iMin) {
            i5 = (iC1 - i) + iMin2;
        } else if (iMin <= iC1 && iMin2 > iC1) {
            i5 = iC1 - i6;
        } else {
            if (iMin <= iC1 || iMin2 > iC1) {
                i4 = iC1;
                ka9 ka9Var = new ka9();
                int i8 = this.q.c.a.e - la9Var.m(iC1, ka9Var, 0L).l;
                ja9VarX0.m(i4, ka9Var, 0L);
                B1(k1(this.q, ja9VarX0, i4, ka9Var.l + i8, K0(), Y(), 5), 0, null, null, null);
            }
            i5 = iC1 + i6;
        }
        i4 = i5;
        ka9 ka9Var2 = new ka9();
        int i82 = this.q.c.a.e - la9Var.m(iC1, ka9Var2, 0L).l;
        ja9VarX0.m(i4, ka9Var2, 0L);
        B1(k1(this.q, ja9VarX0, i4, ka9Var2.l + i82, K0(), Y(), 5), 0, null, null, null);
    }

    @Override // defpackage.x95
    public final long n() {
        return this.q.c.h;
    }

    @Override // defpackage.x95
    public final void n0(int i) {
        if (h1(15)) {
            Z0(new ka5(this, i, (byte) 6));
            zh6 zh6Var = this.q;
            if (zh6Var.h != i) {
                this.q = zh6Var.i(i);
                fu1 fu1Var = new fu1(i, (byte) 3);
                mu2 mu2Var = this.i;
                mu2Var.d(8, fu1Var);
                mu2Var.b();
            }
        }
    }

    public final void n1(zh6 zh6Var, final zh6 zh6Var2, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        final byte b = 0;
        mu2 mu2Var = this.i;
        if (num != null) {
            mu2Var.d(0, new bl4() { // from class: oa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b2 = b;
                    Integer num5 = num;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b2) {
                        case 0:
                            lh6Var.H(zh6Var3.j, num5.intValue());
                            break;
                        case 1:
                            lh6Var.D(num5.intValue(), zh6Var3.d, zh6Var3.e);
                            break;
                        default:
                            lh6Var.n(num5.intValue(), zh6Var3.v);
                            break;
                    }
                }
            });
        }
        final byte b2 = 1;
        if (num3 != null) {
            mu2Var.d(11, new bl4() { // from class: oa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b22 = b2;
                    Integer num5 = num3;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b22) {
                        case 0:
                            lh6Var.H(zh6Var3.j, num5.intValue());
                            break;
                        case 1:
                            lh6Var.D(num5.intValue(), zh6Var3.d, zh6Var3.e);
                            break;
                        default:
                            lh6Var.n(num5.intValue(), zh6Var3.v);
                            break;
                    }
                }
            });
        }
        fc5 fc5VarS = zh6Var2.s();
        final byte b3 = 15;
        if (num4 != null) {
            mu2Var.d(1, new tc(fc5VarS, num4, b3));
        }
        vf6 vf6Var = zh6Var.a;
        vf6 vf6Var2 = zh6Var2.a;
        final byte b4 = 2;
        final byte b5 = 10;
        if (vf6Var != vf6Var2 && (vf6Var == null || !vf6Var.a(vf6Var2))) {
            mu2Var.d(10, new eu1(vf6Var2, (byte) 1));
            if (vf6Var2 != null) {
                mu2Var.d(10, new eu1(vf6Var2, (byte) 2));
            }
        }
        final byte b6 = 18;
        if (!zh6Var.F.equals(zh6Var2.F)) {
            mu2Var.d(2, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b7 = b6;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b7) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b7 = 19;
        if (!zh6Var.B.equals(zh6Var2.B)) {
            mu2Var.d(14, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b7;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b8 = 20;
        final byte b9 = 3;
        if (zh6Var.y != zh6Var2.y) {
            mu2Var.d(3, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b8;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b10 = 21;
        final byte b11 = 4;
        if (zh6Var.A != zh6Var2.A) {
            mu2Var.d(4, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b10;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b12 = 5;
        if (num2 != null) {
            mu2Var.d(5, new bl4() { // from class: oa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b22 = b4;
                    Integer num5 = num2;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b22) {
                        case 0:
                            lh6Var.H(zh6Var3.j, num5.intValue());
                            break;
                        case 1:
                            lh6Var.D(num5.intValue(), zh6Var3.d, zh6Var3.e);
                            break;
                        default:
                            lh6Var.n(num5.intValue(), zh6Var3.v);
                            break;
                    }
                }
            });
        }
        final byte b13 = 6;
        if (zh6Var.z != zh6Var2.z) {
            mu2Var.d(6, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b14 = 7;
        if (zh6Var.x != zh6Var2.x) {
            mu2Var.d(7, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b2;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b15 = 12;
        if (!zh6Var.g.equals(zh6Var2.g)) {
            mu2Var.d(12, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b4;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b16 = 8;
        if (zh6Var.h != zh6Var2.h) {
            mu2Var.d(8, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b9;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b17 = 9;
        if (zh6Var.i != zh6Var2.i) {
            mu2Var.d(9, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b11;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.m.equals(zh6Var2.m)) {
            mu2Var.d(15, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b12;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (zh6Var.n != zh6Var2.n) {
            mu2Var.d(22, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b13;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.q.equals(zh6Var2.q)) {
            mu2Var.d(20, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b14;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (zh6Var.p != zh6Var2.p) {
            mu2Var.d(21, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b16;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.r.a.equals(zh6Var2.r.a)) {
            mu2Var.d(27, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b17;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
            mu2Var.d(27, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b5;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.s.equals(zh6Var2.s)) {
            final byte b18 = 11;
            mu2Var.d(29, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b18;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (zh6Var.t != zh6Var2.t || zh6Var.u != zh6Var2.u) {
            mu2Var.d(30, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b15;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.l.equals(zh6Var2.l)) {
            final byte b19 = 13;
            mu2Var.d(25, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b19;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b20 = 16;
        if (zh6Var.C != zh6Var2.C) {
            final byte b21 = 14;
            mu2Var.d(16, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b21;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        final byte b22 = 17;
        if (zh6Var.D != zh6Var2.D) {
            mu2Var.d(17, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b3;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (zh6Var.E != zh6Var2.E) {
            mu2Var.d(18, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b20;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        if (!zh6Var.G.equals(zh6Var2.G)) {
            mu2Var.d(19, new bl4() { // from class: pa5
                @Override // defpackage.bl4
                public final void b(Object obj) {
                    byte b72 = b22;
                    zh6 zh6Var3 = zh6Var2;
                    lh6 lh6Var = (lh6) obj;
                    switch (b72) {
                        case 0:
                            lh6Var.f(zh6Var3.z);
                            break;
                        case 1:
                            lh6Var.U(zh6Var3.x);
                            break;
                        case 2:
                            lh6Var.N(zh6Var3.g);
                            break;
                        case 3:
                            lh6Var.e(zh6Var3.h);
                            break;
                        case 4:
                            lh6Var.u(zh6Var3.i);
                            break;
                        case 5:
                            lh6Var.F(zh6Var3.m);
                            break;
                        case 6:
                            lh6Var.o(zh6Var3.n);
                            break;
                        case 7:
                            lh6Var.i(zh6Var3.q);
                            break;
                        case 8:
                            lh6Var.r(zh6Var3.p);
                            break;
                        case 9:
                            lh6Var.K(zh6Var3.r.a);
                            break;
                        case DictionaryEntry.BASE_FORM /* 10 */:
                            lh6Var.w(zh6Var3.r);
                            break;
                        case DictionaryEntry.READING /* 11 */:
                            lh6Var.P(zh6Var3.s);
                            break;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            lh6Var.B(zh6Var3.t, zh6Var3.u);
                            break;
                        case 13:
                            lh6Var.a(zh6Var3.l);
                            break;
                        case 14:
                            lh6Var.C(zh6Var3.C);
                            break;
                        case 15:
                            lh6Var.G(zh6Var3.D);
                            break;
                        case 16:
                            lh6Var.Q(zh6Var3.E);
                            break;
                        case 17:
                            lh6Var.j(zh6Var3.G);
                            break;
                        case 18:
                            lh6Var.y(zh6Var3.F);
                            break;
                        case 19:
                            lh6Var.E(zh6Var3.B);
                            break;
                        case 20:
                            lh6Var.l(zh6Var3.y);
                            break;
                        default:
                            lh6Var.s(zh6Var3.A);
                            break;
                    }
                }
            });
        }
        mu2Var.b();
    }

    @Override // defpackage.x95
    public final long o() {
        return this.q.c.g;
    }

    @Override // defpackage.x95
    public final void o0(boolean z) {
        if (h1(26)) {
            Z0(new ua5(this, z, (byte) 2));
            zh6 zh6Var = this.q;
            if (zh6Var.u != z) {
                this.q = zh6Var.c(zh6Var.t, z);
                ua5 ua5Var = new ua5(this, z, (byte) 3);
                mu2 mu2Var = this.i;
                mu2Var.d(30, ua5Var);
                mu2Var.b();
            }
        }
    }

    public final void o1(zh6 zh6Var, xh6 xh6Var) {
        zh6 zh6Var2;
        xh6 xh6Var2;
        if (Q0()) {
            boolean z = g1() < 6;
            zh6 zh6Var3 = this.H;
            if (zh6Var3 != null) {
                jh6 jh6Var = this.z;
                zy7 zy7Var = this.n;
                zy7Var.getClass();
                this.H = kg5.e(zh6Var3, zh6Var, xh6Var, jh6Var, z, zy7Var);
                if (!this.k.isEmpty()) {
                    return;
                }
                zh6 zh6Var4 = this.H;
                xh6 xh6Var3 = xh6.c;
                this.H = null;
                zh6Var2 = zh6Var4;
                xh6Var2 = xh6Var3;
            } else {
                zh6Var2 = zh6Var;
                xh6Var2 = xh6Var;
            }
            zh6 zh6Var5 = this.q;
            jh6 jh6Var2 = this.z;
            zy7 zy7Var2 = this.n;
            zy7Var2.getClass();
            zh6 zh6VarE = kg5.e(zh6Var5, zh6Var2, xh6Var2, jh6Var2, z, zy7Var2);
            this.q = zh6VarE;
            mh6 mh6Var = zh6Var5.d;
            mh6 mh6Var2 = zh6Var5.e;
            Integer numValueOf = (mh6Var.equals(zh6Var2.d) && mh6Var2.equals(zh6Var2.e)) ? null : Integer.valueOf(zh6VarE.f);
            fc5 fc5VarS = zh6Var5.s();
            fc5 fc5VarS2 = zh6VarE.s();
            mh6 mh6Var3 = zh6VarE.e;
            boolean zEquals = Objects.equals(fc5VarS, fc5VarS2);
            Integer numValueOf2 = !zEquals ? Integer.valueOf(zh6VarE.b) : null;
            if (zEquals && numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) {
                if (mh6Var2.b != mh6Var3.b) {
                    numValueOf2 = Integer.valueOf(numValueOf.intValue() != 0 ? 2 : 1);
                } else if (zh6Var5.h != 0 && numValueOf.intValue() == 0 && zh6Var5.d.h == -1 && mh6Var3.h == -1) {
                    numValueOf2 = 0;
                }
            }
            Integer numValueOf3 = !zh6Var5.j.equals(zh6VarE.j) ? Integer.valueOf(zh6VarE.k) : null;
            int i = zh6Var5.w;
            int i2 = zh6VarE.w;
            n1(zh6Var5, zh6VarE, numValueOf3, (i == i2 && zh6Var5.v == zh6VarE.v) ? null : Integer.valueOf(i2), numValueOf, numValueOf2);
        }
    }

    @Override // defpackage.x95
    public final void p(int i, long j) {
        if (h1(10)) {
            w02.A(i >= 0);
            Z0(new iu1(i, j, this));
            v1(i, j);
        }
    }

    @Override // defpackage.x95
    public final void p0(lh6 lh6Var) {
        this.i.f(lh6Var);
    }

    public final void p1(int i, int i2) {
        d68 d68Var = this.C;
        if (d68Var.a == i && d68Var.b == i2) {
            return;
        }
        this.C = new d68(i, i2);
        this.i.g(24, new sk2(i, i2, (byte) 1));
    }

    @Override // defpackage.x95
    public final jh6 q() {
        return this.z;
    }

    @Override // defpackage.x95
    public final void q0(fc5 fc5Var) {
        if (h1(31)) {
            Z0(new ha5(this, fc5Var, (byte) 1));
            y1(Collections.singletonList(fc5Var), -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.x95
    public final void r(final fc5 fc5Var, final long j) {
        if (h1(31)) {
            Z0(new ab5() { // from class: ya5
                @Override // defpackage.ab5
                public final void d(ph3 ph3Var, int i) {
                    db5 db5Var = this.X;
                    ph3Var.m(db5Var.c, i, fc5Var.c(db5Var.g1(), true), j);
                }
            });
            y1(Collections.singletonList(fc5Var), -1, j, false);
        }
    }

    @Override // defpackage.x95
    public final void r0(int i, int i2) {
        if (h1(20)) {
            w02.A(i >= 0 && i2 >= 0);
            Z0(new qa5(this, i, i2, (byte) 1));
            m1(i, i + 1, i2);
        }
    }

    public final void r1(int i, int i2) {
        int iO = this.q.j.o();
        int iMin = Math.min(i2, iO);
        if (i >= iO || i == iMin || iO == 0) {
            return;
        }
        boolean z = c1(this.q) >= i && c1(this.q) < iMin;
        zh6 zh6VarJ1 = j1(this.q, i, iMin, false, K0(), Y());
        int i3 = this.q.c.a.b;
        B1(zh6VarJ1, 0, null, z ? 4 : null, i3 >= i && i3 < iMin ? 3 : null);
    }

    @Override // defpackage.x95
    public final boolean s() {
        return this.q.v;
    }

    @Override // defpackage.x95
    public final void s0(final int i, final int i2, final int i3) {
        if (h1(20)) {
            w02.A(i >= 0 && i <= i2 && i3 >= 0);
            Z0(new ab5() { // from class: va5
                @Override // defpackage.ab5
                public final void d(ph3 ph3Var, int i4) {
                    ph3Var.B0(this.X.c, i4, i, i2, i3);
                }
            });
            m1(i, i2, i3);
        }
    }

    public final void s1(int i, int i2, List list) {
        int iO = this.q.j.o();
        if (i > iO) {
            return;
        }
        if (this.q.j.p()) {
            y1(list, -1, -9223372036854775807L, false);
            return;
        }
        int iMin = Math.min(i2, iO);
        zh6 zh6VarJ1 = j1(i1(this.q, iMin, list, K0(), Y()), i, iMin, true, K0(), Y());
        int i3 = this.q.c.a.b;
        boolean z = i3 >= i && i3 < iMin;
        B1(zh6VarJ1, 0, null, z ? 4 : null, z ? 3 : null);
    }

    @Override // defpackage.x95
    public final void stop() {
        if (h1(3)) {
            Z0(new ga5(this, (byte) 11));
            zh6 zh6Var = this.q;
            sy7 sy7Var = this.q.c;
            mh6 mh6Var = sy7Var.a;
            boolean z = sy7Var.b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sy7 sy7Var2 = this.q.c;
            long j = sy7Var2.d;
            long j2 = sy7Var2.a.f;
            int iB = kg5.b(j2, j);
            sy7 sy7Var3 = this.q.c;
            zh6 zh6VarJ = zh6Var.j(new sy7(mh6Var, z, jElapsedRealtime, j, j2, iB, 0L, sy7Var3.h, sy7Var3.i, sy7Var3.a.f));
            this.q = zh6VarJ;
            if (zh6VarJ.A != 1) {
                this.q = zh6VarJ.f(1, zh6VarJ.a);
                w65 w65Var = new w65((byte) 3);
                mu2 mu2Var = this.i;
                mu2Var.d(4, w65Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final void t() {
        if (h1(20)) {
            Z0(new ga5(this, (byte) 8));
            r1(0, Integer.MAX_VALUE);
        }
    }

    @Override // defpackage.x95
    public final int t0() {
        return this.q.z;
    }

    @Override // defpackage.x95
    public final void u(boolean z) {
        if (h1(14)) {
            Z0(new ua5(this, z, (byte) 1));
            zh6 zh6Var = this.q;
            if (zh6Var.i != z) {
                this.q = zh6Var.k(z);
                pk2 pk2Var = new pk2((byte) 3, z);
                mu2 mu2Var = this.i;
                mu2Var.d(9, pk2Var);
                mu2Var.b();
            }
        }
    }

    @Override // defpackage.x95
    public final void u0(List list) {
        if (h1(20)) {
            Z0(new ja5(this, list, (byte) 0));
            U0(this.q.j.o(), list);
        }
    }

    @Override // defpackage.x95
    public final int v() {
        return this.q.c.f;
    }

    @Override // defpackage.x95
    public final la9 v0() {
        return this.q.j;
    }

    public final void v1(int i, long j) {
        int i2;
        int i3;
        zh6 zh6VarL1;
        la9 la9Var = this.q.j;
        if ((la9Var.p() || i < la9Var.o()) && !m()) {
            zh6 zh6Var = this.q;
            zh6 zh6VarF = zh6Var.f(zh6Var.A == 1 ? 1 : 2, zh6Var.a);
            as3 as3VarE1 = e1(la9Var, i, j);
            if (as3VarE1 == null) {
                long j2 = 0;
                long j3 = j != -9223372036854775807L ? j : 0L;
                if (j != -9223372036854775807L) {
                    j2 = j;
                }
                i2 = 1;
                i3 = 2;
                mh6 mh6Var = new mh6(null, i, null, null, i, j3, j2, -1, -1);
                zh6 zh6Var2 = this.q;
                la9 la9Var2 = zh6Var2.j;
                boolean z = this.q.c.b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                sy7 sy7Var = this.q.c;
                zh6VarL1 = l1(zh6Var2, la9Var2, mh6Var, new sy7(mh6Var, z, jElapsedRealtime, sy7Var.d, j == -9223372036854775807L ? 0L : j, 0, 0L, sy7Var.h, sy7Var.i, j == -9223372036854775807L ? 0L : j), 1);
            } else {
                i2 = 1;
                i3 = 2;
                sy7 sy7Var2 = zh6VarF.c;
                mh6 mh6Var2 = sy7Var2.a;
                mh6 mh6Var3 = sy7Var2.a;
                int i4 = mh6Var2.e;
                int i5 = as3VarE1.X;
                ia9 ia9Var = new ia9();
                la9Var.f(i4, ia9Var, false);
                ia9 ia9Var2 = new ia9();
                la9Var.f(i5, ia9Var2, false);
                boolean z2 = i4 != i5;
                long j4 = as3VarE1.Y;
                long jL = ao9.L(K0()) - ia9Var.e;
                if (z2 || j4 != jL) {
                    w02.L(mh6Var3.h == -1);
                    mh6 mh6Var4 = new mh6(null, ia9Var.c, mh6Var3.c, null, i4, ao9.Z(ia9Var.e + jL), ao9.Z(ia9Var.e + jL), -1, -1);
                    la9Var.f(i5, ia9Var2, false);
                    ka9 ka9Var = new ka9();
                    la9Var.n(ia9Var2.c, ka9Var);
                    long jZ = ao9.Z(ia9Var2.e + j4);
                    mh6 mh6Var5 = new mh6(null, ia9Var2.c, ka9Var.b, null, i5, jZ, jZ, -1, -1);
                    zh6 zh6VarH = zh6VarF.h(1, mh6Var4, mh6Var5);
                    if (z2 || j4 < jL) {
                        zh6VarF = zh6VarH.j(new sy7(mh6Var5, false, SystemClock.elapsedRealtime(), ao9.Z(ka9Var.k), jZ, kg5.b(jZ, ao9.Z(ka9Var.k)), 0L, -9223372036854775807L, -9223372036854775807L, jZ));
                    } else {
                        long jMax = Math.max(0L, ao9.L(zh6VarH.c.g) - (j4 - jL));
                        long jZ2 = ao9.Z(ia9Var2.e + j4 + jMax);
                        zh6VarF = zh6VarH.j(new sy7(mh6Var5, false, SystemClock.elapsedRealtime(), ao9.Z(ka9Var.k), jZ2, kg5.b(jZ2, ao9.Z(ka9Var.k)), ao9.Z(jMax), -9223372036854775807L, -9223372036854775807L, jZ2));
                    }
                }
                zh6VarL1 = zh6VarF;
            }
            sy7 sy7Var3 = zh6VarL1.c;
            int i6 = (this.q.j.p() || sy7Var3.a.b == this.q.c.a.b) ? 0 : i2;
            if (i6 == 0 && sy7Var3.a.f == this.q.c.a.f) {
                return;
            }
            B1(zh6VarL1, null, null, Integer.valueOf(i2), i6 != 0 ? Integer.valueOf(i3) : null);
        }
    }

    @Override // defpackage.x95
    public final long w() {
        return this.q.E;
    }

    @Override // defpackage.x95
    public final boolean w0() {
        return this.q.u;
    }

    public final void w1(long j) {
        long jK0 = K0() + j;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jK0 = Math.min(jK0, duration);
        }
        v1(c1(this.q), Math.max(jK0, 0L));
    }

    @Override // defpackage.x95
    public final void x(lh6 lh6Var) {
        this.i.a(lh6Var);
    }

    @Override // defpackage.x95
    public final void x0(int i, fc5 fc5Var) {
        if (h1(20)) {
            w02.A(i >= 0);
            Z0(new vk2((Object) this, i, (Object) fc5Var, (byte) 2));
            s1(i, i + 1, fm3.n(fc5Var));
        }
    }

    public final void x1(int i, tk4 tk4Var) {
        tk4Var.a(new sm0(this, tk4Var, i), z22.X);
    }

    @Override // defpackage.x95
    public final long y() {
        return this.q.c.i;
    }

    @Override // defpackage.x95
    public final void y0() {
        if (h1(24)) {
            Z0(new ga5(this, (byte) 13));
            zh6 zh6Var = this.q;
            if (zh6Var.n != 0.0f) {
                this.q = zh6Var.p(0.0f);
                w65 w65Var = new w65((byte) 4);
                mu2 mu2Var = this.i;
                mu2Var.d(22, w65Var);
                mu2Var.b();
            }
        }
    }

    public final void y1(List list, int i, long j, boolean z) {
        int iA;
        boolean z2;
        long j2;
        mh6 mh6Var;
        sy7 sy7Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < list.size()) {
            fc5 fc5Var = (fc5) list.get(i2);
            qm3 qm3Var = lc4.a;
            ka9 ka9Var = new ka9();
            int i3 = i2;
            ka9Var.b(0, fc5Var, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i3, i3, 0L);
            arrayList.add(ka9Var);
            ia9 ia9Var = new ia9();
            ia9Var.i(null, null, i3, -9223372036854775807L, 0L, ga.f, true);
            arrayList2.add(ia9Var);
            i2 = i3 + 1;
        }
        ja9 ja9VarX0 = X0(arrayList, arrayList2);
        fm3 fm3Var = ja9VarX0.e;
        if (!ja9VarX0.p() && i >= fm3Var.size()) {
            throw new ri3();
        }
        if (z) {
            iA = ja9VarX0.p() ? 0 : ja9VarX0.a(this.q.i);
            z2 = false;
            j2 = -9223372036854775807L;
        } else if (i == -1) {
            mh6 mh6Var2 = this.q.c.a;
            int i4 = mh6Var2.b;
            long j3 = mh6Var2.f;
            if (ja9VarX0.p() || i4 < fm3Var.size()) {
                z2 = false;
                j2 = j3;
                iA = i4;
            } else {
                iA = ja9VarX0.a(this.q.i);
                j2 = -9223372036854775807L;
                z2 = true;
            }
        } else {
            iA = i;
            z2 = false;
            j2 = j;
        }
        as3 as3VarE1 = e1(ja9VarX0, iA, j2);
        if (as3VarE1 == null) {
            mh6Var = new mh6(null, iA, null, null, iA, j2 == -9223372036854775807L ? 0L : j2, j2 == -9223372036854775807L ? 0L : j2, -1, -1);
            sy7Var = new sy7(mh6Var, false, SystemClock.elapsedRealtime(), -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2, 0, 0L, -9223372036854775807L, -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2);
        } else {
            long j4 = as3VarE1.Y;
            mh6Var = new mh6(null, iA, (fc5) list.get(iA), null, as3VarE1.X, ao9.Z(j4), ao9.Z(j4), -1, -1);
            sy7Var = new sy7(mh6Var, false, SystemClock.elapsedRealtime(), -9223372036854775807L, ao9.Z(j4), 0, 0L, -9223372036854775807L, -9223372036854775807L, ao9.Z(j4));
        }
        zh6 zh6VarL1 = l1(this.q, ja9VarX0, mh6Var, sy7Var, 4);
        int i5 = zh6VarL1.A;
        if (iA != -1 && i5 != 1) {
            i5 = (ja9VarX0.p() || z2) ? 4 : 2;
        }
        zh6 zh6VarF = zh6VarL1.f(i5, this.q.a);
        B1(zh6VarF, 0, null, !this.q.j.p() ? 4 : null, (this.q.j.p() && zh6VarF.j.p()) ? null : 3);
    }

    @Override // defpackage.x95
    public final int z() {
        return this.q.c.a.e;
    }

    @Override // defpackage.x95
    public final void z0(fc5 fc5Var) {
        if (h1(31)) {
            Z0(new ha5(this, fc5Var, (byte) 0));
            y1(Collections.singletonList(fc5Var), -1, -9223372036854775807L, true);
        }
    }

    public final void z1(boolean z) {
        zh6 zh6Var = this.q;
        int i = zh6Var.z;
        int i2 = i == 1 ? 0 : i;
        if (zh6Var.v == z && i == i2) {
            return;
        }
        this.F = kg5.c(zh6Var, this.F, this.G, this.a.f);
        this.G = SystemClock.elapsedRealtime();
        B1(this.q.d(1, i2, z), null, 1, null, null);
    }
}
