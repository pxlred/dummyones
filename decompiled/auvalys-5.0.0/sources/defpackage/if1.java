package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class if1 {
    public final x6 A;
    public Handler B;
    public boolean C;
    public cl D;
    public final hf1 E;
    public final View a;
    public boolean b;
    public ag1 c;
    public bi4 d;
    public qo7 e;
    public pu9 f;
    public final kl3 g;
    public final fg7 h;
    public final Configuration i;
    public final zq5 j;
    public final gf k;
    public boolean l;
    public boolean m;
    public List n;
    public bm o;
    public final xd5 p;
    public final e31 q;
    public final yv2 r;
    public final zq5 s;
    public final z83 t;
    public final dm u;
    public final r74 v;
    public final hc4 w;
    public final qt0 x;
    public int y;
    public boolean z;

    public if1(if1 if1Var, View view, ag1 ag1Var, bi4 bi4Var, qo7 qo7Var, pu9 pu9Var) {
        kl3 kl3Var;
        Configuration configuration;
        zq5 zq5VarN;
        gf gfVar;
        bm bmVar;
        xd5 xd5Var;
        e31 bgVar;
        yv2 n69Var;
        zq5 e86Var;
        dm dmVar;
        boolean zO0 = tt3.o0(if1Var != null ? if1Var.a.getContext() : null, view.getContext());
        this.a = view;
        this.c = ag1Var;
        this.d = bi4Var;
        this.e = qo7Var;
        this.f = pu9Var;
        if (zO0) {
            if1Var.getClass();
            kl3Var = if1Var.g;
        } else {
            kl3Var = new kl3();
        }
        this.g = kl3Var;
        this.h = if1Var != null ? if1Var.h : new fg7();
        if (zO0) {
            if1Var.getClass();
            configuration = if1Var.i;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.i = configuration;
        if (zO0) {
            if1Var.getClass();
            zq5VarN = if1Var.j;
        } else {
            zq5VarN = n62.N(new Configuration(configuration));
        }
        this.j = zq5VarN;
        if (zO0) {
            if1Var.getClass();
            gfVar = if1Var.k;
        } else {
            gfVar = new gf(view.getContext());
        }
        this.k = gfVar;
        if (zO0) {
            if1Var.getClass();
            bmVar = if1Var.o;
            if (bmVar == null) {
                bmVar = new bm(if1Var.a.getContext());
                if1Var.o = bmVar;
            }
        } else {
            bmVar = null;
        }
        this.o = bmVar;
        if (zO0) {
            if1Var.getClass();
            xd5Var = if1Var.p;
        } else {
            xd5Var = new xd5((Object) view.getContext(), (byte) 2);
        }
        this.p = xd5Var;
        if (zO0) {
            if1Var.getClass();
            bgVar = if1Var.q;
        } else {
            bgVar = new bg(xd5Var);
        }
        this.q = bgVar;
        if (zO0) {
            if1Var.getClass();
            n69Var = if1Var.r;
        } else {
            view.getContext();
            n69Var = new n69((byte) 16);
        }
        this.r = n69Var;
        if (zO0) {
            if1Var.getClass();
            e86Var = if1Var.s;
        } else {
            e86Var = new e86(i52.r(view.getContext()), s57.i0);
        }
        this.s = e86Var;
        this.t = view == (if1Var != null ? if1Var.a : null) ? if1Var.t : new de6(view);
        if (zO0) {
            if1Var.getClass();
            dmVar = if1Var.u;
        } else {
            dmVar = new dm(ViewConfiguration.get(view.getContext()));
        }
        this.u = dmVar;
        this.v = if1Var != null ? if1Var.v : new r74();
        this.w = new hc4();
        this.x = if1Var != null ? if1Var.x : new qt0();
        this.A = new x6(this, (byte) 27);
        this.E = new hf1(this);
    }

    public final void a(rg rgVar, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(123858079);
        byte b = 4;
        int i2 = i | (b33Var.i(rgVar) ? 4 : 2) | (b33Var.i(ce1Var) ? 32 : 16) | (b33Var.i(this) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object tag = rgVar.getTag(R.id.inspection_slot_table_set);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof o44) && !(tag instanceof s44))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = rgVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof o44) || (tag2 instanceof s44))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(b33Var.y());
                b33Var.q = true;
                b33Var.D = true;
                b33Var.c.b();
                b33Var.I.b();
                r78 r78Var = b33Var.J;
                o78 o78Var = r78Var.a;
                r78Var.e = o78Var.n0;
                r78Var.f = o78Var.o0;
            }
            b33Var.b0(480629184);
            zz6 zz6VarA = mv4.a.a(d());
            xz6 xz6Var = iw4.a;
            g();
            qo7 qo7Var = this.e;
            qo7Var.getClass();
            zz6 zz6VarA2 = xz6Var.a(qo7Var);
            zz6 zz6VarA3 = ch.d.a(this.g);
            zz6 zz6VarA4 = ch.e.a(this.h);
            rb2 rb2Var = jg1.x;
            boolean zI = b33Var.i(this);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new x41(this, b);
                b33Var.k0(objP);
            }
            zz6 zz6VarC = rb2Var.c((h13) objP);
            zz6 zz6VarA5 = ch.b.a(rgVar.getContext());
            zz6 zz6VarA6 = wr3.a.a(set);
            zz6 zz6VarA7 = ch.a.a(rgVar.getConfiguration());
            rb2 rb2Var2 = sn7.a;
            boolean zI2 = b33Var.i(rgVar);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                objP2 = new cg(rgVar, (byte) 3);
                b33Var.k0(objP2);
            }
            zz6 zz6VarC2 = rb2Var2.c((h13) objP2);
            zz6 zz6VarA8 = ch.f.a(rgVar.getView());
            rb2 rb2Var3 = jg1.z;
            boolean zI3 = b33Var.i(rgVar);
            Object objP3 = b33Var.P();
            if (zI3 || objP3 == zh0Var) {
                objP3 = new cg(rgVar, (byte) 4);
                b33Var.k0(objP3);
            }
            st3.e(new zz6[]{zz6VarA, zz6VarA2, zz6VarA3, zz6VarA4, zz6VarC, zz6VarA5, zz6VarA6, zz6VarA7, zz6VarC2, zz6VarA8, rb2Var3.c((h13) objP3), jg1.v.a(rgVar.getViewConfiguration()), df3.a.a(rgVar.getHostDefaultProvider())}, rw.Y(1509086010, new i(rgVar, ce1Var, (byte) 20), b33Var), b33Var, 56);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 12, i, (Object) this, (Object) rgVar, (Object) ce1Var);
        }
    }

    public final void b() {
        int i = this.y - 1;
        this.y = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            this.y = 0;
            i = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            hf1 hf1Var = this.E;
            context.unregisterComponentCallbacks(hf1Var);
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(hf1Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(hf1Var);
            this.z = false;
            boolean z = this.C;
            Handler handler = this.B;
            if (z) {
                if (handler != null) {
                    handler.post(hf1Var);
                }
            } else if (handler != null) {
                handler.removeCallbacks(hf1Var);
            }
            this.B = null;
        }
    }

    public final ag1 c() {
        g();
        ag1 ag1Var = this.c;
        ag1Var.getClass();
        return ag1Var;
    }

    public final bi4 d() {
        g();
        bi4 bi4Var = this.d;
        bi4Var.getClass();
        return bi4Var;
    }

    public final void e() {
        int i = this.y + 1;
        this.y = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            hf1 hf1Var = this.E;
            context.registerComponentCallbacks(hf1Var);
            f(view.getResources().getConfiguration());
            this.w.a.setValue(Boolean.valueOf(view.hasWindowFocus()));
            view.getViewTreeObserver().addOnWindowFocusChangeListener(hf1Var);
            view.getViewTreeObserver().addOnGlobalLayoutListener(hf1Var);
            this.z = false;
            AccessibilityManager accessibilityManager = this.k.a;
            boolean zIsEnabled = accessibilityManager.isEnabled();
            this.l = zIsEnabled;
            this.m = zIsEnabled && accessibilityManager.isTouchExplorationEnabled();
            Handler handler = view.getHandler();
            this.B = handler;
            if (handler != null) {
                handler.post(hf1Var);
            }
        }
    }

    public final void f(Configuration configuration) {
        int iUpdateFrom = this.i.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.g.a.entrySet().iterator();
            while (it.hasNext()) {
                il3 il3Var = (il3) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (il3Var == null || Configuration.needNewResources(iUpdateFrom, il3Var.b)) {
                    it.remove();
                }
            }
            this.j.setValue(new Configuration(configuration));
            fg7 fg7Var = this.h;
            synchronized (fg7Var) {
                fg7Var.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.s.setValue(i52.r(this.a.getContext()));
            }
            if ((805248384 & iUpdateFrom) == 0 || Build.VERSION.SDK_INT >= 33) {
                return;
            }
            this.z = true;
        }
    }

    public final void g() {
        if (this.b) {
            return;
        }
        this.b = true;
        ag1 ag1Var = this.c;
        View view = this.a;
        if (ag1Var == null) {
            ag1 ag1VarA = u0a.a(view);
            if (ag1VarA == null) {
                Object parent = view.getParent();
                while (ag1VarA == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    ag1VarA = u0a.a(view2);
                    parent = lo8.d(view2);
                }
            }
            if (ag1VarA == null) {
                ag1VarA = u0a.b(view);
            }
            this.c = ag1VarA;
        }
        if (this.d == null) {
            bi4 bi4VarE = jp8.e(view);
            if (bi4VarE == null) {
                qi0.p("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.d = bi4VarE;
        }
        if (this.e == null) {
            qo7 qo7VarI = c0a.i(view);
            if (qo7VarI == null) {
                qi0.p("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.e = qo7VarI;
        }
        if (this.f == null) {
            this.f = lp8.e(view);
        }
    }
}
