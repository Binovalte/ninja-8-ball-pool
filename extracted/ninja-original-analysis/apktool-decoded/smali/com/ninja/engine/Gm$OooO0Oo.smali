.class public Lcom/ninja/engine/Gm$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Gm;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "Ljava/lang/Integer;",
        "Landroid/net/Uri;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Gm$OooO0Oo;->OooO00o:Landroid/content/res/Resources;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/B7;)Lcom/ninja/engine/G6;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "Ljava/lang/Integer;",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/Gm;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/Gm$OooO0Oo;->OooO00o:Landroid/content/res/Resources;

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/kE;->OooO0OO()Lcom/ninja/engine/kE;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p1, v0, v1}, Lcom/ninja/engine/Gm;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/G6;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method
