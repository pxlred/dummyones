package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class am9 implements ul9 {
    public static final ed1 l = l6a.b(new vg7(4, (pz1) null, 6));
    public static final ed1 m;
    public final a07 a;
    public final a07 b;
    public final nl9 c;
    public final a07 d;
    public final rm9 e;
    public final es0 f;
    public volatile boolean g;
    public final sw8 h;
    public final sw8 i;
    public final sw8 j;
    public final LinkedHashMap k;

    static {
        ed1 ed1Var = new ed1();
        ed1Var.j(null);
        m = ed1Var;
    }

    public am9(a07 a07Var, a07 a07Var2, nl9 nl9Var, a07 a07Var3, rm9 rm9Var, es0 es0Var) {
        a07Var.getClass();
        a07Var2.getClass();
        nl9Var.getClass();
        a07Var3.getClass();
        rm9Var.getClass();
        this.a = a07Var;
        this.b = a07Var2;
        this.c = nl9Var;
        this.d = a07Var3;
        this.e = rm9Var;
        this.f = es0Var;
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Configured " + this);
        }
        final byte b = 0;
        this.h = new sw8(new f13(this) { // from class: vl9
            public final /* synthetic */ am9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                am9 am9Var = this.Y;
                switch (b2) {
                    case 0:
                        return (au0) am9Var.a.get();
                    case 1:
                        return (qm9) am9Var.d.get();
                    default:
                        return (fm9) am9Var.b.get();
                }
            }
        });
        final byte b2 = 1;
        this.i = new sw8(new f13(this) { // from class: vl9
            public final /* synthetic */ am9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                am9 am9Var = this.Y;
                switch (b22) {
                    case 0:
                        return (au0) am9Var.a.get();
                    case 1:
                        return (qm9) am9Var.d.get();
                    default:
                        return (fm9) am9Var.b.get();
                }
            }
        });
        final byte b3 = 2;
        this.j = new sw8(new f13(this) { // from class: vl9
            public final /* synthetic */ am9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b3;
                am9 am9Var = this.Y;
                switch (b22) {
                    case 0:
                        return (au0) am9Var.a.get();
                    case 1:
                        return (qm9) am9Var.d.get();
                    default:
                        return (fm9) am9Var.b.get();
                }
            }
        });
        this.k = new LinkedHashMap();
    }

    public static wl9 j(LinkedHashMap linkedHashMap) {
        wl9 wl9Var = new wl9(new tf7(1), 7);
        dg2 dg2Var = tl9.i0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            wl9 wl9Var2 = (wl9) linkedHashMap.get((tl9) u1Var.next());
            if (wl9Var2 != null) {
                wl9Var.a.b(wl9Var2.a.Y);
                wl9Var.b.putAll(wl9Var2.b);
                wl9Var.c.addAll(wl9Var2.c);
                tf7 tf7Var = wl9Var2.d;
                if (tf7Var != null) {
                    wl9Var.d = tf7Var;
                }
            }
        }
        return wl9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ul9
    public final pz1 a() {
        ed1 ed1VarK = this.g ? null : k(new al0(this, 0 == true ? 1 : 0, (byte) 7));
        return ed1VarK == null ? l : ed1VarK;
    }

    @Override // defpackage.ul9
    public final Object b(vt8 vt8Var) {
        qm9 qm9Var = (qm9) this.i.getValue();
        qm9Var.getClass();
        return qm9.a(qm9Var, vt8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ul9
    public final pz1 c(hm0 hm0Var, Map map) {
        ed1 ed1VarK = this.g ? null : k(new cm2(hm0Var, this, map, 0 == true ? 1 : 0, (byte) 6));
        return ed1VarK == null ? m : ed1VarK;
    }

    @Override // defpackage.ul9
    public final void close() {
        this.g = true;
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "UseCaseCameraRequestControl: closed");
        }
        fm9 fm9Var = (fm9) this.j.getValue();
        synchronized (fm9Var.c) {
            try {
                if (fm9Var.g) {
                    fm9Var.g = false;
                    ed1 ed1Var = fm9Var.d;
                    if (ed1Var != null) {
                        ed1Var.q0(new CancellationException("UseCaseCameraState closed"));
                    }
                    fm9Var.d = null;
                }
                while (!fm9Var.f.isEmpty()) {
                    ((cm9) fm9Var.f.removeFirst()).b.q0(new CancellationException("UseCaseCameraState closed"));
                    fm9Var.q.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ul9
    public final pz1 d(int i) {
        ed1 ed1VarK = this.g ? null : k(new yl9(this, i, null));
        return ed1VarK == null ? l : ed1VarK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ul9
    public final pz1 e(List list) {
        ed1 ed1VarK = this.g ? null : k(new ll(this, list, 0 == true ? 1 : 0, (byte) 17));
        return ed1VarK == null ? m : ed1VarK;
    }

    @Override // defpackage.ul9
    public final pz1 f(LinkedHashSet linkedHashSet, boolean z) {
        ed1 ed1VarK = this.g ? null : k(new kw8(linkedHashSet, z, this, (ek1) null));
        return ed1VarK == null ? m : ed1VarK;
    }

    @Override // defpackage.ul9
    public final pz1 g(Map map, tl9 tl9Var, vg1 vg1Var) {
        tl9Var.getClass();
        vg1Var.getClass();
        if (this.g) {
            return m;
        }
        if (tt3.o0(this.e.c.get(), Boolean.TRUE)) {
            return rr5.v(this.e.e, null, new re((Object) this, (Object) tl9Var, (Object) map, (Object) vg1Var, (ek1) null, (byte) 21), 1);
        }
        w57.d(u06.m("Thread check failed: This method must be called from the UseCaseThreads sequential scope. Current thread: ", Thread.currentThread().getName()));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ul9
    public final pz1 h(Map map, vg1 vg1Var) {
        vg1Var.getClass();
        ed1 ed1VarK = this.g ? null : k(new cm2(this, map, vg1Var, 0 == true ? 1 : 0, (byte) 5));
        return ed1VarK == null ? m : ed1VarK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ul9
    public final pz1 i() {
        ed1 ed1VarK = this.g ? null : k(new kd(this, 0 == true ? 1 : 0, (byte) 8));
        return ed1VarK == null ? l : ed1VarK;
    }

    public final ed1 k(h13 h13Var) {
        rm9 rm9Var = this.e;
        rm9Var.getClass();
        lm1 lm1Var = tt3.o0(rm9Var.c.get(), Boolean.TRUE) ? lm1.h0 : lm1.X;
        ed1 ed1Var = new ed1();
        rr5.Y(rm9Var.e, null, lm1Var, new xl9(h13Var, ed1Var, null, (byte) 0), 1);
        return ed1Var;
    }

    public final Object l(tl9 tl9Var, Map map, vg1 vg1Var, vt8 vt8Var) {
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "UseCaseCameraRequestControlImpl#setParametersAsync: [" + tl9Var + "] values = " + map + ", optionPriority = " + vg1Var);
        }
        LinkedHashMap linkedHashMap = this.k;
        Object wl9Var = linkedHashMap.get(tl9Var);
        if (wl9Var == null) {
            wl9Var = new wl9(null, 15);
            linkedHashMap.put(tl9Var, wl9Var);
        }
        wl9 wl9Var2 = (wl9) wl9Var;
        gm0 gm0Var = new gm0((byte) 0);
        gm0Var.b(wl9Var2.a.Y);
        vg1Var.getClass();
        for (Map.Entry entry : map.entrySet()) {
            CaptureRequest.Key key = (CaptureRequest.Key) entry.getKey();
            gm0Var.Y.x(st3.o(key), vg1Var, entry.getValue());
        }
        linkedHashMap.put(tl9Var, new wl9(gm0Var, q65.o0(wl9Var2.b), i81.w1(wl9Var2.c), wl9Var2.d));
        return m(j(linkedHashMap), null, vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(wl9 wl9Var, LinkedHashSet linkedHashSet, fk1 fk1Var) {
        zl9 zl9Var;
        int i;
        if (fk1Var instanceof zl9) {
            zl9Var = (zl9) fk1Var;
            int i2 = zl9Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zl9Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                zl9Var = new zl9(this, fk1Var);
            }
        }
        zl9 zl9Var2 = zl9Var;
        Object objC = zl9Var2.h0;
        jm1 jm1Var = jm1.X;
        int i3 = zl9Var2.j0;
        pz1 pz1Var = null;
        if (i3 == 0) {
            x32.R(objC);
            if (!this.g) {
                es0 es0Var = this.f;
                i30 i30Var = yk0.a;
                if (es0Var.X.a(yk0.a, null) != null) {
                    df5.b();
                    return null;
                }
                au0 au0Var = (au0) this.h.getValue();
                tf7 tf7Var = wl9Var.d;
                tf7Var.getClass();
                if (tf7Var.a != -1) {
                    tf7 tf7Var2 = wl9Var.d;
                    tf7Var2.getClass();
                    i = tf7Var2.a;
                } else {
                    i = 1;
                }
                au0Var.a(i);
                fm9 fm9Var = (fm9) this.j.getValue();
                LinkedHashMap linkedHashMapM = st3.M(wl9Var.a.a());
                ki5 ki5Var = vx8.a;
                br5 br5VarA = br5.a();
                for (Map.Entry entry : wl9Var.b.entrySet()) {
                    br5VarA.a.put((String) entry.getKey(), entry.getValue());
                }
                Map mapSingletonMap = Collections.singletonMap(ki5Var, br5VarA);
                mapSingletonMap.getClass();
                tf7 tf7Var3 = wl9Var.d;
                Set set = wl9Var.c;
                zl9Var2.j0 = 1;
                objC = fm9Var.c(linkedHashMapM, mapSingletonMap, linkedHashSet, tf7Var3, set, zl9Var2);
                if (objC == jm1Var) {
                    return jm1Var;
                }
            }
            return pz1Var != null ? m : pz1Var;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objC);
        pz1Var = (pz1) objC;
        if (pz1Var != null) {
        }
    }
}
