package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bs1 implements vr8 {
    public final /* synthetic */ byte X;

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 5 */
    @Override // defpackage.vr8
    public final Object get() throws Resources.NotFoundException {
        int dimensionPixelSize;
        switch (this.X) {
            case 0:
                return m52.I(Executors.newSingleThreadExecutor());
            case 1:
                Resources system = Resources.getSystem();
                try {
                    dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("notification_right_icon_size", "dimen", "android"));
                    if (Build.VERSION.SDK_INT < 31) {
                        dimensionPixelSize = Integer.max(Integer.max(dimensionPixelSize, system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_width", "dimen", "android"))), system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_height", "dimen", "android")));
                    }
                } catch (Resources.NotFoundException unused) {
                    dimensionPixelSize = (int) ((Build.VERSION.SDK_INT < 31 ? 280 : 48) * system.getDisplayMetrics().density);
                }
                return Integer.valueOf(dimensionPixelSize);
            case 2:
                byte[] bArr = new byte[12];
                mx1.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new vw1(new h21((byte) 2), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, true, od7.k0);
            case 4:
                Resources system2 = Resources.getSystem();
                int dimensionPixelSize2 = system2.getDisplayMetrics().widthPixels;
                try {
                    dimensionPixelSize2 = system2.getDimensionPixelSize(system2.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused2) {
                }
                return Integer.valueOf(dimensionPixelSize2);
            case 5:
                return DefaultVideoFrameProcessor$Factory$Builder.class;
            default:
                throw new IllegalStateException();
        }
    }
}
