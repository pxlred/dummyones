package coil3.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import defpackage.bi4;
import defpackage.r33;
import defpackage.tt3;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ImageViewTarget extends r33 {
    private final ImageView view;

    public ImageViewTarget(ImageView imageView) {
        this.view = imageView;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageViewTarget) && tt3.o0(this.view, ((ImageViewTarget) obj).view);
    }

    @Override // defpackage.r33, defpackage.pe9
    public Drawable getDrawable() {
        return getView().getDrawable();
    }

    public int hashCode() {
        return this.view.hashCode();
    }

    @Override // defpackage.qw1
    public void onCreate(bi4 bi4Var) {
        bi4Var.getClass();
    }

    @Override // defpackage.qw1
    public void onDestroy(bi4 bi4Var) {
        bi4Var.getClass();
    }

    @Override // defpackage.qw1
    public void onPause(bi4 bi4Var) {
        bi4Var.getClass();
    }

    @Override // defpackage.qw1
    public void onResume(bi4 bi4Var) {
        bi4Var.getClass();
    }

    @Override // defpackage.r33
    public void setDrawable(Drawable drawable) {
        getView().setImageDrawable(drawable);
    }

    public String toString() {
        return "ImageViewTarget(view=" + this.view + ")";
    }

    @Override // defpackage.r33, defpackage.pe9
    public ImageView getView() {
        return this.view;
    }
}
