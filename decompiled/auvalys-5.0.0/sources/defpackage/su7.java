package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;
import java.util.ServiceConfigurationError;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class su7 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ su7(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        ServiceConfigurationError serviceConfigurationError;
        byte b = this.X;
        int i = 12;
        Object obj = null;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return new hw7(1L);
            case 1:
                return null;
            case 2:
                return new jw7();
            case 3:
                try {
                    return s55.Q(nx7.i0(nx7.a0(Arrays.asList(new wy5()).iterator())));
                } finally {
                }
            case 4:
                try {
                    return s55.Q(nx7.i0(nx7.a0(Arrays.asList(new yt1[0]).iterator())));
                } finally {
                }
            case 5:
                return n62.N("");
            case 6:
                o08[] o08VarArrValues = o08.values();
                o08VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.ShadowTone", o08VarArrValues);
            case 7:
                return new u08();
            case 8:
                return rr5.a(1.0f);
            case 9:
                return rr5.a(1.0f);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new um(new ms3(0L), mj7.t, obj, i);
            case DictionaryEntry.READING /* 11 */:
                return new um(new p81(0L), new bh9(jk.Z, new kk(l91.e, (byte) 2)), obj, i);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new um(new qd9(ut8.a(0.5f, 0.5f)), qf2.c, obj, i);
            case 13:
                return dj9Var;
            case 14:
                return Float.valueOf(0.0f);
            case 15:
                return Float.valueOf(0.0f);
            case 16:
                return new ht(sp5.Companion.serializer());
            case 17:
                return new ht(c99.a);
            case 18:
                return dj9Var;
            case 19:
                return a78.Companion.serializer();
            case 20:
                ss3 ss3Var = ss3.a;
                return new ht();
            case 21:
                return new dk4(ss3.a, f78.a);
            case 22:
                return dj9Var;
            case 23:
                a78[] a78VarArrValues = a78.values();
                a78VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.playback.sleep.SleepScheduleMode", a78VarArrValues);
            case 24:
                return new ht(np8.a);
            case 25:
            case 26:
            case 27:
                return dj9Var;
            case 28:
                String string = UUID.randomUUID().toString();
                string.getClass();
                return zp8.L(string, "-", "");
            default:
                return dj9Var;
        }
    }
}
