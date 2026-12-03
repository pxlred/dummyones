package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f90 {
    public static final f90 X;
    public static final f90 Y;
    public static final f90 Z;
    public static final f90 h0;
    public static final /* synthetic */ f90[] i0;
    public static final /* synthetic */ dg2 j0;

    static {
        f90 f90Var = new f90("NONE", 0);
        X = f90Var;
        f90 f90Var2 = new f90("TITLE", 1);
        Y = f90Var2;
        f90 f90Var3 = new f90("ARTIST", 2);
        Z = f90Var3;
        f90 f90Var4 = new f90("LINE", 3);
        h0 = f90Var4;
        f90[] f90VarArr = {f90Var, f90Var2, f90Var3, f90Var4};
        i0 = f90VarArr;
        j0 = new dg2(f90VarArr);
    }

    public static f90 valueOf(String str) {
        return (f90) Enum.valueOf(f90.class, str);
    }

    public static f90[] values() {
        return (f90[]) i0.clone();
    }
}
