package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v1a {
    public static final v1a Z;
    public static final v1a h0;
    public static final v1a i0;
    public static final v1a j0;
    public static final /* synthetic */ v1a[] k0;
    public static final /* synthetic */ dg2 l0;
    public final char X;
    public final char Y;

    static {
        v1a v1aVar = new v1a("OBJ", 0, '{', '}');
        Z = v1aVar;
        v1a v1aVar2 = new v1a("LIST", 1, '[', ']');
        h0 = v1aVar2;
        v1a v1aVar3 = new v1a("MAP", 2, '{', '}');
        i0 = v1aVar3;
        v1a v1aVar4 = new v1a("POLY_OBJ", 3, '[', ']');
        j0 = v1aVar4;
        v1a[] v1aVarArr = {v1aVar, v1aVar2, v1aVar3, v1aVar4};
        k0 = v1aVarArr;
        l0 = new dg2(v1aVarArr);
    }

    public v1a(String str, int i, char c, char c2) {
        this.X = c;
        this.Y = c2;
    }

    public static v1a valueOf(String str) {
        return (v1a) Enum.valueOf(v1a.class, str);
    }

    public static v1a[] values() {
        return (v1a[]) k0.clone();
    }
}
