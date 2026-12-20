.class public final Lcom/ninja/engine/OooOoo$OooO0Oo;
.super Lcom/ninja/engine/OooOoo;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOoo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOoo<",
        "TE;>;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/OooOoo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOoo<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOo0O:I

.field public OooOo0o:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOoo;II)V
    .locals 1
    .param p1    # Lcom/ninja/engine/OooOoo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOoo<",
            "+TE;>;II)V"
        }
    .end annotation

    .line 1
    const-string v0, "list"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/OooOoo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0:Lcom/ninja/engine/OooOoo;

    .line 10
    .line 11
    iput p2, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0O:I

    .line 12
    .line 13
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/OooOo0O;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p2, p3, p1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0Oo(III)V

    .line 20
    .line 21
    .line 22
    sub-int/2addr p3, p2

    .line 23
    iput p3, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0o:I

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OooOoo;->OooOOoo:Lcom/ninja/engine/OooOoo$OooO00o;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0o:I

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/OooOoo$OooO00o;->OooO0O0(II)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0:Lcom/ninja/engine/OooOoo;

    .line 9
    .line 10
    iget v1, p0, Lcom/ninja/engine/OooOoo$OooO0Oo;->OooOo0O:I

    .line 11
    .line 12
    add-int/2addr v1, p1

    .line 13
    invoke-virtual {v0, v1}, Lcom/ninja/engine/OooOoo;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
