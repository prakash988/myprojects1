/*
 Update duel race codes

  (c) 2014 Baader Computer, Jiri Pergl
*/

update dsc_duel_race set duel_race_image_code = 'WINTER' where duel_race_id in (101, 102, 103, 104, 105, 106);
update dsc_duel_race set duel_race_image_code = 'RACETRACK' where duel_race_id in (107, 108, 109, 110);
update dsc_duel_race set duel_race_image_code = 'SPRING' where duel_race_id in (111, 112, 113, 114, 115, 116);

commit;
