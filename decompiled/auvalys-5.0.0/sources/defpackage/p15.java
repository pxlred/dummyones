package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class p15 {
    public static final cd9 a = yd5.j();

    public static final int[] a(int i, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) == '-' && i2 < str.length() - 1) {
                arrayList.add(Integer.valueOf(i + i2 + 1));
            }
        }
        arrayList.add(Integer.valueOf(str.length() + i));
        return i81.r1(arrayList);
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(defpackage.n92 r46, defpackage.c79 r47, defpackage.ka4 r48, long r49, long r51, int r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p15.b(n92, c79, ka4, long, long, int):void");
    }

    public static final void c(n92 n92Var, c79 c79Var, ka4 ka4Var, long j, long j2) throws Throwable {
        long j3;
        c79 c79Var2 = c79Var;
        long j4 = j2;
        c79Var2.getClass();
        ka4Var.getClass();
        it0 it0VarZ = n92Var.H0().z();
        it0VarZ.h(new qc7(0.0f, 0.0f, Float.intBitsToFloat((int) (n92Var.b() >> 32)), (int) (c79Var2.c & 4294967295L)), a);
        float f = 0.4f;
        aq8.d(n92Var, c79Var2, p81.c(j4, p81.d(j4) * 0.4f), 0L, 252);
        ArrayList arrayList = (ArrayList) ka4Var.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            yc4 yc4Var = (yc4) arrayList.get(i);
            long j5 = yc4Var.c;
            if (j >= j5) {
                long j6 = yc4Var.d;
                float fA = 1.0f;
                float f2 = f;
                if (j < j6) {
                    float f3 = j - j5;
                    long j7 = j6 - j5;
                    if (j7 < 1) {
                        j7 = 1;
                    }
                    fA = v62.A(f3 / j7, 0.0f, 1.0f);
                }
                float f4 = fA;
                sj sjVarK = c79Var2.k(yc4Var.a, yc4Var.b);
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).w(sjVarK);
                    n92.I0(n92Var, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
                    long jC = p81.c(j4, ((f4 * 0.6f) + f2) * p81.d(j4));
                    int i3 = size;
                    j3 = jF;
                    ArrayList arrayList2 = arrayList;
                    try {
                        aq8.d(n92Var, c79Var2, jC, 0L, 252);
                        wl1.t(eqVarH0, j3);
                        c79Var2 = c79Var;
                        j4 = j2;
                        arrayList = arrayList2;
                        size = i3;
                        i = i2;
                        f = f2;
                    } catch (Throwable th) {
                        th = th;
                        wl1.t(eqVarH0, j3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j3 = jF;
                }
            } else {
                c79Var2 = c79Var;
                j4 = j2;
                i = i2;
            }
        }
        it0VarZ.q();
    }
}
