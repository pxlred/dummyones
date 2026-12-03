package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ba5 extends ResultReceiver {
    public final WeakReference X;

    public ba5(ca5 ca5Var) {
        super(null);
        this.X = new WeakReference(ca5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [oh3] */
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        mh3 mh3Var;
        ca5 ca5Var = (ca5) this.X.get();
        if (ca5Var == null || bundle == null) {
            return;
        }
        synchronized (ca5Var.b) {
            wd5 wd5Var = ca5Var.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = rd5.h;
            rp9 rp9Var = null;
            if (binder == null) {
                mh3Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof oh3)) {
                    mh3 mh3Var2 = new mh3();
                    mh3Var2.g = binder;
                    mh3Var = mh3Var2;
                } else {
                    mh3Var = (oh3) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (wd5Var.X) {
                wd5Var.Z = mh3Var;
            }
            wd5 wd5Var2 = ca5Var.e;
            try {
                Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                if (bundle2 != null) {
                    bundle2.setClassLoader(y76.class.getClassLoader());
                    Parcelable parcelable = bundle2.getParcelable("a");
                    if (!(parcelable instanceof ParcelImpl)) {
                        throw new IllegalArgumentException("Invalid parcel");
                    }
                    rp9Var = ((ParcelImpl) parcelable).X;
                }
            } catch (RuntimeException unused) {
            }
            synchronized (wd5Var2.X) {
                wd5Var2.h0 = rp9Var;
            }
            ca5Var.a();
        }
    }
}
