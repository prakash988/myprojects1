/*
  FCE mandants

  (c) 2022 Baader Computer, Simon Kohout

*/

begin
transaction;

update lsy_mandant
set mandant_code='FP',
    mandant_name='Fiat Professional'
where mandant_id = 130;

/* External codes */

/* Fiat Professional */
update lsy_market_mandant
set external_mandant_code='FO'
where mandant_id = 130;
/* Abarth */
update lsy_market_mandant
set external_mandant_code='AH'
where mandant_id = 70;
/* Alfa Rome */
update lsy_market_mandant
set external_mandant_code='AR'
where mandant_id = 100;
/* Chrysler */
update lsy_market_mandant
set external_mandant_code='CY'
where mandant_id = 90;
/* Dodge */
update lsy_market_mandant
set external_mandant_code='DG'
where mandant_id = 110;
/* Fiat */
update lsy_market_mandant
set external_mandant_code='FT'
where mandant_id = 60;
/* JEEP */
update lsy_market_mandant
set external_mandant_code='JE'
where mandant_id = 80;
/* Lancia */
update lsy_market_mandant
set external_mandant_code='LA'
where mandant_id = 120;

commit;
