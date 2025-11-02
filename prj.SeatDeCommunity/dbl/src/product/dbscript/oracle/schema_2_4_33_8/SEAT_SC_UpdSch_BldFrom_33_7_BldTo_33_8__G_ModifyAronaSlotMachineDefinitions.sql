/*
  Inserts the definition of the slot machine

  (c) 2017 Baader Computer, Simon Kohout
*/

UPDATE DSC_LOTTERY_PRIZE_CATEGORY SET PRIZE_WINNER_DESCRIPTION='Herzlichen Glückwunsch,<br><br>pack Dir ein paar warme Sachen ein, Du kommst mit zur SEAT Snow Experience 2018.<br><br>Viel Spaß im Schnee!' where LOTTERY_PRIZE_CATEGORY_ID=50101;
UPDATE DSC_SLOT_MACHINE_INFO set TITLE='SEAT Snow Experience 2018' where SLOT_MACHINE_INFO_ID=501;
UPDATE DSC_SLOT_MACHINE_BUTTON SET Y=535 where SLOT_MACHINE_BUTTON_ID IN (5011,5012,5013);

commit;