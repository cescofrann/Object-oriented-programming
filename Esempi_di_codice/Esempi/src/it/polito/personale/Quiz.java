package it.polito.personale;

import java.util.*;

public class Quiz {

    // -----------------------------------------------------------------------
    // Tutte le domande (da tutti i file originali)
    // -----------------------------------------------------------------------
    final static public String[] questions = {
        // 0
        "Cosa puo' dimostrare un test?",
        // 1
        "In seguito a quale operazione SVN incrementa il numero di revision?",
        // 2
        "A cosa serve il diamond operator '<>' ?",
        // 3
        "Cosa si trova nella sezione inferiore di una classe UML?",
        // 4
        "Che operazione crea una copia locale di un repository SVN?",
        // 5
        "Quali di queste affermazioni sono valide per un'interfaccia Java?",
        // 6
        "Cosa contiene la sezione centrale di una classe UML?",
        // 7
        "Che metodo usa SVN per risolvere conflitti?",
        // 8
        "Qual'e' la differenza tra verifica e convalida?",
        // 9
        "Per quali caratteristiche sono adatti i metodi agili?",
        // 10
        "Quali di queste affermazioni sono valide?",
        // 11
        "Quali affermazioni sono vere per la sezione superiore di una classe UML?",
        // 12
        "Quali di queste affermazioni sono valide per una espressione lambda?"
    };

    // -----------------------------------------------------------------------
    // Opzioni per ciascuna domanda
    // -----------------------------------------------------------------------
    final static public String[][] options = {
        // 0 - Cosa puo' dimostrare un test?
        {
            "La correttezza del programma",
            "La presenza di difetti nel programma",
            "L'assenza di difetti nel programma",
            "L'usabilita' del programma",
            "La qualita' del programma"
        },
        // 1 - SVN revision
        {
            "Delete",
            "Commit",
            "Add",
            "Check-out",
            "Update"
        },
        // 2 - Diamond operator
        {
            "A indicare una co-varianza di tipo",
            "A indicare uno scambio di valori atomico",
            "A confrontare due valori differenti",
            "A indicare un'inferenza di tipo per una classe generica",
            "A indicare un riferimento ad un metodo"
        },
        // 3 - Sezione inferiore UML
        {
            "Lista degli attributi",
            "Dettagli implementativi",
            "Lista dei metodi",
            "Nome della classe",
            "Lista dei metodi statici"
        },
        // 4 - Copia locale SVN
        {
            "Check-out",
            "Lock",
            "Unlock",
            "Update",
            "Merge"
        },
        // 5 - Interfaccia Java (risposta multipla)
        {
            "Un'interfaccia puo' contenere dei metodi astratti",
            "Un'interfaccia non puo' essere estesa",
            "Un'interfaccia puo' essere vuota",
            "Un'interfaccia puo' contenere dei metodi statici",
            "Un'interfaccia non puo' contenere dei metodi statici"
        },
        // 6 - Sezione centrale UML
        {
            "Implementazione",
            "Nome del package",
            "Attributi",
            "Nome della classe",
            "Interfacce"
        },
        // 7 - SVN conflitti
        {
            "Check-in/Check-out",
            "Copy-Modify-Merge",
            "Check-out/Check-in",
            "Lock-Modify-Unlock",
            "Lock-Unlock-Modify"
        },
        // 8 - Verifica vs convalida
        {
            "Una riguarda il test, l'altra le ispezioni",
            "Sono sinonimi, non c'e' differenza",
            "Una determina la qualita', l'altra l'utilita' del sistema",
            "Una riguarda il test, l'altra no",
            "Una riguarda i requisiti, l'altra l'implementazione"
        },
        // 9 - Metodi agili (risposta multipla)
        {
            "La stabilita' del design",
            "L'affidabilita' del software",
            "La variabilita' dei requisiti",
            "La facilita' di test",
            "I tempi di sviluppo"
        },
        // 10 - Affermazioni valide (risposta multipla)
        {
            "Lo sviluppo test-driven richiede che il programma sia testato dopo ogni modifica",
            "Una baseline e' un insieme di versioni di configuration item",
            "Il test black box non considera la struttura interna del codice",
            "Un design pattern e' una struttura dati per riconoscere sequenze di caratteri",
            "L'integrazione continua e' la presa in carico di nuovi requisiti"
        },
        // 11 - Sezione superiore UML
        {
            "Contiene i metodi statici",
            "Contiene l'implementazione",
            "Contiene il nome della classe",
            "Contiene i metodi",
            "Contiene le interfacce"
        },
        // 12 - Lambda (risposta multipla)
        {
            "Una lambda restituisce un oggetto",
            "Una lambda implementa una interfaccia funzionale",
            "Una lambda puo' sostituire qualsiasi method reference",
            "Una lambda implementa sempre una classe astratta",
            "Una lambda puo' implementare un iteratore"
        }
    };

    // -----------------------------------------------------------------------
    // Risposte corrette (indici delle opzioni giuste)
    // -----------------------------------------------------------------------
    final static public int[][] answers = {
        {1},        // 0 - La presenza di difetti nel programma
        {1},        // 1 - Commit
        {3},        // 2 - Inferenza di tipo per una classe generica
        {2},        // 3 - Lista dei metodi
        {0},        // 4 - Check-out
        {0, 2, 3},  // 5 - Interfaccia: metodi astratti, vuota, statici
        {2},        // 6 - Attributi
        {1},        // 7 - Copy-Modify-Merge
        {2},        // 8 - Qualita' vs utilita'
        {2, 4},     // 9 - Variabilita' requisiti + tempi di sviluppo
        {0, 1, 2},  // 10 - Test-driven, baseline, black-box
        {2},        // 11 - Nome della classe
        {0, 1, 2}   // 12 - Lambda: oggetto, interfaccia funzionale, method reference
    };

    // -----------------------------------------------------------------------
    // Logica del quiz
    // -----------------------------------------------------------------------
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Crea un ordine casuale delle domande
        List<Integer> questionOrder = new ArrayList<>();
        for (int i = 0; i < questions.length; i++) questionOrder.add(i);
        Collections.shuffle(questionOrder);

        int correct = 0;
        int attempted = 0;

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║         QUIZ - Ingegneria del Software               ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  Istruzioni:                                         ║");
        System.out.println("║  • Inserisci il numero dell'opzione (es: 0)           ║");
        System.out.println("║  • Per risposta multipla usa virgole (es: 0,2,3)     ║");
        System.out.println("║  • Digita 'q' per interrompere il quiz               ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();

        for (int qi = 0; qi < questionOrder.size(); qi++) {
            int qIdx = questionOrder.get(qi);
            boolean isMultiple = answers[qIdx].length > 1;

            System.out.printf("─── Domanda %d / %d ────────────────────────────────────%n",
                    qi + 1, questionOrder.size());
            System.out.println(questions[qIdx]);
            System.out.println();

            // Stampa le opzioni
            for (int o = 0; o < options[qIdx].length; o++) {
                System.out.printf("  [%d] %s%n", o, options[qIdx][o]);
            }
            System.out.println();

            if (isMultiple) {
                System.out.print("Risposta (piu' opzioni, separare con virgola) > ");
            } else {
                System.out.print("Risposta > ");
            }

            String input = scanner.nextLine().trim();

            // Interruzione anticipata
            if (input.equalsIgnoreCase("q")) {
                System.out.println();
                System.out.println("Quiz interrotto dall'utente.");
                break;
            }

            attempted++;

            // Parsing della risposta
            Set<Integer> userAnswers = new LinkedHashSet<>();
            boolean parseError = false;
            try {
                for (String part : input.split(",")) {
                    int val = Integer.parseInt(part.trim());
                    if (val < 0 || val >= options[qIdx].length) {
                        System.out.printf("  ⚠  Valore fuori range: %d (ignorato)%n", val);
                    } else {
                        userAnswers.add(val);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Input non valido, domanda saltata.");
                parseError = true;
            }

            if (!parseError) {
                // Confronto con le risposte corrette
                Set<Integer> correctSet = new LinkedHashSet<>();
                for (int a : answers[qIdx]) correctSet.add(a);

                boolean isCorrect = userAnswers.equals(correctSet);

                if (isCorrect) {
                    correct++;
                    System.out.println("  ✔  Corretto!");
                } else {
                    System.out.print("  ✘  Sbagliato. Risposta corretta: ");
                    StringBuilder sb = new StringBuilder();
                    for (int a : answers[qIdx]) {
                        if (sb.length() > 0) sb.append(", ");
                        sb.append("[").append(a).append("] ").append(options[qIdx][a]);
                    }
                    System.out.println(sb);
                }
            }

            System.out.println();
        }

        // -----------------------------------------------------------------------
        // Risultato finale
        // -----------------------------------------------------------------------
        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("                    RISULTATO FINALE");
        System.out.println("══════════════════════════════════════════════════════");
        if (attempted == 0) {
            System.out.println("Nessuna domanda risposta.");
        } else {
            double pct = (double) correct / attempted * 100.0;
            System.out.printf("Risposte corrette: %d / %d (%.1f%%)%n", correct, attempted, pct);
            System.out.println();
            if (pct >= 90) System.out.println("Ottimo lavoro! 🏆");
            else if (pct >= 70) System.out.println("Buon risultato! 👍");
            else if (pct >= 50) System.out.println("Sufficiente, ma puoi migliorare.");
            else System.out.println("Ripassare gli argomenti e riprovare.");
        }
        System.out.println("══════════════════════════════════════════════════════");

        scanner.close();
    }
}