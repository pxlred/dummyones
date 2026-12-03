package androidx.media;

import android.media.AudioAttributes;
import defpackage.pp9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(pp9 pp9Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) pp9Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = pp9Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, pp9 pp9Var) {
        pp9Var.getClass();
        pp9Var.k(audioAttributesImplApi26.a, 1);
        pp9Var.j(audioAttributesImplApi26.b, 2);
    }
}
