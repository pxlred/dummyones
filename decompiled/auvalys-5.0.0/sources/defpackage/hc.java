package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ hc(bq bqVar, String str, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.Z = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        String str = this.Z;
        bq bqVar = this.Y;
        switch (b) {
            case 0:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                return new md(bqVar, im1Var, str);
            case 1:
                im1 im1Var2 = (im1) obj;
                im1Var2.getClass();
                return new uv(bqVar, im1Var2, str);
            case 2:
                ((k42) obj).getClass();
                sl4 sl4Var = sl4.a;
                bqVar.getClass();
                ConcurrentHashMap concurrentHashMap = sl4.c;
                Integer num = (Integer) concurrentHashMap.get(str);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                concurrentHashMap.put(str, Integer.valueOf(iIntValue));
                ln4 ln4Var = ln4.a;
                ln4.b(bqVar, "chat:".concat(str));
                if (iIntValue == 1) {
                    gd7 gd7Var = fq4.a;
                    ln4.g(fq4.b(2, new k52(str, (byte) 20), "chat.sub", null));
                }
                return new ca(str, (byte) 12);
            case 3:
                im1 im1Var3 = (im1) obj;
                im1Var3.getClass();
                return new zu4(bqVar, im1Var3, str);
            case 4:
                im1 im1Var4 = (im1) obj;
                im1Var4.getClass();
                return new av4(bqVar, im1Var4, str);
            case 5:
                rk4 rk4Var = (rk4) obj;
                rk4Var.getClass();
                bq bqVar2 = this.Y;
                rr5.Y(bqVar2.b, null, null, new i53((Object) bqVar2, (Object) this.Z, (Object) rk4Var, (ek1) null, (byte) 20), 3);
                return dj9.a;
            case 6:
                im1 im1Var5 = (im1) obj;
                im1Var5.getClass();
                return new m06(bqVar, im1Var5, str);
            case 7:
                im1 im1Var6 = (im1) obj;
                im1Var6.getClass();
                return new j06(bqVar, im1Var6, str);
            case 8:
                im1 im1Var7 = (im1) obj;
                im1Var7.getClass();
                return new fn6(bqVar, im1Var7, str);
            case 9:
                im1 im1Var8 = (im1) obj;
                im1Var8.getClass();
                return new f5a(im1Var8, new f62(bqVar, str, ek1Var, b2));
            case DictionaryEntry.BASE_FORM /* 10 */:
                im1 im1Var9 = (im1) obj;
                im1Var9.getClass();
                tr7 tr7Var = new tr7(bqVar, im1Var9);
                if (!rp8.e0(str)) {
                    tr7Var.j(str);
                }
                return tr7Var;
            case DictionaryEntry.READING /* 11 */:
                im1 im1Var10 = (im1) obj;
                im1Var10.getClass();
                return new m28(bqVar, im1Var10, str);
            default:
                im1 im1Var11 = (im1) obj;
                im1Var11.getClass();
                return new v19(bqVar, im1Var11, str);
        }
    }
}
