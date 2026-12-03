package defpackage;

import android.util.Size;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mn8 extends tc7 {
    public static boolean L() {
        return w12.a().b(PixelJpegRSupportedQuirk.class) != null;
    }

    @Override // defpackage.tc7
    public final Integer[] u() {
        Integer[] numArrU = super.u();
        if (!L()) {
            return numArrU;
        }
        if (numArrU == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : numArrU) {
            if (num.intValue() != 4101) {
                arrayList.add(num);
            }
        }
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    @Override // defpackage.tc7
    public final long v(int i, Size size) {
        size.getClass();
        if (i == 4101 && L()) {
            return 0L;
        }
        return super.v(i, size);
    }

    @Override // defpackage.tc7
    public final Size[] w(int i) {
        if (i == 4101 && L()) {
            return null;
        }
        return super.w(i);
    }
}
