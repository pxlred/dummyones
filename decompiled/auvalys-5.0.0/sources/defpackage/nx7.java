package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class nx7 extends ox7 {
    public static gx7 a0(Iterator it) {
        it.getClass();
        return b0(new f44(it, (byte) 1));
    }

    public static gx7 b0(gx7 gx7Var) {
        return gx7Var instanceof pi1 ? gx7Var : new pi1(gx7Var);
    }

    public static gx7 c0(gx7 gx7Var, int i) {
        if (i >= 0) {
            return i == 0 ? gx7Var : gx7Var instanceof la2 ? ((la2) gx7Var).b(i) : new ka2(gx7Var, i);
        }
        qi0.m(u06.l("Requested element count ", i, " is less than zero."));
        return null;
    }

    public static rr2 d0(tt ttVar, h13 h13Var) {
        return new rr2(ttVar, h13Var, qx7.l0);
    }

    public static gx7 e0(Object obj, h13 h13Var) {
        return obj == null ? ke2.a : new v42((byte) 2, h13Var, new vy5(obj, (byte) 24));
    }

    public static String f0(gx7 gx7Var, String str, nj1 nj1Var, int i) {
        if ((i & 32) != 0) {
            nj1Var = null;
        }
        gx7Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : gx7Var) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            sp8.h(sb, obj, nj1Var);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static rr2 g0(tt ttVar, ee9 ee9Var) {
        return new rr2(new tt(new gx7[]{ttVar, ee9Var}, (byte) 0), new fs7((byte) 14), new fs7((byte) 13));
    }

    public static gx7 h0(gx7 gx7Var, int i) {
        if (i >= 0) {
            return i == 0 ? ke2.a : gx7Var instanceof la2 ? ((la2) gx7Var).a(i) : new zx8(gx7Var, i);
        }
        qi0.m(u06.l("Requested element count ", i, " is less than zero."));
        return null;
    }

    public static List i0(gx7 gx7Var) {
        gx7Var.getClass();
        Iterator it = gx7Var.iterator();
        if (!it.hasNext()) {
            return ge2.X;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return r55.Y(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
