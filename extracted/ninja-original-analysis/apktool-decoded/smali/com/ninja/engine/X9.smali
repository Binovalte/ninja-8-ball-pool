.class public Lcom/ninja/engine/X9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/hB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/X9$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/hB<",
        "TR;>;"
    }
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/X9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/X9<",
            "*>;"
        }
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/lB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/lB<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/X9;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/X9;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/X9;->OooO00o:Lcom/ninja/engine/X9;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/X9$OooO00o;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/X9$OooO00o;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/X9;->OooO0O0:Lcom/ninja/engine/lB;

    .line 14
    .line 15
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

.method public static OooO0O0()Lcom/ninja/engine/hB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/hB<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/X9;->OooO00o:Lcom/ninja/engine/X9;

    .line 2
    .line 3
    return-object v0
.end method

.method public static OooO0OO()Lcom/ninja/engine/lB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/lB<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/X9;->OooO0O0:Lcom/ninja/engine/lB;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/hB$OooO00o;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
