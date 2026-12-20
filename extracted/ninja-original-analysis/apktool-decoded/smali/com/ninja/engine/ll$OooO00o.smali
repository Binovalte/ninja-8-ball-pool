.class public Lcom/ninja/engine/ll$OooO00o;
.super Lcom/ninja/engine/ll$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ll;->OooO00o(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Field;Ljava/lang/String;Lcom/ninja/engine/cC;ZZ)Lcom/ninja/engine/ll$OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO:Z

.field public final synthetic OooO0Oo:Ljava/lang/reflect/Field;

.field public final synthetic OooO0o:Lcom/ninja/engine/PB;

.field public final synthetic OooO0o0:Z

.field public final synthetic OooO0oO:Lcom/ninja/engine/oo0ooo0;

.field public final synthetic OooO0oo:Lcom/ninja/engine/cC;

.field public final synthetic OooOO0:Lcom/ninja/engine/ll;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ll;Ljava/lang/String;ZZLjava/lang/reflect/Field;ZLcom/ninja/engine/PB;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ll$OooO00o;->OooOO0:Lcom/ninja/engine/ll;

    .line 2
    .line 3
    iput-object p5, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0Oo:Ljava/lang/reflect/Field;

    .line 4
    .line 5
    iput-boolean p6, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o0:Z

    .line 6
    .line 7
    iput-object p7, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o:Lcom/ninja/engine/PB;

    .line 8
    .line 9
    iput-object p8, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0oO:Lcom/ninja/engine/oo0ooo0;

    .line 10
    .line 11
    iput-object p9, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0oo:Lcom/ninja/engine/cC;

    .line 12
    .line 13
    iput-boolean p10, p0, Lcom/ninja/engine/ll$OooO00o;->OooO:Z

    .line 14
    .line 15
    invoke-direct {p0, p2, p3, p4}, Lcom/ninja/engine/ll$OooO0OO;-><init>(Ljava/lang/String;ZZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oooOOoo;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0Oo:Ljava/lang/reflect/Field;

    .line 14
    .line 15
    invoke-virtual {v0, p2, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0Oo:Ljava/lang/reflect/Field;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-boolean v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o0:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o:Lcom/ninja/engine/PB;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lcom/ninja/engine/RB;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0oO:Lcom/ninja/engine/oo0ooo0;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0o:Lcom/ninja/engine/PB;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0oo:Lcom/ninja/engine/cC;

    .line 21
    .line 22
    invoke-virtual {v3}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/RB;-><init>(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/PB;Ljava/lang/reflect/Type;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public OooO0OO(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ll$OooO0OO;->OooO0O0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ll$OooO00o;->OooO0Oo:Ljava/lang/reflect/Field;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eq v0, p1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    :cond_1
    return v1
.end method
