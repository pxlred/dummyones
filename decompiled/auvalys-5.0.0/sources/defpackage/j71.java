package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j71 {
    public static final j71 X;
    public static final /* synthetic */ j71[] Y;

    static {
        j71 j71Var = new j71("PLAYLIST", 0);
        X = j71Var;
        Y = new j71[]{j71Var, new j71("LIKED", 1), new j71("DOWNLOADED", 2), new j71("CACHED", 3), new j71("UPLOADED", 4), new j71("AUTO", 5)};
    }

    public static j71 valueOf(String str) {
        return (j71) Enum.valueOf(j71.class, str);
    }

    public static j71[] values() {
        return (j71[]) Y.clone();
    }
}
