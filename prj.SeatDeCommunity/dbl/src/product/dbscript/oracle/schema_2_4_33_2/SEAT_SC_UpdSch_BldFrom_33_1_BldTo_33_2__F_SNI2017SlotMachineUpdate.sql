/*
  Inserts the definition of the slot machine

  (c) 2017 Baader Computer, Roman Kunovsky
*/

/* START button */
update DSC_SLOT_MACHINE_BUTTON set x=32,y=512 where SLOT_MACHINE_BUTTON_ID=3011;

/* EXTRA START button */
update DSC_SLOT_MACHINE_BUTTON set x=180,y=512 where SLOT_MACHINE_BUTTON_ID=3012;

/* STOP button */
update DSC_SLOT_MACHINE_BUTTON set x=328,y=512 where SLOT_MACHINE_BUTTON_ID=3013;
  

commit;