package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aa8 {
    public static final z98 Companion = new z98();
    public static final g84[] e = {null, null, null, q42.I(fc4.X, new su7(24))};
    public final String a;
    public final boolean b;
    public final String c;
    public final List d;

    public /* synthetic */ aa8(int i, String str, boolean z, String str2, List list) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
    }
}
