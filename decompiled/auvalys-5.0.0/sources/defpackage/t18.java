package defpackage;

import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t18 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ShareVideoActivity Y;

    public /* synthetic */ t18(ShareVideoActivity shareVideoActivity, byte b) {
        this.X = b;
        this.Y = shareVideoActivity;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ShareVideoActivity shareVideoActivity = this.Y;
        switch (b) {
            case 0:
                return (mu9) shareVideoActivity.x0.getValue();
            case 1:
                return shareVideoActivity.d();
            default:
                return shareVideoActivity.c();
        }
    }
}
