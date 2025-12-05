| Id | Prova (descripció)                                           | Valor entrada | Resultat esperat                                      | Valor sortida                              | Estat |
|----|---------------------------------------------------------------|---------------|--------------------------------------------------------|---------------------------------------------|-------|
| 1  | Introduir preu unitari correcte amb punt                      | 3.5           | Accepta el valor i continua                           | 3.5                                        | OK    |
| 2  | Introduir preu unitari correcte amb coma                      | 3,5           | Accepta el valor i continua                           | 3,5                                        | OK    |
| 3  | Introduir preu unitari fora de rang (0)                       | 0             | "ERROR: El preu unitari ha d'estar entre 0,01$ i 100$" | ERROR: El preu unitari ha d'estar entre…   | OK    |
| 4  | Introduir preu unitari fora de rang (101)                     | 101           | "ERROR: El preu unitari ha d'estar entre 0,01$ i 100$" | ERROR: El preu unitari ha d'estar entre…   | OK    |
| 5  | Introduir preu unitari no numèric                             | abc           | "ERROR: Número no vàlid"                              | ERROR: Número no vàlid                     | OK    |
| 6  | Introduir quantitat correcta dins del rang                    | 5             | Accepta el valor i continua                           | 5                                          | OK    |
| 7  | Introduir quantitat fora de rang (0)                          | 0             | "ERROR: La quantitat ha d'estar entre 1 i 100"        | ERROR: La quantitat ha d'estar entre…      | OK    |
| 8  | Introduir quantitat fora de rang (101)                        | 101           | "ERROR: La quantitat ha d'estar entre 1 i 100"        | ERROR: La quantitat ha d'estar entre…      | OK    |
| 9  | Introduir quantitat no numèrica                               | abc           | "ERROR: Introdueix un número enter"                  | ERROR: Introdueix un número enter          | OK    |
| 10 | Introduir resposta incorrecta a "Vols afegir un altre producte?" | z          | "ERROR: Escriu 's' o 'n'"                             | ERROR: Escriu 's' o 'n'                    | OK    |
