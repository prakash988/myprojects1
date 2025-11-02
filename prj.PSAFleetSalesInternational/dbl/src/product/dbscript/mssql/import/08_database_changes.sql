/*
  Additional database changes

  (c) 2014 Baader Computer, Roman Kunovsky
*/

begin transaction
go

/* 1. Delete the citroen customers with RA/LA-Nr: '7012', '7103', '7703', '7104' */

/* 2. Reconnect the following customers to new dealers */

update dcu_customer
set dealer_id = (select d.dealer_id from dsy_dealer d where d.mandant_id = 1 and d.dealer_number = '199800'),
    customer_dealer_access_type = 'N',
    responsible_dealer_person_id = null,
    customer_care_type = 'K',
    customer_classification_id = case when customer_classification_id is null then 1 else customer_classification_id end
where exists (select 1 from dsy_dealer d where d.mandant_id = 1 and d.dealer_id = dcu_customer.dealer_id) and 
      business_customer_number in ('46908', '46894', '46885', '46994', '46992', '44280', '102146', '45457', 
                                   '24002', '46839', '46861', '46862', '46921', '46923')
go

update dcu_customer
set dealer_id = (select d.dealer_id from dsy_dealer d where d.mandant_id = 1 and d.dealer_number = '486301'),
    responsible_dealer_person_id = null
where exists (select 1 from dsy_dealer d where d.mandant_id = 1 and d.dealer_id = dcu_customer.dealer_id) and 
      business_customer_number in ('45474', '45554', '45558', '45545', '45327', '45339', '44846', '11848', '102527',
                                   '21441', '45845', '45712', '45826', '45882', '45976', '45919', '45998', '45993', 
                                   '45789', '46047', '46024', '46026', '45689', '45630', '46298', '46242', '46217',
                                   '46356', '46358', '46343', '46310', '46160', '46083', '46093', '46102', '44842',
                                   '44992', '45794', '45537')
go


rollback
go
