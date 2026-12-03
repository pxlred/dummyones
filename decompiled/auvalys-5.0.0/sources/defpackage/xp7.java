package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xp7 extends df1 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable w(int i, i86 i86Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(i86Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(i86Var.A() == 1);
        }
        if (i == 2) {
            return y(i86Var);
        }
        if (i != 3) {
            if (i == 8) {
                return x(i86Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(i86Var.u()));
                i86Var.O(2);
                return date;
            }
            int iE = i86Var.E();
            ArrayList arrayList = new ArrayList(iE);
            for (int i2 = 0; i2 < iE; i2++) {
                Serializable serializableW = w(i86Var.A(), i86Var);
                if (serializableW != null) {
                    arrayList.add(serializableW);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strY = y(i86Var);
            int iA = i86Var.A();
            if (iA == 9) {
                return map;
            }
            Serializable serializableW2 = w(iA, i86Var);
            if (serializableW2 != null) {
                map.put(strY, serializableW2);
            }
        }
    }

    public static HashMap x(i86 i86Var) {
        int iE = i86Var.E();
        HashMap map = new HashMap(iE);
        for (int i = 0; i < iE; i++) {
            String strY = y(i86Var);
            Serializable serializableW = w(i86Var.A(), i86Var);
            if (serializableW != null) {
                map.put(strY, serializableW);
            }
        }
        return map;
    }

    public static String y(i86 i86Var) {
        int iH = i86Var.H();
        int i = i86Var.b;
        i86Var.O(iH);
        return new String(i86Var.a, i, iH);
    }
}
