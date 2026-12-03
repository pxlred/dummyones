package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rd5 extends Binder implements oh3 {
    public static final /* synthetic */ int h = 0;
    public final WeakReference g;

    public rd5(sd5 sd5Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.g = new WeakReference(sd5Var);
    }

    @Override // defpackage.oh3
    public final int U() {
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var != null) {
            return sd5Var.k;
        }
        return -1;
    }

    @Override // defpackage.oh3
    public final boolean W() {
        return false;
    }

    @Override // defpackage.oh3
    public final void Z(lh3 lh3Var) {
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var == null || lh3Var == null) {
            return;
        }
        sd5Var.f.unregister(lh3Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (sd5Var.d) {
        }
    }

    @Override // defpackage.oh3
    public final zg6 i() {
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var == null) {
            return null;
        }
        zg6 zg6Var = sd5Var.g;
        xc5 xc5Var = sd5Var.i;
        if (zg6Var != null) {
            float f = zg6Var.h0;
            long j = zg6Var.l0;
            int i = zg6Var.X;
            long j2 = zg6Var.Y;
            long jA = -1;
            if (j2 != -1 && ((i == 3 || i == 4 || i == 5) && j > 0)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = ((long) (f * (jElapsedRealtime - j))) + j2;
                if (xc5Var != null && xc5Var.X.containsKey("android.media.metadata.DURATION")) {
                    jA = xc5Var.a("android.media.metadata.DURATION");
                }
                long j4 = (jA < 0 || j3 <= jA) ? j3 < 0 ? 0L : j3 : jA;
                ArrayList arrayList = new ArrayList();
                long j5 = zg6Var.Z;
                long j6 = zg6Var.i0;
                int i2 = zg6Var.j0;
                CharSequence charSequence = zg6Var.k0;
                List list = zg6Var.m0;
                if (list != null) {
                    arrayList.addAll(list);
                }
                return new zg6(zg6Var.X, j4, j5, zg6Var.h0, j6, i2, charSequence, jElapsedRealtime, arrayList, zg6Var.n0, zg6Var.o0);
            }
        }
        return zg6Var;
    }

    @Override // defpackage.oh3
    public final void j0(lh3 lh3Var) {
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var == null || lh3Var == null) {
            return;
        }
        sd5Var.f.register(lh3Var, new te5("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (sd5Var.d) {
        }
    }

    @Override // defpackage.oh3
    public final int k() {
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var != null) {
            return sd5Var.j;
        }
        return -1;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Bundle bundle;
        lh3 lh3Var = null;
        bundle = null;
        Bundle bundle2 = null;
        lh3 lh3Var2 = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof lh3)) {
                    kh3 kh3Var = new kh3();
                    kh3Var.g = strongBinder;
                    lh3Var = kh3Var;
                } else {
                    lh3Var = (lh3) iInterfaceQueryLocalInterface;
                }
            }
            j0(lh3Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof lh3)) {
                    kh3 kh3Var2 = new kh3();
                    kh3Var2.g = strongBinder2;
                    lh3Var2 = kh3Var2;
                } else {
                    lh3Var2 = (lh3) iInterfaceQueryLocalInterface2;
                }
            }
            Z(lh3Var2);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            zg6 zg6VarI = i();
            parcel2.getClass();
            parcel2.writeNoException();
            if (zg6VarI == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            zg6VarI.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            int iK = k();
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(iK);
            return true;
        }
        if (i == 45) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            W();
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(0);
            return true;
        }
        if (i == 47) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            int iU = U();
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(iU);
            return true;
        }
        if (i != 50) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        sd5 sd5Var = (sd5) this.g.get();
        if (sd5Var != null && (bundle = sd5Var.e) != null) {
            bundle2 = new Bundle(bundle);
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (bundle2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        bundle2.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
