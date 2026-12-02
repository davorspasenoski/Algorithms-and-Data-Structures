Задача: Заклучени кабинети

Потребно е да се направи регистар за тековно заклучени кабинети. Секој кабинет има единствен идентификатор roomID од обликот floor:number:type, каде што floor е ознаката на катот, number е бројот на кабинетот, а type е типот на кабинетот.

Даден е позитивен цел број N, кој го означува бројот на настани. Настаните се зададени по хронолошки редослед и се од обликот LOCK roomID person или UNLOCK roomID person. Вредноста person го означува лицето што го заклучило или го отклучило кабинетот.

При настан LOCK, кабинетот станува тековно заклучен и се поврзува со лицето што го заклучило. Ако истиот кабинет повторно е заклучен, се памети последното лице што го заклучило. При настан UNLOCK, кабинетот се отстранува од регистарот, без разлика кое лице го отклучило. Ако кабинетот во тој момент не е во регистарот, настанот UNLOCK се игнорира.

По обработката на сите настани е даден позитивен цел број Q, кој го означува бројот на барања. Секое барање содржи еден roomID. Ако кабинетот тековно е заклучен, да се испечати LOCKED person, каде што person е последното лице што го заклучило. Во спротивно, да се испечати OPEN. Одговорите се печатат по редоследот на барањата, секој во нов ред. Секое барање треба да се обработува со просечна сложеност O(1).

Влез: Во првиот ред е даден N. Во следните N редови е даден по еден настан. Потоа е даден Q, по кој следуваат Q редови со по еден roomID. Вредностите floor, type и person се низи од знаци без празни места.

Излез: За секое барање LOCKED person или OPEN, секој во посебен ред.

Пример за влез
7
LOCK 2:14:lab Ivan
LOCK 1:5:office Sara
UNLOCK 2:14:lab Mila
LOCK 2:14:lab Dario
UNLOCK 3:9:server Ivan
LOCK 1:5:office Nina
UNLOCK 1:5:office Sara
4
2:14:lab
1:5:office
3:9:server
4:1:hall
Очекуван излез
LOCKED Dario
OPEN
OPEN
OPEN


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

            if(splitnati[0].equals("LOCK")){
                mapa.put(splitnati[1], splitnati[2]);
            }else{
                mapa.remove(splitnati[1]);
            }
        }

        int q = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < q; i++) {
            String red = scanner.nextLine();
            String kluc = mapa.get(red);
            if (kluc != null) {
                System.out.println("LOCKED " + kluc);
            }else{
                System.out.println("OPEN");
            }
        }
    }
}





  
