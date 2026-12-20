.class public final Lcom/ninja/engine/Vk$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Kp;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Vk$OooO00o;->OooO0Oo(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Kp;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Kp<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Vk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Vk;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Vk$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/Vk;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooOooo(Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooO0000;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TE;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Vk$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/Vk;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooOo0()Lcom/ninja/engine/Kp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/ninja/engine/Vk$OooO00o$OooO00o$OooO00o;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p2, v2}, Lcom/ninja/engine/Vk$OooO00o$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/Kp;->OooOooo(Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
