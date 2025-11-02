/*
  Update trophy step points
  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_STEP set POINTS = 60
where TROPHY_STEP_ID in(1111,1112,1113,1114,1115,1121,1122,1123,1124,1125);

update DSC_TROPHY_STEP set POINTS = 50
where TROPHY_STEP_ID in(1211,1212,1213,1214,1215,1221,1222,1223,1224,1225);

commit;

 -- rollback;

