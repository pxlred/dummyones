package defpackage;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jh6 {
    public static final jh6 b;
    public static final String c;
    public final wq2 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        w02.L(!false);
        b = new jh6(new wq2(sparseBooleanArray));
        String str = ao9.a;
        c = Integer.toString(0, 36);
    }

    public jh6(wq2 wq2Var) {
        this.a = wq2Var;
    }

    public static jh6 b(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(c);
        if (integerArrayList == null) {
            return b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i = 0; i < integerArrayList.size(); i++) {
            int iIntValue = integerArrayList.get(i).intValue();
            w02.L(!false);
            sparseBooleanArray.append(iIntValue, true);
        }
        w02.L(!false);
        return new jh6(new wq2(sparseBooleanArray));
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            wq2 wq2Var = this.a;
            if (i >= wq2Var.a.size()) {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(wq2Var.b(i)));
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jh6) {
            return this.a.equals(((jh6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }
}
