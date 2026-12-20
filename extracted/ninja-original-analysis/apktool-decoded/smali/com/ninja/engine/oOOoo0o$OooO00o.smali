.class public Lcom/ninja/engine/oOOoo0o$OooO00o;
.super Lcom/ninja/engine/oOOoo0o$OooO0O0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOoo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/widget/EditText;

.field public final OooO0O0:Lcom/ninja/engine/oOOooO;


# direct methods
.method public constructor <init>(Landroid/widget/EditText;Z)V
    .locals 1
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOOoo0o$OooO0O0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO00o:Landroid/widget/EditText;

    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOOooO;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oOOooO;-><init>(Landroid/widget/EditText;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOooO;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/ninja/engine/oOOoo0oO;->getInstance()Landroid/text/Editable$Factory;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setEditableFactory(Landroid/text/Editable$Factory;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener;
    .locals 1
    .param p1    # Landroid/text/method/KeyListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOOooO0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_1
    instance-of v0, p1, Landroid/text/method/NumberKeyListener;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_2
    new-instance v0, Lcom/ninja/engine/oOOooO0;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lcom/ninja/engine/oOOooO0;-><init>(Landroid/text/method/KeyListener;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOooO;->OooO0Oo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0OO(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 2
    .param p1    # Landroid/view/inputmethod/InputConnection;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOOoo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/oOOoo;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO00o:Landroid/widget/EditText;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1, p2}, Lcom/ninja/engine/oOOoo;-><init>(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0Oo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO;->OooO0o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO;->OooO0oo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO;->OooO0oO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
