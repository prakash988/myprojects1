/*
  This script update competition "CLUB 2017"

  (c) 2016 Baader Computer, Simon Kohout
*/

UPDATE DSC_COMPETITION SET 
  COMPETITION_NAME='TOP VERKÄUFER 2017',
  COMPETITION_SHORT_NAME='2017'
WHERE COMPETITION_ID=48;

commit;
