.class public final Lcom/google/android/material/timepicker/OooO0O0;
.super Lcom/ninja/engine/oOO0o0OO;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/timepicker/TimePickerView$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;
    }
.end annotation


# static fields
.field public static final o000O:Ljava/lang/String; = "TIME_PICKER_INPUT_MODE"

.field public static final o000O0o0:I = 0x0

.field public static final o000O0oO:I = 0x1

.field public static final o000O0oo:Ljava/lang/String; = "TIME_PICKER_TIME_MODEL"

.field public static final o000OO00:Ljava/lang/String; = "TIME_PICKER_TITLE_RES"

.field public static final o000OO0o:Ljava/lang/String; = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

.field public static final o000OOO:Ljava/lang/String; = "TIME_PICKER_POSITIVE_BUTTON_TEXT"

.field public static final o000OOo0:Ljava/lang/String; = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

.field public static final o000OOoO:Ljava/lang/String; = "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

.field public static final o000Oo00:Ljava/lang/String; = "TIME_PICKER_OVERRIDE_THEME_RES_ID"

.field public static final o0OoO0o:Ljava/lang/String; = "TIME_PICKER_TITLE_TEXT"


# instance fields
.field public o000:I
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation
.end field

.field public final o0000o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field

.field public final o0000o0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field public final o0000o0O:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field public final o0000o0o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/content/DialogInterface$OnCancelListener;",
            ">;"
        }
    .end annotation
.end field

.field public o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

.field public o0000oOO:Landroid/view/ViewStub;

.field public o0000oOo:Lcom/google/android/material/timepicker/OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public o0000ooO:Lcom/ninja/engine/Bz;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public o000O0:Landroid/widget/Button;

.field public o000O00:Ljava/lang/CharSequence;

.field public o000O000:I
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation
.end field

.field public o000O00O:Lcom/google/android/material/button/MaterialButton;

.field public o000O0O:Ljava/lang/CharSequence;

.field public o000O0O0:I

.field public o000O0Oo:I

.field public o000O0o:Ljava/lang/CharSequence;

.field public o000OO0O:Lcom/ninja/engine/zz;

.field public o000Oo0:I
    .annotation build Lcom/ninja/engine/dw;
    .end annotation
.end field

.field public o000OoO:I
    .annotation build Lcom/ninja/engine/dw;
    .end annotation
.end field

.field public o000Ooo:I
    .annotation build Lcom/ninja/engine/dw;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/ninja/engine/oOO0o0OO;-><init>()V

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0:Ljava/util/Set;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0O:Ljava/util/Set;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0o:Ljava/util/Set;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o:Ljava/util/Set;

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OoO:I

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Ooo:I

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Oo0:I

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O0:I

    return-void
.end method

.method public static synthetic o00O0o(Lcom/google/android/material/timepicker/OooO0O0;)Lcom/google/android/material/button/MaterialButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00O:Lcom/google/android/material/button/MaterialButton;

    return-object p0
.end method

.method public static synthetic o00O0o0(Lcom/google/android/material/timepicker/OooO0O0;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0O:Ljava/util/Set;

    return-object p0
.end method

.method public static synthetic o00O0o0O(Lcom/google/android/material/timepicker/OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    return p0
.end method

.method public static synthetic o00O0o0o(Lcom/google/android/material/timepicker/OooO0O0;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    return p1
.end method

.method public static synthetic o00O0oO(Lcom/google/android/material/timepicker/OooO0O0;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/timepicker/OooO0O0;->o00OOOo0(Lcom/google/android/material/button/MaterialButton;)V

    return-void
.end method

.method public static synthetic o00O0oOO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Lcom/google/android/material/timepicker/OooO0O0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0;->o00OO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Lcom/google/android/material/timepicker/OooO0O0;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic o00O0oOo(Lcom/google/android/material/timepicker/OooO0O0;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0:Ljava/util/Set;

    return-object p0
.end method

.method public static o00OO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Lcom/google/android/material/timepicker/OooO0O0;
    .locals 4
    .param p0    # Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/timepicker/OooO0O0;

    invoke-direct {v0}, Lcom/google/android/material/timepicker/OooO0O0;-><init>()V

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "TIME_PICKER_TIME_MODEL"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO00o(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Lcom/ninja/engine/zz;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0O0(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0O0(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const-string v3, "TIME_PICKER_INPUT_MODE"

    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_0
    const-string v2, "TIME_PICKER_TITLE_RES"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0OO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)I

    move-result v3

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0Oo(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_1

    const-string v2, "TIME_PICKER_TITLE_TEXT"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0Oo(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :cond_1
    const-string v2, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0o0(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)I

    move-result v3

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0o(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_2

    const-string v2, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0o(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :cond_2
    const-string v2, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0oO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)I

    move-result v3

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0oo(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_3

    const-string v2, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO0oo(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :cond_3
    const-string v2, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    invoke-static {p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;->OooO(Lcom/google/android/material/timepicker/OooO0O0$OooO0Oo;)I

    move-result p0

    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->o000o0O(Landroid/os/Bundle;)V

    return-object v0
.end method

.method public static synthetic o00oOOo(Lcom/google/android/material/timepicker/OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0O0;->oo0O()V

    return-void
.end method


# virtual methods
.method public OooO0O0()V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00O:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/OooO0O0;->o00OOOo0(Lcom/google/android/material/button/MaterialButton;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    invoke-virtual {v0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOO0O()V

    return-void
.end method

.method public o00000O0(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOO0o0OO;->o00000O0(Landroid/os/Bundle;)V

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    move-result-object p1

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/timepicker/OooO0O0;->o00OOO(Landroid/os/Bundle;)V

    return-void
.end method

.method public final o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget p3, Lcom/ninja/engine/ak$OooOO0O;->ooOO:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    sget p2, Lcom/ninja/engine/ak$OooO0oo;->oo0oOO0:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/timepicker/TimePickerView;

    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

    invoke-virtual {p2, p0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOo0(Lcom/google/android/material/timepicker/TimePickerView$OooO0Oo;)V

    sget p2, Lcom/ninja/engine/ak$OooO0oo;->oo0o0O0:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/view/ViewStub;

    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOO:Landroid/view/ViewStub;

    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o00O0OOo:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00O:Lcom/google/android/material/button/MaterialButton;

    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o000o00o:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iget p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OoO:I

    if-eqz p3, :cond_0

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    goto :goto_0

    :cond_0
    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0o:Ljava/lang/CharSequence;

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-nez p3, :cond_1

    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0o:Ljava/lang/CharSequence;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00O:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p0, p2}, Lcom/google/android/material/timepicker/OooO0O0;->o00OOOo0(Lcom/google/android/material/button/MaterialButton;)V

    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o00O0Oo0:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    new-instance p3, Lcom/google/android/material/timepicker/OooO0O0$OooO00o;

    invoke-direct {p3, p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO00o;-><init>(Lcom/google/android/material/timepicker/OooO0O0;)V

    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Ooo:I

    if-eqz p3, :cond_2

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    goto :goto_1

    :cond_2
    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O:Ljava/lang/CharSequence;

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-nez p3, :cond_3

    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O:Ljava/lang/CharSequence;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    :goto_1
    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o00O0OO:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0:Landroid/widget/Button;

    new-instance p3, Lcom/google/android/material/timepicker/OooO0O0$OooO0O0;

    invoke-direct {p3, p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0O0;-><init>(Lcom/google/android/material/timepicker/OooO0O0;)V

    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Oo0:I

    if-eqz p2, :cond_4

    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0:Landroid/widget/Button;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(I)V

    goto :goto_2

    :cond_4
    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00:Ljava/lang/CharSequence;

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_5

    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0:Landroid/widget/Button;

    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00:Ljava/lang/CharSequence;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    :goto_2
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0O0;->oOooo0o()V

    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00O:Lcom/google/android/material/button/MaterialButton;

    new-instance p3, Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;

    invoke-direct {p3, p0}, Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;-><init>(Lcom/google/android/material/timepicker/OooO0O0;)V

    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p1
.end method

.method public o00000oo()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOO0o0OO;->o00000oo()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOo:Lcom/google/android/material/timepicker/OooO0OO;

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/TimePickerView;->OoooOo0(Lcom/google/android/material/timepicker/TimePickerView$OooO0Oo;)V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

    :cond_0
    return-void
.end method

.method public o0000OoO(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOO0o0OO;->o0000OoO(Landroid/os/Bundle;)V

    const-string v0, "TIME_PICKER_TIME_MODEL"

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v0, "TIME_PICKER_INPUT_MODE"

    iget v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v0, "TIME_PICKER_TITLE_RES"

    iget v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OoO:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v0, "TIME_PICKER_TITLE_TEXT"

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0o:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    iget v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Ooo:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    iget v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Oo0:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    const-string v0, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    iget v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O0:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    return-void
.end method

.method public o0000o0o(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->o0000o0o(Landroid/view/View;Landroid/os/Bundle;)V

    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    instance-of p2, p2, Lcom/google/android/material/timepicker/OooO0o0;

    if-eqz p2, :cond_0

    new-instance p2, Lcom/ninja/engine/t5;

    invoke-direct {p2, p0}, Lcom/ninja/engine/t5;-><init>(Lcom/google/android/material/timepicker/OooO0O0;)V

    const-wide/16 v0, 0x64

    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public o00O(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final o00O0O0o(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 6
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0O0;->o00OO0o()I

    move-result v1

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/j5;

    sget v2, Lcom/ninja/engine/ak$OooO0OO;->o0o0OoO:I

    sget v3, Lcom/ninja/engine/ak$OooOOO;->oO0oOooo:I

    const/4 v4, 0x0

    invoke-direct {v1, v0, v4, v2, v3}, Lcom/ninja/engine/j5;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOOOo000:[I

    sget v3, Lcom/ninja/engine/ak$OooO0OO;->o0o0OoO:I

    sget v5, Lcom/ninja/engine/ak$OooOOO;->oO0oOooo:I

    invoke-virtual {v0, v4, v2, v3, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOOo00O:I

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O000:I

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOOo00o:I

    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000:I

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOOo00:I

    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v3

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->OoooOoo(Landroid/content/Context;)V

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroid/view/Window;->requestFeature(I)Z

    const/4 v2, -0x2

    invoke-virtual {v0, v2, v2}, Landroid/view/Window;->setLayout(II)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    move-result v0

    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    return-object p1
.end method

.method public o00O0OOo(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOO0o0OO;->o00O0OOo(Z)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0O0;->oOooo0o()V

    return-void
.end method

.method public o00O0oo(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00O0oo0(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00O0ooo(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0O:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00OO0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method public o00OO000()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0o:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method public o00OO00O()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method public o00OO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0O:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    return-void
.end method

.method public o00OO0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x0L
        to = 0x17L
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0O:I

    rem-int/lit8 v0, v0, 0x18

    return v0
.end method

.method public final o00OO0O0(I)Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    new-instance p1, Landroid/util/Pair;

    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O000:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooOOO0;->o00000O0:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-direct {p1, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "no icon for mode: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance p1, Landroid/util/Pair;

    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooOOO0;->o0000Ooo:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-direct {p1, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public o00OO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    return v0
.end method

.method public final o00OO0o()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O0:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0o0OoOO:I

    invoke-static {v0, v1}, Lcom/ninja/engine/m1;->OooO00o(Landroid/content/Context;I)Landroid/util/TypedValue;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    :goto_0
    return v0
.end method

.method public o00OO0o0()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x0L
        to = 0x3bL
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0o:I

    return v0
.end method

.method public o00OO0oO()Lcom/google/android/material/timepicker/OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOo:Lcom/google/android/material/timepicker/OooO0OO;

    return-object v0
.end method

.method public final o00OO0oo(ILcom/google/android/material/timepicker/TimePickerView;Landroid/view/ViewStub;)Lcom/ninja/engine/Bz;
    .locals 0
    .param p2    # Lcom/google/android/material/timepicker/TimePickerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewStub;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOo:Lcom/google/android/material/timepicker/OooO0OO;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/google/android/material/timepicker/OooO0OO;

    .line 8
    .line 9
    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    .line 10
    .line 11
    invoke-direct {p1, p2, p3}, Lcom/google/android/material/timepicker/OooO0OO;-><init>(Lcom/google/android/material/timepicker/TimePickerView;Lcom/ninja/engine/zz;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOo:Lcom/google/android/material/timepicker/OooO0OO;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    .line 18
    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p3}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    new-instance p2, Lcom/google/android/material/timepicker/OooO0o0;

    .line 28
    .line 29
    iget-object p3, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    .line 30
    .line 31
    invoke-direct {p2, p1, p3}, Lcom/google/android/material/timepicker/OooO0o0;-><init>(Landroid/widget/LinearLayout;Lcom/ninja/engine/zz;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    .line 35
    .line 36
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/OooO0o0;->OooO0oo()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oo0:Lcom/google/android/material/timepicker/OooO0o0;

    .line 42
    .line 43
    return-object p1
.end method

.method public final o00OOO(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "TIME_PICKER_TIME_MODEL"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/zz;

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ninja/engine/zz;

    invoke-direct {v0}, Lcom/ninja/engine/zz;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo0:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    const-string v0, "TIME_PICKER_INPUT_MODE"

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    const-string v0, "TIME_PICKER_TITLE_RES"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OoO:I

    const-string v0, "TIME_PICKER_TITLE_TEXT"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0o:Ljava/lang/CharSequence;

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Ooo:I

    const-string v0, "TIME_PICKER_POSITIVE_BUTTON_TEXT"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O:Ljava/lang/CharSequence;

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000Oo0:I

    const-string v0, "TIME_PICKER_NEGATIVE_BUTTON_TEXT"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O00:Ljava/lang/CharSequence;

    const-string v0, "TIME_PICKER_OVERRIDE_THEME_RES_ID"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0O0:I

    return-void
.end method

.method public o00OOO0(Landroid/content/DialogInterface$OnDismissListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00OOO00(Landroid/content/DialogInterface$OnCancelListener;)Z
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00OOO0O(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0O:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public o00OOOO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x17L
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/zz;->OooOOO0(I)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ninja/engine/Bz;->OooO0O0()V

    :cond_0
    return-void
.end method

.method public o00OOOO0(Lcom/ninja/engine/Bz;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Bz;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    .line 2
    .line 3
    return-void
.end method

.method public o00OOOOo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x3bL
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000OO0O:Lcom/ninja/engine/zz;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/zz;->OooOo(I)V

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ninja/engine/Bz;->OooO0O0()V

    :cond_0
    return-void
.end method

.method public final o00OOOo0(Lcom/google/android/material/button/MaterialButton;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOO:Landroid/view/ViewStub;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/ninja/engine/Bz;->OooO0oO()V

    :cond_1
    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oO0:Lcom/google/android/material/timepicker/TimePickerView;

    iget-object v2, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000oOO:Landroid/view/ViewStub;

    invoke-virtual {p0, v0, v1, v2}, Lcom/google/android/material/timepicker/OooO0O0;->o00OO0oo(ILcom/google/android/material/timepicker/TimePickerView;Landroid/view/ViewStub;)Lcom/ninja/engine/Bz;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    invoke-interface {v0}, Lcom/ninja/engine/Bz;->OooO00o()V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    invoke-interface {v0}, Lcom/ninja/engine/Bz;->OooO0O0()V

    iget v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0Oo:I

    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/OooO0O0;->o00OO0O0(I)Landroid/util/Pair;

    move-result-object v0

    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/google/android/material/button/MaterialButton;->setIconResource(I)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OoooO0O()Landroid/content/res/Resources;

    move-result-object v1

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Landroid/view/View;->sendAccessibilityEvent(I)V

    :cond_2
    :goto_0
    return-void
.end method

.method public o0o0Oo(Landroid/view/View$OnClickListener;)Z
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final oOooo0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o000O0:Landroid/widget/Button;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O0O0O()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/16 v1, 0x8

    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o0o:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnCancelListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnCancelListener;->onCancel(Landroid/content/DialogInterface;)V

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/oOO0o0OO;->onCancel(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000o:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/oOO0o0OO;->onDismiss(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public final synthetic oo0O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0O0;->o0000ooO:Lcom/ninja/engine/Bz;

    instance-of v1, v0, Lcom/google/android/material/timepicker/OooO0o0;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/google/android/material/timepicker/OooO0o0;

    invoke-virtual {v0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOO0O()V

    :cond_0
    return-void
.end method
