.class public Lcom/ninja/engine/JE$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;
.implements Lcom/ninja/engine/JE$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JE;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "Landroid/net/Uri;",
        "Landroid/os/ParcelFileDescriptor;",
        ">;",
        "Lcom/ninja/engine/JE$OooO0OO<",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/ContentResolver;


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/JE$OooO0O0;->OooO00o:Landroid/content/ContentResolver;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/net/Uri;)Lcom/ninja/engine/oO0oOo0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lcom/ninja/engine/oO0oOo0<",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/JE$OooO0O0;->OooO00o:Landroid/content/ContentResolver;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/oOooO00o;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/B7;)Lcom/ninja/engine/G6;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "Landroid/net/Uri;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/JE;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/ninja/engine/JE;-><init>(Lcom/ninja/engine/JE$OooO0OO;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method
