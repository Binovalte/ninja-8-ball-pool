.class public final Lcom/ninja/engine/oOO0000$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0000O$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0000;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOO0000O$OooO00o<",
        "TZ;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO0oOo;

.field public final synthetic OooO0O0:Lcom/ninja/engine/oOO0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOO0000;Lcom/ninja/engine/oO0oOo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0000$OooO0OO;->OooO0O0:Lcom/ninja/engine/oOO0000;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oOO0000$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0oOo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 2
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "TZ;>;)",
            "Lcom/ninja/engine/vm<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0OO;->OooO0O0:Lcom/ninja/engine/oOO0000;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOO0000$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0oOo;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/oOO0000;->OooOoO(Lcom/ninja/engine/oO0oOo;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
