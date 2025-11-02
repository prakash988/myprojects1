/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSY_USER ADD STATE_CHANGED_AT Date
/

update DSY_USER
set STATE_CHANGED_AT = case STATE when 'A' then coalesce(CREATE_DATE, CHANGE_DATE) else CHANGE_DATE end;

commit;


ALTER TABLE DSY_USER MODIFY STATE_CHANGED_AT Date NOT NULL
/



