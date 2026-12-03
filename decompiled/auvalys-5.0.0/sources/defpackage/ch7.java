package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ch7 implements Parcelable {
    public static final Parcelable.Creator<ch7> CREATOR = new m9(25);
    public zh3 X;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                zh3 bh7Var = this.X;
                if (bh7Var == null) {
                    bh7Var = new bh7(this);
                    this.X = bh7Var;
                }
                parcel.writeStrongBinder(bh7Var.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
