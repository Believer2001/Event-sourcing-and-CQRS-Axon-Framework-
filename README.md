<h1>EVENT SOURCING CQRS  EN UTILISANT AXON FRAMWORK</h1>

1. Introduction
2. Prérequis
3. Installation
4. Configuration
5. developpement
a. Nous  commencons par la création d'un controller qui perlet de  traiter une requet post :
![img.png](img.png)

Sans avoir implementer la logique pour  traiter la requete corretement nous avons obtebir une erreur 500 : coté serveur 
ce qui est normal est nous renvoie à une implémentation de la logique metier pour traiter la requete corectment
![img_1.png](img_1.png)

b. Création de l'Aggregate
Après definissin de notre aggregete notamment la foncton de decision (command handler) nous pouvons traiter la requete correctement
![img_2.png](img_2.png)
![img_3.png](img_3.png)

Pour la persistance des données mme apres le redemarrage nous allon utiliserune base de donne PostgreSQL

![img_4.png](img_4.png)
 Si nous faisons le test : avec  d'insertion :
![img_5.png](img_5.png)
pour peut voir dans la base de donne les deux tables crées par axon framework pour la gestion des evenements et des snapshots:
![img_6.png](img_6.png)
![img_7.png](img_7.png)
Test 
![img_8.png](img_8.png)
![img_9.png](img_9.png)
![img_10.png](img_10.png)
![img_11.png](img_11.png)