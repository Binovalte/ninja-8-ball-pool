.class public final Lcom/ninja/engine/oO000oO$OooO0OO;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO000oO;->OooO()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/hE;",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Lcom/ninja/engine/gl$OooO0o;

.field public final synthetic OooOo00:[Lcom/ninja/engine/oO0OoO;


# direct methods
.method public constructor <init>([Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/gl$OooO0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO000oO$OooO0OO;->OooOo00:[Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oO000oO$OooO0OO;->OooOo0:Lcom/ninja/engine/gl$OooO0o;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/hE;Lcom/ninja/engine/oO0OoO$OooO0O0;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/hE;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "element"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oO000oO$OooO0OO;->OooOo00:[Lcom/ninja/engine/oO0OoO;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oO000oO$OooO0OO;->OooOo0:Lcom/ninja/engine/gl$OooO0o;

    .line 14
    .line 15
    iget v1, v0, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, v0, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 20
    .line 21
    aput-object p2, p1, v1

    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/hE;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO000oO$OooO0OO;->OooO0OO(Lcom/ninja/engine/hE;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 9
    .line 10
    return-object p1
.end method
