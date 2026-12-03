package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb2 implements vb2 {
    public static final or1 a = new or1(new xb2(), (byte) 12);
    public static final Set b = kz7.z0(sb2.d);

    @Override // defpackage.vb2
    public final DynamicRangeProfiles a() {
        return null;
    }

    @Override // defpackage.vb2
    public final Set b() {
        return b;
    }

    @Override // defpackage.vb2
    public final Set c(sb2 sb2Var) {
        sb2Var.getClass();
        d6.q("DynamicRange is not supported: " + sb2Var, sb2.d.equals(sb2Var));
        return b;
    }
}
