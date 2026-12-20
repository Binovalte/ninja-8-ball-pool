.class public abstract Lcom/ninja/engine/oo0OOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0OOOO;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static OooO00o(Landroid/util/FloatProperty;)Lcom/ninja/engine/oo0OOOO;
    .locals 2
    .annotation build Lcom/ninja/engine/am;
        value = 0x18
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/FloatProperty<",
            "TT;>;)",
            "Lcom/ninja/engine/oo0OOOO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0OOOO$OooO00o;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/oo000O0o;->OooO00o(Landroid/util/FloatProperty;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/oo0OOOO$OooO00o;-><init>(Ljava/lang/String;Landroid/util/FloatProperty;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public abstract OooO0O0(Ljava/lang/Object;)F
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)F"
        }
    .end annotation
.end method

.method public abstract OooO0OO(Ljava/lang/Object;F)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;F)V"
        }
    .end annotation
.end method
