.class public abstract Lcom/ninja/engine/o0OOO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/lB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OOO0o0$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/lB<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/lB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/lB<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/lB;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/lB<",
            "Landroid/graphics/drawable/Drawable;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0OOO0o0;->OooO00o:Lcom/ninja/engine/lB;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0oOo;Z)Lcom/ninja/engine/hB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)",
            "Lcom/ninja/engine/hB<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0o0;->OooO00o:Lcom/ninja/engine/lB;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/lB;->OooO00o(Lcom/ninja/engine/oO0oOo;Z)Lcom/ninja/engine/hB;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, Lcom/ninja/engine/o0OOO0o0$OooO00o;

    .line 8
    .line 9
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/o0OOO0o0$OooO00o;-><init>(Lcom/ninja/engine/o0OOO0o0;Lcom/ninja/engine/hB;)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method

.method public abstract OooO0O0(Ljava/lang/Object;)Landroid/graphics/Bitmap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)",
            "Landroid/graphics/Bitmap;"
        }
    .end annotation
.end method
