.class public abstract Lcom/ninja/engine/oO0o0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0o0o0$OooO00o;,
        Lcom/ninja/engine/oO0o0o0$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oO0o0o0;->OooO00o:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;
    .param p1    # Lcom/ninja/engine/oO0o0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public final OooO0O0()Ljava/util/Map;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o0o0;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method
