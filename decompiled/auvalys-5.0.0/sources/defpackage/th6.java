package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th6 {
    public final Context a;
    public final ck1 b;
    public final fa5 c;
    public final e86 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final b86 i;
    public final c86 j;
    public final e86 k;
    public final b86 l;
    public final e86 m;
    public final b86 n;
    public final e86 o;
    public final e86 p;
    public final a86 q;
    public final a86 r;
    public final e86 s;
    public final e86 t;
    public final rh6 u;

    public th6(td1 td1Var) {
        td1Var.getClass();
        this.a = td1Var.getApplicationContext();
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.b = r55.h(bi1.I(tr8VarA, q55.a.j0));
        zy7 zy7Var = new zy7(td1Var, new ComponentName(td1Var, (Class<?>) PlaybackService.class));
        Bundle bundle = Bundle.EMPTY;
        r24 r24Var = new r24((byte) 7);
        Looper looperT = ao9.t();
        fa5 fa5Var = new fa5(looperT);
        y95 y95Var = new y95(td1Var, zy7Var, bundle, r24Var, looperT, fa5Var, zy7Var.a.e() ? new yq3((Object) new ds1(new ev5(td1Var, (byte) 1)), (byte) 8) : null);
        byte b = 0;
        ao9.P(new Handler(looperT), new v95(fa5Var, y95Var, b));
        this.c = fa5Var;
        this.d = n62.N(null);
        this.e = n62.N(null);
        Boolean bool = Boolean.FALSE;
        this.f = n62.N(bool);
        this.g = n62.N(bool);
        this.h = n62.N(bool);
        this.i = new b86(1);
        this.j = new c86(0L);
        ge2 ge2Var = ge2.X;
        this.k = n62.N(ge2Var);
        this.l = new b86(0);
        this.m = n62.N(bool);
        this.n = new b86(0);
        this.o = n62.N(ge2Var);
        this.p = n62.N(null);
        this.q = new a86(1.0f);
        this.r = new a86(1.0f);
        this.s = n62.N(bool);
        this.t = n62.N(bool);
        fa5Var.a(new zm2((Object) this, (byte) 13), st3.t(td1Var));
        this.u = new rh6(this, b);
    }

    public static void h(th6 th6Var, ArrayList arrayList, int i, String str, Boolean bool) {
        th6Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        th6Var.k(new r27(arrayList, v62.B(i, 0, arrayList.size() - 1), 0L, str, bool, null, false, 196));
    }

    public static /* synthetic */ void j(th6 th6Var, List list, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        th6Var.i(list, i, (i2 & 4) == 0);
    }

    public static void r(th6 th6Var, String str, Bundle bundle, g94 g94Var, int i) {
        if ((i & 2) != 0) {
            bundle = Bundle.EMPTY;
            bundle.getClass();
        }
        Bundle bundle2 = bundle;
        if ((i & 4) != 0) {
            g94Var = null;
        }
        th6Var.getClass();
        th6Var.v(8000L, new kb((Object) str, (Object) bundle2, (Object) g94Var, (Object) th6Var, (byte) 24));
    }

    public static Bundle t(Object obj) {
        Bundle bundle = new Bundle();
        long andIncrement = yf6.w.getAndIncrement();
        ConcurrentHashMap concurrentHashMap = yf6.v;
        concurrentHashMap.put(Long.valueOf(andIncrement), obj);
        if (concurrentHashMap.size() > 64) {
            Set setKeySet = concurrentHashMap.keySet();
            setKeySet.getClass();
            Iterator it = i81.m1(i81.j1(setKeySet), concurrentHashMap.size() - 64).iterator();
            while (it.hasNext()) {
                concurrentHashMap.remove((Long) it.next());
            }
        }
        bundle.putLong("ticket", andIncrement);
        return bundle;
    }

    public final void a(List list) {
        if (list.isEmpty()) {
            return;
        }
        Bundle bundleT = t(list);
        bundleT.putBoolean("next", false);
        r(this, "auvalys.ENQUEUE", bundleT, null, 4);
    }

    public final y95 b() {
        return (y95) this.d.getValue();
    }

    public final fc5 c() {
        return (fc5) this.e.getValue();
    }

    public final List d() {
        return (List) this.k.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void f(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("from", i);
        bundle.putInt("to", i2);
        r(this, "auvalys.MOVE_PLAY_ORDER", bundle, null, 4);
    }

    public final void g() {
        v(4000L, new vg6((byte) 9));
    }

    public final void i(List list, int i, boolean z) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        if (z) {
            ps3 ps3VarQ = r55.Q(list);
            x57 x57Var = y57.X;
            i = v62.d0(ps3VarQ);
        }
        int i2 = i;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n72.b0((oc9) it.next()));
        }
        k(new r27(arrayList, i2, 0L, null, Boolean.valueOf(z), null, false, 236));
    }

    public final void k(r27 r27Var) {
        if (r27Var.a.isEmpty()) {
            return;
        }
        r(this, "auvalys.SET_QUEUE", t(r27Var), null, 4);
    }

    public final void l(oc9 oc9Var) {
        oc9Var.getClass();
        String str = oc9Var.a;
        Context context = this.a;
        context.getClass();
        boolean z = false;
        if (((Boolean) y76.D(context).e.T0(dg6.q)).booleanValue() && !zp8.N(str, "local:", false)) {
            z = true;
        }
        List listY = r55.Y(n72.b0(oc9Var));
        Boolean bool = Boolean.FALSE;
        if (!z) {
            str = null;
        }
        k(new r27(listY, 0, 0L, null, bool, str, false, 172));
    }

    public final long m() {
        y95 y95VarB = b();
        if (y95VarB != null) {
            return y95VarB.K0();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0137 A[LOOP:2: B:37:0x0135->B:38:0x0137, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v15, types: [ge2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(nh6 nh6Var) {
        long jLongValue;
        wc5 wc5Var;
        Bundle bundle;
        int iO0;
        int i;
        int iNextInt;
        this.e.setValue(nh6Var.a());
        this.f.setValue(Boolean.valueOf(nh6Var.h0()));
        this.i.i(nh6Var.i());
        this.h.setValue(Boolean.valueOf(nh6Var.s()));
        this.g.setValue(Boolean.valueOf(nh6Var.i() == 2));
        long duration = nh6Var.getDuration();
        Long lValueOf = Long.valueOf(duration);
        if (duration <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            fc5 fc5VarA = nh6Var.a();
            jLongValue = ((fc5VarA == null || (wc5Var = fc5VarA.d) == null || (bundle = wc5Var.J) == null) ? 0 : bundle.getInt("duration_sec")) * 1000;
        }
        this.j.i(jLongValue);
        this.l.i(nh6Var.m0());
        this.m.setValue(Boolean.valueOf(nh6Var.B0()));
        this.n.i(nh6Var.k());
        this.q.i(nh6Var.d().a);
        this.r.i(nh6Var.d().b);
        this.s.setValue(Boolean.valueOf(nh6Var.f0()));
        this.t.setValue(Boolean.valueOf(nh6Var.J()));
        CharSequence charSequence = nh6Var.g0().a;
        this.p.setValue(charSequence != null ? charSequence.toString() : null);
        la9 la9VarV0 = nh6Var.v0();
        la9VarV0.getClass();
        int size = d().size();
        int iO02 = nh6Var.O0();
        e86 e86Var = this.k;
        if (size == iO02) {
            Iterable iterableQ = r55.Q(d());
            if (!(iterableQ instanceof Collection) || !((Collection) iterableQ).isEmpty()) {
                Iterator it = iterableQ.iterator();
                do {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    } else {
                        iNextInt = os3Var.nextInt();
                    }
                } while (tt3.o0(((fc5) d().get(iNextInt)).a, nh6Var.M0(iNextInt).a));
                iO0 = nh6Var.O0();
                ArrayList arrayList = new ArrayList(iO0);
                for (i = 0; i < iO0; i++) {
                    arrayList.add(nh6Var.M0(i));
                }
                e86Var.setValue(arrayList);
            }
        } else {
            iO0 = nh6Var.O0();
            ArrayList arrayList2 = new ArrayList(iO0);
            while (i < iO0) {
            }
            e86Var.setValue(arrayList2);
        }
        boolean zP = la9VarV0.p();
        Object arrayList3 = ge2.X;
        if (zP) {
            e86Var.setValue(arrayList3);
        }
        boolean zB0 = nh6Var.B0();
        if (!la9VarV0.p()) {
            arrayList3 = new ArrayList(la9VarV0.o());
            for (int iA = la9VarV0.a(zB0); iA != -1 && arrayList3.size() < la9VarV0.o(); iA = la9VarV0.e(iA, 0, zB0)) {
                arrayList3.add(Integer.valueOf(iA));
            }
        }
        this.o.setValue(arrayList3);
    }

    public final void o() {
        y95 y95VarB = b();
        if (y95VarB != null) {
            y95VarB.p0(this.u);
        }
        y95.W0(this.c);
        this.d.setValue(null);
        r55.B(this.b, null);
    }

    public final void p(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("index", i);
        r(this, "auvalys.REMOVE", bundle, null, 4);
    }

    public final void q(long j) {
        v(4000L, new y5(j, (byte) 15));
    }

    public final void s(float f, int i) {
        Context context = this.a;
        context.getClass();
        aj0 aj0Var = y76.D(context).e;
        du6 du6Var = xd8.a;
        aj0Var.c1(xd8.b, Float.valueOf(v62.A(f, 0.25f, 2.0f)));
        aj0Var.c1(xd8.c, Integer.valueOf(v62.B(i, -12, 12)));
    }

    public final void u() {
        v(4000L, new vg6((byte) 10));
    }

    public final void v(long j, h13 h13Var) {
        y95 y95VarB = b();
        if (y95VarB != null) {
            try {
                h13Var.b(y95VarB);
            } catch (Throwable unused) {
            }
        } else {
            rr5.Y(this.b, null, null, new sh6(j, this, h13Var, null), 3);
        }
    }
}
