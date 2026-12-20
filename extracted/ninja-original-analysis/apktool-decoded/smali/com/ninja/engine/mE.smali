.class public final Lcom/ninja/engine/mE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/EA;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/EA<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/EA;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/EA<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/mE;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/mE;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/mE;->OooO0OO:Lcom/ninja/engine/EA;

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

.method public static OooO0OO()Lcom/ninja/engine/mE;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/mE<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/mE;->OooO0OO:Lcom/ninja/engine/EA;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/mE;

    .line 4
    .line 5
    return-object v0
.end method


# virtual methods
.method public OooO00o(Landroid/content/Context;Lcom/ninja/engine/vm;II)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/vm<",
            "TT;>;II)",
            "Lcom/ninja/engine/vm<",
            "TT;>;"
        }
    .end annotation

    .line 1
    return-object p2
.end method

.method public OooO0O0(Ljava/security/MessageDigest;)V
    .locals 0
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method
