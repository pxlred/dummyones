package defpackage;

import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fv9 {
    public final lv9 a;
    public is0 b;

    public fv9(lv9 lv9Var) {
        this.a = lv9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kv9 kv9Var, fk1 fk1Var) {
        dv9 dv9Var;
        Surface surface;
        ly2 ly2Var;
        Throwable th;
        ArrayList arrayList;
        kv9 kv9Var2;
        if (fk1Var instanceof dv9) {
            dv9Var = (dv9) fk1Var;
            int i = dv9Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dv9Var.m0 = i - Integer.MIN_VALUE;
            } else {
                dv9Var = new dv9(this, fk1Var);
            }
        }
        Object obj = dv9Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = dv9Var.m0;
        int i3 = 0;
        if (i2 == 0) {
            x32.R(obj);
            is0 is0Var = this.b;
            if (is0Var != null && (surface = (Surface) kv9Var.c().a()) != null) {
                ly2Var = new ly2(surface, this.a, new qg8((Object) kv9Var, (byte) 18));
                try {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList2;
                    }
                    try {
                        u29 u29Var = new u29(is0Var, ly2Var, arrayList2, kv9Var, null);
                        dv9Var.h0 = kv9Var;
                        dv9Var.i0 = ly2Var;
                        dv9Var.j0 = arrayList2;
                        dv9Var.m0 = 1;
                        if (r55.G(u29Var, dv9Var) == jm1Var) {
                            return jm1Var;
                        }
                        arrayList = arrayList2;
                        kv9Var2 = kv9Var;
                        synchronized (arrayList) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        arrayList = arrayList2;
                        kv9Var = kv9Var;
                        synchronized (arrayList) {
                        }
                    }
                } finally {
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = dv9Var.j0;
            ly2 ly2Var2 = dv9Var.i0;
            kv9 kv9Var3 = dv9Var.h0;
            try {
                x32.R(obj);
                ly2Var = ly2Var2;
                kv9Var2 = kv9Var3;
                synchronized (arrayList) {
                    try {
                        int size = arrayList.size();
                        while (i3 < size) {
                            kv9Var2.b((ws0) arrayList.get(i3));
                            i3++;
                        }
                        arrayList.clear();
                    } finally {
                    }
                }
                r55.D(ly2Var, null);
            } catch (Throwable th4) {
                th = th4;
                ly2Var = ly2Var2;
                kv9Var = kv9Var3;
                synchronized (arrayList) {
                    try {
                        int size2 = arrayList.size();
                        while (i3 < size2) {
                            kv9Var.b((ws0) arrayList.get(i3));
                            i3++;
                        }
                        arrayList.clear();
                    } finally {
                    }
                }
                throw th;
            }
        }
        return dj9.a;
    }
}
