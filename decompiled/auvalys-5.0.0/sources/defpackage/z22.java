package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z22 implements Executor {
    public static final z22 X;
    public static final /* synthetic */ z22[] Y;

    static {
        z22 z22Var = new z22("INSTANCE", 0);
        X = z22Var;
        Y = new z22[]{z22Var};
    }

    public static z22 valueOf(String str) {
        return (z22) Enum.valueOf(z22.class, str);
    }

    public static z22[] values() {
        return (z22[]) Y.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
