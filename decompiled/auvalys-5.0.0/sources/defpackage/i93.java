package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i93 implements Iterable, o44 {
    public final String[] X;

    public i93(String[] strArr) {
        this.X = strArr;
    }

    public final String a(String str) {
        str.getClass();
        String[] strArr = this.X;
        int length = strArr.length - 2;
        int iZ = m52.z(length, 0, -2);
        if (iZ > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iZ) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String b(int i) {
        return this.X[i * 2];
    }

    public final tl2 c() {
        tl2 tl2Var = new tl2((byte) 1);
        n81.w0(this.X, tl2Var.X);
        return tl2Var;
    }

    public final TreeMap e() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            Locale locale = Locale.US;
            String strR = fo0.r(locale, strB, locale);
            List arrayList = (List) treeMap.get(strR);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strR, arrayList);
            }
            arrayList.add(f(i));
        }
        return treeMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i93) {
            return Arrays.equals(this.X, ((i93) obj).X);
        }
        return false;
    }

    public final String f(int i) {
        return this.X[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.X);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        g76[] g76VarArr = new g76[size];
        for (int i = 0; i < size; i++) {
            g76VarArr[i] = new g76(b(i), f(i));
        }
        return new u1(g76VarArr);
    }

    public final int size() {
        return this.X.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            String strF = f(i);
            sb.append(strB);
            sb.append(": ");
            if (zn9.q(strB)) {
                strF = "██";
            }
            sb.append(strF);
            sb.append("\n");
        }
        return sb.toString();
    }
}
