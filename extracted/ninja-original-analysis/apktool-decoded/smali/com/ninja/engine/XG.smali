.class public Lcom/ninja/engine/XG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/hB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/XG$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/hB<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/XG$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/XG$OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/XG;->OooO00o:Lcom/ninja/engine/XG$OooO00o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/hB$OooO00o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;",
            "Lcom/ninja/engine/hB$OooO00o;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Lcom/ninja/engine/hB$OooO00o;->OooO00o()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/XG;->OooO00o:Lcom/ninja/engine/XG$OooO00o;

    .line 8
    .line 9
    invoke-interface {p2}, Lcom/ninja/engine/hB$OooO00o;->OooO00o()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p1, p2}, Lcom/ninja/engine/XG$OooO00o;->OooO00o(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method
