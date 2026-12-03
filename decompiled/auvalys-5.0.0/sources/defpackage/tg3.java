package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class tg3 extends es1 {
    public final byte Y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public tg3(int i, int i2, IOException iOException) {
        if (i == 2000 && i2 == 1) {
            i = 2001;
        }
        super(iOException, i);
        this.Y = i2;
    }

    public static tg3 a(int i, IOException iOException) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !s38.d1(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new sg3(2007, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted") : new tg3(i2, i, iOException);
    }

    public tg3(String str, int i) {
        super(str, i == 2000 ? 2001 : i);
        this.Y = (byte) 1;
    }

    public tg3(int i) {
        super(i == 2000 ? 2001 : i);
        this.Y = (byte) 1;
    }

    public tg3(int i, IOException iOException, String str) {
        super(str, iOException, i == 2000 ? 2001 : i);
        this.Y = (byte) 1;
    }
}
