package defpackage;

import ai.onnxruntime.R;
import android.net.Uri;
import android.os.Bundle;
import com.auvalys.music.playback.PlaybackService;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j27 {
    public final PlaybackService a;
    public final bq b;
    public final im1 c;
    public final eg6 d;
    public final aj0 e;
    public final r81 f;
    public final qy7 g;
    public a27 h;
    public int i;
    public yi8 j;
    public String k;
    public my5 l;
    public int m;
    public yi8 n;
    public yi8 o;
    public volatile boolean p;
    public int[] q;
    public yi8 r;
    public int s;
    public boolean t;
    public int u;

    public j27(PlaybackService playbackService, bq bqVar, ck1 ck1Var, eg6 eg6Var) {
        ck1Var.getClass();
        this.a = playbackService;
        this.b = bqVar;
        this.c = ck1Var;
        this.d = eg6Var;
        this.e = bqVar.e;
        File file = new File(playbackService.getFilesDir(), "queue");
        r81 r81Var = new r81();
        r81Var.X = file;
        r81Var.Y = o32.e(new n07((byte) 8));
        r81Var.Z = new File(file, "queue.json");
        r81Var.h0 = new File(file, "state.json");
        r81Var.i0 = new File(file, "similar.json");
        this.f = r81Var;
        this.g = new qy7();
        x57 x57Var = y57.X;
        this.m = -1;
        this.u = -1;
    }

    public static int e(co7 co7Var, io7 io7Var) {
        List list = co7Var.a;
        if (io7Var != null) {
            int i = io7Var.a;
            String str = io7Var.b;
            int i2 = -1;
            if (str != null) {
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (tt3.o0(((zn7) it.next()).a, str)) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
            }
            int size = list.size();
            if (i >= 0 && i < size && tt3.o0(((zn7) list.get(i)).a, str)) {
                return i;
            }
            if (i2 >= 0) {
                return i2;
            }
        }
        return 0;
    }

    public final void a(int i, boolean z) {
        sj8 sj8Var = yf6.a;
        sj8 sj8Var2 = yf6.g;
        List list = (List) sj8Var2.getValue();
        fc5 fc5Var = (fc5) i81.M0(i, list);
        if (fc5Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r55.l0();
                throw null;
            }
            if (i2 != i) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
        sj8Var2.getClass();
        sj8Var2.n(null, arrayList);
        d(r55.Y(fc5Var), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0096 -> B:31:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(h13 h13Var, fk1 fk1Var) {
        c27 c27Var;
        int i;
        h13 h13Var2;
        int i2;
        int i3;
        h13 h13Var3;
        int i4;
        if (fk1Var instanceof c27) {
            c27Var = (c27) fk1Var;
            int i5 = c27Var.n0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c27Var.n0 = i5 - Integer.MIN_VALUE;
            } else {
                c27Var = new c27(this, fk1Var);
            }
        }
        Object obj = c27Var.l0;
        int i6 = c27Var.n0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i6 == 0) {
            x32.R(obj);
            i = 4;
            h13Var2 = h13Var;
            i2 = 0;
            if (i2 < i) {
            }
            return null;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = c27Var.j0;
            int i8 = c27Var.i0;
            h13 h13Var4 = c27Var.h0;
            x32.R(obj);
            i = i8;
            h13Var2 = h13Var4;
            i2 = i7 + 1;
            if (i2 < i) {
                wk6 wk6Var = new wk6(h13Var2, ek1Var, b);
                c27Var.h0 = h13Var2;
                c27Var.i0 = i;
                c27Var.j0 = i2;
                c27Var.k0 = i2;
                c27Var.n0 = 1;
                Object objX = c0a.x(15000L, wk6Var, c27Var);
                if (objX != jm1Var) {
                    i4 = i;
                    obj = objX;
                    h13Var3 = h13Var2;
                    i3 = i2;
                    if (obj == null) {
                        return obj;
                    }
                    fv5 fv5Var = fv5.a;
                    if (((su5) fv5.b.getValue()).a) {
                        c27Var.h0 = h13Var3;
                        c27Var.i0 = i4;
                        c27Var.j0 = i3;
                        c27Var.k0 = i2;
                        c27Var.n0 = 2;
                        if (s38.z0((i2 + 1) * 600, c27Var) != jm1Var) {
                            i7 = i3;
                            i = i4;
                            h13Var2 = h13Var3;
                            i2 = i7 + 1;
                            if (i2 < i) {
                            }
                        }
                    }
                }
                return jm1Var;
            }
            return null;
        }
        i2 = c27Var.k0;
        i3 = c27Var.j0;
        i4 = c27Var.i0;
        h13Var3 = c27Var.h0;
        x32.R(obj);
        if (obj == null) {
        }
    }

    public final ArrayList c(List list) {
        du6 du6Var = dg6.O;
        aj0 aj0Var = this.e;
        boolean zBooleanValue = ((Boolean) aj0Var.T0(du6Var)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) aj0Var.T0(dg6.P)).booleanValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            oc9 oc9Var = (oc9) obj;
            if (!zBooleanValue || !oc9Var.g) {
                if (!zBooleanValue2 || !oc9Var.h) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void d(List list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        w();
        el2 el2Var = (el2) this.d.a();
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n72.f0(n72.O((fc5) it.next()), "queue_origin", "added"));
        }
        if (el2Var.O0() == 0) {
            s(new r27(arrayList, 0, 0L, null, Boolean.FALSE, null, false, 236));
            return;
        }
        if (((Boolean) this.e.T0(dg6.z)).booleanValue()) {
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((fc5) obj).a);
            }
            Set setX1 = i81.x1(arrayList2);
            el2 el2Var2 = (el2) this.d.a();
            for (int iO0 = el2Var2.O0() - 1; -1 < iO0; iO0--) {
                if (iO0 != el2Var2.m0() && setX1.contains(el2Var2.M0(iO0).a)) {
                    el2Var2.O(iO0);
                }
            }
        }
        int iM0 = el2Var.m0();
        if (z) {
            u02.s0 = new gr3(iM0);
            try {
                el2Var.Z(iM0 + 1, arrayList);
                u02.s0 = null;
            } finally {
            }
        } else {
            u02.s0 = jr3.a;
            try {
                el2Var.Z(el2Var.O0(), arrayList);
            } finally {
            }
        }
        if (el2Var.i() == 1) {
            el2Var.c();
        }
        if (el2Var.i() == 4) {
            el2Var.c0();
            el2Var.V(true);
        }
        r();
    }

    public final void f(boolean z) {
        el2 el2Var = (el2) this.d.a();
        if (el2Var.O0() == 0) {
            return;
        }
        du6 du6Var = dg6.p;
        aj0 aj0Var = this.e;
        if (((Boolean) aj0Var.T0(du6Var)).booleanValue() && !z) {
            el2Var.B1();
            if (el2Var.H == 2 && ((Boolean) aj0Var.T0(dg6.t)).booleanValue()) {
                return;
            }
            int iO = o();
            a27 a27Var = this.h;
            im1 im1Var = this.c;
            if (a27Var != null && a27Var.a() != null && iO <= 4 && !a27Var.c && a27Var.a < 3) {
                String strA = a27Var.a();
                if (strA == null) {
                    return;
                }
                int i = this.i;
                a27Var.c = true;
                this.j = rr5.Y(im1Var, null, null, new pd3(a27Var, this, i, strA, (ek1) null), 3);
                return;
            }
            if (iO == 0) {
                el2Var.B1();
                if (el2Var.H == 0) {
                    if (a27Var == null || a27Var.a() == null || a27Var.a >= 3) {
                        if (!((List) yf6.g.getValue()).isEmpty()) {
                            a(0, false);
                            return;
                        }
                        fc5 fc5VarA = el2Var.a();
                        if (fc5VarA == null || n72.H(fc5VarA) || !((Boolean) aj0Var.T0(dg6.r)).booleanValue()) {
                            return;
                        }
                        if ((a27Var instanceof z17) && ((z17) a27Var).c) {
                            return;
                        }
                        int i2 = this.i;
                        String str = fc5VarA.a;
                        str.getClass();
                        z17 z17Var = new z17(str, null, null);
                        z17Var.c = true;
                        this.h = z17Var;
                        this.j = rr5.Y(im1Var, null, null, new pa1(this, fc5VarA, z17Var, i2, (ek1) null), 3);
                    }
                }
            }
        }
    }

    public final void g(int i, int i2) {
        el2 el2Var = (el2) this.d.a();
        ArrayList arrayList = new ArrayList(l());
        if (i < 0 || i >= arrayList.size() || i2 < 0 || i2 >= arrayList.size() || i == i2) {
            return;
        }
        w();
        el2Var.B1();
        if (el2Var.I) {
            arrayList.add(i2, Integer.valueOf(((Number) arrayList.remove(i)).intValue()));
            el2Var.r1(new t47(i81.r1(arrayList), y57.X));
        } else {
            el2Var.r0(((Number) arrayList.get(i)).intValue(), ((Number) arrayList.get(i2)).intValue());
        }
        r();
    }

    public final void h() {
        this.i++;
        this.h = null;
        yi8 yi8Var = this.j;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [ge2] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.ArrayList] */
    public final void i(List list, boolean z, Integer num) {
        ?? arrayList;
        String string;
        String string2;
        el2 el2Var = (el2) this.d.a();
        int iO0 = el2Var.O0();
        if (iO0 < 3) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(iO0);
        int i = 0;
        while (true) {
            String string3 = null;
            if (i >= iO0) {
                break;
            }
            fc5 fc5VarM0 = el2Var.M0(i);
            fc5VarM0.getClass();
            String str = fc5VarM0.a;
            str.getClass();
            CharSequence charSequence = fc5VarM0.d.a;
            String string4 = charSequence != null ? charSequence.toString() : null;
            Bundle bundle = fc5VarM0.d.J;
            if (bundle == null || (string2 = bundle.getString("artist_names")) == null) {
                CharSequence charSequence2 = fc5VarM0.d.b;
                if (charSequence2 == null || (string = charSequence2.toString()) == null) {
                    arrayList = 0;
                } else {
                    List listS0 = rp8.s0(string, new String[]{", "}, 6);
                    arrayList = new ArrayList();
                    for (Object obj : listS0) {
                        if (!rp8.e0((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = ge2.X;
                }
            } else {
                List listR0 = rp8.r0(string2, new char[]{31});
                arrayList = new ArrayList();
                for (Object obj2 : listR0) {
                    if (!rp8.e0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
            }
            Bundle bundle2 = fc5VarM0.d.J;
            if (bundle2 != null) {
                string3 = bundle2.getString("queue_origin");
            }
            arrayList2.add(new rk5(str, string4, arrayList, true ^ tt3.o0(string3, "added")));
            i++;
        }
        int i2 = this.s + 1;
        this.s = i2;
        int iM0 = el2Var.m0();
        uk5 uk5Var = uk5.a;
        int i3 = uk5.h;
        yi8 yi8Var = this.r;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.r = rr5.Y(this.c, null, null, new e27(this, i2, iO0, iM0, arrayList2, i3, list, z, num, null), 3);
    }

    public final void j(int i) {
        this.t = false;
        this.u = -1;
        List listY = r55.Y(Integer.valueOf(i));
        du6 du6Var = dg6.a;
        i(listY, ((Boolean) this.e.T0(dg6.y)).booleanValue(), null);
    }

    public final void k() {
        List listL;
        int iIndexOf;
        el2 el2Var = (el2) this.d.a();
        el2Var.B1();
        if (!el2Var.I || this.t || (iIndexOf = (listL = l()).indexOf(Integer.valueOf(el2Var.m0()))) < 0) {
            return;
        }
        int iMin = Math.min(listL.size(), iIndexOf + 2);
        if (listL.size() - iMin < 2) {
            return;
        }
        i(i81.s1(listL.subList(0, iMin)), ((Boolean) this.e.T0(dg6.y)).booleanValue(), null);
    }

    public final List l() {
        el2 el2Var = (el2) this.d.a();
        la9 la9VarV0 = el2Var.v0();
        la9VarV0.getClass();
        if (la9VarV0.p()) {
            return ge2.X;
        }
        el2Var.B1();
        boolean z = el2Var.I;
        ArrayList arrayList = new ArrayList(la9VarV0.o());
        for (int iA = la9VarV0.a(z); iA != -1 && arrayList.size() < la9VarV0.o(); iA = la9VarV0.e(iA, 0, z)) {
            arrayList.add(Integer.valueOf(iA));
        }
        return arrayList;
    }

    public final HashSet m() {
        el2 el2Var = (el2) this.d.a();
        ps3 ps3VarN0 = v62.n0(0, el2Var.O0());
        HashSet hashSet = new HashSet();
        Iterator it = ps3VarN0.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                return hashSet;
            }
            hashSet.add(el2Var.M0(os3Var.nextInt()).a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, fk1 fk1Var) {
        f27 f27Var;
        x17 x17Var;
        ArrayList arrayList;
        String str2;
        x17 x17Var2;
        List list;
        ArrayList arrayList2;
        int size;
        List list2;
        ArrayList arrayList3;
        if (fk1Var instanceof f27) {
            f27Var = (f27) fk1Var;
            int i = f27Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f27Var.l0 = i - Integer.MIN_VALUE;
            } else {
                f27Var = new f27(this, fk1Var);
            }
        }
        Object objB = f27Var.j0;
        int i2 = f27Var.l0;
        int i3 = 0;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            h13 d27Var = new d27(this, str, z ? 1 : 0, b2);
            f27Var.h0 = str;
            f27Var.l0 = 1;
            objB = b(d27Var, f27Var);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            str = f27Var.h0;
            x32.R(objB);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x17Var2 = f27Var.i0;
                x32.R(objB);
                list2 = (List) objB;
                if (list2 == null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        n81.v0(arrayList4, ((m38) it.next()).b);
                    }
                    arrayList3 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList4.get(i4);
                        i4++;
                        if (obj2 instanceof oc9) {
                            arrayList3.add(obj2);
                        }
                    }
                } else {
                    arrayList3 = null;
                }
                x17Var = x17Var2;
                arrayList = arrayList3;
                List list3 = ge2.X;
                List list4 = arrayList;
                if (arrayList == null) {
                    list4 = list3;
                }
                list = x17Var == null ? x17Var.a : null;
                if (list != null) {
                    list3 = list;
                }
                ArrayList arrayListB1 = i81.b1(list3, list4);
                HashSet hashSet = new HashSet();
                arrayList2 = new ArrayList();
                size = arrayListB1.size();
                while (i3 < size) {
                    Object obj3 = arrayListB1.get(i3);
                    i3++;
                    if (hashSet.add(((oc9) obj3).a)) {
                        arrayList2.add(obj3);
                    }
                }
                if (arrayList2.size() > 1) {
                    return null;
                }
                return new b27(x17Var != null ? x17Var.c : null, x17Var != null ? x17Var.d : null, arrayList2);
            }
            x32.R(objB);
            x17Var = (x17) objB;
            if (x17Var == null && (str2 = x17Var.f) != null) {
                h13 d27Var2 = new d27(this, str2, z3 ? 1 : 0, b);
                f27Var.h0 = null;
                f27Var.i0 = x17Var;
                f27Var.l0 = 3;
                objB = b(d27Var2, f27Var);
                if (objB != obj) {
                    x17Var2 = x17Var;
                    list2 = (List) objB;
                    if (list2 == null) {
                    }
                    x17Var = x17Var2;
                    arrayList = arrayList3;
                    List list32 = ge2.X;
                    List list42 = arrayList;
                    if (arrayList == null) {
                    }
                    if (x17Var == null) {
                    }
                    if (list != null) {
                    }
                    ArrayList arrayListB12 = i81.b1(list32, list42);
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    size = arrayListB12.size();
                    while (i3 < size) {
                    }
                    if (arrayList2.size() > 1) {
                    }
                }
                return obj;
            }
            arrayList = null;
            List list322 = ge2.X;
            List list422 = arrayList;
            if (arrayList == null) {
            }
            if (x17Var == null) {
            }
            if (list != null) {
            }
            ArrayList arrayListB122 = i81.b1(list322, list422);
            HashSet hashSet22 = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayListB122.size();
            while (i3 < size) {
            }
            if (arrayList2.size() > 1) {
            }
        }
        x17 x17Var3 = (x17) objB;
        if (x17Var3 != null) {
            ArrayList arrayList5 = x17Var3.a;
            if (arrayList5.size() > 1) {
                return new b27(x17Var3.c, x17Var3.d, arrayList5);
            }
        }
        h13 d27Var3 = new d27(this, str, z2 ? 1 : 0, b3);
        f27Var.h0 = null;
        f27Var.l0 = 2;
        objB = b(d27Var3, f27Var);
        if (objB != obj) {
            x17Var = (x17) objB;
            if (x17Var == null) {
            }
            arrayList = null;
            List list3222 = ge2.X;
            List list4222 = arrayList;
            if (arrayList == null) {
            }
            if (x17Var == null) {
            }
            if (list != null) {
            }
            ArrayList arrayListB1222 = i81.b1(list3222, list4222);
            HashSet hashSet222 = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayListB1222.size();
            while (i3 < size) {
            }
            if (arrayList2.size() > 1) {
            }
        }
        return obj;
    }

    public final int o() {
        List listL = l();
        return listL.indexOf(Integer.valueOf(((el2) this.d.a()).m0())) < 0 ? listL.size() : (listL.size() - r1) - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(boolean z) {
        ArrayList arrayList;
        wn7 wn7Var;
        wn7 wn7Var2;
        co7 co7Var;
        io7 io7Var;
        if (((Boolean) this.e.T0(dg6.o)).booleanValue()) {
            el2 el2Var = (el2) this.d.a();
            int iO0 = el2Var.O0();
            ek1 ek1Var = null;
            if (iO0 == 0) {
                co7Var = new co7(ge2.X, null, null, null, 30);
                el2Var.B1();
                int i = el2Var.H;
                el2Var.B1();
                io7Var = new io7(0, null, 0L, i, el2Var.I, 0.0f, 0.0f, 224);
            } else {
                int[] iArrR1 = i81.r1(l());
                if (iArrR1.length != iO0) {
                    iArrR1 = new int[iO0];
                    for (int i2 = 0; i2 < iO0; i2++) {
                        iArrR1[i2] = i2;
                    }
                }
                int iM0 = el2Var.m0();
                if (iArrR1.length > 5000) {
                    int iP0 = rt.P0(iM0, iArrR1);
                    if (iP0 < 0) {
                        iP0 = 0;
                    }
                    int iMax = Math.max(0, iP0 - 500);
                    int iMin = Math.min(iArrR1.length, iMax + 5000);
                    r55.F(iMin, iArrR1.length);
                    iArrR1 = Arrays.copyOfRange(iArrR1, iMax, iMin);
                    iArrR1.getClass();
                }
                List listY0 = rt.Y0(iArrR1);
                HashMap map = new HashMap(listY0.size() * 2);
                int i3 = 0;
                for (Object obj : listY0) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        r55.l0();
                        throw null;
                    }
                    map.put(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(i3));
                    i3 = i4;
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(listY0, 10));
                Iterator it = listY0.iterator();
                while (it.hasNext()) {
                    fc5 fc5VarM0 = el2Var.M0(((Number) it.next()).intValue());
                    fc5VarM0.getClass();
                    wc5 wc5Var = fc5VarM0.d;
                    wc5Var.getClass();
                    Bundle bundle = wc5Var.J;
                    String str = fc5VarM0.a;
                    str.getClass();
                    CharSequence charSequence = wc5Var.a;
                    String string = charSequence != null ? charSequence.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    String str2 = string;
                    CharSequence charSequence2 = wc5Var.b;
                    String string2 = charSequence2 != null ? charSequence2.toString() : null;
                    CharSequence charSequence3 = wc5Var.c;
                    String string3 = charSequence3 != null ? charSequence3.toString() : null;
                    Uri uri = wc5Var.n;
                    arrayList2.add(new zn7(str, str2, string2, string3, uri != null ? uri.toString() : null, bundle != null ? bundle.getInt("duration_sec") : 0, bundle != null ? bundle.getString("artist_ids") : null, bundle != null ? bundle.getString("artist_names") : null, bundle != null ? bundle.getString("album_id") : null, bundle != null && bundle.getBoolean("explicit"), bundle != null && bundle.getBoolean("is_video"), bundle != null && bundle.getBoolean("episode"), bundle != null ? bundle.getString("local_uri") : null, bundle != null ? bundle.getString("queue_origin") : null));
                }
                el2Var.B1();
                if (el2Var.I) {
                    ArrayList arrayList3 = new ArrayList(iArrR1.length);
                    for (int i5 : iArrR1) {
                        arrayList3.add(Integer.valueOf(((Number) q65.h0(Integer.valueOf(i5), map)).intValue()));
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                a27 a27Var = this.h;
                if (a27Var instanceof z17) {
                    z17 z17Var = (z17) a27Var;
                    wn7Var2 = new wn7("radio", z17Var.d, z17Var.e, z17Var.f);
                } else if (a27Var instanceof y17) {
                    y17 y17Var = (y17) a27Var;
                    wn7Var2 = new wn7("pages", null, y17Var.d, y17Var.e);
                } else {
                    if (a27Var != null) {
                        k91.d();
                        return;
                    }
                    wn7Var = null;
                    co7 co7Var2 = new co7(arrayList2, arrayList, this.k, wn7Var, 16);
                    Integer num = (Integer) map.get(Integer.valueOf(el2Var.m0()));
                    int iIntValue = num != null ? num.intValue() : 0;
                    fc5 fc5VarA = el2Var.a();
                    String str3 = fc5VarA == null ? fc5VarA.a : null;
                    long jK0 = el2Var.K0();
                    long j = jK0 >= 0 ? 0L : jK0;
                    el2Var.B1();
                    int i6 = el2Var.H;
                    el2Var.B1();
                    co7Var = co7Var2;
                    io7Var = new io7(iIntValue, str3, j, i6, el2Var.I, el2Var.d().a, el2Var.d().b, 128);
                }
                wn7Var = wn7Var2;
                co7 co7Var22 = new co7(arrayList2, arrayList, this.k, wn7Var, 16);
                Integer num2 = (Integer) map.get(Integer.valueOf(el2Var.m0()));
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                fc5 fc5VarA2 = el2Var.a();
                if (fc5VarA2 == null) {
                }
                long jK02 = el2Var.K0();
                if (jK02 >= 0) {
                }
                el2Var.B1();
                int i62 = el2Var.H;
                el2Var.B1();
                co7Var = co7Var22;
                io7Var = new io7(iIntValue2, str3, j, i62, el2Var.I, el2Var.d().a, el2Var.d().b, 128);
            }
            i56 i56Var = new i56((Object) this, (Object) co7Var, (Object) io7Var, (byte) 8);
            if (z) {
                i56Var.a();
            } else {
                px1 px1Var = w32.a;
                rr5.Y(this.c, mw1.Z, null, new hr((Object) i56Var, ek1Var, (byte) 15), 2);
            }
        }
    }

    public final void q() {
        if (((Boolean) this.e.T0(dg6.o)).booleanValue()) {
            yi8 yi8Var = this.o;
            if (yi8Var == null || !yi8Var.d()) {
                el2 el2Var = (el2) this.d.a();
                if (el2Var.O0() == 0) {
                    return;
                }
                fc5 fc5VarA = el2Var.a();
                ek1 ek1Var = null;
                String str = fc5VarA != null ? fc5VarA.a : null;
                long jK0 = el2Var.K0();
                if (jK0 < 0) {
                    jK0 = 0;
                }
                el2Var.B1();
                int i = el2Var.H;
                el2Var.B1();
                io7 io7Var = new io7(-1, str, jK0, i, el2Var.I, el2Var.d().a, el2Var.d().b, 128);
                px1 px1Var = w32.a;
                rr5.Y(this.c, mw1.Z, null, new qd6(this, io7Var, ek1Var, (byte) 11), 2);
            }
        }
    }

    public final void r() {
        yi8 yi8Var = this.o;
        byte b = 1;
        if (yi8Var == null || !yi8Var.d()) {
            yi8 yi8Var2 = this.n;
            ek1 ek1Var = null;
            if (yi8Var2 != null) {
                yi8Var2.j(null);
            }
            this.n = rr5.Y(this.c, null, null, new h27(this, ek1Var, b), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(r27 r27Var) {
        boolean z;
        long j;
        int iB;
        boolean z2;
        int size;
        double[] dArr;
        if (r27Var.a.isEmpty()) {
            return;
        }
        boolean z3 = true;
        this.p = true;
        yi8 yi8Var = this.o;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        h();
        el2 el2Var = (el2) this.d.a();
        List list = r27Var.a;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n72.f0(n72.O((fc5) it.next()), "queue_origin", "list"));
        }
        long j2 = 0;
        if (tt3.o0(r27Var.e, Boolean.TRUE) && r27Var.c <= 0) {
            uk5 uk5Var = uk5.a;
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size2 = arrayList.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((fc5) obj).a);
            }
            x57 x57Var = y57.X;
            if (!arrayList2.isEmpty()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (uk5.b) {
                    size = arrayList2.size();
                    dArr = new double[size];
                    int i2 = 0;
                    while (i2 < size) {
                        uk5 uk5Var2 = uk5.a;
                        boolean z4 = z3;
                        long j3 = j2;
                        double dE = 1.0d - uk5.e((String) arrayList2.get(i2), jCurrentTimeMillis);
                        dArr[i2] = (dE * dE) + 0.02d;
                        i2++;
                        z3 = z4;
                        j2 = j3;
                    }
                    z = z3;
                    j = j2;
                }
                double dA1 = rt.a1(dArr) * y57.Y.b();
                iB = 0;
                while (true) {
                    if (iB >= size) {
                        iB = arrayList2.size() - 1;
                        break;
                    }
                    dA1 -= dArr[iB];
                    if (dA1 <= 0.0d) {
                        break;
                    } else {
                        iB++;
                    }
                }
            } else {
                z = true;
                j = 0;
                iB = 0;
            }
        } else {
            z = true;
            j = 0;
            iB = v62.B(r27Var.b, 0, arrayList.size() - 1);
        }
        Boolean bool = r27Var.e;
        if (tt3.o0(bool, Boolean.TRUE)) {
            z2 = z;
        } else if (!tt3.o0(bool, Boolean.FALSE)) {
            if (bool != null) {
                k91.d();
                return;
            } else if (((Boolean) this.e.T0(dg6.w)).booleanValue()) {
                el2Var.B1();
                z2 = el2Var.I;
            } else {
                z2 = false;
            }
        }
        this.k = r27Var.d;
        long j4 = r27Var.c;
        el2Var.T(arrayList, iB, j4 < j ? j : j4);
        vc5 vc5Var = new vc5();
        vc5Var.a = r27Var.d;
        el2Var.k0(new wc5(vc5Var));
        el2Var.B1();
        boolean z5 = el2Var.I;
        el2Var.u(z2);
        if (z2 && z5) {
            j(iB);
        }
        this.m = iB;
        el2Var.c();
        el2Var.V(r27Var.g);
        sj8 sj8Var = yf6.g;
        ge2 ge2Var = ge2.X;
        sj8Var.getClass();
        sj8Var.n(null, ge2Var);
        String str = r27Var.f;
        if (str != null && !zp8.N(str, "local:", false)) {
            u(str, false, false);
        }
        r();
    }

    public final void t(fc5 fc5Var) {
        fc5Var.getClass();
        String str = fc5Var.a;
        if (n72.H(fc5Var)) {
            return;
        }
        fc5 fc5VarA = ((el2) this.d.a()).a();
        if (!tt3.o0(fc5VarA != null ? fc5VarA.a : null, str)) {
            s(new r27(r55.Y(fc5Var), 0, 0L, null, Boolean.FALSE, fc5Var.a, false, 172));
        } else {
            str.getClass();
            u(str, true, true);
        }
    }

    public final void u(String str, boolean z, boolean z2) {
        w();
        int i = this.i + 1;
        this.i = i;
        yi8 yi8Var = this.j;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        z17 z17Var = new z17(str, null, null);
        z17Var.c = true;
        this.h = z17Var;
        if (z2) {
            sj8 sj8Var = yf6.a;
            String string = this.a.getString(R.string.playback_msg_radio_starting);
            string.getClass();
            yf6.e.i(string);
        }
        this.j = rr5.Y(this.c, null, null, new i27(this, str, i, z17Var, z, null), 3);
    }

    public final ArrayList v(List list, boolean z) {
        qy7 qy7Var;
        ArrayList arrayListC = c(list);
        HashSet hashSetM = m();
        HashSet hashSet = new HashSet();
        boolean zBooleanValue = ((Boolean) this.e.T0(dg6.s)).booleanValue();
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            qy7Var = this.g;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayListC.get(i2);
            i2++;
            oc9 oc9Var = (oc9) obj;
            String str = oc9Var.a;
            if (!hashSetM.contains(str) && hashSet.add(str)) {
                if (zBooleanValue) {
                    List list2 = qy7.c;
                    String str2 = oc9Var.b;
                    fv fvVar = (fv) i81.L0(oc9Var.c);
                    String strV = n72.V(str2, fvVar != null ? fvVar.a : null);
                    str.getClass();
                    if (qy7Var.a.contains(str) || qy7Var.b.contains(strV)) {
                    }
                }
                arrayList.add(oc9Var);
            }
        }
        if (!arrayList.isEmpty() || !z) {
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                oc9 oc9Var2 = (oc9) next;
                String str3 = oc9Var2.a;
                List list3 = qy7.c;
                String str4 = oc9Var2.b;
                fv fvVar2 = (fv) i81.L0(oc9Var2.c);
                qy7Var.a(str3, n72.V(str4, fvVar2 != null ? fvVar2.a : null));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayListC.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayListC.get(i3);
            i3++;
            if (!hashSetM.contains(((oc9) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (hashSet2.add(((oc9) obj3).a)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public final void w() {
        this.t = true;
        this.s++;
        yi8 yi8Var = this.r;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
    }
}
