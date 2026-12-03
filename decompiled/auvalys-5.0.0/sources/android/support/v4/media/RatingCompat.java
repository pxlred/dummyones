package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new m9((byte) 24);
    public final int X;
    public final float Y;

    public RatingCompat(float f, int i) {
        this.X = i;
        this.Y = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.X;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.X);
        sb.append(" rating=");
        float f = this.Y;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        parcel.writeFloat(this.Y);
    }
}
