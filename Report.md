# Rapport du Projet: Modélisation Réseau de Neurones avec Design Patterns

## 1. Conception (Diagramme de Classe)
Les Design Patterns suivants ont été appliqués :
- **Strategy Pattern** : Pour les fonctions d'activation (`ActivationFunction`). Permet l'interchangeabilité des algorithmes d'activation (Sigmoid, Identity, SoftMax).
- **Adapter Pattern** : Pour intégrer `OldActivationFunction` via `ActivationAdapter`. Permet d'utiliser du code hérité sans modifier les neurones.
- **State Pattern** : Pour gérer les états du réseau (`Construction`, `Training`, `Trained`). Contrôle les transitions et restreint l'accès à `predict()`.
- **Observer Pattern** : Pour notifier le `Dashboard` lors des changements d'état du réseau.
- **AOP (Aspect Oriented Programming)** : Pour la journalisation (`LoggingAspect`) et la sécurité (`SecurityAspect`).

## 2. Implémentation
Le code est structuré en packages :
- `model` : Composants coeurs (Neuron, Layer, Connection, NeuralNetwork).
- `strategy` : Famille des fonctions d'activation.
- `adapter` : Adaptation des fonctions legacy.
- `state` : Gestion des états.
- `observer` : Système de notification.
- `aspects` : Simulation de l'aspect logging et sécurité.

## 3. Améliorations Apportées
- Utilisation du pattern **Factory** pour la création des couches (implicite dans la structure).
- Utilisation du pattern **Composite** pour traiter les couches comme des ensembles de neurones.
- Séparation stricte des responsabilités (SOLID).

## 4. Tests
La classe `Main.java` démontre :
- Le passage d'états (Construction -> Training -> Trained).
- Le blocage de `predict()` dans un état non entraîné.
- La notification automatique du Dashboard.
- L'utilisation d'une fonction d'activation adaptée (ReLU legacy).
