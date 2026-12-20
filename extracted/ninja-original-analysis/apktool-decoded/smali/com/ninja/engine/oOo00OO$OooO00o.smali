.class public Lcom/ninja/engine/oOo00OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOo00OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOO0000$OooO0o0;

.field public final OooO0O0:Lcom/ninja/engine/Ag$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Lcom/ninja/engine/oOO0000<",
            "*>;>;"
        }
    .end annotation
.end field

.field public OooO0OO:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOO0000$OooO0o0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOo00OO$OooO00o$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOo00OO$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOo00OO$OooO00o;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x96

    .line 10
    .line 11
    invoke-static {v1, v0}, Lcom/ninja/engine/oOoo00;->OooO0o0(ILcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO0O0:Lcom/ninja/engine/Ag$OooO00o;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO00o:Lcom/ninja/engine/oOO0000$OooO0o0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/oOo00o;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZZLcom/ninja/engine/Bc;Lcom/ninja/engine/oOO0000$OooO0O0;)Lcom/ninja/engine/oOO0000;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/bumptech/glide/OooO0OO;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00o;",
            "Lcom/ninja/engine/ooooOoO;",
            "II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oOO0oo0o;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/EA<",
            "*>;>;ZZZ",
            "Lcom/ninja/engine/Bc;",
            "Lcom/ninja/engine/oOO0000$OooO0O0<",
            "TR;>;)",
            "Lcom/ninja/engine/oOO0000<",
            "TR;>;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    move/from16 v14, p13

    move/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    .line 1
    iget-object v1, v0, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO0O0:Lcom/ninja/engine/Ag$OooO00o;

    invoke-interface {v1}, Lcom/ninja/engine/Ag$OooO00o;->OooO0O0()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0000;

    invoke-static {v1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0000;

    move-object/from16 p1, v1

    iget v1, v0, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO0OO:I

    move/from16 v18, v1

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO0OO:I

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v18}, Lcom/ninja/engine/oOO0000;->OooOOo(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/oOo00o;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZZLcom/ninja/engine/Bc;Lcom/ninja/engine/oOO0000$OooO0O0;I)Lcom/ninja/engine/oOO0000;

    move-result-object v1

    return-object v1
.end method
