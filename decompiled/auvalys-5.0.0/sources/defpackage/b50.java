package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b50 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ Context l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b50(bq bqVar, Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((b50) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.k0;
        Context context = this.l0;
        switch (b) {
            case 0:
                return new b50(bqVar, context, ek1Var, (byte) 0);
            case 1:
                return new b50(bqVar, context, ek1Var, (byte) 1);
            case 2:
                return new b50(context, bqVar, ek1Var, (byte) 2);
            case 3:
                return new b50(bqVar, context, ek1Var, (byte) 3);
            case 4:
                return new b50(context, bqVar, ek1Var, (byte) 4);
            default:
                return new b50(context, bqVar, ek1Var, (byte) 5);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        String string;
        byte b = this.i0;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        Context context = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    q41 q41Var = q41.a;
                    this.j0 = true;
                    obj = q41Var.a(bqVar, true, this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                g41 g41Var = (g41) obj;
                e86 e86Var = jb9.a;
                context.getClass();
                g41Var.getClass();
                f41 f41Var = f41.a;
                boolean zEquals = g41Var.equals(f41Var);
                e41 e41Var = e41.a;
                if (zEquals) {
                    string = context.getString(R.string.account_auvalys_backed_up);
                    string.getClass();
                } else if (g41Var.equals(e41Var)) {
                    string = context.getString(R.string.account_auvalys_unchanged);
                    string.getClass();
                } else {
                    boolean zEquals2 = g41Var.equals(d41.a);
                    int i = R.string.account_auvalys_gone;
                    if (zEquals2) {
                        string = context.getString(R.string.account_auvalys_gone);
                        string.getClass();
                    } else if (g41Var instanceof c41) {
                        m7 m7Var = ((c41) g41Var).a;
                        m7Var.getClass();
                        int iOrdinal = m7Var.ordinal();
                        if (iOrdinal == 0) {
                            i = R.string.social_err_offline;
                        } else if (iOrdinal == 1) {
                            i = R.string.account_auvalys_unreachable;
                        } else if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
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
                        }
                        string = context.getString(i);
                        string.getClass();
                    } else {
                        k91.d();
                    }
                }
                if (!g41Var.equals(f41Var) && !g41Var.equals(e41Var)) {
                    z = true;
                }
                jb9.b(string, Boolean.valueOf(z));
                break;
            case 1:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    t tVar = t.Z;
                    this.j0 = true;
                    if (tVar.v(bqVar, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                e86 e86Var2 = jb9.a;
                wl1.x(context, R.string.account_auvalys_signed_out, null);
                break;
            case 2:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    l62 l62Var = l62.a;
                    this.j0 = true;
                    if (l62Var.r(context, bqVar, this) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 3:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    js2 js2VarQ0 = bqVar.e.q0(r62.d);
                    u62 u62Var = new u62(context, (byte) 0);
                    this.j0 = true;
                    if (js2VarQ0.a(u62Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 4:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    sw4 sw4Var = sw4.a;
                    this.j0 = true;
                    Object objG = sw4Var.g(context, bqVar, this);
                    if (objG == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    sw4 sw4Var2 = sw4.a;
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    this.j0 = true;
                    if (sw4Var2.h(applicationContext, bqVar, this) == jm1Var) {
                        break;
                    }
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b50(Context context, bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.k0 = bqVar;
    }
}
