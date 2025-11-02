/*
  Remove tree state for all users

  (c) 2012 Baader Computer, Eric Massague
*/

delete from DSY_USER_PROPERTY_VALUE;
delete from DSY_PROPERTY_VALUE;

commit;