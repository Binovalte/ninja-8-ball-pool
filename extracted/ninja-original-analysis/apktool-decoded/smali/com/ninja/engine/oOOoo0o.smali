.class public final Lcom/ninja/engine/oOOoo0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOoo0o$OooO0O0;,
        Lcom/ninja/engine/oOOoo0o$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

.field public OooO0O0:I

.field public OooO0OO:I


# direct methods
.method public constructor <init>(Landroid/widget/EditText;)V
    .locals 1
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oOOoo0o;-><init>(Landroid/widget/EditText;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/widget/EditText;Z)V
    .locals 1
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    iput v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO0O0:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO0OO:I

    const-string v0, "editText cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lcom/ninja/engine/oOOoo0o$OooO00o;

    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oOOoo0o$OooO00o;-><init>(Landroid/widget/EditText;Z)V

    iput-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener;
    .locals 1
    .param p1    # Landroid/text/method/KeyListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO00o(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO0O0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o(I)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOOoo0o;->OooO0OO:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO0Oo(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0o0(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 1
    .param p1    # Landroid/view/inputmethod/InputConnection;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO0OO(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public OooO0oO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO0o0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    const-string v0, "maxEmojiCount should be greater than 0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOO0(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/ninja/engine/oOOoo0o;->OooO0O0:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0o;->OooO00o:Lcom/ninja/engine/oOOoo0o$OooO0O0;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOoo0o$OooO0O0;->OooO0o(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
