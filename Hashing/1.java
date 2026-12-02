Задача: Продавници и полици

Дадени се повеќе продавници, секоја со повеќе производи. Секоја продавница има единствено име, а секој производ има име што е единствено во рамките на неговата продавница. За секој производ се добиваат мерења на тековната залиха (колку парчиња има на полицата). Потоа е даден каталог со максималниот капацитет на полицата за секој производ во секоја продавница. Сите количини се цели броеви.

Треба да се зачува последното мерење за секој производ и да се одговорат M барања:

Ако барањето содржи само име на продавница, испечати го најголемото слободно место меѓу сите производи во таа продавница, во обликот prodavnica maxFree.
Ако барањето содржи име на продавница и производ, испечати го слободното место за тој производ, во обликот prodavnica proizvod free.

Слободно место = капацитет − залиха од последното мерење. Новото мерење го заменува старото. Секој одговор е во нов ред, по редоследот на барањата.

Сите продавници и производи од мерењата и барањата постојат во каталогот. За секој производ има барем едно мерење, а залихата е во интервалот [0, капацитет].

Влез: Прво N, па N редови prodavnica proizvod zaliha. Потоа K, па K редови prodavnica proizvod kapacitet. На крај M, па M редови од обликот prodavnica или prodavnica proizvod.

Излез: По еден ред за секое барање.

Пример за влез
6
prodavnica-A mleko 10
prodavnica-A leb 5
prodavnica-B mleko 20
prodavnica-A mleko 25
prodavnica-B jajca 8
prodavnica-A sok 12
5
prodavnica-A mleko 40
prodavnica-A leb 30
prodavnica-A sok 15
prodavnica-B mleko 50
prodavnica-B jajca 10
5
prodavnica-A
prodavnica-B mleko
prodavnica-B
prodavnica-A sok
prodavnica-A mleko


  prodavnica-A 25
prodavnica-B mleko 30
prodavnica-B 30
prodavnica-A sok 3
prodavnica-A mleko 15


import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> zaliha = new HashMap<>();
        HashMap<String, Integer> proizvodSlobodno = new HashMap<>();
        HashMap<String, Integer> prodavnicaMax = new HashMap<>();

        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i <n; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String ime = delovi[0];
            String proizvod = delovi[1];
            int kapacitet  = Integer.parseInt(delovi[2]);

            zaliha.put(ime + " " + proizvod,kapacitet );
        }

        int k = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < k; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String ime = delovi[0];
            String proizvod = delovi[1];
            int kapacitet  = Integer.parseInt(delovi[2]);

            String kluc = ime + " " + proizvod;
            int slobodno = kapacitet - zaliha.get(kluc);
            proizvodSlobodno.put(kluc,slobodno);


            //go barame maksimumotl
            if (prodavnicaMax.containsKey(ime)) {
                int staro = prodavnicaMax.get(ime);
                if (slobodno > staro) {
                    prodavnicaMax.put(ime, slobodno);
                }
            } else {
                prodavnicaMax.put(ime, slobodno);
            }

        int m = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < m; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            if(delovi.length == 1){
                String ime = delovi[0];
                System.out.println(ime + " " + prodavnicaMax.get(ime));
            }else if(delovi.length == 2){
                String ime = delovi[0];
                String proizvod = delovi[1];
                System.out.println(ime + " " + proizvod + " " + proizvodSlobodno.get(ime + " " + proizvod));
            }
        }

    }
}
