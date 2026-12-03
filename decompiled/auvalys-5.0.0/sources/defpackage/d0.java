package defpackage;

import android.media.MediaPlayer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d0 implements j42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public d0(ei4 ei4Var, u uVar, k42 k42Var, MediaPlayer[] mediaPlayerArr) {
        this.a = (byte) 0;
        this.b = ei4Var;
        this.c = uVar;
        this.d = mediaPlayerArr;
    }

    @Override // defpackage.j42
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) obj;
                ((ei4) obj3).f((u) obj2);
                try {
                    MediaPlayer mediaPlayer = mediaPlayerArr[0];
                    if (mediaPlayer != null) {
                        mediaPlayer.release();
                    }
                } catch (Throwable unused) {
                }
                mediaPlayerArr[0] = null;
                break;
            case 1:
                ((f13) obj3).a();
                ((bi4) obj2).g().f((u) obj);
                break;
            case 2:
                ((r98) obj3).remove(obj2);
                ((pn) obj).c.k(obj2);
                break;
            case 3:
                ((bi4) obj3).g().f((n43) obj2);
                break;
            case 4:
                ((bi4) obj3).g().f((n43) obj2);
                e80 e80Var = (e80) ((ad7) obj).X;
                if (e80Var != null) {
                    e80Var.a();
                    break;
                }
                break;
            case 5:
                ((ei4) obj3).f((u) obj2);
                ((el2) obj).i1();
                break;
            default:
                on7 on7Var = (on7) obj3;
                tn7 tn7Var = (tn7) obj;
                if (on7Var.Y.k(obj2) == tn7Var) {
                    on7Var.X.put(obj2, tn7Var.X.d());
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
