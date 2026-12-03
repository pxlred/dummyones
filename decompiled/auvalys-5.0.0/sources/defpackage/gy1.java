package defpackage;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gy1 implements tt6 {
    public final /* synthetic */ ty1 X;
    public final /* synthetic */ oy1 Y;

    public /* synthetic */ gy1(ty1 ty1Var, oy1 oy1Var) {
        this.X = ty1Var;
        this.Y = oy1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c A[FALL_THROUGH] */
    @Override // defpackage.tt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) throws IllegalArgumentException {
        Boolean bool;
        eq2 eq2Var;
        Spatializer spatializer;
        Spatializer spatializer2;
        boolean zCanBeSpatialized;
        Spatializer spatializer3;
        eq2 eq2Var2;
        jx2 jx2Var = (jx2) obj;
        ty1 ty1Var = this.X;
        ty1Var.getClass();
        if (this.Y.A0 && ((bool = ty1Var.j) == null || !bool.booleanValue())) {
            int i = jx2Var.G;
            String str = jx2Var.o;
            if (i != -1 && i > 2) {
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32 && (eq2Var2 = ty1Var.h) != null && eq2Var2.X) {
                            }
                            break;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 32 && (eq2Var = ty1Var.h) != null && eq2Var.X && (spatializer = (Spatializer) eq2Var.Y) != null && spatializer.isAvailable() && (spatializer2 = (Spatializer) ty1Var.h.Y) != null && spatializer2.isEnabled()) {
                        eq2 eq2Var3 = ty1Var.h;
                        ty tyVar = ty1Var.i;
                        Spatializer spatializer4 = (Spatializer) eq2Var3.Y;
                        if (spatializer4 != null && eq2Var3.X && spatializer4.isAvailable() && (spatializer3 = (Spatializer) eq2Var3.Y) != null && spatializer3.isEnabled()) {
                            int i2 = jx2Var.G;
                            if (Objects.equals(str, "audio/eac3-joc")) {
                                if (i2 == 16) {
                                    i2 = 12;
                                }
                            } else if (Objects.equals(str, "audio/iamf")) {
                                if (i2 == -1) {
                                    i2 = 6;
                                }
                            } else if (Objects.equals(str, "audio/ac4") && (i2 == 18 || i2 == 21)) {
                                i2 = 24;
                            }
                            int iQ = ao9.q(i2);
                            if (iQ != 0) {
                                AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iQ);
                                int i3 = jx2Var.H;
                                if (i3 != -1) {
                                    channelMask.setSampleRate(i3);
                                }
                                Spatializer spatializer5 = (Spatializer) eq2Var3.Y;
                                spatializer5.getClass();
                                zCanBeSpatialized = g4.e(spatializer5).canBeSpatialized(tyVar.c(), channelMask.build());
                            }
                            if (!zCanBeSpatialized) {
                            }
                        }
                        zCanBeSpatialized = false;
                        if (!zCanBeSpatialized) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
