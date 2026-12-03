package defpackage;

/* loaded from: classes.dex */
public abstract class bd1 extends eh9 {
    public static int K0(int i, int... iArr) {
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    public static Comparable L0(d72 d72Var, d72 d72Var2) {
        return d72Var.compareTo(d72Var2) <= 0 ? d72Var : d72Var2;
    }
}
