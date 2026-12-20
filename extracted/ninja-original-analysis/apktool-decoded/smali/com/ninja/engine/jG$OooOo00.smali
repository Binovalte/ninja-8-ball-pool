.class public final Lcom/ninja/engine/jG$OooOo00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/OnReceiveContentListener;


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/jG;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooOo00"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Xb;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Xb;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Xb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/jG$OooOo00;->OooO00o:Lcom/ninja/engine/Xb;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceiveContent(Landroid/view/View;Landroid/view/ContentInfo;)Landroid/view/ContentInfo;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/ContentInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/oO00ooo0;->OooOOO0(Landroid/view/ContentInfo;)Lcom/ninja/engine/oO00ooo0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/jG$OooOo00;->OooO00o:Lcom/ninja/engine/Xb;

    .line 6
    .line 7
    invoke-interface {v1, p1, v0}, Lcom/ninja/engine/Xb;->OooO00o(Landroid/view/View;Lcom/ninja/engine/oO00ooo0;)Lcom/ninja/engine/oO00ooo0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    return-object p2

    .line 18
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooOO0o()Landroid/view/ContentInfo;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
