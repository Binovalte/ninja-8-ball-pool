.class public Lcom/ninja/engine/j;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/j$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/w;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/v;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0OO:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/w;Lcom/ninja/engine/v;Z)V
    .locals 0
    .param p1    # Lcom/ninja/engine/w;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/v;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/j;->OooO00o:Lcom/ninja/engine/w;

    iput-object p2, p0, Lcom/ninja/engine/j;->OooO0O0:Lcom/ninja/engine/v;

    iput-boolean p3, p0, Lcom/ninja/engine/j;->OooO0OO:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/w;Lcom/ninja/engine/v;ZLcom/ninja/engine/j$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/j;-><init>(Lcom/ninja/engine/w;Lcom/ninja/engine/v;Z)V

    return-void
.end method
