package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a32 implements Executor {
    public static volatile a32 Y;
    public static final a32 Z = new a32(1);
    public static final a32 h0 = new a32(2);
    public static final a32 i0 = new a32(3);
    public final /* synthetic */ byte X;

    public /* synthetic */ a32(byte b) {
        this.X = b;
    }

    public static a32 a() {
        if (Y != null) {
            return Y;
        }
        synchronized (a32.class) {
            try {
                if (Y == null) {
                    Y = new a32((byte) 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Y;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.X) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
