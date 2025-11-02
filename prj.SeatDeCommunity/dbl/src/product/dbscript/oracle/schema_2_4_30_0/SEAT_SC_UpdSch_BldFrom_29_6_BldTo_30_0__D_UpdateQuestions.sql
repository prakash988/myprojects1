/*
  Updates texts of questions

  (c) 2015 Baader Computer, Jiri Pergl
*/

update dkb_question set question_text = 'SEAT Leon: ' || question_text
where question_id between 1001 and 1018;

update dkb_question set question_text = 'SEAT Leon ST: ' || question_text
where question_id between 1019 and 1046;

update dkb_question set question_text = 'SEAT Leon SC: ' || question_text
where question_id between 1047 and 1066;

update dkb_question set question_text = 'SEAT Toledo: ' || question_text
where question_id between 1067 and 1085;

update dkb_question set question_text = 'SEAT Mii: ' || question_text
where question_id between 1086 and 1110;

update dkb_question set question_text = 'SEAT Ibiza: ' || question_text
where question_id between 1111 and 1131;

update dkb_question set question_text = 'SEAT Fleets: ' || question_text
where question_id between 1132 and 1151;

update dkb_question set question_text = 'SEAT Attitude: ' || question_text
where question_id between 1152 and 1170;

update dkb_question set question_text = 'SEAT CSS: ' || question_text
where question_id between 1171 and 1186;

update dkb_question set question_text = 'SEAT Test Drive: ' || question_text
where question_id between 1187 and 1200;

commit;