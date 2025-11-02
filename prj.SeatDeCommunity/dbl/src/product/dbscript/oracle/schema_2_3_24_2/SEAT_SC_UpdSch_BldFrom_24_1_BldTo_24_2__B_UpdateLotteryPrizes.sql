/*
  This script updates the lottery prizes

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_LOTTERY_PRIZE
set SALESMAN_POSSIBLE_WINS = 2000
where PRIZE_CODE = 'SNSL2012_SML_A1_01';

update DSC_LOTTERY_PRIZE_CATEGORY
set SALESMAN_POSSIBLE_WINS = 2000
where PRIZE_CATEGORY_CODE = 'SNSL2012_SML_A1';

update DSC_LOTTERY_PRIZE
set PRIZE_NAME = 'iPhone 5 (32 GB)',  PRIZE_DESCRIPTION = 'Das neue iPhone 5 32 GB in schwarz von Apple. Ein beeindruckend flaches Design, das trotzdem Platz für ein größeres Display und einen schnelleren Chip bietet. Ultraschnelle mobile Daten und immer noch eine großartige Batterielaufzeit. Und neue Kopfhörer, die genauso gut sitzen, wie sie klingen. Die 8-Megapixel iSight Kamera hat sogar mehr Features – z. B. den Panorama-Modus und die dynamische Anpassung bei schlechtem Licht – und ist trotzdem 20 % kleiner.'
where PRIZE_CODE = 'SNSL2012_SML_C4_02';


commit;

