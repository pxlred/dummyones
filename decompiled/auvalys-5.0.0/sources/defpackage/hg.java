package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;

    public /* synthetic */ hg(int i, byte b) {
        this.X = b;
        this.Y = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(((sv2) obj).y1(i));
            case 1:
                return Boolean.valueOf(((sv2) obj).y1(i));
            case 2:
                return u06.j(i, ((Integer) obj).intValue(), "s", ":");
            case 3:
                int i2 = 0;
                double dDoubleValue = ((Double) obj).doubleValue();
                List list = ((yg2) kh2.h.X.getValue()).a;
                double[] dArr = ch2.a;
                ArrayList arrayList = new ArrayList(10);
                while (i2 < 10) {
                    arrayList.add(Double.valueOf(i2 == i ? dDoubleValue : ((Number) ((i2 < 0 || i2 >= list.size()) ? Double.valueOf(0.0d) : list.get(i2))).doubleValue()));
                    i2++;
                }
                kh2.h(arrayList);
                return dj9Var;
            case 4:
                return Boolean.valueOf(((sv2) obj).y1(i));
            case 5:
                return Boolean.valueOf(((sv2) obj).y1(i));
            case 6:
                return Boolean.valueOf(((sv2) obj).r1(i));
            case 7:
                ((r02) obj).getClass();
                return new ms3(i & 4294967295L);
            case 8:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("DELETE FROM lyrics_previous WHERE songId IN (SELECT songId FROM lyrics_previous ORDER BY savedAt ASC LIMIT ?)");
                try {
                    rm7VarZ0.g(1, i);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                    rm7VarZ0.close();
                }
            case 9:
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                if (i != y95Var.m0()) {
                    y95Var.p(i, 0L);
                    y95Var.j();
                } else if (y95Var.s()) {
                    y95Var.e();
                } else {
                    y95Var.j();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                w69 w69Var = (w69) obj;
                w69Var.getClass();
                return w69.a(w69Var, null, null, null, this.Y, 0.0f, 0.0f, 0.0f, 0.0f, 247);
            case DictionaryEntry.READING /* 11 */:
                lm5 lm5Var = (lm5) obj;
                lm5Var.getClass();
                return lm5.a(lm5Var, null, 0, null, this.Y, -1L, 7);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                bt btVar = fp6Var.d;
                List list2 = fp6Var.c;
                List listH = i52.h(btVar, list2.size(), fp6Var.a);
                int i3 = 0;
                ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        r55.l0();
                        throw null;
                    }
                    vu0 vu0Var = (vu0) obj2;
                    if (i3 == i) {
                        vu0Var = (vu0) listH.get(i3);
                    }
                    arrayList2.add(vu0Var);
                    i3 = i4;
                }
                return fp6.a(fp6Var, null, null, arrayList2, null, null, null, 0.0f, null, null, null, null, null, 0, null, null, 32763);
            case 13:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 14);
            case 14:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                Integer num = oc9Var.e;
                return Integer.valueOf(Math.abs((num != null ? num.intValue() : 0) - i));
            case 15:
                v44[] v44VarArr = uw7.a;
                vw7 vw7Var = tw7.u;
                v44 v44Var = uw7.a[12];
                Float fValueOf = Float.valueOf(i + 1.0f);
                vw7Var.getClass();
                ((ww7) obj).a(vw7Var, fValueOf);
                return dj9Var;
            case 16:
                v44[] v44VarArr2 = uw7.a;
                vw7 vw7Var2 = tw7.u;
                v44 v44Var2 = uw7.a[12];
                Float fValueOf2 = Float.valueOf(i + 1.0f);
                vw7Var2.getClass();
                ((ww7) obj).a(vw7Var2, fValueOf2);
                return dj9Var;
            case 17:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 3);
            default:
                return Integer.valueOf(((-i) * ((Integer) obj).intValue()) / 4);
        }
    }
}
