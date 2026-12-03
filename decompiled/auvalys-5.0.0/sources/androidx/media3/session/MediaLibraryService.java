package androidx.media3.session;

import android.content.Intent;
import android.os.IBinder;
import defpackage.jc5;
import defpackage.md5;
import defpackage.ye5;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class MediaLibraryService extends MediaSessionService {
    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (!"androidx.media3.session.MediaLibraryService".equals(intent.getAction())) {
            return super.onBind(intent);
        }
        ye5 ye5Var = this.h0;
        ye5Var.getClass();
        return ye5Var;
    }

    @Override // androidx.media3.session.MediaSessionService
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract jc5 l(md5 md5Var);
}
