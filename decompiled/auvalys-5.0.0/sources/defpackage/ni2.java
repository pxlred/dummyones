package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 ni2, still in use, count: 1, list:
  (r2v1 ni2) from 0x002a: FILLED_NEW_ARRAY (r1v1 ni2), (r0v0 ni2), (r3v2 ni2), (r2v1 ni2) A[WRAPPED] (LINE:43) elemType: ni2
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni2 {
    L(1),
    M(0),
    /* JADX INFO: Fake field, exist only in values array */
    Q(3),
    /* JADX INFO: Fake field, exist only in values array */
    H(2);

    public static final ni2[] h0;
    public final byte X;

    static {
        ni2 ni2Var = L;
        ni2 ni2Var2 = M;
        h0 = new ni2[]{ni2Var2, ni2Var, ni2Var, ni2Var};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ni2(int i) {
        this.X = i;
    }

    public static ni2 valueOf(String str) {
        return (ni2) Enum.valueOf(ni2.class, str);
    }

    public static ni2[] values() {
        return (ni2[]) i0.clone();
    }
}
