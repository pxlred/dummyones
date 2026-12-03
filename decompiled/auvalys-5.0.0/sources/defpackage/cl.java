package defpackage;

import android.os.DeadObjectException;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cl implements ud8 {
    public final View a;

    public cl(View view) {
        this.a = view;
    }

    @Override // defpackage.ud8
    public final void a() {
        try {
            this.a.playSoundEffect(0);
        } catch (DeadObjectException unused) {
        }
    }
}
