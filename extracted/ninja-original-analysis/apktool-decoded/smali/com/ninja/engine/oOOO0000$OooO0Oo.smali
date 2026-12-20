.class public Lcom/ninja/engine/oOOO0000$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOO0000;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/textfield/TextInputEditText;

.field public final synthetic OooOo0:Landroid/widget/ImageView;

.field public final synthetic OooOo00:Lcom/google/android/material/textfield/TextInputEditText;

.field public final synthetic OooOo0O:Landroid/widget/TextView;

.field public final synthetic OooOo0o:Lcom/ninja/engine/oOOO0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0000;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Landroid/widget/ImageView;Landroid/widget/TextView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oOOO0000;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOOoo:Lcom/google/android/material/textfield/TextInputEditText;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo00:Lcom/google/android/material/textfield/TextInputEditText;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0O:Landroid/widget/TextView;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOOoo:Lcom/google/android/material/textfield/TextInputEditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oo00oO;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    check-cast p1, Landroid/text/Editable;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo00:Lcom/google/android/material/textfield/TextInputEditText;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/ninja/engine/oo00oO;->getText()Landroid/text/Editable;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    check-cast p1, Landroid/text/Editable;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oOOO0000;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-static {p1, p2}, Lcom/ninja/engine/oOOO0000;->o00O0Oo(Lcom/ninja/engine/oOOO0000;Z)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0:Landroid/widget/ImageView;

    .line 50
    .line 51
    sget p2, Lcom/ninja/engine/Yi$OooO0o0;->o0OoOo0:I

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0O:Landroid/widget/TextView;

    .line 57
    .line 58
    sget p2, Lcom/ninja/engine/Yi$OooOO0;->o00000oO:I

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oOOO0000;

    .line 65
    .line 66
    const/4 p2, 0x1

    .line 67
    invoke-static {p1, p2}, Lcom/ninja/engine/oOOO0000;->o00O0Oo(Lcom/ninja/engine/oOOO0000;Z)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0:Landroid/widget/ImageView;

    .line 71
    .line 72
    sget p2, Lcom/ninja/engine/Yi$OooO0o0;->OoooooO:I

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0Oo;->OooOo0O:Landroid/widget/TextView;

    .line 78
    .line 79
    sget p2, Lcom/ninja/engine/Yi$OooOO0;->OooOOoo:I

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :goto_1
    return-void
.end method
