/*
  Updates the dealer data 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dsy_dealer
set frr_brs_number = rrdi_number
where frr_brs_number is null;


commit;

