.class public final Lcom/ninja/engine/Wi$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Wi;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/Wi$OooO00o;",
        ">;"
    }
.end annotation


# instance fields
.field public OooOOoo:I

.field public OooOo00:D


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/Wi$OooO00o;->OooOOoo:I

    .line 6
    .line 7
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/Wi$OooO00o;)I
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p1, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 8
    .line 9
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/Double;->compareTo(Ljava/lang/Double;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/Wi$OooO00o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Wi$OooO00o;->OooO0OO(Lcom/ninja/engine/Wi$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
