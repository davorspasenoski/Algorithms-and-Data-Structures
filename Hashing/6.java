Задача: Позајмени книги

Потребно е да се направи регистар за тековно позајмени книги. Секоја книга има единствен идентификатор bookID од обликот section:shelf:code, каде што section е ознаката на секцијата, shelf е бројот на полицата, а code е кодот на книгата.

Даден е позитивен цел број N, кој го означува бројот на настани. Настаните се зададени по хронолошки редослед и се од обликот BORROW bookID person или RETURN bookID person. Вредноста person го означува лицето што ја позајмило или ја вратило книгата.

При настан BORROW, книгата станува тековно позајмена и се поврзува со лицето што ја позајмило. Ако истата книга повторно е позајмена, се памети последното лице што ја позајмило. При настан RETURN, книгата се отстранува од регистарот, без разлика кое лице ја вратило. Ако книгата во тој момент не е во регистарот, настанот RETURN се игнорира.

По обработката на сите настани е даден позитивен цел број Q, кој го означува бројот на барања. Секое барање содржи еден bookID. Ако книгата тековно е позајмена, да се испечати TAKEN person, каде што person е последното лице што ја позајмило. Во спротивно, да се испечати AVAILABLE. Одговорите се печатат по редоследот на барањата, секој во нов ред. Секое барање треба да се обработува со просечна сложеност O(1).

Влез: Во првиот ред е даден N. Во следните N редови е даден по еден настан. Потоа е даден Q, по кој следуваат Q редови со по еден bookID. Вредностите section, code и person се низи од знаци без празни места.

Излез: За секое барање TAKEN person или AVAILABLE, секој во посебен ред.

Пример за влез
8
BORROW A:3:novel Ana
BORROW B:7:atlas Boris
RETURN A:3:novel Cvetan
BORROW A:3:novel Dime
RETURN C:1:poem Ana
BORROW B:7:atlas Elena
RETURN B:7:atlas Boris
BORROW D:2:comic Filip
5
A:3:novel
B:7:atlas
C:1:poem
D:2:comic
E:9:none
Очекуван излез
TAKEN Dime
AVAILABLE
AVAILABLE
TAKEN Filip
AVAILABLE

  
import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        HashMap<String, String> mapa = new HashMap<>();

        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; i++) {
            String red = scanner.nextLine();
            String[] splitnati = red.split(" ");

            if(splitnati[0].equals("BORROW")){
                mapa.put(splitnati[1],splitnati[2]);
            }else{
                mapa.remove(splitnati[1]);
            }
        }


        int q = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < q; i++) {
            String red = scanner.nextLine();
            String kluc = mapa.get(red);
            if(kluc!= null){
                System.out.println("TAKEN " + kluc);
            }else{
                System.out.println("AVAILABLE");
            }

        }


    }
}


  
