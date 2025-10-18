import java.util.Scanner;
public class not_ortalama_hesaplayan_program {
    public static void main(String[] args) {
        //değişkenler
        int mat, fizik, tarih,turkce, kimya, muzik;

        // Scanner sınıfını tanımladık
        Scanner input = new Scanner(System.in);

        //kullanıcıdan değer alma
        System.out.print("matematik notunuzu giriniz :");
                mat = input.nextInt();
                if (mat >= 0 ||  mat <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
                System.out.println("hatalı sayı girdiniz");
                System.exit(0); // programı kapatır

        System.out.print("fizik notunuzu giriniz :");
        fizik = input.nextInt();
        if(fizik >=0 || fizik <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
        System.out.println("hatalı sayı girdiniz");
        System.exit(0); // programı kapatır


        System.out.print("tarih notunuzu giriniz : ");
        tarih = input.nextInt();
        if(tarih >= 0 || tarih <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
        System.out.println("hatalı sayı girdiniz");
        System.exit(0); // programı kapatır

        System.out.print("kimya notunuzu giriniz :");
        kimya = input.nextInt();
        if(kimya >= 0 || kimya <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
        System.out.println("hatalı sayı gridiniz");
        System.exit(0); //programı kapatır

        System.out.print("muzik notunuzu giriniz : ");
        muzik = input.nextInt();
        if(muzik >= 0 || muzik <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
        System.out.println("hatalı sayı girdiniz");
        System.exit(0); //programı kapatır

        System.out.print("turkce notunuzu giriniz : ");
        turkce = input.nextInt();
        if(turkce >= 0 || turkce <= 100); // sıfır ila 100 arasında kod seçmezse hatalı yazdırır
        System.out.println("hatalı sayı girdiniz");
        System.exit(0); //programı kapatır

        int toplam = (mat + fizik + turkce + muzik + tarih + kimya);
        double  sonuc = toplam / 6;
        System.out.println(sonuc);
        String str = sonuc >= 60 ? "sınıfı geçti": "sınıfta kaldı";
        System.out.println(str);

