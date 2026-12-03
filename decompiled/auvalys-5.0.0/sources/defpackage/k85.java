package defpackage;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k85 extends MediaBrowser.ConnectionCallback {
    public final /* synthetic */ z44 a;

    public k85(z44 z44Var) {
        this.a = z44Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [oh3] */
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        mh3 mh3Var;
        z44 z44Var = this.a;
        l85 l85Var = (l85) z44Var.Z;
        byte b = 0;
        if (l85Var != null) {
            j85 j85Var = l85Var.d;
            MediaBrowser mediaBrowser = l85Var.b;
            try {
                Bundle bundleK = ao9.k(mediaBrowser.getExtras());
                if (bundleK != null) {
                    bundleK.getInt("extra_service_version", 0);
                    IBinder binder = bundleK.getBinder("extra_messenger");
                    if (binder != null) {
                        ka4 ka4Var = new ka4(binder, l85Var.c);
                        l85Var.f = ka4Var;
                        Messenger messenger = new Messenger(j85Var);
                        l85Var.g = messenger;
                        j85Var.getClass();
                        j85Var.c = new WeakReference(messenger);
                        try {
                            Context context = l85Var.a;
                            Bundle bundle = new Bundle();
                            bundle.putString("data_package_name", context.getPackageName());
                            bundle.putInt("data_calling_pid", Process.myPid());
                            bundle.putBundle("data_root_hints", (Bundle) ka4Var.Z);
                            ka4Var.h0(6, bundle, messenger);
                        } catch (RemoteException unused) {
                            r55.V("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    IBinder binder2 = bundleK.getBinder("extra_session_binder");
                    int i = rd5.h;
                    if (binder2 == null) {
                        mh3Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof oh3)) {
                            mh3 mh3Var2 = new mh3();
                            mh3Var2.g = binder2;
                            mh3Var = mh3Var2;
                        } else {
                            mh3Var = (oh3) iInterfaceQueryLocalInterface;
                        }
                    }
                    if (mh3Var != null) {
                        l85Var.h = new wd5(mediaBrowser.getSessionToken(), mh3Var);
                    }
                }
            } catch (IllegalStateException e) {
                r55.N("MediaBrowserCompat", "Unexpected IllegalStateException", e);
            }
        }
        jb5 jb5Var = (jb5) z44Var.h0;
        n85 n85Var = jb5Var.j;
        if (n85Var != null) {
            l85 l85Var2 = (l85) n85Var.Y;
            wd5 wd5Var = l85Var2.h;
            if (wd5Var == null) {
                wd5 wd5Var2 = new wd5(l85Var2.b.getSessionToken(), null);
                l85Var2.h = wd5Var2;
                wd5Var = wd5Var2;
            }
            y95 y95Var = jb5Var.b;
            y95Var.X0(new vp2(jb5Var, wd5Var, (byte) 10));
            y95Var.e.postDelayed(new fb5(jb5Var, b), 500L);
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        ((jb5) this.a.h0).b.V0();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        z44 z44Var = this.a;
        l85 l85Var = (l85) z44Var.Z;
        if (l85Var != null) {
            l85Var.f = null;
            l85Var.g = null;
            l85Var.h = null;
            j85 j85Var = l85Var.d;
            j85Var.getClass();
            j85Var.c = new WeakReference(null);
        }
        ((jb5) z44Var.h0).b.V0();
    }
}
