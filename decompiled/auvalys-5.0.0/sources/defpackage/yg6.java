package defpackage;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg6 implements Parcelable {
    public static final Parcelable.Creator<yg6> CREATOR = new m9((byte) 22);
    public final String X;
    public final CharSequence Y;
    public final int Z;
    public final Bundle h0;
    public PlaybackState.CustomAction i0;

    public yg6(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.X = string;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.Y = charSequence;
        this.Z = parcel.readInt();
        this.h0 = parcel.readBundle(xd5.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.Y) + ", mIcon=" + this.Z + ", mExtras=" + this.h0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.X);
        TextUtils.writeToParcel(this.Y, parcel, i);
        parcel.writeInt(this.Z);
        parcel.writeBundle(this.h0);
    }

    public yg6(String str, CharSequence charSequence, int i, Bundle bundle) {
        this.X = str;
        this.Y = charSequence;
        this.Z = i;
        this.h0 = bundle;
    }
}
