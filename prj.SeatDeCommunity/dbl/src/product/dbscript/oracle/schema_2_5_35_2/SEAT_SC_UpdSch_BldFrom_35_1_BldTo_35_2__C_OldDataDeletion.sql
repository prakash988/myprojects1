/*
  Deletion of old data (competitions, ...)

  (c) 2020 Baader Computer, Roman Kunovsky
*/

delete from DSC_COMPETITION_SHORTCUT
where COMPETITION_ID in (select COMPETITION_ID from DSC_COMPETITION where COMPETITION_TYPE = 'T');

delete from DSC_COMPETITION
where COMPETITION_TYPE = 'T';

commit;