package defpackage;

import ai.onnxruntime.TensorInfo;
import java.util.function.Function;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class az implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ az(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Integer.bitCount(((Integer) obj).intValue()));
            default:
                return TensorInfo.lambda$toString$0((String) obj);
        }
    }
}
