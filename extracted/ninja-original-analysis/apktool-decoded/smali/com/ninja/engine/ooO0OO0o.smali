.class public Lcom/ninja/engine/ooO0OO0o;
.super Lcom/ninja/engine/oO0OooOo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOoo000;


# instance fields
.field public final o00O0O:Lcom/ninja/engine/dv;

.field public final o00Oo0:Lcom/ninja/engine/dv$OooO0Oo;

.field public o00Ooo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public o00o0O:Lcom/ninja/engine/ooO0OOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0OooOo;-><init>(Lcom/ninja/engine/dv;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/ooO0OO0o;->o00O0O:Lcom/ninja/engine/dv;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/ooO0OO0o;->o00Oo0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO00oOO0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public apply()V
    .locals 0

    .line 1
    return-void
.end method

.method public varargs o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public o0000O0(Lcom/ninja/engine/ooO0OOO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooO0OO0o;->o00o0O:Lcom/ninja/engine/ooO0OOO0;

    .line 2
    .line 3
    return-void
.end method

.method public o0000O00()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oO0OooOo;->apply()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000oO()Lcom/ninja/engine/dv$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Oo0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000oo()Lcom/ninja/engine/ooO0OOO0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00o0O:Lcom/ninja/engine/ooO0OOO0;

    .line 2
    .line 3
    return-object v0
.end method
