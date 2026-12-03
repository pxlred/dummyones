package androidx.media;

import defpackage.pp9;
import defpackage.rp9;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pp9 pp9Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        rp9 rp9VarH = audioAttributesCompat.a;
        if (pp9Var.e(1)) {
            rp9VarH = pp9Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) rp9VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pp9 pp9Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        pp9Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        pp9Var.i(1);
        pp9Var.l(audioAttributesImpl);
    }
}
