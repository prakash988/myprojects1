/*
  Copy user approvals

  (c) 2020 Baader Computer, Simon Kohout
*/

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  AGREEMENT_ID, 
  USER_ID, 
  AGREEMENT_DATE)
SELECT 
  S_DSC_USER_AGREEMENT.nextval,
  20,
  USER_ID,
  AGREEMENT_DATE
FROM DSC_USER_AGREEMENT 
WHERE agreement_id = 19;

commit;