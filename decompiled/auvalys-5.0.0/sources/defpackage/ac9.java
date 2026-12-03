package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ac9 {
    public static final /* synthetic */ ac9[] Z;
    public static final /* synthetic */ dg2 h0;
    public final ps3 X;
    public final int Y;

    static {
        ac9[] ac9VarArr = {new ac9("BASS", 0, new ps3(0, 3, 1), R.string.sound_eq_tone_bass), new ac9("VOCALS", 1, new ps3(4, 6, 1), R.string.sound_eq_tone_vocals), new ac9("TREBLE", 2, new ps3(7, 9, 1), R.string.sound_eq_tone_treble)};
        Z = ac9VarArr;
        h0 = new dg2(ac9VarArr);
    }

    public ac9(String str, int i, ps3 ps3Var, int i2) {
        this.X = ps3Var;
        this.Y = i2;
    }

    public static ac9 valueOf(String str) {
        return (ac9) Enum.valueOf(ac9.class, str);
    }

    public static ac9[] values() {
        return (ac9[]) Z.clone();
    }
}
