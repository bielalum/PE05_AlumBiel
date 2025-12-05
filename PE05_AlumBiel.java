package Entregues.PE05;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PE05_AlumBiel {

    //Declaro les variables estàtiques que guarden la informació sobre l'última comanda
    static String clientName = "", lastTicket = "", orderColumns = "";
    static double lastTotal = 0;

    public static void main(String[] args) {
        PE05_AlumBiel p = new PE05_AlumBiel();
        p.principal();
    }

    public void principal(){

        Scanner esc = new Scanner(System.in);
        String optionMainMenu;
        boolean outMainMenu = false; //Aquest boolean controla quan se surt del menú principal
        
        do{ //Bucle principal del menú
            System.out.println("--------------------------------------");
            System.out.println("===== GESTIÓ COMANDES RESTAURANT =====");
            System.out.println("--------------------------------------");
            System.out.println("1. Crear nova comanda");
            System.out.println("2. Actualitzar comanda anterior");
            System.out.println("3. Visualitzar últim tiquet");
            System.out.println("4. Sortir");
            System.out.println();

            System.out.print("> Tria una opció: ");
            optionMainMenu = esc.nextLine();

            switch (optionMainMenu) { //Switch perquè l'usuari trïï una opció
                case "1":
                    createOrder(esc, true);
                    break;

                case "2":
                    //Si el tiquet anterior està buit, és perque no hi ha tiquet, per tant es mostra el missatge d'error
                    if (lastTicket.isEmpty()) {
                        errorMessage();
                    }
                    else{ //En canvi, si no està buit es mostra el mètode corresponent
                        createOrder(esc, false);
                    }
                    break;

                case "3":
                    showLastTicket();
                    break;

                case "4":
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("========== FINS LA PROPERA! ==========");
                    System.out.println("--------------------------------------");
                    outMainMenu = true; //La variable passa a ser true, per tant surt del menú i es tanca l'escàner
                    break;                    
            
                default:
                    System.out.println("ERROR: Opció no vàlida, tria 1, 2, 3 o 4");
                    break;
            }

        } while (outMainMenu == false);

        esc.close();
    }
    //Mètode per crear o actualitzar una comanda
    public void createOrder(Scanner esc, boolean newOrder) {
    
        //Si el boolean newOrder creat per aquest mètode és true, es tracta d'una nova comanda,
        //per tant, posem la variable que controla la posició de les columnes i la que controla 
        //el preu total de l'anterior tiquet a 0, i mostrem el syso corresponent, preguntant el nom del client perque és una nova comanda
        if (newOrder) { 
            orderColumns = "";
            lastTotal = 0;
            System.out.println("----------------------------------");
            System.out.println("========== NOVA COMANDA ==========");
            System.out.println("----------------------------------\n");
            System.out.print("> Introdueix el nom del client: ");
            clientName = esc.nextLine();
        }
        else{ //Si no, vol dir que no és una nova comanda, per tant simplement mostrem el missatge d'actualitzar i seguim igual que si fos nova
            System.out.println("-----------------------------------------");
            System.out.println("========== ACTUALITZAR COMANDA ==========");
            System.out.println("-----------------------------------------");
        }

        double total;

        if (newOrder) { //Si la comanda és nova el total és 0
            total = 0;
        }
        else{ //Si no és nova el total passa a ser l'últim total enregistrat
            total = lastTotal;
        }

        boolean introduceOrder = true;

        //Bucle per introduir productes
        do{
            System.out.print("> Introdueix el producte: ");
            String product = esc.nextLine();

            boolean validPrice = true; //Boolean que controla si el preu introduit és vàlid
            double price = 0;

            do{
                try{
                    System.out.print("> Preu unitari: ");
                    //Amb el replace i el parseDouble aconseguim que en cas de ser decimal accepti tant coma com punt
                    String priceFormat = esc.nextLine().replace(',', '.');
                    price = Double.parseDouble(priceFormat);
                    
                    if (price < 0.01 || price > 100) {
                        System.out.println();
                        System.out.println("ERROR: El preu unitari ha d'estar entre 0,01$ i 100$");
                        System.out.println("Torna a introduïr el preu unitari\n");
                    }
                    else{
                        validPrice = false; //Si el preu és vàlid surt del bucli i passa a la següent pregunta
                    }

                } catch (NumberFormatException e){
                    System.out.println();
                    System.out.println("ERROR: Número no vàlid");
                    System.out.println("Torna a introduïr el preu unitari\n");
                }

            } while (validPrice == true);


            int quantity = 0;
            boolean validQuantity = true; //Boolean que controla si la quantitat introduida és vàlida

            do{
                try{
                    System.out.print("> Quantitat: ");
                    quantity = esc.nextInt(); 
                    esc.nextLine();

                    if (quantity < 1 || quantity > 100) {
                        System.out.println();
                        System.out.println("ERROR: La quantitat ha d'estar entre 1 i 100");
                        System.out.println("Torna a introduïr la quantitat\n");
                    }
                    else{
                        validQuantity = false; //Si la quantitat és vàlida surt del bucle i passa a la següent pregunta
                    }
                } catch (InputMismatchException e){
                    System.out.println();
                    System.out.println("ERROR: Introdueix un número enter");
                    System.out.println("Torna a introduïr la quantitat\n");
                    esc.nextLine();
                }
                

            }while(validQuantity == true);

            //Càlcul del subtotal
            double subtotal = price * quantity;

            total = total + subtotal; //Ho sumem al total de la comanda


            orderColumns = orderColumns 
            + formatColumn(product, 16)
            + formatColumn(String.valueOf(quantity), 12)
            + formatColumn(String.format("%.2f $", price), 13)
            + String.format("%.2f $", subtotal)
            + "\n";

            boolean validAnswer = true;

            do{
                System.out.print("> Vols afegir un altre producte? (s/n): ");
                String answerBoolean = esc.nextLine();

                if (answerBoolean.equalsIgnoreCase("s")) {
                    validAnswer = false; //Surt d'aquest bucle, però segueix estant dins el bucle principal i torna a demanar el producte
                }
                else if (answerBoolean.equalsIgnoreCase("n")){
                    validAnswer = false;
                    introduceOrder = false; //Si s'escriu "n", surt del bucle i mostra el tiquet
                }
                else{ //Si no s'escriu "s" ni "n":
                    System.out.println();
                    System.out.println("ERROR: Escriu 's' o 'n'\n");
                }

            }while(validAnswer == true);

        } while (introduceOrder == true);

        lastTotal = total; //Guardem el total per si més tard s'actualitza la comanda

        double iva = total * 0.10; //Càlcul IVA
        double totalIva = total + iva; //Càlcul final

        //Guardo el tiquet sencer en format text amb els salts de línia, espais i columnes corresponents
        lastTicket = 

        "Client: " + clientName + "\n\n" + 
        "Producte        Quantitat   Preu unit.   Subtotal\n" + 
        "--------------------------------------------------\n" + 
        orderColumns + 
        "--------------------------------------------------\n" +
        //Posem el mètode per donar format a les columnes i en la variable width escribim quants caràcters reservem pel text del total sense IVA (34), 
        formatColumn("Total sense IVA:", 34) //No posem el rightAlign perquè volem que estigui a l'esquerra
        //Calculem el total sense IVA amb dos decimals
        + formatColumn(String.format("%.2f $", total), 14, true) + "\n" +
        //Repetim el mateix
        formatColumn("IVA (10%):", 34) + formatColumn(String.format("%.2f $", iva), 14, true) + "\n" + 
        formatColumn("TOTAL A PAGAR:", 34) + formatColumn(String.format("%.2f $", totalIva), 14, true) + "\n" + 
        "==================================================\n";

        System.out.println("\n S'està generant el tiquet... \n");
        System.out.println(lastTicket);

        if (newOrder) { //Si la comanda és nova mostra aquest missatge:
            System.out.println("Comanda enregistrada correctament. \n");
        }
        else{ //Si solament s'ha actualitzat mostra aquest altre:
            System.out.println("Comanda actualitzada correctament.\n");
        }

        lastTotal = total; //Guardem tot lo enregistrat en la comanda actual
    }
    //Mètode per mostrar l'últim tiquet enregistrat
    public void showLastTicket(){
        //Si està buit és perque no s'ha enregistrat cap i mostra un missatge d'error
        if (lastTicket.isEmpty()) {
            errorMessage();
        }
        else{ //Sino, si que hi ha tiquet enregistrat, mostra aquest syso i el mètode amb l'últim tiquet
            System.out.println("----------------------------------");
            System.out.println("========== ÚLTIM TIQUET ==========");
            System.out.println("----------------------------------");
            System.out.println(lastTicket);
        }
    }
    //Mètode per donar format a les columnes i alinear el text
                            //String del text, int per l'amplada i boolean per decidir si alineem a la dreta o no
    public String formatColumn(String text, int width, boolean rightAlign) {
        StringBuilder sb = new StringBuilder();

        if (rightAlign) {
        //Si volem alinear a la dreta, primer afegim espais a l'esquerra amb aquest bucle for que té en compte la llargada del nom del producte
            for(int i = 0; i < width - text.length(); i++){
                sb.append(" ");
            }

            sb.append(text); //Després afegim el text
        }
        else{
            //Si volem alinear a l'esquerra, primer afegim el text
            sb.append(text);
            //I després completem la resta gràcies a aquest bucle for que afageix espais a la dreta
            for(int i = text.length(); i < width; i++){
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    //Mètode per cridar formatColumn(text, width) sense especificar l'alineació, per tant serà esquerra per defecte
    //L'utilitzo pel nom dels productes
    public String formatColumn(String text, int width) {
        return formatColumn(text, width, false);
    }

    //Mètode que guarda el missatge d'error utilitzat dos cops per quan entrem a cert menú sense comandes fetes
    public void errorMessage(){
        System.out.println();
        System.out.println("No hi ha cap comanda enregistrada.");
        System.out.println("Enregistra una comanda primer\n");        
    }
}