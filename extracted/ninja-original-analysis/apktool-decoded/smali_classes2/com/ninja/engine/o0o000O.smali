.class public abstract Lcom/ninja/engine/o0o000O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oooo0OOo;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0o000O$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOoO0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation
.end field


# instance fields
.field public transient OooOOoo:Lcom/ninja/engine/oooo0OOo;

.field public final OooOo:Z
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation
.end field

.field public final OooOo0:Ljava/lang/Class;
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation
.end field

.field public final OooOo00:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation
.end field

.field public final OooOo0O:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation
.end field

.field public final OooOo0o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/o0o000O$OooO00o;->OooO00o()Lcom/ninja/engine/o0o000O$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    invoke-direct {p0, v0}, Lcom/ninja/engine/o0o000O;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0o000O;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0o000O;->OooOo00:Ljava/lang/Object;

    iput-object p2, p0, Lcom/ninja/engine/o0o000O;->OooOo0:Ljava/lang/Class;

    iput-object p3, p0, Lcom/ninja/engine/o0o000O;->OooOo0O:Ljava/lang/String;

    iput-object p4, p0, Lcom/ninja/engine/o0o000O;->OooOo0o:Ljava/lang/String;

    iput-boolean p5, p0, Lcom/ninja/engine/o0o000O;->OooOo:Z

    return-void
.end method


# virtual methods
.method public OooO0OO()Lcom/ninja/engine/ooooOO;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->OooO0OO()Lcom/ninja/engine/ooooOO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooO0Oo()Z
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->OooO0Oo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO0o0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ooooO0oO;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->OooO0o0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooO0oO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->OooO0oO()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOO0()Z
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->OooOO0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public Oooo(Ljava/util/Map;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/oooo0OOo;->Oooo(Ljava/util/Map;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Oooo0O0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ooooO00O;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->Oooo0O0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public Oooooo0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOO;->Oooooo0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOo0O:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isOpen()Z
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->isOpen()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public o00O0O()Lcom/ninja/engine/ooooO0Oo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oooo0OOo;->o00O0O()Lcom/ninja/engine/ooooO0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public varargs o00oO0O([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0OO00O()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/oooo0OOo;->o00oO0O([Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public o0OO00O()Lcom/ninja/engine/oooo0OOo;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0ooOOo()Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/O00000OO;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/O00000OO;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public o0OOO0o()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0Oo0oo()Lcom/ninja/engine/oooo0o00;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOo0:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/o0o000O;->OooOo:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/jl;->OooO0oO(Ljava/lang/Class;)Lcom/ninja/engine/oooo0o00;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public o0ooOOo()Lcom/ninja/engine/oooo0OOo;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOOoo:Lcom/ninja/engine/oooo0OOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0o000O;->o0ooOoO()Lcom/ninja/engine/oooo0OOo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOOoo:Lcom/ninja/engine/oooo0OOo;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method public abstract o0ooOoO()Lcom/ninja/engine/oooo0OOo;
.end method

.method public oo0o0Oo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOo0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
