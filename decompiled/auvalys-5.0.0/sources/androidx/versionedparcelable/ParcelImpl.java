package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m9;
import defpackage.qp9;
import defpackage.rp9;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new m9((byte) 15);
    public final rp9 X;

    public ParcelImpl(Parcel parcel) {
        this.X = new qp9(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new qp9(parcel).l(this.X);
    }

    public ParcelImpl(rp9 rp9Var) {
        this.X = rp9Var;
    }
}
