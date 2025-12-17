Projet Android - Champion Explorer

Architecture & Data
J'ai utilisé la Clean Architecture pour bien séparer le code. Le flux part de l'API League of Legends Galore (trouvée sur RapidAPI)
 https://rapidapi.com/maconnell.balderas/api/league-of-legends-galore/playground/apiendpoint_45437a1c-f491-4b6c-8cec-f38dbd983bejusqu'
 
à l'écran :

Repository : C'est là que je fais mon call API avec Retrofit.

ViewModel : Il gère les states de l'écran.

UI (Compose) : L'affichage simple avec des card.

Tech Stack
Jetpack Compose pour toute la partie vue.

ktor pour récupérer le JSON de l'API.

Koin pour l'injection de dépendances.

Coroutines pour ne pas faire ramer l'app pendant les chargements.

Note : Les versions des libs datent d'il y a un mois donc elles ne sont pas toutes à jour

Cycle de vie 
J'ai fait attention à l'utilisation du cycle de vie de l'app :

Le chargement du champion se fait dans un LaunchedEffect(Unit) pour ne pas se relancer inutilement à chaque recomposition.


Conventions
Nommage propre : PascalCase pour les classes et camelCase pour les fonctions/variables.

Code découpé en composants réutilisables (Footer, Card).