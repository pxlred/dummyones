package defpackage;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fz {
    public final vr8 a;
    public final Handler b;
    public ol2 c;
    public ty d;
    public int f;
    public gz h;
    public float g = 1.0f;
    public byte e = 0;

    public fz(Context context, Looper looper, ol2 ol2Var) {
        this.a = yr8.f(new ez(context, (byte) 0));
        this.c = ol2Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.a.get();
        AudioFocusRequest audioFocusRequest = this.h.f;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        ol2 ol2Var = this.c;
        if (ol2Var != null) {
            ol2Var.l0.h(34);
        }
    }

    public final int c(int i, boolean z) {
        int i2;
        bz bzVar;
        if (i == 1 || (i2 = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b = this.e;
        if (z) {
            if (b != 2) {
                gz gzVar = this.h;
                if (gzVar == null) {
                    if (gzVar == null) {
                        bzVar = new bz();
                        ty tyVar = ty.i;
                        bzVar.a = i2;
                    } else {
                        bz bzVar2 = new bz();
                        bzVar2.a = gzVar.a;
                        bzVar = bzVar2;
                    }
                    ty tyVar2 = this.d;
                    boolean z2 = tyVar2 != null && tyVar2.a == 1;
                    tyVar2.getClass();
                    this.h = new gz(bzVar.a, new dz(this, (byte) 0), this.b, tyVar2, z2, true);
                }
                AudioManager audioManager = (AudioManager) this.a.get();
                AudioFocusRequest audioFocusRequest = this.h.f;
                audioFocusRequest.getClass();
                int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (b == 1) {
                return -1;
            }
            if (b == 3) {
                return 0;
            }
        }
        return 1;
    }
}
