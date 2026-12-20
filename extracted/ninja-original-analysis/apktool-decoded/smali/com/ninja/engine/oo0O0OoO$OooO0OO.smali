.class public final Lcom/ninja/engine/oo0O0OoO$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo0O0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Ljava/lang/Class;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Landroidx/fragment/app/Fragment;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Class;Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0O0OoO$OooO0OO;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oo0O0OoO$OooO0OO;->OooO0O0:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oo0O0OoO$OooO0OO;->OooO0OO:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method
