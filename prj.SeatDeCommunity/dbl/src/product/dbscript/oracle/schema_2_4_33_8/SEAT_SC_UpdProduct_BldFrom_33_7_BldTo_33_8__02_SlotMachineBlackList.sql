/*
  This script inserts salesman to black list

  (c) 2017 Baader Computer, Simon Kohout
*/

/* WINNERS */  

/* Richard Rönsch */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5001,
  5,
  1024280,
  'L',
  null,
  null
);  

/* Tobias Wiesweg */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5002,
  5,
  1038509,
  'L',
  null,
  null
);  

  
/* Rosalie van Kolck */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5003,
  5,
  1001280,
  'L',
  null,
  null
);  

  
/* Johannes Klemme */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5004,
  5,
  1001360,
  'L',
  null,
  null
); 

/* Nico Reese */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5005,
  5,
  1036808,
  'L',
  null,
  null
);

/* Philip Guzman */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5006,
  5,
  1036395,
  'L',
  null,
  null
); 

/* Katharina Bellendorf */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5007,
  5,
  1035764,
  'L',
  null,
  null
); 

/* Andreas Hengl */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5008,
  5,
  1035657,
  'L',
  null,
  null
); 

/* Thomas Klaus */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5009,
  5,
  1036416,
  'L',
  null,
  null
); 

/* Michael Nowak */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5010,
  5,
  1025400,
  'L',
  null,
  null
); 

/* Luigi Patane */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5011,
  5,
  1018200,
  'L',
  null,
  null
); 

/* Fouad Sbai */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5012,
  5,
  1039391,
  'L',
  null,
  null
);

/* Michael Adam */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5013,
  5,
  1000740,
  'L',
  null,
  null
);

/* Michael Hesche */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5014,
  5,
  1007180,
  'L',
  null,
  null
);

/* Steffen Rentergent */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type,
  lottery_period_id,
  lottery_prize_category_id)
values(
  5015,
  5,
  1000021,
  'L',
  null,
  null
);

/* OTHERS */

INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type)
SELECT 
  5016 AS lottery_restriction_id,
  5 AS LOTTERY_ID,
  dsy_user.user_id as salesman_id,
  'L' AS restriction_type
  FROM dsy_user where dsy_user.portal_user_id=100949;
  
INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type)
SELECT 
  5017 AS lottery_restriction_id,
  5 AS LOTTERY_ID,
  dsy_user.user_id as salesman_id,
  'L' AS restriction_type
  FROM dsy_user where dsy_user.portal_user_id=107639;
  
INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type)
SELECT 
  5018 AS lottery_restriction_id,
  5 AS LOTTERY_ID,
  dsy_user.user_id as salesman_id,
  'L' AS restriction_type
  FROM dsy_user where dsy_user.portal_user_id=119590;
  
INSERT INTO DSC_LOTTERY_RESTRICTION(
  lottery_restriction_id,
  lottery_id,
  salesman_id,
  restriction_type)
SELECT 
  5019 AS lottery_restriction_id,
  5 AS LOTTERY_ID,
  dsy_user.user_id as salesman_id,
  'L' AS restriction_type
  FROM dsy_user where dsy_user.portal_user_id=2011;  
     
commit;
