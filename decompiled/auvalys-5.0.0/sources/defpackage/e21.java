package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e21 implements om7 {
    public final LinkedHashMap X;

    public e21(byte b) {
        switch (b) {
            case 1:
                this.X = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
            default:
                this.X = new LinkedHashMap();
                break;
            case 3:
                this.X = new LinkedHashMap();
                break;
            case 4:
                this.X = new LinkedHashMap();
                break;
        }
    }

    public void a(d21 d21Var) {
        long[] jArr = d21Var.e;
        if (jArr.length > 0) {
            Long lValueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.X;
            if (linkedHashMap.containsKey(lValueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(d21Var.e[0]), d21Var);
        }
    }

    public d21 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (d21 d21Var : this.X.values()) {
            arrayList.add(d21Var.b);
            arrayList2.add(d21Var.c);
            arrayList3.add(d21Var.d);
            arrayList4.add(d21Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += iArr2.length;
        }
        int i = (int) length;
        w02.B(length == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", length);
        int[] iArr3 = new int[i];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return new d21(iArr3, a52.r((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), a52.r((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), a52.r((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public void c(String str) {
        String lowerCase = "Cache-Control".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.X.put(lowerCase, r55.b0(str));
    }

    @Override // defpackage.om7
    public sk d(String str, String str2) {
        LinkedHashMap linkedHashMap = this.X;
        Object objA = linkedHashMap.get(str);
        if (objA == null) {
            objA = l4.a(str2);
            linkedHashMap.put(str, objA);
        }
        return (sk) objA;
    }

    public e21(zu5 zu5Var) {
        Map map = zu5Var.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), i81.u1((Collection) entry.getValue()));
        }
        this.X = linkedHashMap;
    }
}
