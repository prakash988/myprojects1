/*
  Updates texts of questions

  (c) 2015 Baader Computer, Jiri Pergl
*/

update dkb_answer set is_correct = 1, answer_text= 'Die Bewertung des Fahrzeugzustands ist nicht erforderlich.'
where answer_text = 'Die Bewertung des Fahrzeugzustands ist nicht erforderlich. ';

commit;