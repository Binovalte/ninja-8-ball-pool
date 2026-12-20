.class public final Lcom/ninja/engine/oOOooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOooO0o$OooO0O0;,
        Lcom/ninja/engine/oOOooO0o$OooO0OO;,
        Lcom/ninja/engine/oOOooO0o$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oOOooO0o;-><init>(Landroid/widget/TextView;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/widget/TextView;Z)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "textView cannot be null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_0

    new-instance p2, Lcom/ninja/engine/oOOooO0o$OooO0OO;

    invoke-direct {p2, p1}, Lcom/ninja/engine/oOOooO0o$OooO0OO;-><init>(Landroid/widget/TextView;)V

    :goto_0
    iput-object p2, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    goto :goto_1

    :cond_0
    new-instance p2, Lcom/ninja/engine/oOOooO0o$OooO00o;

    invoke-direct {p2, p1}, Lcom/ninja/engine/oOOooO0o$OooO00o;-><init>(Landroid/widget/TextView;)V

    goto :goto_0

    :goto_1
    return-void
.end method


# virtual methods
.method public OooO00o([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
    .locals 1
    .param p1    # [Landroid/text/InputFilter;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO00o([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO0O0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0OO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO0OO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO0Oo(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;
    .locals 1
    .param p1    # Landroid/text/method/TransformationMethod;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO0o(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOooO0o;->OooO00o:Lcom/ninja/engine/oOOooO0o$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOooO0o$OooO0O0;->OooO0o0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
