package defpackage;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v41 implements x13 {
    public final /* synthetic */ ad7 X;
    public final /* synthetic */ yc7 Y;
    public final /* synthetic */ Map Z;
    public final /* synthetic */ yc7 h0;
    public final /* synthetic */ long i0;
    public final /* synthetic */ yc7 j0;
    public final /* synthetic */ long[] k0;
    public final /* synthetic */ zc7 l0;
    public final /* synthetic */ TreeMap m0;
    public final /* synthetic */ TreeSet n0;
    public final /* synthetic */ yy2 o0;

    public /* synthetic */ v41(ad7 ad7Var, yc7 yc7Var, Map map, yc7 yc7Var2, long j, yc7 yc7Var3, long[] jArr, zc7 zc7Var, TreeMap treeMap, TreeSet treeSet, yy2 yy2Var) {
        this.X = ad7Var;
        this.Y = yc7Var;
        this.Z = map;
        this.h0 = yc7Var2;
        this.i0 = j;
        this.j0 = yc7Var3;
        this.k0 = jArr;
        this.l0 = zc7Var;
        this.m0 = treeMap;
        this.n0 = treeSet;
        this.o0 = yy2Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        long jLongValue = ((Long) obj2).longValue();
        long jLongValue2 = ((Long) obj3).longValue();
        str.getClass();
        ad7 ad7Var = this.X;
        boolean zEquals = str.equals(ad7Var.X);
        yc7 yc7Var = this.Y;
        yc7 yc7Var2 = this.j0;
        long[] jArr = this.k0;
        TreeMap treeMap = this.m0;
        yy2 yy2Var = this.o0;
        if (!zEquals) {
            if (yc7Var.X >= 0) {
                xd5.Y(treeMap, yc7Var, yy2Var, yc7Var2, jArr);
            }
            ad7Var.X = str;
            Integer num = (Integer) this.Z.get(str);
            yc7Var.X = num != null ? num.intValue() : -1;
        }
        int i = yc7Var.X;
        dj9 dj9Var = dj9.a;
        if (i >= 0 && jLongValue > 0) {
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            this.h0.X++;
            int i2 = 0;
            if (jLongValue >= this.i0) {
                int i3 = yc7Var2.X;
                if (i3 == 2000) {
                    if (i3 == 0) {
                        i2 = i3;
                    } else {
                        yy2Var.x(new w41(yc7Var.X, jArr, i3 * 2), "plays");
                        yc7Var2.X = 0;
                    }
                    i3 = i2;
                }
                int i4 = i3 * 2;
                zc7 zc7Var = this.l0;
                jArr[i4] = i3 == 0 ? jLongValue : jLongValue - zc7Var.X;
                jArr[i4 + 1] = jLongValue2;
                zc7Var.X = jLongValue;
                yc7Var2.X = i3 + 1;
                return dj9Var;
            }
            Integer numValueOf = Integer.valueOf((LocalDate.ofEpochDay(Math.floorDiv(jLongValue, 86400000L)).getMonthValue() + ((r13.getYear() - 1970) * 12)) - 1);
            Object obj4 = treeMap.get(numValueOf);
            if (obj4 == null) {
                obj4 = new long[2];
                treeMap.put(numValueOf, obj4);
            }
            long[] jArr2 = (long[]) obj4;
            jArr2[0] = jArr2[0] + 1;
            jArr2[1] = jArr2[1] + jLongValue2;
            this.n0.add(Long.valueOf(Math.floorDiv(jLongValue, 86400000L)));
        }
        return dj9Var;
    }
}
