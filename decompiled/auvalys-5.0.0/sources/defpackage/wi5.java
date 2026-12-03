package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wi5 extends jl9 {
    public final sp0 u;
    public final b42 v;
    public final Size w;
    public final Object x;
    public iy7 y;
    public ul3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi5(sp0 sp0Var, vi5 vi5Var, b42 b42Var) {
        Size[] outputSizes;
        Size[] sizeArr;
        super(vi5Var);
        sp0Var.getClass();
        b42Var.getClass();
        this.u = sp0Var;
        this.v = b42Var;
        Size size = xi5.a;
        lp0 lp0Var = sp0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        key.getClass();
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((uk0) lp0Var).h(key);
        Size size2 = null;
        if (streamConfigurationMap == null) {
            if (o32.P(6, "CXCP")) {
                Log.e("CXCP", "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            }
            outputSizes = null;
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(34);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            Size size3 = is8.a;
            if (((RepeatingStreamConstraintForVideoRecordingQuirk) w12.a().b(RepeatingStreamConstraintForVideoRecordingQuirk.class)) == null) {
                sizeArr = outputSizes;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Size size4 : outputSizes) {
                    if (is8.b.compare(size4, is8.a) >= 0) {
                        arrayList.add(size4);
                    }
                }
                sizeArr = (Size[]) arrayList.toArray(new Size[0]);
            }
            if (sizeArr.length != 0) {
                outputSizes = sizeArr;
            } else if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "No supported output size list, fallback to current list");
            }
            if (outputSizes.length > 1) {
                rt.X0(outputSizes, new sg5((byte) 1));
            }
            Size sizeC = b42Var.c();
            long jMin = Math.min(307200L, sizeC.getWidth() * sizeC.getHeight());
            int length = outputSizes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Size size5 = outputSizes[i];
                long width = size5.getWidth() * size5.getHeight();
                if (width != jMin) {
                    if (width > jMin) {
                        if (size2 == null) {
                            break;
                        }
                    } else {
                        i++;
                        size2 = size5;
                    }
                } else {
                    size = size5;
                    break;
                }
            }
            size = size2 == null ? outputSizes[0] : size2;
        }
        this.w = size;
        this.x = new Object();
    }

    public final ul3 G(Size size) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        ul3 ul3Var = this.z;
        if (ul3Var != null) {
            ul3Var.a();
        }
        ul3 ul3Var2 = new ul3(surface, size, this.h.b());
        this.z = ul3Var2;
        r55.c0(ul3Var2.e).a(new vp2(surface, surfaceTexture, (byte) 29), a32.a());
        return ul3Var2;
    }

    public final hy7 H(Size size) {
        ul3 ul3VarG;
        synchronized (this.x) {
            ul3VarG = G(size);
        }
        iy7 iy7Var = this.y;
        if (iy7Var != null) {
            iy7Var.b();
        }
        iy7 iy7Var2 = new iy7(new ui3(this, size, (byte) 1));
        this.y = iy7Var2;
        hy7 hy7VarD = hy7.d(new vi5(), size);
        hy7VarD.b.Y = 1;
        hy7VarD.b(ul3VarG, sb2.d, null, -1);
        hy7VarD.f = iy7Var2;
        return hy7VarD;
    }

    public final void I() {
        F(z30.a(xi5.a).a(), null);
    }

    @Override // defpackage.jl9
    public final im9 g(boolean z, lm9 lm9Var) {
        lm9Var.getClass();
        this.u.getClass();
        this.v.getClass();
        return new vi5();
    }

    @Override // defpackage.jl9
    public final hm9 l(wg1 wg1Var) {
        wg1Var.getClass();
        this.u.getClass();
        this.v.getClass();
        return new r24((byte) 10);
    }

    @Override // defpackage.jl9
    public final z30 y(z30 z30Var, z30 z30Var2) {
        Size size = this.w;
        E(r55.Y(H(size).c()));
        eb2 eb2VarB = z30Var.b();
        eb2VarB.X = size;
        return eb2VarB.a();
    }

    @Override // defpackage.jl9
    public final void z() {
        iy7 iy7Var = this.y;
        if (iy7Var != null) {
            iy7Var.b();
        }
        this.y = null;
        synchronized (this.x) {
            try {
                ul3 ul3Var = this.z;
                if (ul3Var != null) {
                    ul3Var.a();
                }
                this.z = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
