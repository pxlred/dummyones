package defpackage;

import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mq9 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ mq9(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        wu9 wu9Var;
        String str;
        String str2;
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return Long.valueOf(((Long) obj).longValue() + ((hs9) obj2).c);
            case 1:
                wu9 wu9Var2 = (wu9) obj2;
                ((Surface) obj).release();
                wu9Var2.a.release();
                synchronized (wu9Var2.d) {
                    wu9Var2.d.clear();
                }
                return dj9.a;
            case 2:
                zu9 zu9Var = (zu9) obj2;
                yu9 yu9Var = (yu9) obj;
                TextureView.SurfaceTextureListener surfaceTextureListener = yu9Var.getSurfaceTextureListener();
                if ((surfaceTextureListener instanceof zu9 ? (zu9) surfaceTextureListener : null) != null && (wu9Var = zu9Var.e) != null && !wu9Var.c) {
                    wu9Var.b.c();
                    wu9Var.c = true;
                }
                yu9Var.setSurfaceTextureListener(null);
                return dj9.a;
            case 3:
                RemoteViews remoteViews = (RemoteViews) obj2;
                FrameLayout frameLayout = (FrameLayout) obj;
                frameLayout.getClass();
                try {
                    frameLayout.removeAllViews();
                    frameLayout.addView(remoteViews.apply(frameLayout.getContext(), frameLayout));
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 4:
                ek6 ek6Var = (ek6) obj2;
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                if (ek6Var instanceof zj6) {
                    s22.b0(y34Var, "action", "ACTION_ADD_VIDEO");
                    s22.b0(y34Var, "addedVideoId", ((zj6) ek6Var).a);
                } else if (ek6Var instanceof ck6) {
                    s22.b0(y34Var, "action", "ACTION_REMOVE_VIDEO");
                    ck6 ck6Var = (ck6) ek6Var;
                    s22.b0(y34Var, "removedVideoId", ck6Var.a);
                    s22.b0(y34Var, "setVideoId", ck6Var.b);
                } else if (ek6Var instanceof bk6) {
                    s22.b0(y34Var, "action", "ACTION_MOVE_VIDEO_BEFORE");
                    bk6 bk6Var = (bk6) ek6Var;
                    s22.b0(y34Var, "setVideoId", bk6Var.a);
                    String str3 = bk6Var.b;
                    if (str3 != null) {
                        s22.b0(y34Var, "movedSetVideoIdSuccessor", str3);
                    }
                } else {
                    if (!(ek6Var instanceof dk6)) {
                        if (ek6Var instanceof ak6) {
                            s22.b0(y34Var, "action", "ACTION_SET_PLAYLIST_DESCRIPTION");
                            throw null;
                        }
                        k91.d();
                        return null;
                    }
                    s22.b0(y34Var, "action", "ACTION_SET_PLAYLIST_NAME");
                    s22.b0(y34Var, "playlistName", ((dk6) ek6Var).a);
                }
                return dj9.a;
            case 5:
                y34 y34Var2 = (y34) obj;
                y34Var2.getClass();
                s22.b0(y34Var2, "browseId", ((be4) obj2).X);
                return dj9.a;
            default:
                kj4 kj4Var = (kj4) obj2;
                y34 y34Var3 = (y34) obj;
                y34Var3.getClass();
                if (kj4Var == null || (str = kj4Var.a) == null) {
                    str = "FEmusic_home";
                }
                s22.b0(y34Var3, "browseId", str);
                if (kj4Var != null && (str2 = kj4Var.b) != null) {
                    s22.b0(y34Var3, "params", str2);
                }
                return dj9.a;
        }
    }
}
