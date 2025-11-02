update tpa_vkf_incentive_action set promote_action_id=7 where vkf_incentive_action_id in (400001440,400001429);
update tpa_vkf_car vc set car_model_code='6J5' where customer_category_code in ('GKSEAT','GKKONZ','DEMOCAR','PRIVAT','GKTAXI','GK9000') and vc.car_model_code='KF1' and
exists (select * from tpa_vkf_application vkfa where vc.commission_number=vkfa.commission_number and vc.commission_year=vkfa.commission_year and vkfa.vkf_incentive_action_id in (400001440,400001429));

update tpa_vkf_car vc set car_model_code='1P1' where customer_category_code in ('GKSEAT','GKKONZ','DEMOCAR','PRIVAT','GKTAXI','GK9000') and vc.car_model_code='5F8' and
exists (select * from tpa_vkf_application vkfa where vc.commission_number=vkfa.commission_number and vc.commission_year=vkfa.commission_year and vkfa.vkf_incentive_action_id in (400001440,400001429));

commit;