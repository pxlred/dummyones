package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lv6 extends jl9 {
    public static final jv6 B = new jv6();
    public static final ScheduledExecutorService C = s55.B();
    public iy7 A;
    public kv6 u;
    public Executor v;
    public hy7 w;
    public ul3 x;
    public at8 y;
    public nt8 z;

    @Override // defpackage.jl9
    public final void C(Rect rect) {
        this.l = rect;
        ep0 ep0VarD = d();
        at8 at8Var = this.y;
        if (ep0VarD == null || at8Var == null) {
            return;
        }
        kl8.x(new gp5((byte) 2, i(ep0VarD, n(ep0VarD)), ((Integer) ((gk3) this.h).a(gk3.v, -1)).intValue(), at8Var));
    }

    public final void G() {
        iy7 iy7Var = this.A;
        if (iy7Var != null) {
            iy7Var.b();
            this.A = null;
        }
        ul3 ul3Var = this.x;
        if (ul3Var != null) {
            ul3Var.a();
            this.x = null;
        }
        at8 at8Var = this.y;
        if (at8Var != null) {
            at8Var.b();
            this.y = null;
        }
        nt8 nt8Var = this.z;
        if (nt8Var != null) {
            synchronized (nt8Var.a) {
                nt8Var.m = null;
                nt8Var.n = null;
            }
        }
        this.z = null;
    }

    public final void H(kv6 kv6Var) {
        kl8.h();
        this.u = kv6Var;
        this.v = C;
        if (c() != null) {
            I((mv6) this.h, this.i);
            p();
        }
        this.d = 1;
        q();
    }

    public final void I(mv6 mv6Var, z30 z30Var) {
        kl8.h();
        ep0 ep0VarD = d();
        Objects.requireNonNull(ep0VarD);
        G();
        byte b = 1;
        d6.w(null, this.y == null);
        Matrix matrix = this.m;
        boolean zP = ep0VarD.p();
        Size size = z30Var.a;
        Rect rect = this.l;
        if (rect == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        int i = i(ep0VarD, n(ep0VarD));
        gk3 gk3Var = (gk3) this.h;
        i30 i30Var = gk3.v;
        at8 at8Var = new at8(1, 34, z30Var, matrix, zP, rect, i, ((Integer) gk3Var.a(i30Var, -1)).intValue(), ep0VarD.p() && n(ep0VarD));
        this.y = at8Var;
        zm2 zm2Var = new zm2((Object) this, (byte) 14);
        kl8.h();
        at8Var.a();
        at8Var.m.add(zm2Var);
        nt8 nt8VarC = this.y.c(ep0VarD, true);
        this.z = nt8VarC;
        this.x = nt8VarC.k;
        if (this.u != null) {
            ep0 ep0VarD2 = d();
            at8 at8Var2 = this.y;
            if (ep0VarD2 != null && at8Var2 != null) {
                kl8.x(new gp5((byte) 2, i(ep0VarD2, n(ep0VarD2)), ((Integer) ((gk3) this.h).a(i30Var, -1)).intValue(), at8Var2));
            }
            kv6 kv6Var = this.u;
            kv6Var.getClass();
            nt8 nt8Var = this.z;
            nt8Var.getClass();
            this.v.execute(new vl5((Object) kv6Var, (Object) nt8Var, (byte) 7));
        }
        hy7 hy7VarD = hy7.d(mv6Var, z30Var.a);
        cd9 cd9Var = hy7VarD.b;
        hy7VarD.h = z30Var.d;
        a(hy7VarD, z30Var);
        int iS = mv6Var.s();
        if (iS != 0 && iS != 0) {
            ((mq5) cd9Var.h0).y(im9.c0, Integer.valueOf(iS));
        }
        wg1 wg1Var = z30Var.f;
        if (wg1Var != null) {
            cd9Var.f(wg1Var);
        }
        if (this.u != null) {
            hy7VarD.b(this.x, z30Var.c, this.p, ((Integer) ((gk3) this.h).a(gk3.w, -1)).intValue());
        }
        iy7 iy7Var = this.A;
        if (iy7Var != null) {
            iy7Var.b();
        }
        iy7 iy7Var2 = new iy7(new pj3(this, b));
        this.A = iy7Var2;
        hy7VarD.f = iy7Var2;
        this.w = hy7VarD;
        Object[] objArr = {hy7VarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
    }

    @Override // defpackage.jl9
    public final im9 g(boolean z, lm9 lm9Var) {
        B.getClass();
        mv6 mv6Var = jv6.a;
        wg1 wg1VarA = lm9Var.a(mv6Var.o(), 1);
        if (z) {
            wg1VarA = wg1.l(wg1VarA, mv6Var);
        }
        if (wg1VarA == null) {
            return null;
        }
        return new mv6(k26.m(((xi3) l(wg1VarA)).Y));
    }

    @Override // defpackage.jl9
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.jl9
    public final hm9 l(wg1 wg1Var) {
        return new xi3(mq5.w(wg1Var), (byte) 2);
    }

    @Override // defpackage.jl9
    public final im9 t(cp0 cp0Var, hm9 hm9Var) {
        hm9Var.g().y(bk3.q, 34);
        return hm9Var.k();
    }

    public final String toString() {
        return "Preview:".concat(h());
    }

    @Override // defpackage.jl9
    public final z30 x(wg1 wg1Var) {
        this.w.a(wg1Var);
        Object[] objArr = {this.w.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        eb2 eb2VarB = this.i.b();
        eb2VarB.j0 = wg1Var;
        return eb2VarB.a();
    }

    @Override // defpackage.jl9
    public final z30 y(z30 z30Var, z30 z30Var2) {
        o32.z("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + z30Var + ", secondaryStreamSpec " + z30Var2);
        I((mv6) this.h, z30Var);
        return z30Var;
    }

    @Override // defpackage.jl9
    public final void z() {
        G();
    }
}
