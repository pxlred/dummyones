package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j85 extends Handler {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Object c;

    public j85(l85 l85Var) {
        this.b = new WeakReference(l85Var);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                WeakReference weakReference = (WeakReference) this.c;
                if (weakReference == null) {
                    return;
                }
                Messenger messenger = (Messenger) weakReference.get();
                l85 l85Var = (l85) ((WeakReference) this.b).get();
                if (messenger == null || l85Var == null) {
                    return;
                }
                Bundle data = message.getData();
                if (data != null) {
                    ClassLoader classLoader = xd5.class.getClassLoader();
                    classLoader.getClass();
                    data.setClassLoader(classLoader);
                }
                try {
                    if (message.what != 3) {
                        r55.p0("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                        return;
                    }
                    ao9.k(data.getBundle("data_options"));
                    ao9.k(data.getBundle("data_notify_children_changed_options"));
                    String string = data.getString("data_media_item_id");
                    o32.w(data.getParcelableArrayList("data_media_item_list"), m85.CREATOR);
                    if (l85Var.g != messenger) {
                        return;
                    }
                    if (string != null && l85Var.e.get(string) != null) {
                        throw new ClassCastException();
                    }
                    r55.J("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + string);
                    return;
                } catch (BadParcelableException unused) {
                    r55.M("MediaBrowserCompat", "Could not unparcel the data.");
                    return;
                }
            default:
                super.handleMessage(message);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j85(tc5 tc5Var, Looper looper) {
        super(looper);
        this.c = tc5Var;
    }
}
