# Armstrong Sayıları (Java)

1 ile 999 arasındaki **Armstrong sayılarını** bulup ekrana yazdıran basit bir Java programı.

## Armstrong sayısı nedir?

Bir sayının her basamağının, basamak sayısı kadar kuvveti alınıp toplandığında yine sayının kendisi çıkıyorsa, o sayı bir Armstrong sayısıdır.

Örnek: 153 üç basamaklıdır.

```
1³ + 5³ + 3³ = 1 + 125 + 27 = 153  ✅
```

## Nasıl çalışıyor?

1. `for` döngüsü 1'den 999'a kadar tüm sayıları gezer.
2. `Math.log10(i) + 1` ile sayının kaç basamaklı olduğu bulunur.
3. Birler, onlar ve yüzler basamağı `%` (mod) ve `/` (bölme) işlemleriyle ayrılır.
4. Her basamağın kuvveti `Math.pow` ile alınıp toplanır. Toplam sayıya eşitse sayı ekrana yazdırılır.
5. Tek basamaklı sayılar (1-9) tanım gereği Armstrong sayısıdır.

## Çıktı

```
1 2 3 4 5 6 7 8 9 153 370 371 407
```

## Çalıştırma

```bash
javac armstrong_sayılar.java
java armstrong_sayılar
```

## Kullanılanlar

- Java
- `for` döngüsü, `if / else` yapısı
- `Math.pow` ve `Math.log10` fonksiyonları
