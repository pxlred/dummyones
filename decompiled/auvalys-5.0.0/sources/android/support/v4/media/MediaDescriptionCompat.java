package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m9;
import defpackage.nb5;
import defpackage.ob5;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new m9((byte) 8);
    public final String X;
    public final CharSequence Y;
    public final CharSequence Z;
    public final CharSequence h0;
    public final Bitmap i0;
    public final Uri j0;
    public final Bundle k0;
    public final Uri l0;
    public MediaDescription m0;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.X = str;
        this.Y = charSequence;
        this.Z = charSequence2;
        this.h0 = charSequence3;
        this.i0 = bitmap;
        this.j0 = uri;
        this.k0 = bundle;
        this.l0 = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.Y) + ", " + ((Object) this.Z) + ", " + ((Object) this.h0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionA = this.m0;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = nb5.b();
            nb5.n(builderB, this.X);
            nb5.p(builderB, this.Y);
            nb5.o(builderB, this.Z);
            nb5.j(builderB, this.h0);
            nb5.l(builderB, this.i0);
            nb5.m(builderB, this.j0);
            nb5.k(builderB, this.k0);
            ob5.b(builderB, this.l0);
            mediaDescriptionA = nb5.a(builderB);
            this.m0 = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i);
    }
}
