package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z73 {
    public static final int[] a = {4, 9, 2, 7, 11, 4};
    public static final Map b;
    public static final Map c;
    public static final Map d;
    public static final Map e;

    static {
        f17 f17Var = f17.h0;
        g76 g76Var = new g76(new g76(0, f17Var), b("x32010"));
        f17 f17Var2 = f17.j0;
        g76 g76Var2 = new g76(new g76(0, f17Var2), b("x32310"));
        f17 f17Var3 = f17.k0;
        g76 g76Var3 = new g76(new g76(0, f17Var3), b("x32000"));
        f17 f17Var4 = f17.m0;
        g76 g76Var4 = new g76(new g76(0, f17Var4), b("x30033"));
        f17 f17Var5 = f17.n0;
        g76 g76Var5 = new g76(new g76(0, f17Var5), b("x33011"));
        f17 f17Var6 = f17.p0;
        g76 g76Var6 = new g76(new g76(0, f17Var6), b("x32110"));
        g76 g76Var7 = new g76(new g76(2, f17Var), b("xx0232"));
        f17 f17Var7 = f17.i0;
        g76 g76Var8 = new g76(new g76(2, f17Var7), b("xx0231"));
        g76 g76Var9 = new g76(new g76(2, f17Var2), b("xx0212"));
        g76 g76Var10 = new g76(new g76(2, f17Var3), b("xx0222"));
        f17 f17Var8 = f17.l0;
        g76 g76Var11 = new g76(new g76(2, f17Var8), b("xx0211"));
        g76 g76Var12 = new g76(new g76(2, f17Var4), b("xx0230"));
        g76 g76Var13 = new g76(new g76(2, f17Var5), b("xx0233"));
        f17 f17Var9 = f17.o0;
        b = q65.i0(g76Var, g76Var2, g76Var3, g76Var4, g76Var5, g76Var6, g76Var7, g76Var8, g76Var9, g76Var10, g76Var11, g76Var12, g76Var13, new g76(new g76(2, f17Var9), b("xx0131")), new g76(new g76(2, f17Var6), b("xx0332")), new g76(new g76(4, f17Var4), b("024400")), new g76(new g76(5, f17Var3), b("xx3210")), new g76(new g76(5, f17Var4), b("xx3011")), new g76(new g76(7, f17Var), b("320003")), new g76(new g76(7, f17Var2), b("320001")), new g76(new g76(7, f17Var3), b("320002")), new g76(new g76(7, f17Var4), b("300033")), new g76(new g76(7, f17Var5), b("330013")), new g76(new g76(7, f17Var6), b("321003")), new g76(new g76(11, f17Var2), b("x21202")), new g76(new g76(11, f17Var8), b("x20202")));
        c = q65.i0(new g76(f17Var, new int[]{0, 2, 2, 1, 0, 0}), new g76(f17Var7, new int[]{0, 2, 2, 0, 0, 0}), new g76(f17Var2, new int[]{0, 2, 0, 1, 0, 0}), new g76(f17Var3, new int[]{0, 2, 1, 1, 0, 0}), new g76(f17Var8, new int[]{0, 2, 0, 0, 0, 0}), new g76(f17Var5, new int[]{0, 2, 2, 2, 0, 0}), new g76(f17Var9, new int[]{0, 1, 2, 0, -1, -1}), new g76(f17Var6, new int[]{0, -1, 2, 1, 1, -1}));
        d = q65.i0(new g76(f17Var, new int[]{-1, 0, 2, 2, 2, 0}), new g76(f17Var7, new int[]{-1, 0, 2, 2, 1, 0}), new g76(f17Var2, new int[]{-1, 0, 2, 0, 2, 0}), new g76(f17Var3, new int[]{-1, 0, 2, 1, 2, 0}), new g76(f17Var8, new int[]{-1, 0, 2, 0, 1, 0}), new g76(f17Var4, new int[]{-1, 0, 2, 2, 0, 0}), new g76(f17Var5, new int[]{-1, 0, 2, 2, 3, 0}), new g76(f17Var9, new int[]{-1, 0, 1, 2, 1, -1}), new g76(f17Var6, new int[]{-1, 0, 3, 2, 2, -1}));
        e = q65.i0(new g76(f17Var, new int[]{-1, -1, 0, 2, 3, 2}), new g76(f17Var7, new int[]{-1, -1, 0, 2, 3, 1}), new g76(f17Var2, new int[]{-1, -1, 0, 2, 1, 2}), new g76(f17Var3, new int[]{-1, -1, 0, 2, 2, 2}), new g76(f17Var8, new int[]{-1, -1, 0, 2, 1, 1}), new g76(f17Var4, new int[]{-1, -1, 0, 2, 3, 0}), new g76(f17Var5, new int[]{-1, -1, 0, 2, 3, 3}), new g76(f17Var9, new int[]{-1, -1, 0, 1, 3, 1}), new g76(f17Var6, new int[]{-1, -1, 0, 3, 3, 2}));
    }

    public static g76 a(int i, int i2, int[] iArr) {
        int[] iArr2 = new int[6];
        int i3 = 0;
        while (true) {
            int i4 = -1;
            if (i3 >= 6) {
                break;
            }
            int i5 = iArr[i3];
            if (i5 >= 0) {
                i4 = i5 + i;
            }
            iArr2[i3] = i4;
            i3++;
        }
        if (i == 0) {
            return new g76(new y73(iArr2, 0, -1, -1), 0);
        }
        ps3 ps3VarN0 = v62.n0(i2, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = ps3VarN0.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                break;
            }
            Object next = os3Var.next();
            if (iArr[((Number) next).intValue()] == 0) {
                arrayList.add(next);
            }
        }
        return arrayList.size() < 2 ? new g76(new y73(iArr2, 0, -1, -1), Integer.valueOf(i)) : new g76(new y73(iArr2, i, ((Number) i81.X0(arrayList)).intValue(), ((Number) i81.U0(arrayList)).intValue()), Integer.valueOf(i));
    }

    public static int[] b(String str) {
        int[] iArr = new int[6];
        for (int i = 0; i < 6; i++) {
            iArr[i] = str.charAt(i) == 'x' ? -1 : str.charAt(i) - '0';
        }
        return iArr;
    }
}
