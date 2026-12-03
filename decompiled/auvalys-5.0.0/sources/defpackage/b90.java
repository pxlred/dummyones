package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b90 {
    public static final b90 X;
    public static final b90 Y;
    public static final b90 Z;
    public static final b90 h0;
    public static final /* synthetic */ b90[] i0;

    static {
        b90 b90Var = new b90("NONE", 0);
        X = b90Var;
        b90 b90Var2 = new b90("BACKUP", 1);
        Y = b90Var2;
        b90 b90Var3 = new b90("CHECKING", 2);
        Z = b90Var3;
        b90 b90Var4 = new b90("RESTORING", 3);
        h0 = b90Var4;
        i0 = new b90[]{b90Var, b90Var2, b90Var3, b90Var4};
    }

    public static b90 valueOf(String str) {
        return (b90) Enum.valueOf(b90.class, str);
    }

    public static b90[] values() {
        return (b90[]) i0.clone();
    }
}
