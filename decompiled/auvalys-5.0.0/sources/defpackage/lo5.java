package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lo5 extends Binder implements uh3 {
    public final /* synthetic */ MultiInstanceInvalidationService g;

    public lo5(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.g = multiInstanceInvalidationService;
        attachInterface(this, uh3.d);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = uh3.d;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        th3 th3Var = null;
        th3 th3Var2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                q0(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(th3.c);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof th3)) {
                    sh3 sh3Var = new sh3();
                    sh3Var.g = strongBinder;
                    th3Var2 = sh3Var;
                } else {
                    th3Var2 = (th3) iInterfaceQueryLocalInterface;
                }
            }
            int i3 = parcel.readInt();
            th3Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.g;
            synchronized (multiInstanceInvalidationService.Z) {
                multiInstanceInvalidationService.Z.unregister(th3Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(th3.c);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof th3)) {
                sh3 sh3Var2 = new sh3();
                sh3Var2.g = strongBinder2;
                th3Var = sh3Var2;
            } else {
                th3Var = (th3) iInterfaceQueryLocalInterface2;
            }
        }
        String string = parcel.readString();
        th3Var.getClass();
        int i4 = 0;
        if (string != null) {
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.g;
            synchronized (multiInstanceInvalidationService2.Z) {
                try {
                    int i5 = multiInstanceInvalidationService2.X + 1;
                    multiInstanceInvalidationService2.X = i5;
                    if (multiInstanceInvalidationService2.Z.register(th3Var, Integer.valueOf(i5))) {
                        multiInstanceInvalidationService2.Y.put(Integer.valueOf(i5), string);
                        i4 = i5;
                    } else {
                        multiInstanceInvalidationService2.X--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }

    @Override // defpackage.uh3
    public final void q0(int i, String[] strArr) {
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.g;
        synchronized (multiInstanceInvalidationService.Z) {
            String str = (String) multiInstanceInvalidationService.Y.get(Integer.valueOf(i));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.Z.beginBroadcast();
            int i2 = 0;
            while (true) {
                mo5 mo5Var = multiInstanceInvalidationService.Z;
                if (i2 >= iBeginBroadcast) {
                    mo5Var.finishBroadcast();
                    return;
                }
                try {
                    Object broadcastCookie = mo5Var.getBroadcastCookie(i2);
                    broadcastCookie.getClass();
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.Y.get(num);
                    if (i != iIntValue && str.equals(str2)) {
                        try {
                            ((th3) multiInstanceInvalidationService.Z.getBroadcastItem(i2)).n(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                    i2++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.Z.finishBroadcast();
                    throw th;
                }
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
