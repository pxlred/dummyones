package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pb5 implements Parcelable {
    public static final Parcelable.Creator<pb5> CREATOR = new m9((byte) 7);
    public final String X;
    public final CharSequence Y;
    public final CharSequence Z;
    public final CharSequence h0;
    public final Bitmap i0;
    public byte[] j0;
    public final Uri k0;
    public final Bundle l0;
    public final Uri m0;
    public MediaDescription n0;

    public pb5(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.X = str;
        this.Y = charSequence;
        this.Z = charSequence2;
        this.h0 = charSequence3;
        this.i0 = bitmap;
        this.k0 = uri;
        this.l0 = bundle;
        this.m0 = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pb5 a(MediaDescription mediaDescription) {
        Uri mediaUri;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle bundleK = ao9.k(mediaDescription.getExtras());
        if (bundleK != null) {
            bundleK = new Bundle(bundleK);
        }
        Bundle bundle = null;
        if (bundleK != null) {
            mediaUri = (Uri) bundleK.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (mediaUri != null) {
                if (!bundleK.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleK.size() != 2) {
                    bundleK.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleK.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            if (mediaUri == null) {
                mediaUri = mediaDescription.getMediaUri();
            }
            pb5 pb5Var = new pb5(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
            pb5Var.n0 = mediaDescription;
            return pb5Var;
        }
        mediaUri = null;
        bundle = bundleK;
        if (mediaUri == null) {
        }
        pb5 pb5Var2 = new pb5(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
        pb5Var2.n0 = mediaDescription;
        return pb5Var2;
    }

    public final MediaDescription b() {
        MediaDescription mediaDescription = this.n0;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.X);
        builder.setTitle(this.Y);
        builder.setSubtitle(this.Z);
        builder.setDescription(this.h0);
        builder.setIconBitmap(this.i0);
        builder.setIconUri(this.k0);
        builder.setExtras(this.l0);
        builder.setMediaUri(this.m0);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.n0 = mediaDescriptionBuild;
        return mediaDescriptionBuild;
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
        b().writeToParcel(parcel, i);
    }
}
