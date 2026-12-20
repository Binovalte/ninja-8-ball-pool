.class public abstract Lcom/ninja/engine/Oooo0oo;
.super Lcom/ninja/engine/OooOo0O;
.source "SourceFile"

# interfaces
.implements Ljava/util/Set;
.implements Lcom/ninja/engine/oooo0o0o;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.1"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Oooo0oo$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo0O<",
        "TE;>;",
        "Ljava/util/Set<",
        "TE;>;",
        "Lcom/ninja/engine/oooo0o0o;"
    }
.end annotation


# static fields
.field public static final OooOOoo:Lcom/ninja/engine/Oooo0oo$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0oo$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/Oooo0oo$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/Oooo0oo;->OooOOoo:Lcom/ninja/engine/Oooo0oo$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/OooOo0O;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Ljava/util/Set;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    sget-object v0, Lcom/ninja/engine/Oooo0oo;->OooOOoo:Lcom/ninja/engine/Oooo0oo$OooO00o;

    .line 12
    .line 13
    check-cast p1, Ljava/util/Set;

    .line 14
    .line 15
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/Oooo0oo$OooO00o;->OooO00o(Ljava/util/Set;Ljava/util/Set;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Oooo0oo;->OooOOoo:Lcom/ninja/engine/Oooo0oo$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Oooo0oo$OooO00o;->OooO0O0(Ljava/util/Collection;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
