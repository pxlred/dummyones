package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jq4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ jq4(byte b, int i, String str) {
        this.X = b;
        this.Y = i;
        this.Z = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        int i;
        Object next;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        int iIntValue = this.Y;
        switch (b) {
            case 0:
                el2 el2Var = (el2) obj;
                el2Var.getClass();
                bq bqVar = lq4.a;
                List listH = lq4.h(el2Var);
                int iM0 = el2Var.m0();
                ArrayList arrayList = null;
                fc5 fc5VarM0 = (iIntValue < 0 || iIntValue >= el2Var.O0()) ? null : el2Var.M0(iIntValue);
                if (!tt3.o0(fc5VarM0 != null ? fc5VarM0.a : null, str)) {
                    Iterator it = i81.F0(listH, listH.indexOf(Integer.valueOf(iM0)) + 1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (tt3.o0(el2Var.M0(((Number) next).intValue()).a, str)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    Integer num = (Integer) next;
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (iIntValue != iM0) {
                        }
                    }
                } else if (iIntValue != iM0) {
                    int iIndexOf = listH.indexOf(Integer.valueOf(iM0));
                    int iIndexOf2 = listH.indexOf(Integer.valueOf(iIntValue));
                    if (iIndexOf >= 0 && iIndexOf2 > (i = iIndexOf + 1)) {
                        arrayList = new ArrayList(listH.size());
                        if (iIndexOf >= 0) {
                            int i2 = 0;
                            while (true) {
                                arrayList.add(listH.get(i2));
                                if (i2 != iIndexOf) {
                                    i2++;
                                }
                            }
                        }
                        arrayList.add(Integer.valueOf(iIntValue));
                        int size = listH.size();
                        for (i = iIndexOf + 1; i < size; i++) {
                            if (i != iIndexOf2) {
                                arrayList.add(listH.get(i));
                            }
                        }
                    }
                    if (arrayList != null) {
                        el2Var.B1();
                        if (el2Var.I) {
                            el2Var.r1(new t47(i81.r1(arrayList), y57.X));
                        } else {
                            if (iIntValue > iM0) {
                                iM0++;
                            }
                            el2Var.r0(iIntValue, iM0);
                            iIntValue = iM0;
                        }
                    }
                    el2Var.l1(iIntValue, 0L, false);
                    if (el2Var.i() == 1) {
                        el2Var.c();
                    }
                    el2Var.V(true);
                }
                return dj9Var;
            default:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("UPDATE lyrics SET offsetMs = ? WHERE songId = ?");
                try {
                    rm7VarZ0.g(1, iIntValue);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                    rm7VarZ0.close();
                }
        }
    }
}
