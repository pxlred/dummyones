package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ ao c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy(ao aoVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = aoVar;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.n();
    }
}
