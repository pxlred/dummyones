package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ View Z;

    public /* synthetic */ tz2(View view, boolean z) {
        this.X = (byte) 0;
        this.Z = view;
        this.Y = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        View view = this.Z;
        boolean z = this.Y;
        k42 k42Var = (k42) obj;
        switch (b) {
            case 0:
                k42Var.getClass();
                view.setKeepScreenOn(z);
                return new ca(view, (byte) 8);
            case 1:
                k42Var.getClass();
                if (z) {
                    view.setKeepScreenOn(true);
                }
                return new i25(z, view, (byte) 0);
            default:
                k42Var.getClass();
                if (z) {
                    view.setKeepScreenOn(true);
                }
                return new i25(z, view, (byte) 1);
        }
    }

    public /* synthetic */ tz2(boolean z, View view, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = view;
    }
}
