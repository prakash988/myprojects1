/*
  This script updates the trophy "Goldener Oktober"

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update DSC_TROPHY_STEP
set TROPHY_OVERLAY_IMAGE_CODE = 'BANKNOTE_500_EURO'
where TROPHY_STEP_ID = 701;

update DSC_TROPHY_STEP
set TROPHY_OVERLAY_IMAGE_CODE = 'BANKNOTE_200_EURO'
where TROPHY_STEP_ID in (702, 703, 704, 705);


commit;