/*
  Updates SE2014  competition shortcut and lottery prize

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_COMPETITION_SHORTCUT set COMPETITION_VIEW_TYPE = 'M', COMPETITION_SHORTCUT_NAME = 'ENJOY THE COMPETITION 2014'
where COMPETITION_SHORTCUT_ID = 6;

update DSC_LOTTERY_PRIZE set PRIZE_DESCRIPTION = 'Zeigt die SEAT Slot-Machine drei SEAT Mii an, gewinnen Sie eines unserer Freispiele!<br><br>Freispiele können jederzeit eingesetzt werden!'
where LOTTERY_PRIZE_ID = 200101;

commit;


