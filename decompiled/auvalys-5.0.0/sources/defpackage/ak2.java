package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ak2 extends CancellationException {
    public final /* synthetic */ byte X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak2() {
        super("The coroutine was canceled because it left the composition");
        this.X = (byte) 0;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.X) {
            case 0:
                setStackTrace(rw.F);
                return this;
            case 1:
                setStackTrace(ah.l);
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak2(String str, byte b) {
        super(str);
        this.X = b;
    }
}
