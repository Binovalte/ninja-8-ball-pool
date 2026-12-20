.class public final Lcom/ninja/engine/oO00ooo0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00ooo0$OooO0Oo;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00ooo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/ContentInfo$Builder;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/ClipData;I)V
    .locals 0
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, p2}, Lcom/ninja/engine/oO0Oo00O;->OooO00o(Landroid/content/ClipData;I)Landroid/view/ContentInfo$Builder;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO00ooo0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO00ooo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lcom/ninja/engine/oO0O000o;->OooO00o()V

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooOO0o()Landroid/view/ContentInfo;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/ooOOoOo0;->OooO00o(Landroid/view/ContentInfo;)Landroid/view/ContentInfo$Builder;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO00ooo0;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00ooo0;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oO00ooo0$OooO0o;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/ninja/engine/oOo000oo;->OooO00o(Landroid/view/ContentInfo$Builder;)Landroid/view/ContentInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Lcom/ninja/engine/oO00ooo0$OooO0o;-><init>(Landroid/view/ContentInfo;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO00ooo0;-><init>(Lcom/ninja/engine/oO00ooo0$OooO0oO;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public OooO0O0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO00ooo;->OooO00o(Landroid/view/ContentInfo$Builder;I)Landroid/view/ContentInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0O000;->OooO00o(Landroid/view/ContentInfo$Builder;Landroid/os/Bundle;)Landroid/view/ContentInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Landroid/net/Uri;)V
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0;->OooO00o(Landroid/view/ContentInfo$Builder;Landroid/net/Uri;)Landroid/view/ContentInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o(Landroid/content/ClipData;)V
    .locals 1
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oO00oooo;->OooO00o(Landroid/view/ContentInfo$Builder;Landroid/content/ClipData;)Landroid/view/ContentInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0OO;->OooO00o:Landroid/view/ContentInfo$Builder;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oOo000o0;->OooO00o(Landroid/view/ContentInfo$Builder;I)Landroid/view/ContentInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
