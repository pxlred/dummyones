package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class za {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public za(CameraManager cameraManager, String str) {
        this.b = cameraManager.getCameraDeviceSetup(str);
    }

    public final bz a(SessionConfiguration sessionConfiguration) throws NumberFormatException {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    bz bzVarA = ((za) obj2).a(sessionConfiguration);
                    if (bzVarA.a != 0) {
                        return bzVarA;
                    }
                }
                return new bz(0);
            default:
                int i2 = ((CameraDevice.CameraDeviceSetup) obj).isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2;
                String property = System.getProperty("ro.build.date.utc");
                if (property != null) {
                    try {
                        Long.parseLong(property);
                    } catch (NumberFormatException unused) {
                    }
                }
                return new bz(i2);
        }
    }

    public za(ArrayList arrayList) {
        this.b = arrayList;
    }
}
