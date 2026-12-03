package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jl9 {
    public im9 e;
    public im9 f;
    public HashSet g;
    public im9 h;
    public z30 i;
    public z30 j;
    public im9 k;
    public Rect l;
    public ep0 n;
    public ep0 o;
    public String p;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public final Object c = new Object();
    public int d = 2;
    public Matrix m = new Matrix();
    public ck7 q = null;
    public final dp5 r = new dp5(this, 11);
    public ly7 s = ly7.a();
    public ly7 t = ly7.a();

    public jl9(im9 im9Var) {
        this.f = im9Var;
        this.h = im9Var;
    }

    public void A(Matrix matrix) {
        this.m = new Matrix(matrix);
    }

    public final boolean B(int i) {
        Size size;
        int iU = ((gk3) this.h).u(-1);
        if (iU != -1 && iU == i) {
            return false;
        }
        hm9 hm9VarL = l(this.f);
        gk3 gk3Var = (gk3) hm9VarL.k();
        int iU2 = gk3Var.u(-1);
        if (iU2 == -1 || iU2 != i) {
            xi3 xi3Var = (xi3) hm9VarL;
            switch (xi3Var.X) {
                case 0:
                    xi3Var.Y.y(gk3.u, Integer.valueOf(i));
                    break;
                case 1:
                    xi3Var.Y.y(gk3.u, Integer.valueOf(i));
                    break;
                default:
                    mq5 mq5Var = xi3Var.Y;
                    mq5Var.y(gk3.u, Integer.valueOf(i));
                    mq5Var.y(gk3.v, Integer.valueOf(i));
                    break;
            }
        }
        if (iU2 != -1 && i != -1 && iU2 != i) {
            if (Math.abs(s38.Y0(i) - s38.Y0(iU2)) % 180 == 90 && (size = (Size) gk3Var.a(gk3.x, null)) != null) {
                xi3 xi3Var2 = (xi3) hm9VarL;
                Size size2 = new Size(size.getHeight(), size.getWidth());
                switch (xi3Var2.X) {
                    case 0:
                        xi3Var2.Y.y(gk3.x, size2);
                        break;
                    case 1:
                        xi3Var2.Y.y(gk3.x, size2);
                        break;
                    default:
                        xi3Var2.Y.y(gk3.x, size2);
                        break;
                }
            }
        }
        this.f = hm9VarL.k();
        ep0 ep0VarD = d();
        if (ep0VarD == null) {
            this.h = this.f;
            return true;
        }
        this.h = o(ep0VarD.r(), this.e, this.k);
        return true;
    }

    public void C(Rect rect) {
        this.l = rect;
    }

    public final void D(ep0 ep0Var) {
        z();
        synchronized (this.b) {
            try {
                ep0 ep0Var2 = this.n;
                if (ep0Var == ep0Var2) {
                    this.a.remove(ep0Var2);
                    this.n = null;
                }
                ep0 ep0Var3 = this.o;
                if (ep0Var == ep0Var3) {
                    this.a.remove(ep0Var3);
                    this.o = null;
                }
            } finally {
            }
        }
        synchronized (this.c) {
            try {
                ck7 ck7Var = this.q;
                if (ck7Var != null) {
                    ck7Var.b(this.r);
                }
            } finally {
            }
        }
        this.i = null;
        this.j = null;
        this.l = null;
        this.h = this.f;
        this.e = null;
        this.k = null;
    }

    public final void E(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.s = (ly7) list.get(0);
        if (list.size() > 1) {
            this.t = (ly7) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (oz1 oz1Var : ((ly7) it.next()).b()) {
                if (oz1Var.j == null) {
                    oz1Var.j = getClass();
                }
            }
        }
    }

    public final void F(z30 z30Var, z30 z30Var2) {
        this.i = y(z30Var, z30Var2);
        this.j = z30Var2;
    }

    public final void a(hy7 hy7Var, z30 z30Var) {
        Range range = z30.h;
        if (!range.equals(z30Var.e)) {
            ((mq5) hy7Var.b.h0).y(ut0.f, z30Var.e);
            return;
        }
        synchronized (this.b) {
            try {
                ep0 ep0Var = this.n;
                ep0Var.getClass();
                ArrayList arrayListC = ep0Var.r().D().c(AeFpsRangeQuirk.class);
                boolean z = true;
                if (arrayListC.size() > 1) {
                    z = false;
                }
                d6.q("There should not have more than one AeFpsRangeQuirk.", z);
                if (!arrayListC.isEmpty()) {
                    Range range2 = (Range) ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) arrayListC.get(0))).a.getValue();
                    if (range2 != null) {
                        range = range2;
                    }
                    ((mq5) hy7Var.b.h0).y(ut0.f, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ep0 ep0Var, ep0 ep0Var2, im9 im9Var, im9 im9Var2) {
        synchronized (this.b) {
            this.n = ep0Var;
            this.o = ep0Var2;
            this.a.add(ep0Var);
            if (ep0Var2 != null) {
                this.a.add(ep0Var2);
            }
        }
        this.e = im9Var;
        this.k = im9Var2;
        this.h = o(ep0Var.r(), this.e, this.k);
        synchronized (this.c) {
            try {
                ck7 ck7Var = this.q;
                if (ck7Var != null) {
                    ck7Var.a(s55.B(), this.r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r();
    }

    public final Size c() {
        z30 z30Var = this.i;
        if (z30Var != null) {
            return z30Var.a;
        }
        return null;
    }

    public final ep0 d() {
        ep0 ep0Var;
        synchronized (this.b) {
            ep0Var = this.n;
        }
        return ep0Var;
    }

    public final rn0 e() {
        synchronized (this.b) {
            try {
                ep0 ep0Var = this.n;
                if (ep0Var == null) {
                    return rn0.a;
                }
                return ep0Var.f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        ep0 ep0VarD = d();
        d6.v("No camera attached to use case: " + this, ep0VarD);
        return ep0VarD.r().i();
    }

    public abstract im9 g(boolean z, lm9 lm9Var);

    public final String h() {
        String str = (String) this.h.a(ty8.K, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int i(ep0 ep0Var, boolean z) {
        int iA = ep0Var.r().A(((gk3) this.h).u(0));
        return (ep0Var.p() || !z) ? iA : rd9.i(-iA);
    }

    public final ep0 j() {
        ep0 ep0Var;
        synchronized (this.b) {
            ep0Var = this.o;
        }
        return ep0Var;
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }

    public hm9 l(wg1 wg1Var) {
        return new xi3(mq5.w(wg1Var), (byte) 0);
    }

    public boolean m() {
        return this instanceof aj3;
    }

    public final boolean n(ep0 ep0Var) {
        int iIntValue = ((Integer) ((gk3) this.h).a(gk3.w, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return ep0Var.d();
        }
        throw new AssertionError(u06.k(iIntValue, "Unknown mirrorMode: "));
    }

    public final im9 o(cp0 cp0Var, im9 im9Var, im9 im9Var2) {
        mq5 mq5VarV;
        if (im9Var2 != null) {
            mq5VarV = mq5.w(im9Var2);
            mq5VarV.z(ty8.K);
        } else {
            mq5VarV = mq5.v();
        }
        TreeMap treeMap = mq5VarV.X;
        if (this.f.g(gk3.t) || this.f.g(gk3.x)) {
            i30 i30Var = gk3.B;
            if (treeMap.containsKey(i30Var)) {
                mq5VarV.z(i30Var);
            }
        }
        im9 im9Var3 = this.f;
        i30 i30Var2 = gk3.B;
        if (im9Var3.g(i30Var2)) {
            i30 i30Var3 = gk3.z;
            if (treeMap.containsKey(i30Var3) && ((wf7) this.f.d(i30Var2)).b != null) {
                mq5VarV.z(i30Var3);
            }
        }
        i30 i30Var4 = gk3.z;
        if (treeMap.containsKey(i30Var4)) {
            i30 i30Var5 = im9.S;
            if (treeMap.containsKey(i30Var5) && Objects.equals(mq5VarV.d(i30Var5), 1)) {
                mq5VarV.z(i30Var4);
            }
        }
        Iterator it = this.f.c().iterator();
        while (it.hasNext()) {
            wg1.k(mq5VarV, mq5VarV, this.f, (i30) it.next());
        }
        if (im9Var != null) {
            for (i30 i30Var6 : im9Var.c()) {
                if (!i30Var6.a.equals(ty8.K.a)) {
                    wg1.k(mq5VarV, mq5VarV, im9Var, i30Var6);
                }
            }
        }
        if (treeMap.containsKey(gk3.x)) {
            i30 i30Var7 = gk3.t;
            if (treeMap.containsKey(i30Var7)) {
                mq5VarV.z(i30Var7);
            }
        }
        i30 i30Var8 = gk3.B;
        if (treeMap.containsKey(i30Var8)) {
            ((wf7) mq5VarV.d(i30Var8)).getClass();
        }
        o32.z("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.g + ", this = " + this);
        HashSet<o73> hashSet = this.g;
        if (hashSet != null) {
            int i = ub2.a;
            Range range = z30.h;
            mt9 mt9Var = nt9.a;
            sb2 sb2Var = sb2.d;
            for (o73 o73Var : hashSet) {
                if (o73Var instanceof ub2) {
                    sb2Var = null;
                } else if (o73Var instanceof xx2) {
                    range = new Range(0, 0);
                } else if (o73Var instanceof nt9) {
                    mt9Var = null;
                }
            }
            if ((this instanceof lv6) || jp8.m(this)) {
                mq5VarV.y(bk3.s, sb2Var);
            }
            mq5VarV.y(im9.T, range);
            int iOrdinal = mt9Var.ordinal();
            if (iOrdinal == 0) {
                mq5VarV.y(im9.c0, 0);
                mq5VarV.y(im9.d0, 0);
            } else if (iOrdinal == 1) {
                mq5VarV.y(im9.c0, 1);
                mq5VarV.y(im9.d0, 1);
            } else if (iOrdinal == 2) {
                mq5VarV.y(im9.c0, 0);
                mq5VarV.y(im9.d0, 2);
            } else if (iOrdinal == 3) {
                mq5VarV.y(im9.c0, 2);
                mq5VarV.y(im9.d0, 0);
            }
        }
        return t(cp0Var, l(mq5VarV));
    }

    public final void p() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((il9) it.next()).c(this);
        }
    }

    public final void q() {
        int iD = wl1.D(this.d);
        HashSet hashSet = this.a;
        if (iD == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((il9) it.next()).e(this);
            }
        } else {
            if (iD != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((il9) it2.next()).j(this);
            }
        }
    }

    public im9 t(cp0 cp0Var, hm9 hm9Var) {
        return hm9Var.k();
    }

    public void u(int i) {
        B(i);
    }

    public z30 x(wg1 wg1Var) {
        z30 z30Var = this.i;
        if (z30Var == null) {
            w57.p("Attempt to update the implementation options for a use case without attached stream specifications.");
            return null;
        }
        eb2 eb2VarB = z30Var.b();
        eb2VarB.j0 = wg1Var;
        return eb2VarB.a();
    }

    public abstract z30 y(z30 z30Var, z30 z30Var2);

    public abstract void z();

    public void r() {
    }

    public void s() {
    }

    public void v() {
    }

    public void w() {
    }
}
