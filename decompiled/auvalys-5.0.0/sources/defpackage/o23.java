package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o23 {
    public static final o23 X;
    public static final CopyOnWriteArraySet Y;
    public static final /* synthetic */ o23[] Z;

    static {
        o23 o23Var = new o23("INSTANCE", 0);
        X = o23Var;
        Z = new o23[]{o23Var};
        Y = new CopyOnWriteArraySet();
    }

    public static o23 valueOf(String str) {
        return (o23) Enum.valueOf(o23.class, str);
    }

    public static o23[] values() {
        return (o23[]) Z.clone();
    }
}
