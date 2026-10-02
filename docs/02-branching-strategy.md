# Branching strategy

## Chosen strategy
Vilken strategi du valt, och varför den passar ditt projekt. Tre till fem meningar.
Jag valde att gå för korta branches, och en i tagget.
Strategin håller kodbasen städad och minskar den tekniska skulden genom att kontinuerligt integrera ändringar i huvud branch.
Det passar mig för jag jobbar ensam.
Jag behöver inte tänka på onödiga konflikter.
Det blir lättare att hitta fel om det uppkommer.

## Branch protection
Vilka regler du slog på, eller skulle slå på i ett team med fler än en person,
och varför just de.
Just nu har jag inga branches regler, Jag håller repot privat. Men om jag hade haft ett team så hade jag lagt:
Require a pull request before matching och godlännade av minns 1 senior utvecklare.Require status checks to pass, tester måste gå igenom utan fel innan merge.
Block force pushes

## Tagging and versioning
Vad v0.1.0 innehåller, och hur du avgör vilket nummer nästa version får.
Om tagg följer jag Semantic Versioning (SemVer).
MAJOR höjs när jag gör stora ändringar som bryter bakåtkompatibilitet av koden.Det vill säga att koden kan behövs skrivas om för att det ska fungerera efter uppdateringen.
MINOR höjs när jag lägger till en ny funktionalitet, men koden är fortfarande bakåtkompatibel, koden kan uppdateras utan att gå sönder, men får tillgång till nya funktioner.
PATCH höjs när jag gör en bugrättning eller mindre korregeringar. Inget nytt tillkommer. Det kan vara stavningsfel eller rätta en krasch.
