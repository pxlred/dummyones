package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.media3.session.MediaSessionService;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye5 extends Binder implements rh3 {
    public final WeakReference g;
    public final Handler h;
    public final Set i;

    public ye5(MediaSessionService mediaSessionService) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.g = new WeakReference(mediaSessionService);
        this.h = new Handler(mediaSessionService.getApplicationContext().getMainLooper());
        this.i = Collections.synchronizedSet(new HashSet());
    }

    public static rh3 H0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof rh3)) {
            return (rh3) iInterfaceQueryLocalInterface;
        }
        qh3 qh3Var = new qh3();
        qh3Var.g = iBinder;
        return qh3Var;
    }

    @Override // defpackage.rh3
    public final void i0(jh3 jh3Var, Bundle bundle) {
        if (jh3Var == null || bundle == null) {
            k02.q(jh3Var);
            return;
        }
        try {
            mh1 mh1VarA = mh1.a(bundle);
            String str = mh1VarA.c;
            MediaSessionService mediaSessionService = (MediaSessionService) this.g.get();
            if (mediaSessionService == null) {
                k02.q(jh3Var);
                return;
            }
            int callingPid = Binder.getCallingPid();
            int callingUid = Binder.getCallingUid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = mh1VarA.d;
            }
            if (k02.n(mediaSessionService, str, callingUid) == 0) {
                te5 te5Var = new te5(str, callingPid, callingUid);
                boolean zF = n85.D(mediaSessionService.getApplicationContext()).F(te5Var);
                this.i.add(jh3Var);
                try {
                    this.h.post(new ad5(this, jh3Var, te5Var, mh1VarA, zF));
                    return;
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
            r55.p0("MSessionService", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
            k02.q(jh3Var);
        } catch (RuntimeException e) {
            r55.q0("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e);
            k02.q(jh3Var);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i != 3001) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        i0(mb5.H0(parcel.readStrongBinder()), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
