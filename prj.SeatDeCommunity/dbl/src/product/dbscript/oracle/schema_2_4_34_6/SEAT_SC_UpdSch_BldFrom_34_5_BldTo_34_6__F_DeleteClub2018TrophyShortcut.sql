/*
  Deletes the October trophy shortcut

  (c) 2018 Baader Computer, Roman Kunovsky
*/


delete from DSC_COMPETITION_SHORTCUT
where COMPETITION_SHORTCUT_ID = 21;

commit;