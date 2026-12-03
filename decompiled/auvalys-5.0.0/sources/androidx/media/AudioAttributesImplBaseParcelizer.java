package androidx.media;

import defpackage.pp9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(pp9 pp9Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = pp9Var.f(0, 1);
        audioAttributesImplBase.b = pp9Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = pp9Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = pp9Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, pp9 pp9Var) {
        pp9Var.getClass();
        pp9Var.j(audioAttributesImplBase.a, 1);
        pp9Var.j(audioAttributesImplBase.b, 2);
        pp9Var.j(audioAttributesImplBase.c, 3);
        pp9Var.j(audioAttributesImplBase.d, 4);
    }
}
