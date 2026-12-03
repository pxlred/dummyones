package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.m9;
import defpackage.u06;
import defpackage.yd5;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new m9(21);
    public final int X;
    public final long Y;
    public final long Z;
    public final float h0;
    public final long i0;
    public final int j0;
    public final CharSequence k0;
    public final long l0;
    public final ArrayList m0;
    public final long n0;
    public final Bundle o0;

    /* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new b();
        public final String X;
        public final CharSequence Y;
        public final int Z;
        public final Bundle h0;

        public CustomAction(Parcel parcel) {
            this.X = parcel.readString();
            this.Y = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.Z = parcel.readInt();
            this.h0 = parcel.readBundle(yd5.class.getClassLoader());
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
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.X = parcel.readInt();
        this.Y = parcel.readLong();
        this.h0 = parcel.readFloat();
        this.l0 = parcel.readLong();
        this.Z = parcel.readLong();
        this.i0 = parcel.readLong();
        this.k0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.m0 = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.n0 = parcel.readLong();
        this.o0 = parcel.readBundle(yd5.class.getClassLoader());
        this.j0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.X);
        sb.append(", position=");
        sb.append(this.Y);
        sb.append(", buffered position=");
        sb.append(this.Z);
        sb.append(", speed=");
        sb.append(this.h0);
        sb.append(", updated=");
        sb.append(this.l0);
        sb.append(", actions=");
        sb.append(this.i0);
        sb.append(", error code=");
        sb.append(this.j0);
        sb.append(", error message=");
        sb.append(this.k0);
        sb.append(", custom actions=");
        sb.append(this.m0);
        sb.append(", active item id=");
        return u06.q(sb, this.n0, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        parcel.writeLong(this.Y);
        parcel.writeFloat(this.h0);
        parcel.writeLong(this.l0);
        parcel.writeLong(this.Z);
        parcel.writeLong(this.i0);
        TextUtils.writeToParcel(this.k0, parcel, i);
        parcel.writeTypedList(this.m0);
        parcel.writeLong(this.n0);
        parcel.writeBundle(this.o0);
        parcel.writeInt(this.j0);
    }
}
