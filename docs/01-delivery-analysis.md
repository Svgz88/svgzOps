# DevOps-analys av Almqvist Logistik AB

## 1. Flödet
Vad systemet gör, förvaltar ett bokningssystem för godstransporter.
Vem som arbetar med det, ett team på nio personer.
Hur en ändring når produktion i dag.
1- En förändring beslutas på ett planeringsmöte som hålls varannan vecka.
2- Utvecklaren tar ärendet, kodar i 3 dagar och öppnar en pull request.
3- Granskningen tar 20 minuter att göra, men ligger i snitt 4 dagar innan någon hinner.
4- Efter merge byggs ett paket för hand av en utvecklare, 45 minuter.
5- Paketet läggs i en testmiljö. Testarna kör igenom det på 2 dagar, men testmiljön är upptagen av föregående release i i snitt 3 dagar innan de kan börja.
6- Hittas fel går ärendet tillbaka. Det händer för ungefär 40 procent av ändringarna.
7- Godkänt bygge väntar på nästa releasefönster, som är sista torsdagen i månaden.
8- Själva driftsättningen tar 4 timmar och görs kvällstid av två personer.
9- Ungefär var fjärde release kräver en åtgärd dagen efter. Att rulla tillbaka tar 6 timmar och görs för hand.  

## 2. Värdeflödeskarta
Tabell: steg | bearbetningstid | väntetid | rätt första gången
Under tabellen: total ledtid och andel värdeskapande tid.
steg 1 På ett möte, väntetid 2 veckor, ja
steg 2 3 dagar, 0 väntetid, ja
steg 3 20 min, 4 dagar, ja
steg 4 45 min, 0 väntetid, ja
steg 5 0 dagar, 3 dagar. ja
steg 6 2 dagar, 0 väntetid, 60% rätt
steg 7 0 dagar, 3 veckor, ja
steg 8 4 timmar, 0 väntetid, ja
steg 9 6 timmar, 0 väntetid, 75%
total 5,5 dagar, 4 veckor

## 3. De tre största väntetiderna
En rubrik per väntetid. För varje: hur lång den är, varför den finns, vad den kostar.
De största väntetid är steg 7 med 3 veckor väntetid, steg 3 med 4 dagar väntetid och steg 5 med 3 dagar vänte tid för testmmiljön.

## 4. DORA-måtten för det här flödet
De fyra måtten med värde, och hur du kommit fram till varje. Uppskattningar markeras som sådana.
Driftsättningsfrekvens 1 varje månad, det tar 4 veckor total för varje release.
Tid från ändring till drift 5 veckor, från pull request till release.
Andel misslyckade ändringar 25%, varje fjärde release behövs en åtgärd.
Återställnig 6 timmar

## 5. Bedömning mot kvalitetskriterierna
De åtta kriterierna. Uppfyllt, delvis eller inte alls, med den observation som visar det.

## 6. Vad jag skulle ändra först, och varför
Ett förslag, inte tre. Motiverat med siffror ur avsnitt 2 och 4.
