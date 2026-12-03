package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j56 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ ArrayList j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j56(ArrayList arrayList, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new j56(arrayList, ek1Var, (byte) 0);
                x32.R(dj9Var);
                break;
            case 1:
                new j56(arrayList, ek1Var, (byte) 1);
                x32.R(dj9Var);
                break;
            case 2:
                new j56(arrayList, ek1Var, (byte) 2);
                x32.R(dj9Var);
                break;
            case 3:
                new j56(arrayList, ek1Var, (byte) 3);
                x32.R(dj9Var);
                break;
            case 4:
                new j56(arrayList, ek1Var, (byte) 4);
                x32.R(dj9Var);
                break;
            case 5:
                new j56(arrayList, ek1Var, (byte) 5);
                x32.R(dj9Var);
                break;
            case 6:
                new j56(arrayList, ek1Var, (byte) 6);
                x32.R(dj9Var);
                break;
            case 7:
                new j56(arrayList, ek1Var, (byte) 7);
                x32.R(dj9Var);
                break;
            case 8:
                new j56(arrayList, ek1Var, (byte) 8);
                x32.R(dj9Var);
                break;
            case 9:
                new j56(arrayList, ek1Var, (byte) 9);
                x32.R(dj9Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                new j56(arrayList, ek1Var, (byte) 10);
                x32.R(dj9Var);
                break;
            default:
                new j56(arrayList, ek1Var, (byte) 11);
                x32.R(dj9Var);
                break;
        }
        return arrayList;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        ArrayList arrayList = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                break;
            case 1:
                x32.R(obj);
                break;
            case 2:
                x32.R(obj);
                break;
            case 3:
                x32.R(obj);
                break;
            case 4:
                x32.R(obj);
                break;
            case 5:
                x32.R(obj);
                break;
            case 6:
                x32.R(obj);
                break;
            case 7:
                x32.R(obj);
                break;
            case 8:
                x32.R(obj);
                break;
            case 9:
                x32.R(obj);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                break;
            default:
                x32.R(obj);
                break;
        }
        return arrayList;
    }
}
