package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fa4 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ yy2 Y;

    public /* synthetic */ fa4(yy2 yy2Var, byte b) {
        this.X = b;
        this.Y = yy2Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        yy2 yy2Var = this.Y;
        switch (b) {
        }
        return Integer.valueOf(yy2Var.m(((oa4) obj2).getKey())).compareTo(Integer.valueOf(yy2Var.m(((oa4) obj).getKey())));
    }
}
