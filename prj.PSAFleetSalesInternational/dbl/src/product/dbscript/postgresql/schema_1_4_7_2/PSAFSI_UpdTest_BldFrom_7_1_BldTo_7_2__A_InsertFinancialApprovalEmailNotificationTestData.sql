/*
  Inserts financial approval email notification data

  (c) 2022 Baader Computer, Hynek Noll

*/

begin transaction;

INSERT INTO dfa_financial_approval_email_notification(financial_approval_email_notification_id,
                                                             financial_approval_authorization_group_id,
                                                             market_id,
                                                             mandant_id,
                                                             financial_approval_customer_category_id,
                                                             financial_approval_car_segment_id,
                                                             is_buyback,
                                                             is_f2m,
                                                             email)
VALUES (1, 1, 1, 1, 1, 10, true, true, 'tester@bcpraha.com');

INSERT INTO dfa_financial_approval_email_notification(financial_approval_email_notification_id,
                                                             financial_approval_authorization_group_id,
                                                             market_id,
                                                             mandant_id,
                                                             financial_approval_customer_category_id,
                                                             financial_approval_car_segment_id,
                                                             is_buyback,
                                                             is_f2m,
                                                             email)
VALUES (2, 7, 2, 3, 3, 12, false, false, 'tester2@bcpraha.com');

INSERT INTO dfa_financial_approval_email_notification(financial_approval_email_notification_id,
                                                             financial_approval_authorization_group_id,
                                                             market_id,
                                                             mandant_id,
                                                             financial_approval_customer_category_id,
                                                             financial_approval_car_segment_id,
                                                             is_buyback,
                                                             is_f2m,
                                                             email)
VALUES (3, 27, 2, 3, 2, 24, false, null, 'john.wick@bcpraha.com');

INSERT INTO dfa_financial_approval_email_notification(financial_approval_email_notification_id,
                                                             financial_approval_authorization_group_id,
                                                             market_id,
                                                             mandant_id,
                                                             financial_approval_customer_category_id,
                                                             financial_approval_car_segment_id,
                                                             is_buyback,
                                                             is_f2m,
                                                             email)
VALUES (4, 21, 10, 3, 3, 21, true, false, 'cpt-jack-sparrow94@bcpraha.com');

INSERT INTO dfa_financial_approval_email_notification(financial_approval_email_notification_id,
                                                             financial_approval_authorization_group_id,
                                                             market_id,
                                                             mandant_id,
                                                             financial_approval_customer_category_id,
                                                             financial_approval_car_segment_id,
                                                             is_buyback,
                                                             is_f2m,
                                                             email)
VALUES (5, 21, null, null, null, null, null, null, 'test123@bcpraha.com');

commit;
