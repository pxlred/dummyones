package defpackage;

import android.media.MediaPlayer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u implements zh4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ u(k42 k42Var, MediaPlayer[] mediaPlayerArr) {
        this.X = (byte) 0;
        this.Y = mediaPlayerArr;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) obj;
                int i = f0.a[nh4Var.ordinal()];
                try {
                    if (i == 1) {
                        MediaPlayer mediaPlayer = mediaPlayerArr[0];
                        if (mediaPlayer != null) {
                            mediaPlayer.pause();
                        }
                    } else if (i == 2) {
                        MediaPlayer mediaPlayer2 = mediaPlayerArr[0];
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.start();
                        }
                    }
                    break;
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                ((h13) obj).b(nh4Var);
                break;
            case 2:
                el2 el2Var = (el2) obj;
                if (nh4Var != nh4.ON_STOP) {
                    if (nh4Var == nh4.ON_START) {
                        el2Var.V(true);
                        break;
                    }
                } else {
                    el2Var.V(false);
                    break;
                }
                break;
            case 3:
                xa7 xa7Var = (xa7) obj;
                if (nh4Var == nh4.ON_STOP && tt3.o0((qb7) xa7Var.d.getValue(), lb7.a)) {
                    xa7Var.a();
                    break;
                }
                break;
            case 4:
                xb5 xb5Var = (xb5) obj;
                if (nh4Var != nh4.ON_START) {
                    if (nh4Var == nh4.ON_STOP) {
                        xb5Var.c = false;
                        break;
                    }
                } else {
                    xb5Var.c = true;
                    break;
                }
                break;
            default:
                xu2 xu2Var = (xu2) obj;
                if (nh4Var == nh4.ON_STOP) {
                    xu2.a(xu2Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
