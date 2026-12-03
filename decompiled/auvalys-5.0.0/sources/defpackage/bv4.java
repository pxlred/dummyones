package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv4 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ bv4(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return jx.a;
            case 1:
                return tx.a;
            case 2:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 3:
            case 4:
                return null;
            case 5:
                rb2 rb2Var = hw4.a;
                return u02.o0;
            case 6:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 7:
                return o53.Companion.serializer();
            case 8:
            case 9:
            case DictionaryEntry.BASE_FORM /* 10 */:
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return Long.valueOf(System.nanoTime() / 1000000);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Boolean.FALSE;
            case 13:
                e86 e86Var = w05.a;
                w05.a.setValue(Boolean.valueOf(!w05.a()));
                return dj9Var;
            case 14:
                e86 e86Var2 = w05.a;
                return Boolean.valueOf(!((Boolean) w05.e.getValue()).booleanValue());
            case 15:
            case 16:
            case 17:
            case 18:
                return dj9Var;
            case 19:
                rf8 rf8Var = rf8.a;
                Boolean bool = (Boolean) rf8.c.getValue();
                bool.booleanValue();
                return bool;
            case 20:
                return Boolean.FALSE;
            case 21:
                return new h75(f91.e(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535), new rh9(), new u08(), dn5.a);
            case 22:
                return new ht(sl5.a);
            case 23:
                return tm5.Companion.serializer();
            case 24:
                return vr6.Companion.serializer();
            case 25:
                tm5[] tm5VarArrValues = tm5.values();
                tm5VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.MotionOutput", tm5VarArrValues);
            case 26:
                ss3 ss3Var = ss3.a;
                return new ht();
            case 27:
                rb2 rb2Var2 = w43.a;
                return sy.a;
            case 28:
                rb2 rb2Var3 = w43.a;
                return sy.a;
            default:
                return null;
        }
    }
}
