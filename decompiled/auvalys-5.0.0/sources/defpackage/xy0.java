package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xy0 extends h23 implements y13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xy0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.l0;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                byte[] bArr = (byte[]) obj2;
                int iIntValue = ((Number) obj3).intValue();
                int iIntValue2 = ((Number) obj4).intValue();
                bArr.getClass();
                return Integer.valueOf(((zy0) obj5).readAt(jLongValue, bArr, iIntValue, iIntValue2));
            default:
                long jLongValue2 = ((Number) obj).longValue();
                byte[] bArr2 = (byte[]) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                int iIntValue4 = ((Number) obj4).intValue();
                bArr2.getClass();
                return Integer.valueOf(((zy0) obj5).readAt(jLongValue2, bArr2, iIntValue3, iIntValue4));
        }
    }
}
