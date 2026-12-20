.class public Lcom/ninja/engine/lE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Jm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Jm<",
        "TZ;TZ;>;"
    }
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/lE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/lE<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/lE;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/lE;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/lE;->OooO00o:Lcom/ninja/engine/lE;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0O0()Lcom/ninja/engine/Jm;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/Jm<",
            "TZ;TZ;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/lE;->OooO00o:Lcom/ninja/engine/lE;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/vm;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "TZ;>;",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    return-object p1
.end method
