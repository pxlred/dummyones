package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class jo2 {
    public static final jo2 Y;
    public static final jo2 Z;
    public static final jo2[] h0;
    public static final /* synthetic */ jo2[] i0;
    public final byte X;

    /* JADX INFO: Fake field, exist only in values array */
    jo2 EF0;

    static {
        p14 p14Var = p14.DOUBLE;
        jo2 jo2Var = new jo2("DOUBLE", 0, 0, 1, p14Var);
        p14 p14Var2 = p14.FLOAT;
        jo2 jo2Var2 = new jo2("FLOAT", 1, 1, 1, p14Var2);
        p14 p14Var3 = p14.LONG;
        jo2 jo2Var3 = new jo2("INT64", 2, 2, 1, p14Var3);
        jo2 jo2Var4 = new jo2("UINT64", 3, 3, 1, p14Var3);
        p14 p14Var4 = p14.INT;
        jo2 jo2Var5 = new jo2("INT32", 4, 4, 1, p14Var4);
        jo2 jo2Var6 = new jo2("FIXED64", 5, 5, 1, p14Var3);
        jo2 jo2Var7 = new jo2("FIXED32", 6, 6, 1, p14Var4);
        p14 p14Var5 = p14.BOOLEAN;
        jo2 jo2Var8 = new jo2("BOOL", 7, 7, 1, p14Var5);
        p14 p14Var6 = p14.STRING;
        jo2 jo2Var9 = new jo2("STRING", 8, 8, 1, p14Var6);
        p14 p14Var7 = p14.MESSAGE;
        jo2 jo2Var10 = new jo2("MESSAGE", 9, 9, 1, p14Var7);
        p14 p14Var8 = p14.BYTE_STRING;
        jo2 jo2Var11 = new jo2("BYTES", 10, 10, 1, p14Var8);
        jo2 jo2Var12 = new jo2("UINT32", 11, 11, 1, p14Var4);
        p14 p14Var9 = p14.ENUM;
        jo2 jo2Var13 = new jo2("ENUM", 12, 12, 1, p14Var9);
        jo2 jo2Var14 = new jo2("SFIXED32", 13, 13, 1, p14Var4);
        jo2 jo2Var15 = new jo2("SFIXED64", 14, 14, 1, p14Var3);
        jo2 jo2Var16 = new jo2("SINT32", 15, 15, 1, p14Var4);
        jo2 jo2Var17 = new jo2("SINT64", 16, 16, 1, p14Var3);
        jo2 jo2Var18 = new jo2("GROUP", 17, 17, 1, p14Var7);
        jo2 jo2Var19 = new jo2("DOUBLE_LIST", 18, 18, 2, p14Var);
        jo2 jo2Var20 = new jo2("FLOAT_LIST", 19, 19, 2, p14Var2);
        jo2 jo2Var21 = new jo2("INT64_LIST", 20, 20, 2, p14Var3);
        jo2 jo2Var22 = new jo2("UINT64_LIST", 21, 21, 2, p14Var3);
        jo2 jo2Var23 = new jo2("INT32_LIST", 22, 22, 2, p14Var4);
        jo2 jo2Var24 = new jo2("FIXED64_LIST", 23, 23, 2, p14Var3);
        jo2 jo2Var25 = new jo2("FIXED32_LIST", 24, 24, 2, p14Var4);
        jo2 jo2Var26 = new jo2("BOOL_LIST", 25, 25, 2, p14Var5);
        jo2 jo2Var27 = new jo2("STRING_LIST", 26, 26, 2, p14Var6);
        jo2 jo2Var28 = new jo2("MESSAGE_LIST", 27, 27, 2, p14Var7);
        jo2 jo2Var29 = new jo2("BYTES_LIST", 28, 28, 2, p14Var8);
        jo2 jo2Var30 = new jo2("UINT32_LIST", 29, 29, 2, p14Var4);
        jo2 jo2Var31 = new jo2("ENUM_LIST", 30, 30, 2, p14Var9);
        jo2 jo2Var32 = new jo2("SFIXED32_LIST", 31, 31, 2, p14Var4);
        jo2 jo2Var33 = new jo2("SFIXED64_LIST", 32, 32, 2, p14Var3);
        jo2 jo2Var34 = new jo2("SINT32_LIST", 33, 33, 2, p14Var4);
        jo2 jo2Var35 = new jo2("SINT64_LIST", 34, 34, 2, p14Var3);
        jo2 jo2Var36 = new jo2("DOUBLE_LIST_PACKED", 35, 35, 3, p14Var);
        Y = jo2Var36;
        jo2 jo2Var37 = new jo2("FLOAT_LIST_PACKED", 36, 36, 3, p14Var2);
        jo2 jo2Var38 = new jo2("INT64_LIST_PACKED", 37, 37, 3, p14Var3);
        jo2 jo2Var39 = new jo2("UINT64_LIST_PACKED", 38, 38, 3, p14Var3);
        jo2 jo2Var40 = new jo2("INT32_LIST_PACKED", 39, 39, 3, p14Var4);
        jo2 jo2Var41 = new jo2("FIXED64_LIST_PACKED", 40, 40, 3, p14Var3);
        jo2 jo2Var42 = new jo2("FIXED32_LIST_PACKED", 41, 41, 3, p14Var4);
        jo2 jo2Var43 = new jo2("BOOL_LIST_PACKED", 42, 42, 3, p14Var5);
        jo2 jo2Var44 = new jo2("UINT32_LIST_PACKED", 43, 43, 3, p14Var4);
        jo2 jo2Var45 = new jo2("ENUM_LIST_PACKED", 44, 44, 3, p14Var9);
        jo2 jo2Var46 = new jo2("SFIXED32_LIST_PACKED", 45, 45, 3, p14Var4);
        jo2 jo2Var47 = new jo2("SFIXED64_LIST_PACKED", 46, 46, 3, p14Var3);
        jo2 jo2Var48 = new jo2("SINT32_LIST_PACKED", 47, 47, 3, p14Var4);
        jo2 jo2Var49 = new jo2("SINT64_LIST_PACKED", 48, 48, 3, p14Var3);
        Z = jo2Var49;
        i0 = new jo2[]{jo2Var, jo2Var2, jo2Var3, jo2Var4, jo2Var5, jo2Var6, jo2Var7, jo2Var8, jo2Var9, jo2Var10, jo2Var11, jo2Var12, jo2Var13, jo2Var14, jo2Var15, jo2Var16, jo2Var17, jo2Var18, jo2Var19, jo2Var20, jo2Var21, jo2Var22, jo2Var23, jo2Var24, jo2Var25, jo2Var26, jo2Var27, jo2Var28, jo2Var29, jo2Var30, jo2Var31, jo2Var32, jo2Var33, jo2Var34, jo2Var35, jo2Var36, jo2Var37, jo2Var38, jo2Var39, jo2Var40, jo2Var41, jo2Var42, jo2Var43, jo2Var44, jo2Var45, jo2Var46, jo2Var47, jo2Var48, jo2Var49, new jo2("GROUP_LIST", 49, 49, 2, p14Var7), new jo2("MAP", 50, 50, 4, p14.VOID)};
        jo2[] jo2VarArrValues = values();
        h0 = new jo2[jo2VarArrValues.length];
        for (jo2 jo2Var50 : jo2VarArrValues) {
            h0[jo2Var50.X] = jo2Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jo2(String str, int i, int i2, int i3, p14 p14Var) {
        this.X = i2;
        int iD = wl1.D(i3);
        if (iD == 1 || iD == 3) {
            Class cls = p14Var.X;
        }
        if (i3 == 1) {
            p14Var.ordinal();
        }
    }

    public static jo2 valueOf(String str) {
        return (jo2) Enum.valueOf(jo2.class, str);
    }

    public static jo2[] values() {
        return (jo2[]) i0.clone();
    }
}
