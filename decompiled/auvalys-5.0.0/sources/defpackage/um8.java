package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class um8 {
    public static final um8 a = new um8();
    public static final ArrayList b;

    static {
        nz7 nz7Var = new nz7();
        nz7Var.a(Integer.valueOf(R.string.settings_sec_downloads), new hg8((byte) 11));
        nz7Var.a(Integer.valueOf(R.string.downloads_section_song_cache), new hg8((byte) 12));
        nz7Var.a(Integer.valueOf(R.string.downloads_section_image_cache), new hg8((byte) 13));
        b = nz7Var.a;
    }

    public final void a(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-864560701);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ym8.c(yz7Var, b33Var, (i2 & 14) | 8);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 28);
        }
    }
}
