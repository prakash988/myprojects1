/*
  Updates the definition of the slot machine

  (c) 2017 Baader Computer, Simon Kohout
*/

UPDATE DSC_SLOT_MACHINE_INFO set top_line='GEWINNZEITRAUM: 27.10. – 24.11.2017' where SLOT_MACHINE_INFO_ID=401;
UPDATE dsc_lottery_period set valid_since=to_date('2017-10-27 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where lottery_period_id=401;


commit;

  