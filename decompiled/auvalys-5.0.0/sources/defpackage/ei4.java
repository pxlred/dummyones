package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ei4 {
    public final boolean b;
    public final ru9 d;
    public int e;
    public boolean f;
    public boolean g;
    public oh4 i;
    public final sj8 j;
    public n85 a = new n85((byte) 11);
    public eq c = new eq((byte) 24);
    public final ArrayList h = new ArrayList();

    public ei4(bi4 bi4Var, boolean z) {
        this.b = z;
        this.d = new ru9(bi4Var);
        oh4 oh4Var = oh4.Y;
        this.i = oh4Var;
        this.j = k75.k(oh4Var);
    }

    public final void a(ai4 ai4Var) {
        zh4 sw1Var;
        di4 di4Var;
        bi4 bi4Var;
        ai4Var.getClass();
        c("addObserver");
        oh4 oh4Var = this.i;
        oh4 oh4Var2 = oh4.X;
        if (oh4Var != oh4Var2) {
            oh4Var2 = oh4.Y;
        }
        di4 di4Var2 = new di4();
        di4Var2.a = oh4Var2;
        HashMap map = ni4.a;
        boolean z = ai4Var instanceof zh4;
        boolean z2 = ai4Var instanceof qw1;
        byte b = 2;
        Object obj = null;
        if (z && z2) {
            sw1Var = new sw1((qw1) ai4Var, (zh4) ai4Var, b);
        } else if (z2) {
            sw1Var = new sw1((qw1) ai4Var, obj, b);
        } else if (z) {
            sw1Var = (zh4) ai4Var;
        } else {
            Class<?> cls = ai4Var.getClass();
            if (ni4.b(cls) == 2) {
                Object obj2 = ni4.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    ni4.a((Constructor) list.get(0), ai4Var);
                    throw null;
                }
                int size = list.size();
                h33[] h33VarArr = new h33[size];
                if (size > 0) {
                    ni4.a((Constructor) list.get(0), ai4Var);
                    throw null;
                }
                sw1Var = new pc7(h33VarArr, b);
            } else {
                sw1Var = new sw1(ai4Var);
            }
        }
        di4Var2.b = sw1Var;
        eq eqVar = this.c;
        eqVar.getClass();
        tq5 tq5Var = (tq5) eqVar.Y;
        pn2 pn2Var = (pn2) tq5Var.g(ai4Var);
        if (pn2Var != null) {
            di4Var = pn2Var.Y;
        } else {
            pn2 pn2Var2 = new pn2(ai4Var, di4Var2);
            tq5Var.m(ai4Var, pn2Var2);
            pn2 pn2Var3 = (pn2) eqVar.h0;
            if (pn2Var3 == null) {
                eqVar.Z = pn2Var2;
                eqVar.h0 = pn2Var2;
            } else {
                pn2Var3.Z = pn2Var2;
                pn2Var2.h0 = pn2Var3;
                eqVar.h0 = pn2Var2;
            }
            di4Var = null;
        }
        if (di4Var == null && (bi4Var = (bi4) ((WeakReference) this.d.a).get()) != null) {
            b = (this.e != 0 || this.f) ? (byte) 1 : (byte) 0;
            oh4 oh4VarB = b(ai4Var);
            this.e++;
            while (di4Var2.a.compareTo(oh4VarB) < 0) {
                eq eqVar2 = this.c;
                eqVar2.getClass();
                if (!((tq5) eqVar2.Y).c(ai4Var)) {
                    break;
                }
                oh4 oh4Var3 = di4Var2.a;
                ArrayList arrayList = this.h;
                arrayList.add(oh4Var3);
                lh4 lh4Var = nh4.Companion;
                oh4 oh4Var4 = di4Var2.a;
                lh4Var.getClass();
                oh4Var4.getClass();
                int iOrdinal = oh4Var4.ordinal();
                nh4 nh4Var = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : nh4.ON_RESUME : nh4.ON_START : nh4.ON_CREATE;
                if (nh4Var == null) {
                    df5.r("no event up from ", di4Var2.a);
                    return;
                } else {
                    di4Var2.a(bi4Var, nh4Var);
                    n81.z0(arrayList);
                    oh4VarB = b(ai4Var);
                }
            }
            if (b == 0) {
                g();
            }
            this.e--;
        }
    }

    public final oh4 b(ai4 ai4Var) {
        eq eqVar = this.c;
        eqVar.getClass();
        ai4Var.getClass();
        pn2 pn2Var = (pn2) ((tq5) eqVar.Y).g(ai4Var);
        pn2 pn2Var2 = pn2Var != null ? pn2Var.h0 : null;
        oh4 oh4Var = pn2Var2 != null ? pn2Var2.Y.a : null;
        ArrayList arrayList = this.h;
        oh4 oh4Var2 = arrayList.isEmpty() ? null : (oh4) arrayList.get(arrayList.size() - 1);
        oh4 oh4Var3 = this.i;
        if (oh4Var == null || oh4Var.compareTo(oh4Var3) >= 0) {
            oh4Var = oh4Var3;
        }
        return (oh4Var2 == null || oh4Var2.compareTo(oh4Var) >= 0) ? oh4Var : oh4Var2;
    }

    public final void c(String str) {
        if (this.b) {
            ts.p().getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            w57.d(u06.n("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(nh4 nh4Var) {
        nh4Var.getClass();
        c("handleLifecycleEvent");
        e(nh4Var.a());
    }

    public final void e(oh4 oh4Var) {
        if (this.i == oh4Var) {
            return;
        }
        bi4 bi4Var = (bi4) ((WeakReference) this.d.a).get();
        oh4 oh4Var2 = this.i;
        oh4 oh4Var3 = oh4.Y;
        oh4 oh4Var4 = oh4.X;
        if (oh4Var2 == oh4Var3 && oh4Var == oh4Var4) {
            throw new IllegalStateException(("State must be at least '" + oh4.Z + "' to be moved to '" + oh4Var + "' in component " + bi4Var).toString());
        }
        if (oh4Var2 == oh4Var4 && oh4Var2 != oh4Var) {
            throw new IllegalStateException(("State is '" + oh4Var4 + "' and cannot be moved to `" + oh4Var + "` in component " + bi4Var).toString());
        }
        this.i = oh4Var;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        g();
        this.f = false;
        if (this.i == oh4Var4) {
            this.c = new eq((byte) 24);
        }
    }

    public final void f(ai4 ai4Var) {
        ai4Var.getClass();
        c("removeObserver");
        eq eqVar = this.c;
        eqVar.getClass();
        pn2 pn2Var = (pn2) ((tq5) eqVar.Y).k(ai4Var);
        if (pn2Var == null) {
            return;
        }
        pn2 pn2Var2 = pn2Var.h0;
        pn2 pn2Var3 = pn2Var.Z;
        if (pn2Var2 == null) {
            eqVar.Z = pn2Var3;
        } else {
            pn2Var2.Z = pn2Var3;
        }
        pn2 pn2Var4 = pn2Var.Z;
        if (pn2Var4 == null) {
            eqVar.h0 = pn2Var2;
        } else {
            pn2Var4.h0 = pn2Var2;
        }
        pn2Var.i0 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r7.g = false;
        r7.j.m(r7.i);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        Object obj = ((WeakReference) this.d.a).get();
        if (obj == null) {
            qi0.p("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final bi4 bi4Var = (bi4) obj;
        while (true) {
            eq eqVar = this.c;
            final byte b = 0;
            if (((tq5) eqVar.Y).e == 0) {
                break;
            }
            pn2 pn2Var = (pn2) eqVar.Z;
            if (pn2Var == null) {
                w57.n("Collection is empty.");
                return;
            }
            oh4 oh4Var = pn2Var.Y.a;
            pn2 pn2Var2 = (pn2) eqVar.h0;
            if (pn2Var2 == null) {
                w57.n("Collection is empty.");
                return;
            }
            oh4 oh4Var2 = pn2Var2.Y.a;
            if (oh4Var == oh4Var2 && this.i == oh4Var2) {
                break;
            }
            this.g = false;
            oh4 oh4Var3 = this.i;
            if (pn2Var == null) {
                w57.n("Collection is empty.");
                return;
            }
            if (oh4Var3.compareTo(oh4Var) < 0) {
                eq eqVar2 = this.c;
                h13 h13Var = new h13(this) { // from class: ci4
                    public final /* synthetic */ ei4 Y;

                    {
                        this.Y = this;
                    }

                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b2 = b;
                        dj9 dj9Var = dj9.a;
                        bi4 bi4Var2 = bi4Var;
                        ei4 ei4Var = this.Y;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b2) {
                            case 0:
                                entry.getClass();
                                ai4 ai4Var = (ai4) entry.getKey();
                                di4 di4Var = (di4) entry.getValue();
                                while (true) {
                                    oh4 oh4Var4 = di4Var.a;
                                    oh4 oh4Var5 = ei4Var.i;
                                    ArrayList arrayList = ei4Var.h;
                                    if (oh4Var4.compareTo(oh4Var5) > 0 && !ei4Var.g) {
                                        eq eqVar3 = ei4Var.c;
                                        eqVar3.getClass();
                                        ai4Var.getClass();
                                        if (!((tq5) eqVar3.Y).c(ai4Var)) {
                                            break;
                                        } else {
                                            lh4 lh4Var = nh4.Companion;
                                            oh4 oh4Var6 = di4Var.a;
                                            lh4Var.getClass();
                                            oh4Var6.getClass();
                                            int iOrdinal = oh4Var6.ordinal();
                                            nh4 nh4Var = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : nh4.ON_PAUSE : nh4.ON_STOP : nh4.ON_DESTROY;
                                            if (nh4Var == null) {
                                                df5.l("no event down from ", di4Var.a);
                                                break;
                                            } else {
                                                arrayList.add(nh4Var.a());
                                                di4Var.a(bi4Var2, nh4Var);
                                                n81.z0(arrayList);
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                entry.getClass();
                                ai4 ai4Var2 = (ai4) entry.getKey();
                                di4 di4Var2 = (di4) entry.getValue();
                                while (true) {
                                    oh4 oh4Var7 = di4Var2.a;
                                    oh4 oh4Var8 = ei4Var.i;
                                    ArrayList arrayList2 = ei4Var.h;
                                    if (oh4Var7.compareTo(oh4Var8) < 0 && !ei4Var.g) {
                                        eq eqVar4 = ei4Var.c;
                                        eqVar4.getClass();
                                        ai4Var2.getClass();
                                        if (!((tq5) eqVar4.Y).c(ai4Var2)) {
                                            break;
                                        } else {
                                            arrayList2.add(di4Var2.a);
                                            lh4 lh4Var2 = nh4.Companion;
                                            oh4 oh4Var9 = di4Var2.a;
                                            lh4Var2.getClass();
                                            oh4Var9.getClass();
                                            int iOrdinal2 = oh4Var9.ordinal();
                                            nh4 nh4Var2 = iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : nh4.ON_RESUME : nh4.ON_START : nh4.ON_CREATE;
                                            if (nh4Var2 == null) {
                                                df5.l("no event up from ", di4Var2.a);
                                                break;
                                            } else {
                                                di4Var2.a(bi4Var2, nh4Var2);
                                                n81.z0(arrayList2);
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                        return null;
                    }
                };
                eqVar2.getClass();
                for (pn2 pn2Var3 = (pn2) eqVar2.h0; pn2Var3 != null; pn2Var3 = pn2Var3.h0) {
                    if (!pn2Var3.i0) {
                        h13Var.b(pn2Var3);
                    }
                }
            }
            pn2 pn2Var4 = (pn2) this.c.h0;
            if (!this.g && pn2Var4 != null && this.i.compareTo(pn2Var4.Y.a) > 0) {
                eq eqVar3 = this.c;
                final byte b2 = 1;
                h13 h13Var2 = new h13(this) { // from class: ci4
                    public final /* synthetic */ ei4 Y;

                    {
                        this.Y = this;
                    }

                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b22 = b2;
                        dj9 dj9Var = dj9.a;
                        bi4 bi4Var2 = bi4Var;
                        ei4 ei4Var = this.Y;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b22) {
                            case 0:
                                entry.getClass();
                                ai4 ai4Var = (ai4) entry.getKey();
                                di4 di4Var = (di4) entry.getValue();
                                while (true) {
                                    oh4 oh4Var4 = di4Var.a;
                                    oh4 oh4Var5 = ei4Var.i;
                                    ArrayList arrayList = ei4Var.h;
                                    if (oh4Var4.compareTo(oh4Var5) > 0 && !ei4Var.g) {
                                        eq eqVar32 = ei4Var.c;
                                        eqVar32.getClass();
                                        ai4Var.getClass();
                                        if (!((tq5) eqVar32.Y).c(ai4Var)) {
                                            break;
                                        } else {
                                            lh4 lh4Var = nh4.Companion;
                                            oh4 oh4Var6 = di4Var.a;
                                            lh4Var.getClass();
                                            oh4Var6.getClass();
                                            int iOrdinal = oh4Var6.ordinal();
                                            nh4 nh4Var = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : nh4.ON_PAUSE : nh4.ON_STOP : nh4.ON_DESTROY;
                                            if (nh4Var == null) {
                                                df5.l("no event down from ", di4Var.a);
                                                break;
                                            } else {
                                                arrayList.add(nh4Var.a());
                                                di4Var.a(bi4Var2, nh4Var);
                                                n81.z0(arrayList);
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                entry.getClass();
                                ai4 ai4Var2 = (ai4) entry.getKey();
                                di4 di4Var2 = (di4) entry.getValue();
                                while (true) {
                                    oh4 oh4Var7 = di4Var2.a;
                                    oh4 oh4Var8 = ei4Var.i;
                                    ArrayList arrayList2 = ei4Var.h;
                                    if (oh4Var7.compareTo(oh4Var8) < 0 && !ei4Var.g) {
                                        eq eqVar4 = ei4Var.c;
                                        eqVar4.getClass();
                                        ai4Var2.getClass();
                                        if (!((tq5) eqVar4.Y).c(ai4Var2)) {
                                            break;
                                        } else {
                                            arrayList2.add(di4Var2.a);
                                            lh4 lh4Var2 = nh4.Companion;
                                            oh4 oh4Var9 = di4Var2.a;
                                            lh4Var2.getClass();
                                            oh4Var9.getClass();
                                            int iOrdinal2 = oh4Var9.ordinal();
                                            nh4 nh4Var2 = iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : nh4.ON_RESUME : nh4.ON_START : nh4.ON_CREATE;
                                            if (nh4Var2 == null) {
                                                df5.l("no event up from ", di4Var2.a);
                                                break;
                                            } else {
                                                di4Var2.a(bi4Var2, nh4Var2);
                                                n81.z0(arrayList2);
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                        return null;
                    }
                };
                eqVar3.getClass();
                for (pn2 pn2Var5 = (pn2) eqVar3.Z; pn2Var5 != null; pn2Var5 = pn2Var5.Z) {
                    if (!pn2Var5.i0) {
                        h13Var2.b(pn2Var5);
                    }
                }
            }
        }
    }
}
