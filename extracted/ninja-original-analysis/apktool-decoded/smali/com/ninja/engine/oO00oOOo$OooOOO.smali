.class public Lcom/ninja/engine/oO00oOOo$OooOOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/jb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO00oOOo;->OooO0OO(Ljava/lang/reflect/Type;Ljava/lang/Class;)Lcom/ninja/engine/jb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/jb<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oO00oOOo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOOo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00oOOo$OooOOO;->OooO00o:Lcom/ninja/engine/oO00oOOo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentSkipListMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
