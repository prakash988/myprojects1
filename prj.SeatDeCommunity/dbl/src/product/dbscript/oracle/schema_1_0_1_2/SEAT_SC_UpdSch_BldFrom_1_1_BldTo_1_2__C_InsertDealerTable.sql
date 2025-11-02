/*
This script inserts DSC_DEALER_TABLE

(c) 2009 Baader Computer, Roman Kunovsky
*/

declare
  locDealerId int;

 cursor cur_USER is
    select u.DEALER_NUMBER
    from DSC_USER u 
    group by u.DEALER_NUMBER;

begin
  for r in cur_USER loop
  
  
    select S_DSC_DEALER.nextval
    into locDealerId
    from dual;
  
    insert into DSC_DEALER
    (ID_DEALER, DEALER_NUMBER, CREATE_DATE, CREATE_USER_LOGIN, CHANGE_DATE, CHANGE_USER_LOGIN)
    values
    (locDealerId, r.DEALER_NUMBER, current_timestamp, 'system', current_timestamp, 'system');
  end loop;  

  commit;
end;
/
