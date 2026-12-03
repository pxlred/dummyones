package androidx.compose.material3;

import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SliderKt$ThumbContent$1$1$1 implements FlowCollector {
    public final /* synthetic */ SnapshotStateList $interactions;
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ SliderKt$ThumbContent$1$1$1(SnapshotStateList snapshotStateList, byte b) {
        this.$r8$classId = b;
        this.$interactions = snapshotStateList;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SnapshotStateList snapshotStateList = this.$interactions;
        switch (b) {
            case 0:
                Interaction interaction = (Interaction) obj;
                if (!(interaction instanceof FocusInteraction.Focus)) {
                    if (!(interaction instanceof FocusInteraction.Unfocus)) {
                        if (!(interaction instanceof PressInteraction.Press)) {
                            if (!(interaction instanceof PressInteraction.Release)) {
                                if (!(interaction instanceof PressInteraction.Cancel)) {
                                    if (!(interaction instanceof DragInteraction$Start)) {
                                        if (!(interaction instanceof DragInteraction$Stop)) {
                                            if (interaction instanceof DragInteraction$Cancel) {
                                                snapshotStateList.remove(((DragInteraction$Cancel) interaction).start);
                                                break;
                                            }
                                        } else {
                                            snapshotStateList.remove(((DragInteraction$Stop) interaction).start);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.add(interaction);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.remove(((PressInteraction.Cancel) interaction).press);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((PressInteraction.Release) interaction).press);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((FocusInteraction.Unfocus) interaction).focus);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction);
                    break;
                }
                break;
            case 1:
                Interaction interaction2 = (Interaction) obj;
                if (!(interaction2 instanceof HoverInteraction$Enter)) {
                    if (!(interaction2 instanceof HoverInteraction$Exit)) {
                        if (!(interaction2 instanceof FocusInteraction.Focus)) {
                            if (!(interaction2 instanceof FocusInteraction.Unfocus)) {
                                if (!(interaction2 instanceof PressInteraction.Press)) {
                                    if (!(interaction2 instanceof PressInteraction.Release)) {
                                        if (interaction2 instanceof PressInteraction.Cancel) {
                                            snapshotStateList.remove(((PressInteraction.Cancel) interaction2).press);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.remove(((PressInteraction.Release) interaction2).press);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.add(interaction2);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((FocusInteraction.Unfocus) interaction2).focus);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction2);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((HoverInteraction$Exit) interaction2).enter);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction2);
                    break;
                }
                break;
            case 2:
                Interaction interaction3 = (Interaction) obj;
                if (!(interaction3 instanceof HoverInteraction$Enter)) {
                    if (!(interaction3 instanceof HoverInteraction$Exit)) {
                        if (!(interaction3 instanceof FocusInteraction.Focus)) {
                            if (!(interaction3 instanceof FocusInteraction.Unfocus)) {
                                if (!(interaction3 instanceof PressInteraction.Press)) {
                                    if (!(interaction3 instanceof PressInteraction.Release)) {
                                        if (!(interaction3 instanceof PressInteraction.Cancel)) {
                                            if (!(interaction3 instanceof DragInteraction$Start)) {
                                                if (!(interaction3 instanceof DragInteraction$Stop)) {
                                                    if (interaction3 instanceof DragInteraction$Cancel) {
                                                        snapshotStateList.remove(((DragInteraction$Cancel) interaction3).start);
                                                        break;
                                                    }
                                                } else {
                                                    snapshotStateList.remove(((DragInteraction$Stop) interaction3).start);
                                                    break;
                                                }
                                            } else {
                                                snapshotStateList.add(interaction3);
                                                break;
                                            }
                                        } else {
                                            snapshotStateList.remove(((PressInteraction.Cancel) interaction3).press);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.remove(((PressInteraction.Release) interaction3).press);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.add(interaction3);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((FocusInteraction.Unfocus) interaction3).focus);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction3);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((HoverInteraction$Exit) interaction3).enter);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction3);
                    break;
                }
                break;
            case 3:
                Interaction interaction4 = (Interaction) obj;
                if (!(interaction4 instanceof HoverInteraction$Enter)) {
                    if (!(interaction4 instanceof HoverInteraction$Exit)) {
                        if (!(interaction4 instanceof FocusInteraction.Focus)) {
                            if (!(interaction4 instanceof FocusInteraction.Unfocus)) {
                                if (!(interaction4 instanceof PressInteraction.Press)) {
                                    if (!(interaction4 instanceof PressInteraction.Release)) {
                                        if (!(interaction4 instanceof PressInteraction.Cancel)) {
                                            if (!(interaction4 instanceof DragInteraction$Start)) {
                                                if (!(interaction4 instanceof DragInteraction$Stop)) {
                                                    if (interaction4 instanceof DragInteraction$Cancel) {
                                                        snapshotStateList.remove(((DragInteraction$Cancel) interaction4).start);
                                                        break;
                                                    }
                                                } else {
                                                    snapshotStateList.remove(((DragInteraction$Stop) interaction4).start);
                                                    break;
                                                }
                                            } else {
                                                snapshotStateList.add(interaction4);
                                                break;
                                            }
                                        } else {
                                            snapshotStateList.remove(((PressInteraction.Cancel) interaction4).press);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.remove(((PressInteraction.Release) interaction4).press);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.add(interaction4);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((FocusInteraction.Unfocus) interaction4).focus);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction4);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((HoverInteraction$Exit) interaction4).enter);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction4);
                    break;
                }
                break;
            case 4:
                Interaction interaction5 = (Interaction) obj;
                if (!(interaction5 instanceof HoverInteraction$Enter)) {
                    if (!(interaction5 instanceof HoverInteraction$Exit)) {
                        if (!(interaction5 instanceof FocusInteraction.Focus)) {
                            if (!(interaction5 instanceof FocusInteraction.Unfocus)) {
                                if (!(interaction5 instanceof PressInteraction.Press)) {
                                    if (!(interaction5 instanceof PressInteraction.Release)) {
                                        if (!(interaction5 instanceof PressInteraction.Cancel)) {
                                            if (!(interaction5 instanceof DragInteraction$Start)) {
                                                if (!(interaction5 instanceof DragInteraction$Stop)) {
                                                    if (interaction5 instanceof DragInteraction$Cancel) {
                                                        snapshotStateList.remove(((DragInteraction$Cancel) interaction5).start);
                                                        break;
                                                    }
                                                } else {
                                                    snapshotStateList.remove(((DragInteraction$Stop) interaction5).start);
                                                    break;
                                                }
                                            } else {
                                                snapshotStateList.add(interaction5);
                                                break;
                                            }
                                        } else {
                                            snapshotStateList.remove(((PressInteraction.Cancel) interaction5).press);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.remove(((PressInteraction.Release) interaction5).press);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.add(interaction5);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((FocusInteraction.Unfocus) interaction5).focus);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction5);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((HoverInteraction$Exit) interaction5).enter);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction5);
                    break;
                }
                break;
            default:
                Interaction interaction6 = (Interaction) obj;
                if (!(interaction6 instanceof HoverInteraction$Enter)) {
                    if (!(interaction6 instanceof HoverInteraction$Exit)) {
                        if (!(interaction6 instanceof FocusInteraction.Focus)) {
                            if (!(interaction6 instanceof FocusInteraction.Unfocus)) {
                                if (!(interaction6 instanceof PressInteraction.Press)) {
                                    if (!(interaction6 instanceof PressInteraction.Release)) {
                                        if (interaction6 instanceof PressInteraction.Cancel) {
                                            snapshotStateList.remove(((PressInteraction.Cancel) interaction6).press);
                                            break;
                                        }
                                    } else {
                                        snapshotStateList.remove(((PressInteraction.Release) interaction6).press);
                                        break;
                                    }
                                } else {
                                    snapshotStateList.add(interaction6);
                                    break;
                                }
                            } else {
                                snapshotStateList.remove(((FocusInteraction.Unfocus) interaction6).focus);
                                break;
                            }
                        } else {
                            snapshotStateList.add(interaction6);
                            break;
                        }
                    } else {
                        snapshotStateList.remove(((HoverInteraction$Exit) interaction6).enter);
                        break;
                    }
                } else {
                    snapshotStateList.add(interaction6);
                    break;
                }
                break;
        }
        return unit;
    }
}
