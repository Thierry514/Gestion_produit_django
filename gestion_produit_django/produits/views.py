from django.shortcuts import render, redirect
from django.contrib import messages
from produits.service.produit_service import ProduitService

service = ProduitService()

def liste_produits(request):
    produits = service.lister_produits()
    return render(request, 'produits/liste.html', {'produits': produits})

def detail_produit(request, pk):
    produit = service.voir_produit(pk)
    return render(request, 'produits/detail.html', {'produit': produit})

def ajouter_produit(request):
    if request.method == 'POST':
        nom = request.POST.get('nom', '').strip()
        description = request.POST.get('description', '').strip()
        prix = request.POST.get('prix', '0')
        stock = request.POST.get('stock', '0')
        if not nom or not prix:
            messages.error(request, "Le nom et le prix sont obligatoires.")
            return render(request, 'produits/form.html', {'action': 'Ajouter'})
        service.ajouter_produit(nom, description, float(prix), int(stock))
        messages.success(request, f"Produit « {nom} » ajouté avec succès.")
        return redirect('liste_produits')
    return render(request, 'produits/form.html', {'action': 'Ajouter'})

def modifier_produit(request, pk):
    produit = service.voir_produit(pk)
    if request.method == 'POST':
        nom = request.POST.get('nom', '').strip()
        description = request.POST.get('description', '').strip()
        prix = request.POST.get('prix', '0')
        stock = request.POST.get('stock', '0')
        if not nom or not prix:
            messages.error(request, "Le nom et le prix sont obligatoires.")
            return render(request, 'produits/form.html', {'action': 'Modifier', 'produit': produit})
        service.modifier_produit(pk, nom, description, float(prix), int(stock))
        messages.success(request, f"Produit « {nom} » modifié avec succès.")
        return redirect('liste_produits')
    return render(request, 'produits/form.html', {'action': 'Modifier', 'produit': produit})

def supprimer_produit(request, pk):
    produit = service.voir_produit(pk)
    if request.method == 'POST':
        nom = produit.nom
        service.supprimer_produit(pk)
        messages.success(request, f"Produit « {nom} » supprimé.")
        return redirect('liste_produits')
    return render(request, 'produits/confirmer_suppression.html', {'produit': produit})
