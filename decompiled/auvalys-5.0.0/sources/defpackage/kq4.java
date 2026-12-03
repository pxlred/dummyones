package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ kq4(int i, ArrayList arrayList) {
        this.X = (byte) 0;
        this.Z = i;
        this.Y = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        List listH;
        int iIndexOf;
        int i;
        int i2 = 0;
        switch (this.X) {
            case 0:
                dj9 dj9Var = dj9.a;
                int i3 = this.Z;
                ArrayList arrayList = this.Y;
                el2 el2Var = (el2) obj;
                el2Var.getClass();
                bq bqVar = lq4.a;
                List listF0 = i81.F0(arrayList, i3);
                List listK1 = i81.k1(i81.F0(lq4.r(el2Var), i3), ks5.Z);
                while (i2 < listK1.size()) {
                    int i4 = i2;
                    while (true) {
                        i = i4 + 1;
                        if (i >= listK1.size() || ((Number) listK1.get(i)).intValue() != ((Number) listK1.get(i4)).intValue() - 1) {
                            break;
                        }
                        i4 = i;
                    }
                    el2Var.Q(((Number) listK1.get(i4)).intValue(), ((Number) listK1.get(i2)).intValue() + 1);
                    i2 = i;
                }
                if (!listF0.isEmpty() && (iIndexOf = (listH = lq4.h(el2Var)).indexOf(Integer.valueOf(el2Var.m0()))) >= 0) {
                    int i5 = iIndexOf + i3;
                    Integer num = (Integer) i81.M0(i5, listH);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        u02.s0 = new ir3(i5 + 1);
                        try {
                            el2Var.Z(iIntValue + 1, listF0);
                        } finally {
                            u02.s0 = null;
                        }
                    }
                }
                return dj9Var;
            case 1:
                ArrayList arrayList2 = this.Y;
                int i6 = this.Z;
                td6 td6Var = (td6) obj;
                td6Var.x((ud6) arrayList2.get(0), 0, 0, 0.0f);
                td6Var.x((ud6) arrayList2.get(1), ((ud6) arrayList2.get(0)).X + i6, 0, 0.0f);
                return dj9.a;
            default:
                ArrayList arrayList3 = this.Y;
                int i7 = this.Z;
                td6 td6Var2 = (td6) obj;
                td6Var2.x((ud6) arrayList3.get(0), 0, 0, 0.0f);
                td6Var2.x((ud6) arrayList3.get(1), 0, ((ud6) arrayList3.get(0)).Y + i7, 0.0f);
                return dj9.a;
        }
    }

    public /* synthetic */ kq4(ArrayList arrayList, int i, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = i;
    }
}
