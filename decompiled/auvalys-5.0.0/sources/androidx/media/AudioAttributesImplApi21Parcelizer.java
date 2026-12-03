package androidx.media;

import android.media.AudioAttributes;
import defpackage.pp9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(pp9 pp9Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) pp9Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = pp9Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, pp9 pp9Var) {
        pp9Var.getClass();
        pp9Var.k(audioAttributesImplApi21.a, 1);
        pp9Var.j(audioAttributesImplApi21.b, 2);
    }
}
