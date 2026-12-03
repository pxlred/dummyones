package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cp8 {
    public static final i30 a;
    public static final a65 b;
    public static final a65 c;

    static {
        Class cls = Long.TYPE;
        cls.getClass();
        a = new i30("camera2.streamSpec.streamUseCase", cls, null);
        a65 a65Var = new a65();
        int i = Build.VERSION.SDK_INT;
        km9 km9Var = km9.h0;
        km9 km9Var2 = km9.X;
        km9 km9Var3 = km9.Y;
        if (i >= 33) {
            km9 km9Var4 = km9.j0;
            km9 km9Var5 = km9.Z;
            a65Var.put(4L, rt.i1(new km9[]{km9Var3, km9Var4, km9Var5}));
            a65Var.put(1L, rt.i1(new km9[]{km9Var3, km9Var4, km9Var5}));
            a65Var.put(2L, kz7.z0(km9Var2));
            a65Var.put(3L, kz7.z0(km9Var));
        }
        b = a65Var.b();
        a65 a65Var2 = new a65();
        if (i >= 33) {
            a65Var2.put(4L, rt.i1(new km9[]{km9Var3, km9Var2, km9Var}));
            a65Var2.put(3L, rt.i1(new km9[]{km9Var3, km9Var}));
        }
        c = a65Var2.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ArrayList arrayList, List list) {
        int size;
        int i;
        Iterator it;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                wg1 wg1Var = ((d30) obj).f;
                if (wg1Var != null ? tt3.o0(wg1Var.a(im9.W, Boolean.FALSE), Boolean.TRUE) : false) {
                    break;
                }
            }
            if (list.isEmpty()) {
            }
        } else if (list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (tt3.o0(((im9) it2.next()).a(im9.W, Boolean.FALSE), Boolean.TRUE)) {
                    break;
                }
            }
            size = arrayList.size();
            i = 0;
            while (i < size) {
            }
            it = list.iterator();
            while (it.hasNext()) {
            }
        } else {
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                d30 d30Var = (d30) obj2;
                km9 km9Var = (km9) d30Var.e.get(0);
                wg1 wg1Var2 = d30Var.f;
                wg1Var2.getClass();
                km9Var.getClass();
                if (d(wg1Var2, km9Var)) {
                    return true;
                }
            }
            it = list.iterator();
            while (it.hasNext()) {
                im9 im9Var = (im9) it.next();
                km9 km9VarO = im9Var.o();
                km9VarO.getClass();
                if (d(im9Var, km9VarO)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static hm0 b(wg1 wg1Var, Long l) {
        i30 i30Var = a;
        if (wg1Var.g(i30Var) && tt3.o0(wg1Var.d(i30Var), l)) {
            return null;
        }
        mq5 mq5VarW = mq5.w(wg1Var);
        mq5VarW.y(i30Var, l);
        return new hm0(mq5VarW, (byte) 22);
    }

    public static boolean c(km9 km9Var, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (km9Var != km9.i0) {
            Long lValueOf = Long.valueOf(j);
            a65 a65Var = b;
            if (!a65Var.containsKey(lValueOf)) {
                return false;
            }
            Object obj = a65Var.get(Long.valueOf(j));
            obj.getClass();
            return ((Set) obj).contains(km9Var);
        }
        Long lValueOf2 = Long.valueOf(j);
        a65 a65Var2 = c;
        if (!a65Var2.containsKey(lValueOf2)) {
            return false;
        }
        Object obj2 = a65Var2.get(Long.valueOf(j));
        obj2.getClass();
        Set set = (Set) obj2;
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((km9) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(wg1 wg1Var, km9 km9Var) {
        Object objA = wg1Var.a(im9.W, Boolean.FALSE);
        objA.getClass();
        if (((Boolean) objA).booleanValue()) {
            return false;
        }
        i30 i30Var = uj3.Y;
        if (!wg1Var.g(i30Var)) {
            return false;
        }
        Object objD = wg1Var.d(i30Var);
        objD.getClass();
        return km9Var.ordinal() == 0 && ((Number) objD).intValue() == 2;
    }
}
