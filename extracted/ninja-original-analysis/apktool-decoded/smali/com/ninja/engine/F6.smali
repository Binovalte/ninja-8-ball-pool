.class public Lcom/ninja/engine/F6;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/F6$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooO0O0:I = 0xfa


# instance fields
.field public final OooO00o:Lcom/ninja/engine/J;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/J<",
            "Lcom/ninja/engine/F6$OooO0O0<",
            "TA;>;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    const-wide/16 v0, 0xfa

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/F6;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/F6$OooO00o;

    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/F6$OooO00o;-><init>(Lcom/ninja/engine/F6;J)V

    iput-object v0, p0, Lcom/ninja/engine/F6;->OooO00o:Lcom/ninja/engine/J;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/F6;->OooO00o:Lcom/ninja/engine/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/J;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;II)TB;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lcom/ninja/engine/F6$OooO0O0;->OooO00o(Ljava/lang/Object;II)Lcom/ninja/engine/F6$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/ninja/engine/F6;->OooO00o:Lcom/ninja/engine/J;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Lcom/ninja/engine/J;->OooOO0O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/F6$OooO0O0;->OooO0OO()V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public OooO0OO(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;IITB;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lcom/ninja/engine/F6$OooO0O0;->OooO00o(Ljava/lang/Object;II)Lcom/ninja/engine/F6$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/ninja/engine/F6;->OooO00o:Lcom/ninja/engine/J;

    .line 6
    .line 7
    invoke-virtual {p2, p1, p4}, Lcom/ninja/engine/J;->OooOOOO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
