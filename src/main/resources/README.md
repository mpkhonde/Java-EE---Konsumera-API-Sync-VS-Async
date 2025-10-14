Java EE - Konsumera API Sync vs Async

Detta projekt visar hur man kan konsumera externa API:er i Java med Spring Boot.
Syftet är att jämföra skillnaden mellan synkrona SYNC och asynkrona ASYNC anrop.


Innehåll

Spring Boot – används som ramverk
RestTemplate – för synkrona anrop
WebClient – för asynkrona anrop Reactor Mono & Flux
PostgreSQL – används för att spara hundar
Dog API– används för att hämta slumpmässiga hundbilder
JSONPlaceholder API – används som test-API


Starta projektet

Se till att PostgreSQL körs.
Standardinställningar kan ändras i `application.properties`


Kör applikationen:
Antingen via IntelliJ Run
Eller i terminalen:

./gradlew bootRun


Öppna webbläsaren och gå till:


API-endpoints

Endpoint | Beskrivning |

`/api/` Visar information och tillgängliga endpoints 
`/api/posts` Testanrop till JSONPlaceholder 
`/api/dog` Hämtar hund asynkront
`/api/dogs/{antal}` Hämtar flera hundar asynkront
`/api/dogs/saved` Visar sparade hundar i databasen
`/api/dogs/save` Sparar en hund manuellt POST med JSON


Jämförelse mellan SYNC och ASYNC

Projektet innehåller två service-klasser:

SyncService.java**  
Använder `RestTemplate` och hämtar hundar **en i taget.

AsyncService.java**  
Använder `WebClient` och hämtar hundar parallellt med `Flux`.

Det går att jämföra prestandan mellan dem genom att köra:
java
MainCompare.java



Te.x på JSON-svar (Dog API)

När man hämtar en hund från `https://dog.ceo/api/breeds/image/random`
ser svaret ut så här:

json
{
  "message": "https://images.dog.ceo/breeds/labrador/n02099712_7049.jpg",
  "status": "success"
}


>>> KÖR ASYNC...
[ASYNC] Hunddata mottagen: https://images.dog.ceo/breeds/german-shepherd/n02106662_12699.jpg
[ASYNC] Hunddata mottagen: https://images.dog.ceo/breeds/terrier-norwich/n02094258_992.jpg
[ASYNC] Hunddata mottagen: https://images.dog.ceo/breeds/schnauzer-giant/n02097209_1585.jpg
[ASYNC] Hunddata mottagen: https://images.dog.ceo/breeds/airdale/n02096051_9247.jpg
[ASYNC] Hunddata mottagen: https://images.dog.ceo/breeds/kuvasz/n02104029_1988.jpg
[ASYNC] Alla hundar mottagna!

=== JÄMFÖRELSE ===
SYNC kör sekventiellt (väntar på varje anrop).
ASYNC kör parallellt (flera anrop samtidigt).
Resultatet är att ASYNC oftast går snabbare.


Öppna webbläsaren och gå till:
http://localhost:8080/api/

