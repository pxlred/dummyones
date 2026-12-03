package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gk1 {
    public static final /* synthetic */ gk1[] X = {new gk1("Default", 0), new gk1("Medium", 1), new gk1("High", 2), new gk1("Reduced", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    gk1 EF5;

    public static gk1 valueOf(String str) {
        return (gk1) Enum.valueOf(gk1.class, str);
    }

    public static gk1[] values() {
        return (gk1[]) X.clone();
    }
}
