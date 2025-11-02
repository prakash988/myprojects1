begin transaction;

update dsy_dealer set is_car_bonus_application_supported=1 where dealer_number in ('3085','0952','0999','2902') 

rollback; 

