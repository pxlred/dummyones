package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wd5 implements Parcelable {
    public static final Parcelable.Creator<wd5> CREATOR = new m9(13);
    public final MediaSession.Token Y;
    public oh3 Z;
    public final Object X = new Object();
    public rp9 h0 = null;

    public wd5(MediaSession.Token token, oh3 oh3Var) {
        this.Y = token;
        this.Z = oh3Var;
    }

    public final oh3 a() {
        oh3 oh3Var;
        synchronized (this.X) {
            oh3Var = this.Z;
        }
        return oh3Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wd5) {
            return this.Y.equals(((wd5) obj).Y);
        }
        return false;
    }

    public final int hashCode() {
        return this.Y.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.Y, i);
    }
}
