package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y22 implements Executor {
    public static final y22 X;
    public static final /* synthetic */ y22[] Y;

    static {
        y22 y22Var = new y22("INSTANCE", 0);
        X = y22Var;
        Y = new y22[]{y22Var};
    }

    public static y22 valueOf(String str) {
        return (y22) Enum.valueOf(y22.class, str);
    }

    public static y22[] values() {
        return (y22[]) Y.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
