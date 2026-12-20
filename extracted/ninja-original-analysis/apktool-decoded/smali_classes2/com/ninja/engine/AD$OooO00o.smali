.class public final Lcom/ninja/engine/AD$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/AD;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/AD$OooO00o;-><init>()V

    return-void
.end method


# virtual methods
.method public final OooO00o(JJJ)Lcom/ninja/engine/AD;
    .locals 9
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v8, Lcom/ninja/engine/AD;

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    move-object v0, v8

    .line 5
    move-wide v1, p1

    .line 6
    move-wide v3, p3

    .line 7
    move-wide v5, p5

    .line 8
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/AD;-><init>(JJJLcom/ninja/engine/oOO000oo;)V

    .line 9
    .line 10
    .line 11
    return-object v8
.end method
