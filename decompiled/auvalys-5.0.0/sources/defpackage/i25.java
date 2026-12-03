package defpackage;

import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i25 implements j42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ View c;

    public /* synthetic */ i25(boolean z, View view, byte b) {
        this.a = b;
        this.b = z;
        this.c = view;
    }

    @Override // defpackage.j42
    public final void a() {
        switch (this.a) {
            case 0:
                if (this.b) {
                    this.c.setKeepScreenOn(false);
                    break;
                }
                break;
            default:
                if (this.b) {
                    this.c.setKeepScreenOn(false);
                    break;
                }
                break;
        }
    }
}
