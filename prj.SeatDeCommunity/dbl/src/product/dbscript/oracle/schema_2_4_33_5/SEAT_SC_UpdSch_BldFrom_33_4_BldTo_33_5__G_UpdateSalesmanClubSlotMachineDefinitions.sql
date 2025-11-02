/*
  Updates the definition of the slot machine

  (c) 2017 Baader Computer, Simon Kohout
*/

UPDATE DSC_SLOT_MACHINE_INFO set CURRENT_PRIZE_TEXT='6 x 2 Logenplätze Eintracht Braunschweig' where SLOT_MACHINE_INFO_ID=401;
UPDATE DSC_SLOT_MACHINE_BOX set x=267,y=227,lever_x=540,lever_y=222,start_delay=400 where slot_machine_box_id=401;

UPDATE DSC_LOTTERY_PRIZE_CATEGORY set PRIZE_WINNER_TITLE='Ab nach Braunschweig ins Eintracht-Stadion!',
PRIZE_WINNER_DESCRIPTION='Herzlichen Glückwunsch – Sie sind der 12. Mann beim Spiel Eintracht Braunschweig gegen Fortuna Düsseldorf.' 
where LOTTERY_PRIZE_CATEGORY_ID=40101;

commit;

  