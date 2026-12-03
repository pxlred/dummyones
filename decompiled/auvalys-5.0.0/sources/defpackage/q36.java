package defpackage;

import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q36 {
    public final Size a;
    public final int b;
    public final String c;
    public final s36 d;
    public final w36 e;
    public final r36 f;
    public final u36 g;
    public final v36 h;
    public final List i;

    public q36(Size size, int i, String str, s36 s36Var, w36 w36Var, r36 r36Var, u36 u36Var, v36 v36Var, List list) {
        size.getClass();
        list.getClass();
        this.a = size;
        this.b = i;
        this.c = str;
        this.d = s36Var;
        this.e = w36Var;
        this.f = r36Var;
        this.g = u36Var;
        this.h = v36Var;
        this.i = list;
    }

    public final String toString() {
        String strA = nn8.a(this.b);
        String str = this.c;
        return "Config(size=" + this.a + ", format=" + strA + ", camera=" + (str == null ? "null" : vo0.b(str)) + ", mirrorMode=" + this.d + ", timestampBase=" + this.e + ", dynamicRangeProfile=" + this.f + ", streamUseCase=" + this.g + ", streamUseHint=" + this.h + ", sensorPixelModes=" + this.i + ")";
    }
}
