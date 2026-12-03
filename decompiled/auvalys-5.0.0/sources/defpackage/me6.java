package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class me6 extends CancellationException {
    public final /* synthetic */ byte X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me6(String str, byte b) {
        super(str);
        this.X = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.X) {
            case 0:
                setStackTrace(eh9.q);
                break;
            default:
                setStackTrace(l6a.z);
                break;
        }
        return this;
    }
}
