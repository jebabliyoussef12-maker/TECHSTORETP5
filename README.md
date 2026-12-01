# TechStoreTP5 – TP 5 : Héritage, interfaces et énumérations

**Auteur :** Jebabli Youssef – GLSI2 – Groupe TP9TD5

Projet Java (Eclipse) contenant le code du TP 5. Tout le code se trouve dans `src/techstore/`.

## Partie 2 et 3 : Héritage, interface, énumération
| Fichier | Rôle |
|---|---|
| `Personne.java` | classe mère (nom, âge, téléphone) |
| `Adulte.java`, `Enfant.java`, `Bebe.java` | classes filles |
| `Identifiable.java` | interface (implémentée par `Adulte`) |
| `TypePersonne.java` | énumération ADULTE, ENFANT, BEBE |
| `TestHeritage.java` | programme de test (à exécuter) |

## Partie 4 : TechStore
| Fichier | Rôle |
|---|---|
| `SystemeExploitation.java` | énumération (FreeDos, Windows, Ubuntu, Android, IOS) |
| `Garantissable.java` | interface avec `int garantirAppareil()` |
| `Article.java` | classe mère (id, nom, référence, prix) |
| `AppareilInformatique.java` | classe abstraite, implémente `Garantissable` |
| `Ordinateur.java` | classe abstraite |
| `OrdinateurDeBureau.java`, `OrdinateurPortable.java`, `Mobile.java` | classes concrètes |
| `ComposantStockage.java` | implémente `Garantissable` |
| `Peripheriques.java` | hérite de `Article` |
| `Main.java` | programme de test (à exécuter) |

## Règles de garantie
- `ComposantStockage` : 1 an si capacité <= 500, sinon 2 ans
- `Mobile` : 2 ans si prix > 1000 TND, sinon 1 an
- `OrdinateurDeBureau` : 1 an
- `OrdinateurPortable` : 2 ans

## Exécution
Dans Eclipse : clic droit sur `TestHeritage.java` ou `Main.java` → *Run As* → *Java Application*.
