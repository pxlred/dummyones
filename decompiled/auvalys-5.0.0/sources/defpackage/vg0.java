package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vg0 {
    public static final int b = di0.a;
    public final tg0 a;

    public vg0(byte[] bArr) {
        cm3 cm3VarJ = fm3.j();
        int length = bArr.length;
        int i = b;
        int iE = ao9.e(length, i);
        for (int i2 = 0; i2 < iE; i2++) {
            Bundle bundle = new Bundle();
            int i3 = i2 * i;
            bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i3, Math.min(i3 + i, bArr.length)));
            cm3VarJ.c(bundle);
        }
        this.a = new tg0(cm3VarJ.f());
    }

    public static byte[] a(Bundle bundle) {
        IBinder binder = bundle.getBinder(wg0.g);
        if (binder != null) {
            try {
                fm3 fm3VarA = tg0.a(binder);
                if (fm3VarA.isEmpty()) {
                    return ao9.b;
                }
                byte[] byteArray = ((Bundle) d6.H(fm3VarA)).getByteArray("bytes");
                if (byteArray != null) {
                    int size = fm3VarA.size() - 1;
                    int i = b;
                    int i2 = size * i;
                    byte[] bArr = new byte[byteArray.length + i2];
                    System.arraycopy(byteArray, 0, bArr, i2, byteArray.length);
                    for (int i3 = 0; i3 < size; i3++) {
                        byte[] byteArray2 = ((Bundle) fm3VarA.get(i3)).getByteArray("bytes");
                        if (byteArray2 != null && byteArray2.length == i) {
                            System.arraycopy(byteArray2, 0, bArr, i3 * i, i);
                        }
                    }
                    return bArr;
                }
            } catch (RuntimeException e) {
                r55.q0("BundleableByteArray", "Failed to read byte array from bundle list retriever", e);
                return null;
            }
        }
        return null;
    }
}
