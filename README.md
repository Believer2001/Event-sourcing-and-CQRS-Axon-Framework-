<h1>EVENT SOURCING CQRS  EN UTILISANT AXON FRAMWORK</h1>

1. Introduction
2. Prérequis
3. Installation
4. Configuration
5. developpement
a. Nous  commencons par la création d'un controller qui perlet de  traiter une requet post :
![img.png](img/img.png)

Sans avoir implementer la logique pour  traiter la requete corretement nous avons obtebir une erreur 500 : coté serveur 
ce qui est normal est nous renvoie à une implémentation de la logique metier pour traiter la requete corectment
![img_1.png](img/img_1.png)

b. Création de l'Aggregate
Après definissin de notre aggregete notamment la foncton de decision (command handler) nous pouvons traiter la requete correctement
![img_2.png](img/img_2.png)
![img_3.png](img/img_3.png)

Pour la persistance des données mme apres le redemarrage nous allon utiliserune base de donne PostgreSQL

![img_4.png](img/img_4.png)
 Si nous faisons le test : avec  d'insertion :
![img_5.png](img/img_5.png)
pour peut voir dans la base de donne les deux tables crées par axon framework pour la gestion des evenements et des snapshots:
![img_6.png](img/img_6.png)
![img_7.png](img/img_7.png)
Test 
![img_8.png](img/img_8.png)
![img_9.png](img/img_9.png)
![img_10.png](img/img_10.png)
![img_11.png](img/img_11.png)

#Pour le debit 

![img_12.png](img/img_12.png)
![img_13.png](img/img_13.png)

pour la mise a jour
![img_14.png](img/img_14.png)
![img_15.png](img/img_15.png)
si on fait une tentative de crediter le compte on a :
![img_16.png](img/img_16.png)

## on passe a la creation du  query
creation de la classe  event handler
![img_17.png](img/img_17.png)
![img_18.png](img/img_18.png)
 test d u controller  query
![img_19.png](img/img_19.png)
![img_20.png](img/img_20.png)

## Demarrage d'un servuer axon server
on  l'active d'abor dans le  pom.xml ce qui permet d'utiliser eventstore dans axon seveur plution que dans note 
base de donnée postgresql:
 on  installe axon server via docker 

![img_21.png](img/img_21.png)
![img_22.png](img/img_22.png)
![img_23.png](img/img_23.png)
