.class public Lcom/google/android/material/textfield/OooO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/textfield/TextInputLayout$OooO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/textfield/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/textfield/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 2
    .param p1    # Lcom/google/android/material/textfield/TextInputLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    invoke-virtual {p1}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v1}, Lcom/google/android/material/textfield/OooO00o;->OooO0OO(Lcom/google/android/material/textfield/OooO00o;)Landroid/text/TextWatcher;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00O0;->OooO0o0()Landroid/view/View$OnFocusChangeListener;

    move-result-object v1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/google/android/material/textfield/OooO00o;->OooO0O0(Lcom/google/android/material/textfield/OooO00o;Landroid/widget/EditText;)Landroid/widget/EditText;

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {p1}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {p1}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO0OO(Lcom/google/android/material/textfield/OooO00o;)Landroid/text/TextWatcher;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    :cond_2
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o;->OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOo00O0;->OooOOO(Landroid/widget/EditText;)V

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o$OooO0O0;->OooO00o:Lcom/google/android/material/textfield/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/google/android/material/textfield/OooO00o;->OooO0Oo(Lcom/google/android/material/textfield/OooO00o;Lcom/ninja/engine/oOo00O0;)V

    return-void
.end method
