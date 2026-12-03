package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new m9((byte) 6);
    public final int X;
    public final MediaDescriptionCompat Y;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.X = parcel.readInt();
        this.Y = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.X + ", mDescription=" + this.Y + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        this.Y.writeToParcel(parcel, i);
    }
}
