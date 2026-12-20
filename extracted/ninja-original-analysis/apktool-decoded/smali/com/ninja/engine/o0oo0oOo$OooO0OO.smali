.class public Lcom/ninja/engine/o0oo0oOo$OooO0OO;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0oo0oOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lcom/ninja/engine/o0oo0oOo;",
        "Lcom/ninja/engine/o0oo0oOo$OooO0o0;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO00o:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/ninja/engine/o0oo0oOo;",
            "Lcom/ninja/engine/o0oo0oOo$OooO0o0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo0oOo$OooO0OO;

    .line 2
    .line 3
    const-string v1, "circularReveal"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0oo0oOo$OooO0OO;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/o0oo0oOo$OooO0OO;->OooO00o:Landroid/util/Property;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-class v0, Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o0oo0oOo;)Lcom/ninja/engine/o0oo0oOo$OooO0o0;
    .locals 0
    .param p1    # Lcom/ninja/engine/o0oo0oOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/o0oo0oOo;->getRevealInfo()Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0O0(Lcom/ninja/engine/o0oo0oOo;Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0oo0oOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0oo0oOo$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1, p2}, Lcom/ninja/engine/o0oo0oOo;->setRevealInfo(Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/o0oo0oOo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo0oOo$OooO0OO;->OooO00o(Lcom/ninja/engine/o0oo0oOo;)Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/o0oo0oOo;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oo0oOo$OooO0OO;->OooO0O0(Lcom/ninja/engine/o0oo0oOo;Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
