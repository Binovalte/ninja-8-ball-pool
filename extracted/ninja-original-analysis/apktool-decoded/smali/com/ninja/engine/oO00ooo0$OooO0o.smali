.class public final Lcom/ninja/engine/oO00ooo0$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00ooo0$OooO0oO;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00ooo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/ContentInfo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/ContentInfo;)V
    .locals 0
    .param p1    # Landroid/view/ContentInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lcom/ninja/engine/oO00ooOo;->OooO00o(Ljava/lang/Object;)Landroid/view/ContentInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/net/Uri;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0O00o0;->OooO00o(Landroid/view/ContentInfo;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0()Landroid/content/ClipData;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0O00;->OooO00o(Landroid/view/ContentInfo;)Landroid/content/ClipData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0O00O;->OooO00o(Landroid/view/ContentInfo;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo()Landroid/view/ContentInfo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0O00oO;->OooO00o(Landroid/view/ContentInfo;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0O00o;->OooO00o(Landroid/view/ContentInfo;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ContentInfoCompat{"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o;->OooO00o:Landroid/view/ContentInfo;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "}"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
