package defpackage;

import android.hardware.camera2.CameraExtensionCharacteristics;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rk0 implements mi5, tj9 {
    public final String X;
    public final int Y;
    public final CameraExtensionCharacteristics Z;
    public final g84 h0;

    public rk0(String str, int i, CameraExtensionCharacteristics cameraExtensionCharacteristics) {
        str.getClass();
        this.X = str;
        this.Y = i;
        this.Z = cameraExtensionCharacteristics;
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        qk0 qk0Var = new qk0(this, (byte) 0);
        fc4 fc4Var = fc4.X;
        q42.I(fc4Var, qk0Var);
        q42.I(fc4Var, new qk0(this, (byte) 1));
        q42.I(fc4Var, new qk0(this, (byte) 2));
        this.h0 = q42.I(fc4Var, new qk0(this, (byte) 3));
        q42.I(fc4Var, new qk0(this, (byte) 4));
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        if (cls.equals(pk0.o())) {
            return this.Z;
        }
        return null;
    }
}
