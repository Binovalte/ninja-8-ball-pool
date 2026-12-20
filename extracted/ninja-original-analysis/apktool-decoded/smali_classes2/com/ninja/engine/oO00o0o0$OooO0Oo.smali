.class public final Lcom/ninja/engine/oO00o0o0$OooO0Oo;
.super Lcom/ninja/engine/oO00o0o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Vk;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00o0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oO00o0o<",
        "TE;>;",
        "Lcom/ninja/engine/Vk<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/oO00o0o0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO00o0o0<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00o0o0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO00o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00o0o0<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/oO00o0o;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/oO00o0o0$OooO0Oo;->OooOo:Lcom/ninja/engine/oO00o0o0;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oO00o0o;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0OoOo0(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/oO00o0o0$OooO0Oo;->OooOo:Lcom/ninja/engine/oO00o0o0;

    .line 4
    .line 5
    invoke-static {p1, p0}, Lcom/ninja/engine/oO00o0o0;->OooO00o(Lcom/ninja/engine/oO00o0o0;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
