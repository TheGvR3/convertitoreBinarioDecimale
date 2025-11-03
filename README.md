# Calcolatore_Codice_Binario

Piccolo programma Java per convertire numeri decimali in binario e numeri binari (fino a 16 bit) in decimale.

File principali nel repository:
- [`calcolatore.p.Calcolatore`](src/calcolatore/p/Calcolatore.java) — implementazione principale del programma.
- [src/module-info.java](src/module-info.java)
- [.classpath](.classpath)
- [.project](.project)
- [.settings/org.eclipse.core.resources.prefs](.settings/org.eclipse.core.resources.prefs)
- [.settings/org.eclipse.jdt.core.prefs](.settings/org.eclipse.jdt.core.prefs)

Come funziona
1. Avvia il programma (es. esegui la classe [`calcolatore.p.Calcolatore`](src/calcolatore/p/Calcolatore.java)).
2. Menu principale:
   - Scegli `1` per entrare nel programma.
   - Scegli `0` per uscire.
3. Sottomenu:
   - `1` Converti in Binario — chiede un numero decimale intero > 0 e stampa la rappresentazione binaria.
   - `2` Converti in Decimale — chiede una stringa binaria (massimo 16 bit). Se valida, viene zeri-prefissata a 16 bit e convertita in decimale.
   - `0` Torna al menu principale.

Funzioni rilevanti in [`calcolatore.p.Calcolatore`](src/calcolatore/p/Calcolatore.java)
- `main` — loop del menu principale.
- `subMenu(Scanner)` — loop del sottomenu.
- `input(Scanner)` — legge un intero dall'input con validazione.
- `toBinario(Scanner)` — conversione decimale -> binario.
- `toDecimal(Scanner)` — conversione binario (≤16 bit) -> decimale.
- `isBinario(String)` — valida che la stringa contenga solo `0` e `1`.

Esempio di esecuzione da riga di comando
- Compilare:
  ```sh
  javac -d out --module-source-path src $(find src -name "*.java")
  java --module-path out -m Calcolatore_Codice_Binario/calcolatore.p.Calcolatore

##Note

Il convertitore decimale accetta solo valori positivi (>0).
La conversione da binario richiede stringhe contenenti solo 0 e 1 e lunghezza ≤ 16; se più corte vengono prefissate con zeri.