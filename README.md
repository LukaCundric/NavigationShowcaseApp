# Navigation Showcase App

## Opis

Navigation Showcase App je mobilna Android aplikacija, izdelana v Android Studiu s programskim jezikom Java in XML. Projekt je nastal v okviru naloge pri predmetu Mobilne aplikacije. Namen projekta je prikazati uporabo različnih načinov navigacije, menijev, fragmentov in gradnikov uporabniškega vmesnika v Android aplikacijah.

Aplikacija omogoča pregled različnih tehnoloških vsebin, ki so razdeljene v tri glavne kategorije: komponente, programski jeziki in operacijski sistemi. Uporabnik lahko pregleduje začetne elemente, išče po vsebini, dodaja nove elemente, ureja obstoječe ter jih shranjuje med priljubljene.

Za navigacijo po aplikaciji so uporabljeni stranski navigacijski meni (Navigation Drawer), zavihki (Tabs) in fragmenti. Vsebina je prikazana s pomočjo gradnika RecyclerView, ki omogoča prikaz v obliki seznama ali mreže.

## Funkcionalnosti

- **Navigacijski meni (Navigation Drawer)** – omogoča prehajanje med različnimi deli aplikacije s pomočjo stranskega navigacijskega menija.
- **Zavihki (TabLayout)** – omogočajo preklapljanje med tremi glavnimi kategorijami: komponente, programski jeziki in operacijski sistemi.
- **Fragmenti** – vsaka kategorija je prikazana v svojem fragmentu.
- **ViewPager2** – omogoča prehajanje med zavihki tudi z vodoravnim potegom po zaslonu.
- **Prikaz elementov (RecyclerView)** – elementi so prikazani v obliki seznama ali mreže.
- **Vodoravni vrtiljak** – na glavnem zaslonu prikazuje izbrane elemente v vodoravnem seznamu.
- **Podrobnosti elementa** – ob izbiri elementa se odpre podrobnejši prikaz z naslovom, podnaslovom, sliko, kategorijo, opisom in dodatnimi informacijami.
- **Dodajanje elementov** – uporabnik lahko v aplikacijo doda nove tehnološke elemente.
- **Urejanje elementov** – omogočeno je spreminjanje podatkov že obstoječih elementov.
- **Brisanje elementov** – uporabnik lahko izbriše dodane elemente, pri čemer začetnih elementov aplikacije ni mogoče izbrisati.
- **Priljubljeni elementi** – uporabnik lahko posamezne elemente označi kot priljubljene in si jih ogleda na ločenem zaslonu.
- **Kontekstni meni** – z dolgim pritiskom na element se odpre meni z dodatnimi možnostmi, kot so urejanje, brisanje, dodajanje med priljubljene, deljenje in kopiranje.
- **Razvrščanje elementov** – omogočeno je razvrščanje elementov.
- **Iskanje** – uporabnik lahko išče elemente po njihovi vsebini.
- **Nastavitve aplikacije** – omogočajo spreminjanje teme, velikosti pisave in načina prikaza elementov.
- **Shranjevanje podatkov** – uporabniško dodani elementi se shranjujejo v obliki JSON v SharedPreferences, nastavitve in priljubljeni elementi pa ostanejo shranjeni tudi po ponovnem zagonu aplikacije.
- **Deljenje in kopiranje** – omogočeno je deljenje informacij o elementih ter kopiranje besedila v odložišče.

## Uporabljene tehnologije

- Java
- XML
- Android Studio
- Android SDK
- AndroidX
- Material Design
- DrawerLayout
- NavigationView
- CoordinatorLayout
- AppBarLayout
- Toolbar
- TabLayout
- ViewPager2
- Fragment
- FragmentStateAdapter
- RecyclerView
- LinearLayoutManager
- GridLayoutManager
- Intent
- SharedPreferences
- JSON
- AlertDialog
- Kontekstni meni
- ClipboardManager
- ACTION_SEND

## Navodila za uporabo

1. Zaženi aplikacijo Navigation Showcase App.
2. Na glavnem zaslonu si oglej predstavljene tehnološke elemente.
3. S pomočjo zavihkov preklapljaj med kategorijami:
   - Komponente
   - Programski jeziki
   - Operacijski sistemi
4. Med posameznimi kategorijami lahko prehajaš tudi z vodoravnim potegom po zaslonu.
5. Za spremembo načina prikaza izberi prikaz seznama ali mreže.
6. Za ogled podrobnosti izberi želeni element.
7. Na zaslonu s podrobnostmi si oglej opis, sliko in dodatne informacije.
8. Za dodajanje elementa izberi možnost za dodajanje in izpolni zahtevana vnosna polja.
9. Za urejanje ali brisanje elementa uporabi kontekstni meni, ki se odpre z dolgim pritiskom na element.
10. Za dodajanje elementa med priljubljene uporabi možnost za označitev priljubljenega elementa.
11. Priljubljene elemente si lahko ogledaš na ločenem zaslonu.
12. Za iskanje določenega elementa uporabi funkcijo iskanja.
13. V nastavitvah lahko spremeniš temo aplikacije, velikost pisave in način prikaza.
14. Za dodatne možnosti uporabi glavni navigacijski meni ali meni v orodni vrstici.

## Izgled aplikacije

Spodaj so prikazani posnetki zaslona aplikacije Navigation Showcase App in njenih glavnih funkcionalnosti.

| **Glavni zaslon – programski jeziki** | **Glavni zaslon – operacijski sistemi** |
|:---:|:---:|
| <img width="1080" height="2340" alt="Screenshot_20261206_203703_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/e0f11302-3cc5-4389-93f2-ef8b18968807" /> | <img width="1080" height="2340" alt="Screenshot_20261206_203709_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/fac79c17-c6b4-4278-87b3-f7dfab51cfa3" />|
| **Stranski navigacijski meni** | **Priljubljene tehnologije** |
| <img width="1080" height="2340" alt="Screenshot_20261206_203719_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/569e1d18-d2f6-4ab8-80ef-6f91b23df94b" />|<img width="1080" height="2340" alt="Screenshot_20261206_203730_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/8ddb633e-4af7-46e6-a968-b7a6e602b47f" />|
| **Nastavitve aplikacije** | **Deljenje aplikacije** |
| <img width="1080" height="2340" alt="Screenshot_20261206_203739_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/d12e5bde-6038-4c93-9939-b4b2f3fb3acb" />| <img width="1080" height="2340" alt="Screenshot_20261206_203747_com huawei android internal app" src="https://github.com/user-attachments/assets/fddad344-8bf5-4bc5-b3f9-4a22f745b504" />|
| **Informacije o aplikaciji** | **Dodajanje tehnologije** |
| <img width="1080" height="2340" alt="Screenshot_20261206_203754_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/4a0c153e-f719-4a6a-9a84-f51836fbfa68" />|<img width="1080" height="2340" alt="Screenshot_20261206_203818_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/a20c79b8-71b2-4f1c-a1fa-5c2f6553ef52" />|
| **Meni z dodatnimi možnostmi** | **Meni med iskanjem** |
| <img width="1080" height="2340" alt="Screenshot_20261206_203830_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/52b8f924-16e6-42a6-b27e-786cf3ec65f0" />| <img width="1080" height="2340" alt="Screenshot_20261206_203810_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/a4d82e95-e4d9-47ff-84cc-38df846bfa87" />|
| **Prikaz komponent – seznam** |
| <img width="1080" height="2340" alt="Screenshot_20261206_203653_si mojglas navigationshowcaseapp" src="https://github.com/user-attachments/assets/de125b1b-c525-4872-b06f-2e918c7b59d6" />|

## Cilj naloge

Cilj naloge je bil izdelati mobilno Android aplikacijo, pri kateri se uporabljajo različni načini navigacije in meniji. Pri izdelavi sem uporabil stranski navigacijski meni, zavihke, fragmente in ViewPager2 za prehajanje med posameznimi kategorijami.

Pomemben del aplikacije je tudi prikaz podatkov z uporabo RecyclerView, ki omogoča prikaz v obliki seznama ali mreže. Poleg osnovnega prikaza sem implementiral dodajanje, urejanje, brisanje, iskanje in razvrščanje elementov ter upravljanje priljubljenih vsebin.

Aplikacija uporablja SharedPreferences in JSON za shranjevanje podatkov, zato se uporabniško dodani elementi, priljubljeni elementi in nastavitve ohranijo tudi po ponovnem zagonu aplikacije.

## Kaj sem se naučil?

- Ustvarjati Android aplikacije v Android Studiu s programskim jezikom Java.
- Oblikovati uporabniške vmesnike z uporabo XML.
- Uporabljati `DrawerLayout` in `NavigationView` za izdelavo stranskega navigacijskega menija.
- Uporabljati `Toolbar` in `AppBarLayout`.
- Ustvarjati zavihke z uporabo `TabLayout`.
- Uporabljati `ViewPager2` za prehajanje med fragmenti.
- Ustvarjati in upravljati fragmente.
- Uporabljati `RecyclerView` za prikaz seznamov podatkov.
- Uporabljati `LinearLayoutManager` in `GridLayoutManager`.
- Ustvarjati vodoravne sezname oziroma vrtiljake.
- Prenašati podatke med dejavnostmi z uporabo `Intent`.
- Izdelati zaslon s podrobnimi informacijami o izbranem elementu.
- Uporabljati kontekstne menije in meni z dodatnimi možnostmi.
- Izdelati obrazce za dodajanje in urejanje podatkov.
- Preverjati pravilnost vnesenih podatkov.
- Uporabljati `SharedPreferences` za shranjevanje podatkov.
- Shranjevati in brati podatke v obliki JSON.
- Uporabljati `AlertDialog` za potrditvena okna.
- Uporabljati `ClipboardManager` za kopiranje besedila.
- Uporabljati `ACTION_SEND` za deljenje podatkov.
- Izdelati nastavitve aplikacije in shranjevati uporabniške nastavitve.

## Avtor

Luka Cundrič
