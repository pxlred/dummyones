package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qv9 implements il9 {
    public final HashSet X;
    public final lm9 i0;
    public final ep0 j0;
    public final ep0 k0;
    public final HashSet m0;
    public final HashMap n0;
    public final yf7 q0;
    public final yf7 r0;
    public final tc7 s0;
    public final HashMap Y = new HashMap();
    public final HashMap Z = new HashMap();
    public final HashMap h0 = new HashMap();
    public final zm0 l0 = new zm0(this);
    public final HashMap o0 = new HashMap();
    public boolean p0 = false;

    public qv9(ep0 ep0Var, ep0 ep0Var2, HashSet hashSet, lm9 lm9Var, tc7 tc7Var) {
        this.j0 = ep0Var;
        this.k0 = ep0Var2;
        this.i0 = lm9Var;
        this.s0 = tc7Var;
        this.X = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            map.put(jl9Var, jl9Var.o(ep0Var.r(), null, jl9Var.g(true, lm9Var)));
        }
        this.n0 = map;
        this.o0.putAll(map);
        HashSet hashSet2 = new HashSet(map.values());
        this.m0 = hashSet2;
        this.q0 = new yf7(ep0Var, hashSet2);
        if (this.k0 != null) {
            this.r0 = new yf7(this.k0, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            jl9 jl9Var2 = (jl9) it2.next();
            this.h0.put(jl9Var2, Boolean.FALSE);
            this.Z.put(jl9Var2, new pv9(ep0Var, this, tc7Var));
        }
    }

    public static void t(at8 at8Var, oz1 oz1Var, ly7 ly7Var) {
        at8Var.d();
        try {
            kl8.h();
            at8Var.a();
            zs8 zs8Var = at8Var.l;
            zs8Var.g(oz1Var, new ws8(zs8Var, (byte) 0));
        } catch (nz1 unused) {
            jy7 jy7Var = ly7Var.f;
            if (jy7Var != null) {
                jy7Var.a(ly7Var);
            }
        }
    }

    public static oz1 u(jl9 jl9Var) {
        List listB = jl9Var instanceof tj3 ? jl9Var.s.b() : Collections.unmodifiableList(jl9Var.s.g.a);
        d6.w(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (oz1) listB.get(0);
        }
        return null;
    }

    public final boolean A(jl9 jl9Var) {
        kl8.h();
        im9 im9Var = (im9) this.o0.get(jl9Var);
        if (im9Var == null) {
            return true;
        }
        im9 im9Var2 = jl9Var.h;
        return (im9Var instanceof gk3 ? ((Integer) ((gk3) im9Var).a(gk3.w, -1)).intValue() : -1) != (im9Var2 instanceof gk3 ? ((Integer) ((gk3) im9Var2).a(gk3.w, -1)).intValue() : -1);
    }

    @Override // defpackage.il9
    public final void c(jl9 jl9Var) {
        kl8.h();
        if (x(jl9Var)) {
            if (A(jl9Var)) {
                y();
                return;
            }
            oz1 oz1VarU = u(jl9Var);
            if (oz1VarU != null) {
                t(w(jl9Var), oz1VarU, jl9Var.s);
            }
        }
    }

    @Override // defpackage.il9
    public final void e(jl9 jl9Var) {
        kl8.h();
        if (x(jl9Var)) {
            return;
        }
        this.h0.put(jl9Var, Boolean.TRUE);
        if (A(jl9Var)) {
            y();
            return;
        }
        oz1 oz1VarU = u(jl9Var);
        if (oz1VarU != null) {
            t(w(jl9Var), oz1VarU, jl9Var.s);
        }
    }

    @Override // defpackage.il9
    public final void h(jl9 jl9Var) {
        kl8.h();
        if (x(jl9Var)) {
            if (A(jl9Var)) {
                y();
                return;
            }
            at8 at8VarW = w(jl9Var);
            oz1 oz1VarU = u(jl9Var);
            if (oz1VarU != null) {
                t(at8VarW, oz1VarU, jl9Var.s);
                return;
            }
            kl8.h();
            at8VarW.a();
            at8VarW.l.a();
        }
    }

    @Override // defpackage.il9
    public final void j(jl9 jl9Var) {
        kl8.h();
        if (x(jl9Var)) {
            this.h0.put(jl9Var, Boolean.FALSE);
            at8 at8VarW = w(jl9Var);
            kl8.h();
            at8VarW.a();
            at8VarW.l.a();
        }
    }

    public final u30 s(jl9 jl9Var, yf7 yf7Var, ep0 ep0Var, at8 at8Var, int i, boolean z) {
        int iA = ep0Var.b().A(i);
        boolean zE = rd9.e(at8Var.b);
        im9 im9Var = (im9) this.n0.get(jl9Var);
        Objects.requireNonNull(im9Var);
        qu6 qu6VarB = yf7Var.b(im9Var, at8Var.d, rd9.b(at8Var.b), z);
        Rect rect = qu6VarB.a;
        Size size = qu6VarB.b;
        int i2 = rd9.i((at8Var.i + ep0Var.b().A(((gk3) jl9Var.h).u(0))) - iA);
        return new u30(UUID.randomUUID(), jl9Var instanceof lv6 ? 1 : jl9Var instanceof tj3 ? 4 : 2, jl9Var instanceof tj3 ? 256 : 34, rect, rd9.g(i2, size), i2, jl9Var.n(ep0Var) ^ zE);
    }

    public final HashMap v(at8 at8Var, boolean z) {
        HashMap map = new HashMap();
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            im9 im9Var = (im9) this.n0.get(jl9Var);
            Objects.requireNonNull(im9Var);
            Size size = this.q0.b(im9Var, at8Var.d, rd9.b(at8Var.b), z).c;
            map.put(jl9Var, size);
            o32.z("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + jl9Var);
        }
        return map;
    }

    public final at8 w(jl9 jl9Var) {
        at8 at8Var = (at8) this.Y.get(jl9Var);
        Objects.requireNonNull(at8Var);
        return at8Var;
    }

    public final boolean x(jl9 jl9Var) {
        Boolean bool = (Boolean) this.h0.get(jl9Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void y() {
        kl8.h();
        if (this.p0) {
            return;
        }
        this.p0 = true;
        ((u83) s55.B()).execute(new xx8((Object) this, (byte) 9));
    }

    public final void z(HashMap map, HashMap map2) {
        HashMap map3 = this.Y;
        map3.clear();
        map3.putAll(map);
        for (Map.Entry entry : map3.entrySet()) {
            jl9 jl9Var = (jl9) entry.getKey();
            at8 at8Var = (at8) entry.getValue();
            jl9Var.C(at8Var.d);
            jl9Var.A(at8Var.b);
            eb2 eb2VarB = at8Var.g.b();
            Size size = (Size) map2.get(jl9Var);
            if (size != null) {
                eb2VarB.Y = size;
            }
            jl9Var.F(eb2VarB.a(), null);
            jl9Var.q();
        }
    }
}
