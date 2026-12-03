package defpackage;

import ai.onnxruntime.R;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x18 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a28 Y;

    public /* synthetic */ x18(a28 a28Var, byte b) {
        this.X = b;
        this.Y = a28Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        hl3 hl3Var;
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a28 a28Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    if (a28Var.h()) {
                        hl3Var = tq1.h;
                        e86 e86Var = di3.a;
                        str = "pause";
                    } else {
                        hl3Var = tq1.g;
                        e86 e86Var2 = di3.a;
                        str = "play";
                    }
                    fi3.a(wl1.f(hl3Var, str), un9.i(R.string.lyrics_video_preview, b33Var), l68.m(il5.b, 22.0f), ((k76) b33Var.k(i89.a)).e, b33Var, 384, 0);
                    break;
                }
            default:
                File file = (File) obj;
                ((Long) obj2).getClass();
                file.getClass();
                a28Var.u.setValue(file);
                a28Var.v.setValue(Boolean.FALSE);
                a28Var.t.i(1.0f);
                a28Var.k(iq8.Z);
                break;
        }
        return dj9Var;
    }
}
