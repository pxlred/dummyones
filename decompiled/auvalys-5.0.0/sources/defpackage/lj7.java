package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lj7 {
    public ck1 a;
    public zl1 b;
    public Executor c;
    public kd9 d;
    public ro2 e;
    public gu3 f;
    public final aj0 g;
    public boolean h;
    public final ThreadLocal i;
    public final LinkedHashMap j;
    public boolean k;

    public lj7() {
        ir6 ir6Var = new ir6(0, this, lj7.class, "onClosed", "onClosed()V", 0, (byte) 6);
        aj0 aj0Var = new aj0();
        aj0Var.X = ir6Var;
        aj0Var.Y = new AtomicInteger(0);
        aj0Var.Z = new AtomicBoolean(false);
        aj0Var.h0 = new AtomicBoolean(false);
        this.g = aj0Var;
        this.i = new ThreadLocal();
        this.j = new LinkedHashMap();
        this.k = true;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            qi0.p("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public List b(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(r65.g0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(x32.q((k21) entry.getKey()), entry.getValue());
        }
        return ge2.X;
    }

    public abstract gu3 c();

    public vj7 d() {
        throw new ow5(0);
    }

    public final gu3 e() {
        gu3 gu3Var = this.f;
        if (gu3Var != null) {
            return gu3Var;
        }
        tt3.N0("internalTracker");
        throw null;
    }

    public final bs8 f() {
        ro2 ro2Var = this.e;
        if (ro2Var == null) {
            tt3.N0("connectionManager");
            throw null;
        }
        bs8 bs8Var = (bs8) ro2Var.h;
        if (bs8Var != null) {
            return bs8Var;
        }
        qi0.p("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set g() {
        return i81.x1(new ArrayList(j81.r0(le2.X, 10)));
    }

    public LinkedHashMap h() {
        int iG0 = r65.g0(j81.r0(le2.X, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        return new LinkedHashMap(iG0);
    }

    public final boolean i() {
        ro2 ro2Var = this.e;
        if (ro2Var != null) {
            return ((bs8) ro2Var.h) != null;
        }
        tt3.N0("connectionManager");
        throw null;
    }

    public final boolean j() {
        return k() && f().S().i0();
    }

    public final boolean k() {
        ro2 ro2Var = this.e;
        if (ro2Var == null) {
            tt3.N0("connectionManager");
            throw null;
        }
        bz2 bz2Var = (bz2) ro2Var.i;
        if (bz2Var != null) {
            return bz2Var.isOpen();
        }
        return false;
    }

    public final Object l(boolean z, v13 v13Var, fk1 fk1Var) {
        i52.Y(this);
        ro2 ro2Var = this.e;
        if (ro2Var != null) {
            return ((hh1) ro2Var.g).t(z, v13Var, fk1Var);
        }
        tt3.N0("connectionManager");
        throw null;
    }
}
