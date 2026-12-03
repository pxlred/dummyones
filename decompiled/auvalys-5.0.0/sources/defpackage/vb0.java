package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vb0 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yc8 Y;

    public /* synthetic */ vb0(yc8 yc8Var, byte b) {
        this.X = b;
        this.Y = yc8Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        yc8 yc8Var = this.Y;
        switch (b) {
            case 0:
                return Long.valueOf(zr8.d(yc8Var, ((ub0) obj).d)).compareTo(Long.valueOf(zr8.d(yc8Var, ((ub0) obj2).d)));
            case 1:
                return Long.valueOf(zr8.d(yc8Var, ((t54) obj).e)).compareTo(Long.valueOf(zr8.d(yc8Var, ((t54) obj2).e)));
            case 2:
                return Long.valueOf(zr8.d(yc8Var, ((g05) obj).e)).compareTo(Long.valueOf(zr8.d(yc8Var, ((g05) obj2).e)));
            default:
                return Long.valueOf(zr8.d(yc8Var, ((z96) obj).e)).compareTo(Long.valueOf(zr8.d(yc8Var, ((z96) obj2).e)));
        }
    }
}
