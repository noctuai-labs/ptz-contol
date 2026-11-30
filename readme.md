### Uruchomienie

Uzupełnij konfigurację kamery w `external-config/camera-presets-mapping.json`.

### Opis

Celem serwisu jest umożliwienie nakierowania kamery PTZ na dane zdarzenie, aby użyć jej funkcji zoomowania i obracania w celu np. potwierdzenia danego zdarzenia lub skoncentrowania na nim uwagi. Serwis wymaga wypełnienia pliku _json_ w którym znajduje się niezbędna konfiguracja. Do konfiguracji należą hasła dostępu i adres kamery oraz lista streamów, którą serwis używa do nasłuchiwania eventów. Do każdego streamu (kamery) jest przyporzadkowana wartość z nazwą presetu, który musi być wcześniej ustawiony manualnie w panelu ustawień kamery PTZ. Po zaistnieniu eventu na jednym ze streamów, serwis włącza dany preset na kamerze PTZ na określoną w pliku _.env_ ilość czasu.

### .env

`CAMERA_PRESET_LOCKING_TIME_SECONDS` - jak długo kamera powinna pozostać na presecie powiązanym ze streamem dla którego przyszedł event.

`CAMERA_RETURN_TO_DEFAULT_PRESET_TIME_SECONDS` - czas od momentu wysłania requestu przesunięcia kamery na preset kamera powinna wrócić na defaultowy preset

`PRESET_CONFIG_FILE_PATH` - ścieżka na jaką jest montowany volume z camera-presets-mapping.json

`MQTT_PTZ_CONTROL_CLIENT_ID` - nazwa klienta MQTT, może to być arbitralna wartość, inna niż dla integratora np. _nct-ptz-control_

### campera-presets-mapping.json

`cameraIpAddress` -  adres kamery którą aplikacja ma sterować
`username` - login do kamery
`password` -  hasło do kamery
`presets` - mapa presetów gdzie kluczem jest `streamId` zaś wartością nazwa presetu ustawiona w kamerze

Przykład:

```json
{
  "cameraIpAddress": "192.0.2.10",
  "username": "camera-user",
  "password": "replace-me",
  "presets": {
    "defaultPreset": "drzwi",
    "91970067-40bf-491a-a961-e8bac2fa1040": "nazwa_presetu_kamery",
  }
}

```

### Kompilacja

Umieść kopię zależności ONVIF w `libs/onvif-2016-02-02.jar` przed uruchomieniem `./gradlew build`.

## Licencja

Kod projektu można wykorzystywać w badaniach i komercyjnie na warunkach [GNU Affero General Public License w wersji 3](LICENSE) (`AGPL-3.0-only`). Oferujemy również osobną licencję Enterprise na wykorzystanie naszego kodu w zamkniętych produktach i usługach. Komponenty zewnętrzne zachowują własne licencje.
