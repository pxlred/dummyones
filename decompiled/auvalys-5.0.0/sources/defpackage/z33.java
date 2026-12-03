package defpackage;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface z33 {
    h43 J(int i, int i2, int i3);

    EGLSurface M(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void P(EGLDisplay eGLDisplay);

    EGLContext q(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface x(EGLDisplay eGLDisplay, Object obj, int i, boolean z);
}
