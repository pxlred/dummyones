package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.SparseArray;
import android.widget.EdgeEffect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kc2 implements zw {
    public final int a;
    public long b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public kc2(ce9 ce9Var, int i, yf1 yf1Var, td9 td9Var, zh0 zh0Var, cr9 cr9Var, w30 w30Var, qi0 qi0Var, LogSessionId logSessionId) {
        this.k = ce9Var;
        this.a = i;
        this.c = (vc2) ((wc2) yf1Var.b.get(i)).a.get(0);
        this.d = yf1Var;
        this.e = td9Var;
        this.f = zh0Var;
        this.g = cr9Var;
        this.h = w30Var;
        this.i = qi0Var;
        this.j = logSessionId;
    }

    public static boolean m(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean n(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? eh.f(edgeEffect) : 0.0f) == 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(jx2 jx2Var) throws gm2 {
        jx2 jx2Var2;
        boolean z;
        w30 w30Var = (w30) this.h;
        yf1 yf1Var = (yf1) this.d;
        String str = jx2Var.o;
        int iF = jl8.f(str);
        ce9 ce9Var = (ce9) this.k;
        eq eqVar = ce9Var.d;
        aj0 aj0Var = ce9Var.m;
        w02.L(((fn7) ((SparseArray) aj0Var.Y).get(iF)) == null);
        SparseArray sparseArray = ((ae9) ((ArrayList) aj0Var.X).get(this.a)).a;
        String str2 = ao9.a;
        w02.L(sparseArray.indexOfKey(iF) >= 0);
        jx2 jx2Var3 = (jx2) sparseArray.get(iF);
        if (tj5.g(str)) {
            aj0Var.i1(1, new h00(jx2Var3, jx2Var, (td9) this.e, (vc2) this.c, yf1Var.d.a, (zh0) this.f, eqVar, ce9Var.o, w30Var, (LogSessionId) this.j));
            return;
        }
        if (tj5.j(str)) {
            boolean z2 = ((td9) this.e).d == 1;
            v81 v81Var = jx2Var3.E;
            if (v81Var == null || !v81Var.f()) {
                v81Var = v81.h;
            }
            if (z2 && v81.h(v81Var)) {
                v81Var = v81.h;
            }
            ix2 ix2VarA = jx2Var3.a();
            ix2VarA.D = v81Var;
            jx2Var2 = new jx2(ix2VarA);
        } else {
            if (!tj5.h(str)) {
                throw gm2.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            ix2 ix2VarA2 = jx2Var.a();
            v81 v81Var2 = jx2Var.E;
            if (v81Var2 == null || !v81Var2.f()) {
                v81Var2 = v81.h;
            }
            ix2VarA2.D = v81Var2;
            jx2Var2 = new jx2(ix2VarA2);
        }
        Context context = ce9Var.a;
        td9 td9Var = (td9) this.e;
        n69 n69Var = yf1Var.c;
        fm3 fm3Var = yf1Var.d.b;
        cr9 cr9Var = (cr9) this.g;
        xr5 xr5Var = ce9Var.o;
        dp5 dp5Var = new dp5(this, (byte) 10);
        qi0 qi0Var = (qi0) this.i;
        long j = ce9Var.h;
        ArrayList arrayList = (ArrayList) aj0Var.X;
        if (arrayList.size() < 2) {
            z = false;
        } else {
            int i = 0;
            int i2 = 0;
            while (i < arrayList.size()) {
                int i3 = i;
                if (((ae9) arrayList.get(i)).a.indexOfKey(2) >= 0) {
                    i2++;
                }
                i = i3 + 1;
            }
            if (i2 > 1) {
                z = true;
            }
        }
        aj0Var.i1(2, new bt9(context, jx2Var2, td9Var, n69Var, fm3Var, cr9Var, eqVar, xr5Var, dp5Var, w30Var, qi0Var, j, z, ce9Var.u, ce9Var.v, (LogSessionId) this.j));
    }

    @Override // defpackage.zw
    public void b(gm2 gm2Var) {
        ((ce9) this.k).c(gm2Var);
    }

    @Override // defpackage.zw
    public void c(int i) {
        if (i <= 0) {
            b(gm2.a(new IllegalStateException("AssetLoader instances must provide at least 1 track."), 1001));
            return;
        }
        synchronized (((ce9) this.k).l) {
            aj0 aj0Var = ((ce9) this.k).m;
            ((ae9) ((ArrayList) aj0Var.X).get(this.a)).b = i;
        }
    }

    @Override // defpackage.zw
    public en7 d(jx2 jx2Var) {
        synchronized (((ce9) this.k).l) {
            try {
                if (!((ce9) this.k).m.A0()) {
                    return null;
                }
                final int iF = jl8.f(jx2Var.o);
                SparseArray sparseArray = (SparseArray) ((ce9) this.k).m.Z;
                w02.L(sparseArray.indexOfKey(iF) >= 0);
                if (((Boolean) sparseArray.get(iF)).booleanValue()) {
                    aj0 aj0Var = ((ce9) this.k).m;
                    ArrayList arrayList = (ArrayList) aj0Var.X;
                    w02.K("Primary track can only be queried after all tracks are added.", aj0Var.A0());
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            i = -1;
                            break;
                        }
                        if (((ae9) arrayList.get(i)).a.indexOfKey(iF) >= 0) {
                            break;
                        }
                        i++;
                    }
                    if (i == this.a) {
                        a(jx2Var);
                    }
                } else {
                    f(iF);
                }
                fn7 fn7Var = (fn7) ((SparseArray) ((ce9) this.k).m.Y).get(iF);
                if (fn7Var == null) {
                    return null;
                }
                final z53 z53VarI = fn7Var.i((vc2) this.c, jx2Var, this.a);
                zz5 zz5Var = new zz5() { // from class: be9
                    @Override // defpackage.zz5
                    public final void b(vc2 vc2Var, long j, jx2 jx2Var2, boolean z) {
                        kc2 kc2Var = this.a;
                        int i2 = iF;
                        z53 z53Var = z53VarI;
                        ce9 ce9Var = (ce9) kc2Var.k;
                        if (ce9Var.c) {
                            synchronized (ce9Var.l) {
                                try {
                                    boolean z2 = true;
                                    if (((ae9) ((ArrayList) ((ce9) kc2Var.k).m.X).get(kc2Var.a)).a.size() <= 1 || i2 != 2) {
                                        ((wc2) ((yf1) kc2Var.d).b.get(kc2Var.a)).getClass();
                                        w02.K("MediaItem duration required for sequence looping could not be extracted.", j != -9223372036854775807L);
                                        kc2Var.b += j;
                                        synchronized (((ce9) kc2Var.k).q) {
                                            if (z) {
                                                try {
                                                    ((ce9) kc2Var.k).z--;
                                                } finally {
                                                }
                                            }
                                            ce9 ce9Var2 = (ce9) kc2Var.k;
                                            if (ce9Var2.z != 0) {
                                                z2 = false;
                                            }
                                            long j2 = kc2Var.b;
                                            long j3 = ce9Var2.y;
                                            if (j2 > j3 || z2) {
                                                ce9Var2.y = Math.max(j2, j3);
                                                for (int i3 = 0; i3 < ((ce9) kc2Var.k).k.size(); i3++) {
                                                    ((jx7) ((ce9) kc2Var.k).k.get(i3)).getClass();
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        z53Var.b(vc2Var, j, jx2Var2, z);
                    }
                };
                HashMap map = ((jx7) ((ce9) this.k).k.get(this.a)).h;
                w02.A(iF == 1 || iF == 2);
                w02.A(map.get(Integer.valueOf(iF)) == null);
                map.put(Integer.valueOf(iF), zz5Var);
                SparseArray sparseArray2 = (SparseArray) ((ce9) this.k).m.h0;
                sparseArray2.put(iF, Integer.valueOf(sparseArray2.indexOfKey(iF) >= 0 ? ((Integer) sparseArray2.get(iF)).intValue() + 1 : 1));
                aj0 aj0Var2 = ((ce9) this.k).m;
                ArrayList arrayList2 = (ArrayList) aj0Var2.X;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ae9) arrayList2.get(i3)).a.indexOfKey(iF) >= 0) {
                        i2++;
                    }
                }
                if (((Integer) ((SparseArray) aj0Var2.h0).get(iF)).intValue() == i2) {
                    ((ce9) this.k).d();
                    ((ce9) this.k).j.c(2, fn7Var).b();
                }
                return z53VarI;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public EdgeEffect e(q26 q26Var) {
        Context context = (Context) this.c;
        EdgeEffect edgeEffectA = Build.VERSION.SDK_INT >= 31 ? eh.a(context) : new l53(context);
        edgeEffectA.setColor(this.a);
        if (!us3.a(this.b, 0L)) {
            long j = this.b;
            if (q26Var == q26.X) {
                edgeEffectA.setSize((int) (j >> 32), (int) (j & 4294967295L));
                return edgeEffectA;
            }
            edgeEffectA.setSize((int) (4294967295L & j), (int) (j >> 32));
        }
        return edgeEffectA;
    }

    public void f(int i) {
        ce9 ce9Var = (ce9) this.k;
        aj0 aj0Var = ce9Var.m;
        w02.L(((fn7) ((SparseArray) aj0Var.Y).get(i)) == null);
        fm3 fm3Var = ((yf1) this.d).b;
        int i2 = this.a;
        w02.z("Gaps can not be transmuxed.", !((wc2) fm3Var.get(i2)).a());
        SparseArray sparseArray = ((ae9) ((ArrayList) aj0Var.X).get(i2)).a;
        String str = ao9.a;
        w02.L(sparseArray.indexOfKey(i) >= 0);
        aj0Var.i1(i, new ne2((jx2) sparseArray.get(i), (td9) this.e, ce9Var.o, (w30) this.h, ce9Var.h));
    }

    @Override // defpackage.zw
    public boolean h(int i, jx2 jx2Var) {
        boolean zO;
        int iF = jl8.f(jx2Var.o);
        synchronized (((ce9) this.k).l) {
            try {
                aj0 aj0Var = ((ce9) this.k).m;
                int i2 = this.a;
                aj0Var.getClass();
                int iF2 = jl8.f(jx2Var.o);
                SparseArray sparseArray = ((ae9) ((ArrayList) aj0Var.X).get(i2)).a;
                w02.L(!(sparseArray.indexOfKey(iF2) >= 0));
                sparseArray.put(iF2, jx2Var);
                if (((ce9) this.k).m.A0()) {
                    ArrayList arrayList = (ArrayList) ((ce9) this.k).m.X;
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        SparseArray sparseArray2 = ((ae9) arrayList.get(i5)).a;
                        if (sparseArray2.indexOfKey(1) >= 0) {
                            i3 = 1;
                        }
                        if (sparseArray2.indexOfKey(2) >= 0) {
                            i4 = 1;
                        }
                    }
                    int i6 = i3 + i4;
                    xr5 xr5Var = ((ce9) this.k).o;
                    if (xr5Var.m != 2) {
                        w02.K("The track count cannot be changed after adding track formats.", xr5Var.d.size() == 0);
                        xr5Var.s = i6;
                    }
                    ((AtomicInteger) ((w30) this.h).e).set(i6);
                }
                zO = o(i, jx2Var);
                if (!zO && jl8.f(jx2Var.o) == 2) {
                    xr5 xr5Var2 = ((ce9) this.k).o;
                    float fH = jl8.h(jx2Var, ((vc2) this.c).f.b);
                    if (fH == 90.0f || fH == 180.0f || fH == 270.0f) {
                        int iRound = 360 - Math.round(fH);
                        w02.K("The additional rotation cannot be changed after adding track formats.", xr5Var2.d.size() == 0 || xr5Var2.r == iRound);
                        xr5Var2.r = iRound;
                    }
                }
                SparseArray sparseArray3 = (SparseArray) ((ce9) this.k).m.Z;
                if (sparseArray3.indexOfKey(iF) >= 0) {
                    w02.L(zO == ((Boolean) sparseArray3.get(iF)).booleanValue());
                } else {
                    sparseArray3.put(iF, Boolean.valueOf(zO));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zO;
    }

    public EdgeEffect i() {
        EdgeEffect edgeEffect = (EdgeEffect) this.e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(q26.X);
        this.e = edgeEffectE;
        return edgeEffectE;
    }

    public EdgeEffect j() {
        EdgeEffect edgeEffect = (EdgeEffect) this.f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(q26.Y);
        this.f = edgeEffectE;
        return edgeEffectE;
    }

    public EdgeEffect k() {
        EdgeEffect edgeEffect = (EdgeEffect) this.g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(q26.Y);
        this.g = edgeEffectE;
        return edgeEffectE;
    }

    public EdgeEffect l() {
        EdgeEffect edgeEffect = (EdgeEffect) this.d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectE = e(q26.X);
        this.d = edgeEffectE;
        return edgeEffectE;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean o(int i, jx2 jx2Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        ce9 ce9Var = (ce9) this.k;
        boolean z4 = ce9Var.w;
        eq eqVar = ce9Var.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int iF = jl8.f(jx2Var.o);
        if (!z6) {
            return true;
        }
        int i2 = this.a;
        if (iF == 1) {
            yf1 yf1Var = (yf1) this.d;
            td9 td9Var = (td9) this.e;
            xr5 xr5Var = ce9Var.o;
            fm3 fm3Var = yf1Var.b;
            if (fm3Var.size() > 1 || ((wc2) fm3Var.get(i2)).a.h0 > 1) {
                return true;
            }
            fm3 fm3Var2 = yf1Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= fm3Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((wc2) fm3Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || eqVar.x()) {
                return true;
            }
            String str2 = td9Var.b;
            if (str2 != null && !str2.equals(jx2Var.o)) {
                return true;
            }
            if (td9Var.b == null && !xr5Var.c(jx2Var.o)) {
                return true;
            }
            vc2 vc2Var = (vc2) ((wc2) fm3Var.get(i2)).a.get(0);
            if (vc2Var.g != s57.D0 || !vc2Var.f.a.isEmpty() || !yf1Var.d.a.isEmpty()) {
                return true;
            }
        } else if (iF == 2) {
            yf1 yf1Var2 = (yf1) this.d;
            td9 td9Var2 = (td9) this.e;
            xr5 xr5Var2 = ce9Var.o;
            fm3 fm3Var3 = yf1Var2.b;
            if (fm3Var3.size() > 1 || ((wc2) fm3Var3.get(i2)).a.h0 > 1) {
                z = !yf1Var2.e;
            } else if (!eqVar.f() && td9Var2.d == 0 && (((str = td9Var2.c) == null || str.equals(jx2Var.o) || str.equals(o95.c(jx2Var))) && ((str != null || xr5Var2.c(jx2Var.o) || xr5Var2.c(o95.c(jx2Var))) && jx2Var.B == 1.0f))) {
                vc2 vc2Var2 = (vc2) ((wc2) fm3Var3.get(i2)).a.get(0);
                cm3 cm3Var = new cm3(4);
                cm3Var.d(vc2Var2.f.b);
                cm3Var.d(yf1Var2.d.b);
                jd7 jd7VarF = cm3Var.f();
                z = vc2Var2.g != s57.D0 || (!jd7VarF.isEmpty() && jl8.h(jx2Var, jd7VarF) == -1.0f);
            }
            if (!z) {
                fc5 fc5Var = ((vc2) this.c).a;
                if (!z4) {
                    wb5 wb5Var = fc5Var.e;
                    if (wb5Var.a > 0 && !wb5Var.g) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            if (z4 && z2) {
                z5 = false;
            }
            w02.M(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", jx2Var);
            return z2;
        }
        return false;
    }

    @Override // defpackage.zw
    public void g(long j) {
    }

    public kc2(int i, Context context) {
        this.c = context;
        this.a = i;
        this.b = 0L;
    }
}
