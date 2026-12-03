package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z95 extends Binder implements lh3 {
    public final WeakReference g;

    public z95(ib5 ib5Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.g = new WeakReference(ib5Var);
    }

    @Override // defpackage.lh3
    public final void a0(int i) {
        ib5 ib5Var = (ib5) this.g.get();
        if (ib5Var != null) {
            ib5Var.c(12, Integer.valueOf(i));
        }
    }

    @Override // defpackage.lh3
    public final void e(int i) {
        ib5 ib5Var = (ib5) this.g.get();
        if (ib5Var != null) {
            ib5Var.c(9, Integer.valueOf(i));
        }
    }

    @Override // defpackage.lh3
    public final void j(zg6 zg6Var) {
        ib5 ib5Var = (ib5) this.g.get();
        if (ib5Var != null) {
            ib5Var.c(2, zg6Var);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            j(parcel.readInt() != 0 ? zg6.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
        if (i == 9) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            e(parcel.readInt());
            return true;
        }
        if (i == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.g;
        switch (i) {
            case DictionaryEntry.READING /* 11 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                boolean z = parcel.readInt() != 0;
                ib5 ib5Var = (ib5) weakReference.get();
                if (ib5Var != null) {
                    ib5Var.c(11, Boolean.valueOf(z));
                }
                return true;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                a0(parcel.readInt());
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                ib5 ib5Var2 = (ib5) weakReference.get();
                if (ib5Var2 != null) {
                    ib5Var2.c(13, null);
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
