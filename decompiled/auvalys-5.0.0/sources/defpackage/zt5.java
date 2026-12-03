package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zt5 {
    public static final CopyOnWriteArraySet h = new CopyOnWriteArraySet();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public final List a;
    public final ArrayList b;
    public final b86 c;
    public final b86 d;
    public final b86 e;
    public final e86 f;
    public final e86 g;

    public zt5(int i2) {
        List listZ = r55.Z(lk7.a, ok7.a, mk7.a, rk7.a);
        this.a = listZ;
        ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            zf2[] zf2VarArr = {new zf2((tk7) it.next())};
            r98 r98Var = new r98();
            r98Var.addAll(rt.g1(zf2VarArr));
            arrayList.add(r98Var);
        }
        this.b = arrayList;
        this.c = new b86(v62.B(i2, 0, r55.R(this.a)));
        this.d = new b86(0);
        this.e = new b86(-1);
        this.f = n62.N(Boolean.TRUE);
        this.g = n62.N(Boolean.FALSE);
    }

    public final boolean a() {
        b86 b86Var = this.c;
        r98 r98Var = (r98) this.b.get(b86Var.h());
        if (r98Var.size() > 1) {
            f(false);
            g(false);
            r55.B(((zf2) r98Var.remove(r98Var.size() - 1)).c, null);
            return true;
        }
        if (b86Var.h() == 0) {
            return false;
        }
        f(false);
        g(true);
        b86Var.i(0);
        return true;
    }

    public final void b() {
        b86 b86Var = this.c;
        r98 r98Var = (r98) this.b.get(b86Var.h());
        f(false);
        g(b86Var.h() != 0);
        while (r98Var.size() > 1) {
            r55.B(((zf2) r98Var.remove(r98Var.size() - 1)).c, null);
        }
        if (b86Var.h() != 0) {
            b86Var.i(0);
        }
    }

    public final zf2 c() {
        return (zf2) i81.R0((List) this.b.get(this.c.h()));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(tk7 tk7Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        g76 g76Var;
        int iNextIndex;
        tk7Var.getClass();
        boolean z3 = tk7Var instanceof kk7;
        kk7 kk7Var = null;
        ArrayList arrayList = this.b;
        b86 b86Var = this.c;
        if (z3) {
            String str3 = ((kk7) tk7Var).a;
            if (h.contains(str3)) {
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    r98 r98Var = (r98) obj;
                    ArrayList arrayList3 = new ArrayList(j81.r0(r98Var, 10));
                    ListIterator listIterator = r98Var.listIterator();
                    while (true) {
                        uj8 uj8Var = (uj8) listIterator;
                        if (uj8Var.hasNext()) {
                            arrayList3.add(((zf2) uj8Var.next()).a);
                        }
                    }
                    arrayList2.add(arrayList3);
                }
                int iH = b86Var.h();
                str3.getClass();
                List listY = r55.Y(Integer.valueOf(iH));
                ps3 ps3VarQ = r55.Q(arrayList2);
                ArrayList arrayList4 = new ArrayList();
                Iterator it = ps3VarQ.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    if (((Number) next).intValue() != iH) {
                        arrayList4.add(next);
                    }
                }
                ArrayList arrayListB1 = i81.b1(listY, arrayList4);
                int size2 = arrayListB1.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        z2 = true;
                        g76Var = null;
                        break;
                    }
                    Object obj2 = arrayListB1.get(i3);
                    i3++;
                    int iIntValue = ((Number) obj2).intValue();
                    List list = (List) i81.M0(iIntValue, arrayList2);
                    if (list != null) {
                        ListIterator listIterator2 = list.listIterator(list.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                z2 = true;
                                iNextIndex = -1;
                                break;
                            }
                            tk7 tk7Var2 = (tk7) listIterator2.previous();
                            z2 = true;
                            kk7 kk7Var2 = tk7Var2 instanceof kk7 ? (kk7) tk7Var2 : null;
                            if (tt3.o0(kk7Var2 != null ? kk7Var2.a : null, str3)) {
                                iNextIndex = listIterator2.nextIndex();
                                break;
                            }
                        }
                        if (iNextIndex >= 0) {
                            g76Var = new g76(Integer.valueOf(iIntValue), Integer.valueOf(iNextIndex));
                            break;
                        }
                    }
                }
                if (g76Var != null) {
                    int iIntValue2 = ((Number) g76Var.X).intValue();
                    int iIntValue3 = ((Number) g76Var.Y).intValue();
                    r98 r98Var2 = (r98) arrayList.get(iIntValue2);
                    if (iIntValue2 == b86Var.h() && iIntValue3 == r55.R(r98Var2)) {
                        return;
                    }
                    f(false);
                    g(iIntValue2 != b86Var.h() ? z2 : false);
                    while (r98Var2.size() > iIntValue3 + 1) {
                        r55.B(((zf2) r98Var2.remove(r98Var2.size() - 1)).c, null);
                    }
                    b86Var.i(iIntValue2);
                    return;
                }
                z = z2;
            } else {
                z = true;
            }
        }
        f(z);
        g(false);
        r98 r98Var3 = (r98) arrayList.get(b86Var.h());
        tk7 tk7Var3 = ((zf2) i81.R0(r98Var3)).a;
        tk7Var3.getClass();
        ConcurrentHashMap concurrentHashMap = i;
        concurrentHashMap.getClass();
        kk7 kk7Var3 = z3 ? (kk7) tk7Var : null;
        if (kk7Var3 != null && (str = kk7Var3.a) != null && (str2 = (String) concurrentHashMap.get(str)) != null) {
            kk7 kk7Var4 = tk7Var3 instanceof kk7 ? (kk7) tk7Var3 : null;
            if (!tt3.o0(kk7Var4 != null ? kk7Var4.a : null, str2)) {
                kk7Var = new kk7(str2);
            }
        }
        if (kk7Var != null) {
            r98Var3.addAll(r55.Z(new zf2(kk7Var), new zf2(tk7Var)));
        } else {
            r98Var3.add(new zf2(tk7Var));
        }
    }

    public final void e(int i2) {
        if (i2 < 0 || i2 >= this.a.size()) {
            return;
        }
        b86 b86Var = this.c;
        if (b86Var.h() != i2) {
            f(true);
            g(true);
            b86Var.i(i2);
            return;
        }
        r98 r98Var = (r98) this.b.get(i2);
        f(false);
        g(false);
        while (r98Var.size() > 1) {
            r55.B(((zf2) r98Var.remove(r98Var.size() - 1)).c, null);
        }
        this.e.i(i2);
        b86 b86Var2 = this.d;
        b86Var2.i(b86Var2.h() + 1);
    }

    public final void f(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void g(boolean z) {
        this.g.setValue(Boolean.valueOf(z));
    }
}
