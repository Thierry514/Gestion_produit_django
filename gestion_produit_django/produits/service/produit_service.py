from produits.repository.produit_repository import ProduitRepository
from produits.models import Produit

class ProduitService:
    def __init__(self):
        self.repository = ProduitRepository()

    def lister_produits(self):
        return self.repository.find_all()

    def voir_produit(self, pk):
        return self.repository.find_by_id(pk)

    def ajouter_produit(self, nom, description, prix, stock):
        produit = Produit(nom=nom, description=description, prix=prix, stock=stock)
        return self.repository.save(produit)

    def modifier_produit(self, pk, nom, description, prix, stock):
        produit = self.repository.find_by_id(pk)
        produit.nom = nom
        produit.description = description
        produit.prix = prix
        produit.stock = stock
        return self.repository.save(produit)

    def supprimer_produit(self, pk):
        self.repository.delete(pk)
