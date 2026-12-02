Задача: Паркинзи и катови
Дадени се повеќе паркинзи, секој со повеќе катови. Секој паркинг има единствено име,
а секој кат има име единствено во рамките на неговиот паркинг.
За секој кат се добиваат мерења на тековно зафатените места. 
Потоа е даден каталог со вкупниот број места на секој кат. Сите бројки се цели броеви.
Треба да се зачува последното мерење за секој кат и да се одговорат M барања:
Ако барањето содржи само име на паркинг, испечати колку катови во тој паркинг се целосно полни 
(слободни места = 0), во обликот parking brojPolni.
Ако барањето содржи име на паркинг и кат, испечати ги слободните места за тој кат, во обликот parking kat free.
Слободни места = вкупно места − зафатени од последното мерење. Новото мерење го заменува старото.
 Секој одговор е во нов ред, по редоследот на барањата.
Сите паркинзи и катови од мерењата и барањата постојат во каталогот. За секој кат има барем едно мерење,
а зафатените места се во интервалот [0, вкупно].
Влез: Прво N, па N редови parking kat zafateno. Потоа K, па K редови parking kat vkupno. На крај M,
па M редови од обликот parking или parking kat.

Излез: По еден ред за секое барање.

Влез
6
park-1 kat-1 10
park-1 kat-2 5
park-2 kat-1 7
park-1 kat-1 20
park-2 kat-2 3
park-1 kat-3 8
5
park-1 kat-1 20
park-1 kat-2 30
park-1 kat-3 8
park-2 kat-1 15
park-2 kat-2 3
5
park-1
park-2 kat-1
park-2
park-1 kat-2
park-1 kat-3
Излез
park-1 2
park-2 kat-1 8
park-2 1
park-1 kat-2 25
park-1 kat-3 0


  import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> zafateno = new HashMap<>();
        HashMap<String, Integer> slobodno = new HashMap<>();
        HashMap<String, Integer> polno = new HashMap<>();

        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String ime = delovi[0];
            String kat = delovi[1];
            int vrednost = Integer.parseInt(delovi[2]);

            zafateno.put(ime + " " + kat, vrednost);
        }

        int k = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < k; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String ime = delovi[0];
            String kat = delovi[1];
            int vkupno = Integer.parseInt(delovi[2]);

            String kluc = ime + " " + kat;
            int zafatena = zafateno.get(kluc);

            int slobodni_mesta = vkupno- zafatena;
            slobodno.put(kluc, slobodni_mesta);

            if(!polno.containsKey(ime)){
                polno.put(ime, 0);
            }
            if (slobodni_mesta == 0) {
                polno.put(ime, polno.get(ime) + 1);
            }
        }


        int m = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < m; i++){
            String [] delovi = scanner.nextLine().split(" ");
            if(delovi.length == 1){
                String ime = delovi[0];
                System.out.println(ime + " " + polno.get(ime));
            }else if(delovi.length == 2){
                String ime = delovi[0];
                String kat = delovi[1];
                System.out.println(ime + " " + kat + " " + slobodno.get(ime + " " + kat));
            }

        }




    }
}
