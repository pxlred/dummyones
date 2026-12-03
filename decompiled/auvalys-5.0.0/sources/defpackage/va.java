package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class va implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ lp0 Y;

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        lp0 lp0Var = this.Y;
        switch (b) {
            case 0:
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
                key.getClass();
                Range[] rangeArr = (Range[]) ((uk0) lp0Var).h(key);
                Range range = null;
                if (rangeArr != null && rangeArr.length != 0) {
                    for (Range range2 : rangeArr) {
                        Integer numValueOf = (Integer) range2.getUpper();
                        Integer numValueOf2 = (Integer) range2.getLower();
                        if (((Number) range2.getUpper()).intValue() >= 1000) {
                            numValueOf = Integer.valueOf(((Number) range2.getUpper()).intValue() / 1000);
                        }
                        if (((Number) range2.getLower()).intValue() >= 1000) {
                            numValueOf2 = Integer.valueOf(((Number) range2.getLower()).intValue() / 1000);
                        }
                        Range range3 = new Range(numValueOf2, numValueOf);
                        Integer num = (Integer) range3.getUpper();
                        if (num != null && num.intValue() == 30 && (range == null || ((Number) range3.getLower()).intValue() < ((Number) range.getLower()).intValue())) {
                            range = range3;
                        }
                    }
                }
                return range;
            default:
                CameraCharacteristics.Key key2 = CameraCharacteristics.REQUEST_PIPELINE_MAX_DEPTH;
                key2.getClass();
                Byte b2 = (Byte) ((uk0) lp0Var).h(key2);
                return Integer.valueOf(64 - (b2 != null ? b2.byteValue() : (byte) 10));
        }
    }
}
