package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v50 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v50(bq bqVar, Context context, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.k0 = context;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((v50) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new v50(this.l0, this.k0, this.m0, ek1Var, (byte) 0);
            case 1:
                return new v50(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
            case 2:
                return new v50(this.k0, this.l0, this.m0, ek1Var, (byte) 2);
            default:
                return new v50(this.l0, this.k0, this.m0, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws va8 {
        int i;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.m0;
        Context context = this.k0;
        bq bqVar = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    try {
                        if (!z) {
                            x32.R(obj);
                            t tVar = t.Z;
                            this.j0 = true;
                            if (tVar.j(bqVar, this) == jm1Var) {
                                return jm1Var;
                            }
                        } else {
                            if (!z) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                        }
                        e86 e86Var = jb9.a;
                        String string = context.getString(R.string.account_auvalys_deleted);
                        string.getClass();
                        jb9.b(string, null);
                    } catch (g6 e) {
                        e86 e86Var2 = jb9.a;
                        m7 m7Var = e.X;
                        m7Var.getClass();
                        int iOrdinal = m7Var.ordinal();
                        if (iOrdinal == 0) {
                            i = R.string.social_err_offline;
                        } else if (iOrdinal == 1) {
                            i = R.string.account_auvalys_unreachable;
                        } else if (iOrdinal == 3) {
                            i = R.string.account_auvalys_gone;
                        } else if (iOrdinal != 4) {
                            switch (iOrdinal) {
                                case 7:
                                    i = R.string.account_auvalys_too_large;
                                    break;
                                case 8:
                                    i = R.string.account_auvalys_busy;
                                    break;
                                case 9:
                                    i = R.string.account_auvalys_server_full;
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    i = R.string.account_auvalys_unavailable;
                                    break;
                                case DictionaryEntry.READING /* 11 */:
                                    i = R.string.account_auvalys_server_error;
                                    break;
                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    i = R.string.account_auvalys_restore_broken;
                                    break;
                                case 13:
                                    i = R.string.seal_short;
                                    break;
                                default:
                                    i = R.string.social_err_later;
                                    break;
                            }
                        } else {
                            i = R.string.social_err_need_account;
                        }
                        String string2 = context.getString(i);
                        string2.getClass();
                        jb9.b(string2, Boolean.TRUE);
                    }
                    return dj9Var;
                } finally {
                    zq5Var.setValue(Boolean.FALSE);
                }
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    return dt1.p(context, bqVar, zq5Var, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z2) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    return dt1.p(context, bqVar, zq5Var, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    this.j0 = true;
                    obj = n29Var.l(bqVar, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                gb8 gb8Var = (gb8) obj;
                if (gb8Var != null) {
                    e86 e86Var3 = jb9.a;
                    if (gb8Var != gb8.j0) {
                        gb8 gb8Var2 = gb8.i0;
                    }
                    wl1.x(context, gb8Var == gb8.k0 ? R.string.temu_err_full : gb8Var == gb8.l0 ? R.string.temu_err_too_many : ua8.b(gb8Var), null);
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v50(Context context, bq bqVar, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = bqVar;
        this.m0 = zq5Var;
    }
}
