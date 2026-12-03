package defpackage;

import android.os.Trace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fe7 {
    public Object a;
    public Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Serializable k;

    public fe7() {
        dr5 dr5Var = new dr5(new he7[16]);
        this.c = dr5Var;
        uq5 uq5Var = lp7.a;
        this.g = new uq5();
        this.d = dr5Var;
        this.e = new dr5(new Object[16]);
        this.f = new dr5(new f13[16]);
    }

    public static final boolean f(he7 he7Var, dr5 dr5Var) {
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ge7 ge7VarA = ((he7) objArr[i2]).a();
            if (ge7VarA instanceof u96) {
                dr5 dr5Var2 = ((u96) ge7VarA).Y;
                if (dr5Var2.j(he7Var) || f(he7Var, dr5Var2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a() {
        this.a = null;
        this.b = null;
        dr5 dr5Var = (dr5) this.c;
        dr5Var.g();
        ((uq5) this.g).b();
        this.d = dr5Var;
        ((dr5) this.e).g();
        ((dr5) this.f).g();
        this.h = null;
        this.j = null;
        this.k = null;
    }

    public void b() {
        Set set = (Set) this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ge7 ge7Var = (ge7) it.next();
                it.remove();
                ge7Var.b();
            }
        } finally {
            Trace.endSection();
        }
    }

    public void c() {
        dr5 dr5Var = (dr5) this.c;
        dr5 dr5Var2 = (dr5) this.e;
        Set set = (Set) this.a;
        if (set == null) {
            return;
        }
        this.i = null;
        byte b = 26;
        if (dr5Var2.Z != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                uq5 uq5Var = (uq5) this.h;
                int i = dr5Var2.Z;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = dr5Var2.X[i];
                    try {
                        if (obj instanceof he7) {
                            ge7 ge7VarA = ((he7) obj).a();
                            set.remove(ge7VarA);
                            ge7VarA.f();
                        }
                        if (obj instanceof se1) {
                            if (uq5Var == null || !uq5Var.c(obj)) {
                                ((se1) obj).b();
                            } else {
                                ((se1) obj).a();
                            }
                        }
                    } catch (Throwable th) {
                        dg1 dg1Var = (dg1) this.b;
                        if (dg1Var != null) {
                            sd0.t0(th, new r4(dg1Var, obj, b));
                        }
                        throw th;
                    }
                }
            } finally {
                Trace.endSection();
            }
        }
        if (dr5Var.Z != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = (Set) this.a;
                if (set2 != null) {
                    Object[] objArr = dr5Var.X;
                    int i2 = dr5Var.Z;
                    for (int i3 = 0; i3 < i2; i3++) {
                        he7 he7Var = (he7) objArr[i3];
                        ge7 ge7VarA2 = he7Var.a();
                        set2.remove(ge7VarA2);
                        try {
                            ge7VarA2.i();
                        } catch (Throwable th2) {
                            dg1 dg1Var2 = (dg1) this.b;
                            if (dg1Var2 != null) {
                                sd0.t0(th2, new r4(dg1Var2, he7Var, b));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void d() {
        dr5 dr5Var = (dr5) this.f;
        if (dr5Var.Z != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = dr5Var.X;
                int i = dr5Var.Z;
                for (int i2 = 0; i2 < i; i2++) {
                    ((f13) objArr[i2]).a();
                }
                dr5Var.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void e(he7 he7Var) {
        dr5 dr5Var = (dr5) this.c;
        if (!((uq5) this.g).c(he7Var)) {
            uq5 uq5Var = (uq5) this.i;
            if (uq5Var == null || !uq5Var.c(he7Var)) {
                ((dr5) this.e).b(he7Var);
                return;
            }
            return;
        }
        ((uq5) this.g).l(he7Var);
        if (!((dr5) this.d).j(he7Var) && !dr5Var.j(he7Var)) {
            f(he7Var, dr5Var);
        }
        Set set = (Set) this.a;
        if (set == null) {
            return;
        }
        set.add(he7Var.a());
    }

    public void g(Set set, dg1 dg1Var) {
        a();
        this.a = set;
        this.b = dg1Var;
    }

    public void h(he7 he7Var) {
        ((dr5) this.d).b(he7Var);
        ((uq5) this.g).a(he7Var);
    }

    public fe7(String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, String str12, c87 c87Var, String str13, String str14, String str15, ArrayList arrayList, String str16, ArrayList arrayList2) {
        str3.getClass();
        c87Var.getClass();
        this.a = str6;
        this.b = str7;
        this.c = str8;
        this.d = str9;
        this.e = str11;
        this.f = str12;
        this.g = c87Var;
        this.h = str13;
        this.i = str14;
        this.j = str15;
        this.k = str16;
    }
}
