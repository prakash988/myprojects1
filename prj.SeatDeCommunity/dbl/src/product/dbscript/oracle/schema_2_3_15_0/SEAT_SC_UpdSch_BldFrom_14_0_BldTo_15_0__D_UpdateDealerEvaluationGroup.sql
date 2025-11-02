/*
  This script updates the basis data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird Ihr Ergebnis des Kundenzufriedenheitsindex (CSI) Neuwagen betrachtet.
Dieses umfasst die allgemeine Zufriedenheit mit dem Vertragshändler, die Weiterempfehlung an Freunde und Bekannte, die Wiederkaufabsicht beim selben Vertragshändler und gebotene Vorteile gegenüber anderen Händlern.
Ihr CSI Index der folgenden Befragungszeiträume fließt jeweils komplett in die Bewertung ein:
1. Welle: Mai bis Oktober 2010 
2. Welle: November 2010 bis April 2011 
3. Welle: Mai bis Oktober 2011.'
where DEALER_EVALUATION_GROUP_ID = 401;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Ein Themenbereich zur Kundenzufriedenheit Neuwagen ist das aktive Anbieten einer Probefahrt mit dem gewünschten Modell und resultiert aus der Antwort zu Punkt 4. Frage 11 aus dem Fragebogen. Diese Frage wird explizit herausgegriffen und zu den gleichen Terminen bewertet wie der Kundenzufriedenheitsindex (CSI Neuwagen)">Aktives Anbieten Probefahrt (F.11)'
where DEALER_EVALUATION_GROUP_ID = 402;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird Ihr Ergebnis beim Kundenzufriedenheitsindex Service berücksichtigt.
Dieser umfasst die allgemeine Zufriedenheit mit dem Service, Weiterempfehlung an Freunde und Bekannte, wiederholtes Durchführen von Servicearbeiten in der Werkstatt und gebotene Vorteile gegenüber anderen Werkstätten.
CSI Index der folgenden Befragungszeiträume geht jeweils komplett in die Bewertung ein:
1. Welle: August bis Oktober 2010
2. Welle: November 2010 bis Januar 2011
3. Welle: Februar  bis April 2011.'
where DEALER_EVALUATION_GROUP_ID = 403;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird der prozentuale Erfüllungsgrad Ihrer Zielerreichung am Jahresabsatzziel gemessen. Die Betrachtung erfolgt je Monat. Das Monatsziel wird berechnet, indem Ihr JAZ durch 12 geteilt wird. Das Ergebnis wird immer aufgerundet.">Zielerreichung je Monat (alle Modelle)'
where DEALER_EVALUATION_GROUP_ID = 404;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird der prozentuale Erfüllungsgrad Ihrer Zielerreichung des Modells Ibiza ST Kombi gemessen. Die Betrachtung erfolgt tertialsweise. Das Tertialziel wird berechnet, indem Ihr JAZ durch 3 geteilt wird. Das Ergebnis wird immer aufgerundet.
Bitte beachten Sie, dass hier nur so verfahren wird, wenn die Werte Ihrer Jahresabsatzzielvereinbarung nicht in der Datenbank von SEAT D hinterlegt sind. Ansonsten wird das Tertialziel nach dem Schlüssel Ihrer Jahreszielvereinbarung berechnet.">Zielerreichung Ibiza ST Kombi'
where DEALER_EVALUATION_GROUP_ID = 405;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird der Prozentuale Erfüllungsgrad Ihrer Zielerreichung  der Modelle Exeo und Exeo ST  Kombi gemessen. Die Betrachtung  erfolgt tertialsweise. Das Tertialziel wird berechnet, indem Ihr JAZ durch 3 geteilt wird. Das Ergebnis wird immer aufgerundet.
Bitte beachten Sie, dass hier nur so verfahren wird, wenn die Werte Ihrer Jahresabsatzzielvereinbarung nicht in der Datenbank von SEAT D hinterlegt. Ansonsten wird das Tertialziel nach dem Schlüssel Ihrer Jahreszielvereinbarung berechnet.">Zielerreichung Exeo / Exeo ST Kombi'
where DEALER_EVALUATION_GROUP_ID = 406;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_DESCRIPTION = 'Hier wird die prozentuale Steigerung Ihrer monatlichen Abnahmemenge an Teilen und Zubehör im Vergleich zum gleichen Monat 2010 gemessen. Die Betrachtung erfolgt monatlich.">After Sales Steigerung zum Vorjahr'
where DEALER_EVALUATION_GROUP_ID = 407;

commit;
