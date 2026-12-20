.class public Lcom/ninja/engine/NG$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/NG;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/NG;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/NG;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/NG$OooO0OO;->OooOOoo:Lcom/ninja/engine/NG;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/NG$OooO0OO;->OooOOoo:Lcom/ninja/engine/NG;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/ninja/engine/NG;->setScrollState(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/NG$OooO0OO;->OooOOoo:Lcom/ninja/engine/NG;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/NG;->Oooo0O0()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
