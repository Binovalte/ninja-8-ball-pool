.class public Lcom/ninja/engine/Cd;
.super Lcom/ninja/engine/oOo00O0;
.source "SourceFile"


# instance fields
.field public OooO0o:Landroid/widget/EditText;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:I

.field public final OooO0oO:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/OooO00o;I)V
    .locals 0
    .param p1    # Lcom/google/android/material/textfield/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOo00O0;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 2
    .line 3
    .line 4
    sget p1, Lcom/ninja/engine/ak$OooO0oO;->o00000oo:I

    .line 5
    .line 6
    iput p1, p0, Lcom/ninja/engine/Cd;->OooO0o0:I

    .line 7
    .line 8
    new-instance p1, Lcom/ninja/engine/Bd;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lcom/ninja/engine/Bd;-><init>(Lcom/ninja/engine/Cd;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/Cd;->OooO0oO:Landroid/view/View$OnClickListener;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iput p2, p0, Lcom/ninja/engine/Cd;->OooO0o0:I

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public static OooOo(Landroid/widget/EditText;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x10

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x80

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x90

    .line 24
    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    const/16 v0, 0xe0

    .line 32
    .line 33
    if-ne p0, v0, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 p0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p0, 0x0

    .line 38
    :goto_0
    return p0
.end method

.method public static synthetic OooOo0O(Lcom/ninja/engine/Cd;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Cd;->OooOoO0(Landroid/view/View;)V

    return-void
.end method

.method private synthetic OooOoO0(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Cd;->OooOo0o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 24
    .line 25
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    if-ltz p1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public OooO0O0(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0OO()I
    .locals 1
    .annotation build Lcom/ninja/engine/dw;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->oooo00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/Cd;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0oO:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOOO(Landroid/widget/EditText;)V
    .locals 0
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Cd;->OooOo0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    return v0
.end method

.method public OooOOoo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Cd;->OooOo(Landroid/widget/EditText;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 10
    .line 11
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public OooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final OooOo0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Cd;->OooO0o:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v0, v0, Landroid/text/method/PasswordTransformationMethod;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method
