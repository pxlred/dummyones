package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zt6 implements tt6 {
    public static final vt6 X;
    public static final /* synthetic */ zt6[] Y;

    static {
        vt6 vt6Var = new vt6();
        X = vt6Var;
        Y = new zt6[]{vt6Var, new zt6() { // from class: wt6
            @Override // defpackage.tt6
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new zt6() { // from class: xt6
            @Override // defpackage.tt6
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new zt6() { // from class: yt6
            @Override // defpackage.tt6
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static zt6 valueOf(String str) {
        return (zt6) Enum.valueOf(zt6.class, str);
    }

    public static zt6[] values() {
        return (zt6[]) Y.clone();
    }
}
