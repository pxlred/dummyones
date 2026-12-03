package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su6 implements wa4 {
    public final int a;
    public final z44 b;
    public final h13 c;
    public qi1 d;
    public tq8 e;
    public sq8 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public ru6 l;
    public boolean m;
    public long n;
    public long o;
    public long p = rl5.a();
    public boolean q;
    public final /* synthetic */ eq2 r;

    public su6(eq2 eq2Var, int i, z44 z44Var, h13 h13Var) {
        this.r = eq2Var;
        this.a = i;
        this.b = z44Var;
        this.c = h13Var;
    }

    @Override // defpackage.wa4
    public final void a() {
        this.m = true;
    }

    public final void b() {
        sq8 sq8Var = this.f;
        if (sq8Var != null) {
            sq8Var.cancel();
        }
        this.f = null;
        tq8 tq8Var = this.e;
        if (tq8Var != null) {
            tq8Var.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(nk nkVar) {
        boolean zD;
        if (!this.r.X) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(nkVar);
            } finally {
                Trace.endSection();
            }
        } else {
            zD = d(nkVar);
        }
        eh9.J0("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.wa4
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d1  */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(nk nkVar) {
        long j;
        ?? r12;
        int i = this.a;
        long j2 = i;
        eh9.J0("compose:lazy:prefetch:execute:item", j2);
        ja4 ja4Var = (ja4) ((ia4) this.r.Y).b.a();
        if (!this.h) {
            int iA = ja4Var.a();
            if (i >= 0 && i < iA) {
                Object objC = ja4Var.c(i);
                Object obj = this.j;
                if (obj != null && !objC.equals(obj)) {
                    b();
                    return false;
                }
                Object objD = ja4Var.d(i);
                z44 z44Var = this.b;
                f70 f70Var = (f70) z44Var.h0;
                if (z44Var.Z != objD || f70Var == null) {
                    tq5 tq5Var = (tq5) z44Var.Y;
                    Object objG = tq5Var.g(objD);
                    Object obj2 = objG;
                    if (objG == null) {
                        f70 f70Var2 = new f70();
                        f70Var2.e = -1;
                        tq5Var.m(objD, f70Var2);
                        obj2 = f70Var2;
                    }
                    f70Var = (f70) obj2;
                    z44Var.Z = objD;
                    z44Var.h0 = f70Var;
                }
                e();
                long jA = nkVar.a();
                this.n = jA;
                this.p = rl5.a();
                this.o = 0L;
                eh9.J0("compose:lazy:prefetch:available_time_nanos", jA);
                if (e()) {
                    j = 0;
                } else {
                    j = 0;
                    if (g(this.n, f70Var.a + f70Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objC, objD, f70Var);
                        } finally {
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, f70Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        sq8 sq8Var = this.f;
                        if (sq8Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.e = sq8Var.apply();
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        f70Var.c = f70.a(this.o, f70Var.c);
                    } finally {
                    }
                }
                if (!this.k) {
                    if (this.n <= j) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        tq8 tq8Var = this.e;
                        if (tq8Var == null) {
                            throw um2.c("Should precompose before resolving nested prefetch states");
                        }
                        ad7 ad7Var = new ad7();
                        tq8Var.b(new eg(ad7Var, (byte) 5));
                        List list = (List) ad7Var.X;
                        this.l = list != null ? new ru6(this, list) : null;
                        this.k = true;
                    } finally {
                    }
                }
                ru6 ru6Var = this.l;
                if (ru6Var != null) {
                    int i2 = f70Var.e;
                    boolean z = this.m;
                    List[] listArr = ru6Var.b;
                    int i3 = ru6Var.c;
                    List list2 = ru6Var.a;
                    if (i3 < list2.size()) {
                        if (ru6Var.f.h) {
                            jq3.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((xa4) list2.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (ru6Var.c < list2.size()) {
                                try {
                                    if (listArr[ru6Var.c] == null) {
                                        if (nkVar.a() <= j) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = ru6Var.c;
                                        xa4 xa4Var = (xa4) list2.get(i5);
                                        h13 h13Var = xa4Var.a;
                                        va4 va4Var = new va4(xa4Var, xa4Var.d);
                                        h13Var.b(va4Var);
                                        ArrayList arrayList = va4Var.b;
                                        xa4Var.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[ru6Var.c];
                                    list3.getClass();
                                    while (ru6Var.d < list3.size()) {
                                        su6 su6Var = (su6) list3.get(ru6Var.d);
                                        if (z) {
                                            su6 su6Var2 = su6Var != null ? su6Var : null;
                                            if (su6Var2 != null) {
                                                r12 = 1;
                                                su6Var2.m = true;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        ru6Var.e = r12;
                                        if (su6Var.c(nkVar)) {
                                            return r12;
                                        }
                                        ru6Var.d += r12;
                                    }
                                    ru6Var.d = 0;
                                    ru6Var.c++;
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
                ru6 ru6Var2 = this.l;
                if (ru6Var2 != null && ru6Var2.e) {
                    h();
                    eh9.J0("compose:lazy:prefetch:execute:item", j2);
                    ru6 ru6Var3 = this.l;
                    if (ru6Var3 != null) {
                        ru6Var3.e = false;
                    }
                }
                qi1 qi1Var = this.d;
                if (!this.g && qi1Var != null) {
                    if (!g(this.n, f70Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j3 = qi1Var.a;
                        if (this.h) {
                            jq3.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            jq3.a("Request was already measured!");
                        }
                        this.g = true;
                        tq8 tq8Var2 = this.e;
                        if (tq8Var2 == null) {
                            throw um2.c("performComposition() must be called before performMeasure()");
                        }
                        int iD = tq8Var2.d();
                        for (int i6 = 0; i6 < iD; i6++) {
                            tq8Var2.e(i6, j3);
                        }
                        Trace.endSection();
                        h();
                        f70Var.d = f70.a(this.o, f70Var.d);
                        h13 h13Var2 = this.c;
                        if (h13Var2 != null) {
                            h13Var2.b(this);
                        }
                    } finally {
                    }
                }
                ru6 ru6Var4 = this.l;
                if (this.g && this.k && ru6Var4 != null) {
                    List list4 = ru6Var4.a;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((xa4) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = f70Var.e;
                    f70Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((xa4) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        f70Var.d = j;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        sq8 sq8Var;
        return this.i || ((sq8Var = this.f) != null && sq8Var.L());
    }

    public final void f(Object obj, Object obj2, f70 f70Var) {
        sq8 xd5Var;
        sq8 sq8Var = this.f;
        if (sq8Var == null) {
            eq2 eq2Var = this.r;
            v13 v13VarA = ((ia4) eq2Var.Y).a(obj, obj2, this.a);
            c84 c84VarA = ((uq8) eq2Var.Z).a();
            byte b = 28;
            if (c84VarA.X.H()) {
                c84VarA.k(obj, v13VarA, true);
                xd5Var = new xd5(c84VarA, obj, b);
            } else {
                xd5Var = new yq3(c84VarA, obj, b);
            }
            sq8Var = xd5Var;
            this.f = sq8Var;
            this.j = obj;
        }
        this.q = false;
        while (!sq8Var.L() && !this.q) {
            sq8Var.c(new nv5(this, f70Var, (byte) 1));
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            f70Var.b = f70.a(j, f70Var.b);
        } else {
            f70Var.a = f70.a(j, f70Var.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long jA = rl5.a();
        long jB = fa9.b(jA, this.p);
        long j = jB >> 1;
        ww1 ww1Var = ta2.Y;
        if ((((int) jB) & 1) != 0) {
            j = j > 9223372036854L ? Long.MAX_VALUE : j < -9223372036854L ? Long.MIN_VALUE : j * 1000000;
        }
        this.o = j;
        long j2 = this.n - j;
        this.n = j2;
        this.p = jA;
        eh9.J0("compose:lazy:prefetch:available_time_nanos", j2);
    }

    public final String toString() {
        qi1 qi1Var = this.d;
        boolean zE = e();
        boolean z = this.g;
        boolean z2 = this.h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(qi1Var);
        sb.append(", isComposed = ");
        u06.C(sb, zE, ", isMeasured = ", z, ", isCanceled = ");
        return u06.t(sb, z2, " }");
    }
}
