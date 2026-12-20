.class public Lcom/ninja/engine/oOOOOoo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/lB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOOOoo0$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/lB<",
        "Landroid/graphics/drawable/Drawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:Z

.field public OooO0OO:Lcom/ninja/engine/oOOOOoo;


# direct methods
.method public constructor <init>(IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/oOOOOoo0;->OooO00o:I

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/ninja/engine/oOOOOoo0;->OooO0O0:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0oOo;Z)Lcom/ninja/engine/hB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)",
            "Lcom/ninja/engine/hB<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/ninja/engine/oO0oOo;->OooOo0o:Lcom/ninja/engine/oO0oOo;

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/X9;->OooO0O0()Lcom/ninja/engine/hB;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoo0;->OooO0O0()Lcom/ninja/engine/hB;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    return-object p1
.end method

.method public final OooO0O0()Lcom/ninja/engine/hB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/hB<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoo0;->OooO0OO:Lcom/ninja/engine/oOOOOoo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oOOOOoo;

    .line 6
    .line 7
    iget v1, p0, Lcom/ninja/engine/oOOOOoo0;->OooO00o:I

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/ninja/engine/oOOOOoo0;->OooO0O0:Z

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oOOOOoo;-><init>(IZ)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoo0;->OooO0OO:Lcom/ninja/engine/oOOOOoo;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoo0;->OooO0OO:Lcom/ninja/engine/oOOOOoo;

    .line 17
    .line 18
    return-object v0
.end method
