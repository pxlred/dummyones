package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class f1a {
    public static final b1a Z;
    public static final c1a h0;
    public static final d1a i0;
    public static final /* synthetic */ f1a[] j0;
    public final g1a X;
    public final byte Y;

    /* JADX INFO: Fake field, exist only in values array */
    f1a EF0;

    /* JADX INFO: Fake field, exist only in values array */
    f1a EF1;

    /* JADX INFO: Fake field, exist only in values array */
    f1a EF2;

    static {
        f1a f1aVar = new f1a("DOUBLE", 0, g1a.h0, 1);
        f1a f1aVar2 = new f1a("FLOAT", 1, g1a.Z, 5);
        g1a g1aVar = g1a.Y;
        f1a f1aVar3 = new f1a("INT64", 2, g1aVar, 0);
        f1a f1aVar4 = new f1a("UINT64", 3, g1aVar, 0);
        g1a g1aVar2 = g1a.X;
        f1a f1aVar5 = new f1a("INT32", 4, g1aVar2, 0);
        f1a f1aVar6 = new f1a("FIXED64", 5, g1aVar, 1);
        f1a f1aVar7 = new f1a("FIXED32", 6, g1aVar2, 5);
        f1a f1aVar8 = new f1a("BOOL", 7, g1a.i0, 0);
        b1a b1aVar = new b1a("STRING", 8, g1a.j0, 2);
        Z = b1aVar;
        g1a g1aVar3 = g1a.m0;
        c1a c1aVar = new c1a("GROUP", 9, g1aVar3, 3);
        h0 = c1aVar;
        d1a d1aVar = new d1a("MESSAGE", 10, g1aVar3, 2);
        i0 = d1aVar;
        j0 = new f1a[]{f1aVar, f1aVar2, f1aVar3, f1aVar4, f1aVar5, f1aVar6, f1aVar7, f1aVar8, b1aVar, c1aVar, d1aVar, new e1a("BYTES", 11, g1a.k0, 2), new f1a("UINT32", 12, g1aVar2, 0), new f1a("ENUM", 13, g1a.l0, 0), new f1a("SFIXED32", 14, g1aVar2, 5), new f1a("SFIXED64", 15, g1aVar, 1), new f1a("SINT32", 16, g1aVar2, 0), new f1a("SINT64", 17, g1aVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f1a(String str, int i, g1a g1aVar, int i2) {
        this.X = g1aVar;
        this.Y = i2;
    }

    public static f1a valueOf(String str) {
        return (f1a) Enum.valueOf(f1a.class, str);
    }

    public static f1a[] values() {
        return (f1a[]) j0.clone();
    }
}
