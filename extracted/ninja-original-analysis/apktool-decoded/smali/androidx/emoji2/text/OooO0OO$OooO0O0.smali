.class public final Landroidx/emoji2/text/OooO0OO$OooO0O0;
.super Landroidx/emoji2/text/OooO0OO$OooO0OO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public volatile OooO0O0:Landroidx/emoji2/text/OooO0Oo;

.field public volatile OooO0OO:Landroidx/emoji2/text/OooO0o;


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/OooO0OO;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/emoji2/text/OooO0OO$OooO0OO;-><init>(Landroidx/emoji2/text/OooO0OO;)V

    return-void
.end method


# virtual methods
.method public OooO(Landroid/view/inputmethod/EditorInfo;)V
    .locals 3
    .param p1    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p1, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0OO:Landroidx/emoji2/text/OooO0o;

    invoke-virtual {v1}, Landroidx/emoji2/text/OooO0o;->OooO0oo()I

    move-result v1

    const-string v2, "android.support.text.emoji.emojiCompat_metadataVersion"

    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iget-object p1, p1, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    iget-boolean v0, v0, Landroidx/emoji2/text/OooO0OO;->OooO0oo:Z

    const-string v1, "android.support.text.emoji.emojiCompat_replaceAll"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method

.method public OooO00o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0OO:Landroidx/emoji2/text/OooO0o;

    invoke-virtual {v0}, Landroidx/emoji2/text/OooO0o;->OooO0oO()Lcom/ninja/engine/u6;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/u6;->Oooo0oO()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/CharSequence;I)I
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0Oo;->OooO0O0(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0OO(Ljava/lang/CharSequence;I)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0Oo(Ljava/lang/CharSequence;I)I
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0Oo;->OooO0o0(Ljava/lang/CharSequence;I)I

    move-result p1

    return p1
.end method

.method public OooO0o(Ljava/lang/CharSequence;I)Z
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    invoke-virtual {v0, p1, p2}, Landroidx/emoji2/text/OooO0Oo;->OooO0Oo(Ljava/lang/CharSequence;I)I

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    return p2
.end method

.method public OooO0o0(Ljava/lang/CharSequence;)Z
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    invoke-virtual {v0, p1}, Landroidx/emoji2/text/OooO0Oo;->OooO0OO(Ljava/lang/CharSequence;)I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0oO()V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Landroidx/emoji2/text/OooO0OO$OooO0O0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/emoji2/text/OooO0OO$OooO0O0$OooO00o;-><init>(Landroidx/emoji2/text/OooO0OO$OooO0O0;)V

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    iget-object v1, v1, Landroidx/emoji2/text/OooO0OO;->OooO0o:Landroidx/emoji2/text/OooO0OO$OooOO0;

    invoke-interface {v1, v0}, Landroidx/emoji2/text/OooO0OO$OooOO0;->OooO00o(Landroidx/emoji2/text/OooO0OO$OooOO0O;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    invoke-virtual {v1, v0}, Landroidx/emoji2/text/OooO0OO;->OooOo0O(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public OooO0oo(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence;
    .locals 6
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Landroidx/emoji2/text/OooO0Oo;->OooOO0o(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method

.method public OooOO0(Landroidx/emoji2/text/OooO0o;)V
    .locals 9
    .param p1    # Landroidx/emoji2/text/OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "metadataRepo cannot be null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Landroidx/emoji2/text/OooO0OO;->OooOo0O(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0OO:Landroidx/emoji2/text/OooO0o;

    new-instance p1, Landroidx/emoji2/text/OooO0Oo;

    iget-object v3, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0OO:Landroidx/emoji2/text/OooO0o;

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    invoke-static {v0}, Landroidx/emoji2/text/OooO0OO;->OooO00o(Landroidx/emoji2/text/OooO0OO;)Landroidx/emoji2/text/OooO0OO$OooOOO0;

    move-result-object v4

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    invoke-static {v0}, Landroidx/emoji2/text/OooO0OO;->OooO0O0(Landroidx/emoji2/text/OooO0OO;)Landroidx/emoji2/text/OooO0OO$OooO0o;

    move-result-object v5

    iget-object v0, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    iget-boolean v6, v0, Landroidx/emoji2/text/OooO0OO;->OooO:Z

    iget-object v7, v0, Landroidx/emoji2/text/OooO0OO;->OooOO0:[I

    invoke-static {}, Lcom/ninja/engine/oOOoo0oo;->OooO00o()Ljava/util/Set;

    move-result-object v8

    move-object v2, p1

    invoke-direct/range {v2 .. v8}, Landroidx/emoji2/text/OooO0Oo;-><init>(Landroidx/emoji2/text/OooO0o;Landroidx/emoji2/text/OooO0OO$OooOOO0;Landroidx/emoji2/text/OooO0OO$OooO0o;Z[ILjava/util/Set;)V

    iput-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0Oo;

    iget-object p1, p0, Landroidx/emoji2/text/OooO0OO$OooO0OO;->OooO00o:Landroidx/emoji2/text/OooO0OO;

    invoke-virtual {p1}, Landroidx/emoji2/text/OooO0OO;->OooOo0o()V

    return-void
.end method
