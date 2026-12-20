.class public final Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo0O0Oo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO00o;,
        Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0Oo:Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/oo0O0Oo0$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oo0O0Oo0$OooO0OO$OooO0O0;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 10
    .line 11
    invoke-static {}, Lcom/ninja/engine/uq;->OooOO0O()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lcom/ninja/engine/J0;->OooOoO()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-direct {v0, v2, v1, v3}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;-><init>(Ljava/util/Set;Lcom/ninja/engine/oo0O0Oo0$OooO0O0;Ljava/util/Map;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0o0:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Ljava/util/Set;Lcom/ninja/engine/oo0O0Oo0$OooO0O0;Ljava/util/Map;)V
    .locals 1
    .param p1    # Ljava/util/Set;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0O0Oo0$OooO0O0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Lcom/ninja/engine/oo0O0Oo0$OooO00o;",
            ">;",
            "Lcom/ninja/engine/oo0O0Oo0$OooO0O0;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "flags"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "allowedViolations"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o:Ljava/util/Set;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 17
    .line 18
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    check-cast p3, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    check-cast p3, Ljava/util/Set;

    .line 54
    .line 55
    invoke-interface {p1, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0OO:Ljava/util/Map;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final OooO00o()Ljava/util/Set;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/ninja/engine/oo0O0Oo0$OooO00o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Lcom/ninja/engine/oo0O0Oo0$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()Ljava/util/Map;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0OO:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method
