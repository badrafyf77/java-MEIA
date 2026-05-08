# TP1 - Inversion de Controle et Injection des Dependances

Ce projet implemente un mini systeme de facturation electrique avec 4 modes d'instanciation.

## Architecture

- `dao`: couche d'acces au tarif (`ITarifElectricite`, `TarifDomestique`, `TarifIndustriel`)
- `metier`: logique de calcul (`IFacture`, `FactureService`)
- `presentation`: points d'entree (`main`) pour chaque mode

## Role du main par version

- **Version 1 (instanciation statique)**: le `main` est actif, il cree les objets avec `new` et injecte manuellement la dependance.
- **Version 2 (instanciation dynamique/reflection)**: le `main` est actif, il lit `config.txt`, charge la classe dynamiquement et injecte via reflection.
- **Version 3 (Spring IoC XML)**: le `main` est passif, il demande a Spring le bean deja construit et injecte via `ApplicationContext`.
- **Version 4 (Spring IoC annotations)**: le `main` est passif, Spring scanne les composants (`@Repository`, `@Service`) et injecte automatiquement avec `@Autowired`.

## Conclusion

Le passage de la version 1 a la version 4 ameliore la maintenabilite car:

- le couplage entre couches diminue progressivement,
- le choix de l'implementation devient configurable,
- le code de creation/injection sort du `main` pour etre gere par le conteneur Spring,
- l'ajout d'une nouvelle implementation de tarif impacte moins le reste de l'application.

En pratique, la version 4 est la plus flexible et la plus evolutive.

## Utilisation rapide dans VS Code

- Ouvrez l'onglet **Run and Debug**.
- Choisissez l'une des configurations:
  - `Debug V1 - Statique`
  - `Debug V2 - Dynamique`
  - `Debug V3 - Spring XML`
  - `Debug V4 - Annotations`
- Placez des breakpoints dans les classes du projet puis lancez `F5`.

### Taches utiles

Dans **Terminal > Run Task**, vous pouvez utiliser:

- `maven-compile`
- `run-v1-statique`
- `run-v2-dynamique`
- `run-v3-spring-xml`
- `run-v4-annotations`

Le projet utilise un Maven local portable dans `.tools/apache-maven-3.9.9/bin/mvn`, donc il fonctionne meme si `mvn` n'est pas installe globalement.
