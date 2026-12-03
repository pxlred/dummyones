package defpackage;

import com.auvalys.music.feature.poster.PosterActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ap6 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ PosterActivity Y;

    public /* synthetic */ ap6(PosterActivity posterActivity, byte b) {
        this.X = b;
        this.Y = posterActivity;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        PosterActivity posterActivity = this.Y;
        switch (b) {
            case 0:
                return (mu9) posterActivity.x0.getValue();
            case 1:
                return posterActivity.d();
            default:
                return posterActivity.c();
        }
    }
}
