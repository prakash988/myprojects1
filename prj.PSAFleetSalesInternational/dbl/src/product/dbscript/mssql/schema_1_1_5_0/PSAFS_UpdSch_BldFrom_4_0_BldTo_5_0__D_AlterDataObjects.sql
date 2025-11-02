/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_performance_for_grid
go

CREATE VIEW v_customer_performance_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  case when d.is_mandant_dealer = 1 then 0 else 1 end as is_local_dealer,
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name,
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until,
  coalesce(pyfrcba.application_count, 0) as previous_year_first_registration_date_based_applications,
  coalesce(pysccba.application_count, 0) as previous_year_sales_contract_date_based_applications,
  qcst.sales_target as current_quarter_sales_target,
  coalesce(qfrcba.application_count, 0) as current_quarter_first_registration_date_based_applications,
  coalesce(qsccba.application_count, 0) as current_quarter_sales_contract_date_based_applications,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qfrcba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_first_registration_date_based_percentage,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qsccba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_sales_contract_date_based_percentage,
  ycst.sales_target as current_year_sales_target,
  coalesce(yfrcba.application_count, 0) as current_year_first_registration_date_based_applications,
  coalesce(ysccba.application_count, 0) as current_year_sales_contract_date_based_applications,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(yfrcba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_first_registration_date_based_percentage,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(ysccba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_sales_contract_date_based_percentage,
  nycst.sales_target as next_year_sales_target
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = year(getdate()) and cst.month in (select * from dbo.resolveQuarterMonths(getdate()))
       group by cst.customer_id
     ) qcst on (c.customer_id = qcst.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = 0 and coalesce(ec.sales_contract_date, cba.sales_contract_date) between DATEADD(qq, DATEDIFF(qq, 0, GETDATE()), 0) and DATEADD (ms, -2, DATEADD(qq, DATEDIFF(qq, 0, GETDATE()) +1, 0))
       group by cba.customer_id
     ) qsccba on (c.customer_id = qsccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = 0 and ec.registration_date between DATEADD(qq, DATEDIFF(qq, 0, GETDATE()), 0) and DATEADD (ms, -2, DATEADD(qq, DATEDIFF(qq, 0, GETDATE()) +1, 0))
       group by cba.customer_id
     ) qfrcba on (c.customer_id = qfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = year(getdate())
       group by cst.customer_id
     ) ycst on (c.customer_id = ycst.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
              left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = 0 and coalesce(ec.sales_contract_date, cba.sales_contract_date) between DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), 0) and DATEADD (ms, -2, DATEADD(yy, DATEDIFF(yy, 0, GETDATE()) +1, 0))
       group by cba.customer_id
     ) ysccba on (c.customer_id = ysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = 0 and ec.registration_date between DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), 0) and DATEADD (ms, -2, DATEADD(yy, DATEDIFF(yy, 0, GETDATE()) +1, 0))
       group by cba.customer_id
     ) yfrcba on (c.customer_id = yfrcba.customer_id)

      left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = 0 and coalesce(ec.sales_contract_date, cba.sales_contract_date) between DATEADD(yy, DATEDIFF(yy, 0, GETDATE()) - 1, 0) and DATEADD (ms, -2, DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), 0))
       group by cba.customer_id
     ) pysccba on (c.customer_id = pysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = 0 and ec.registration_date between DATEADD(yy, DATEDIFF(yy, 0, GETDATE()) - 1, 0) and DATEADD (ms, -2, DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), 0))
       group by cba.customer_id
     ) pyfrcba on (c.customer_id = pyfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = year(getdate()) + 1
       group by cst.customer_id
     ) nycst on (c.customer_id = nycst.customer_id)

go



DROP VIEW v_car_bonus_application_for_grid
go

CREATE VIEW v_car_bonus_application_for_grid
 AS
  select
  cba.car_bonus_application_id as car_bonus_application_id,
  d.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  dbo.resolveCarBonusApplicationState(cba.car_bonus_application_id) as application_state,
  cba.create_date as application_created_at,   
  dbo.resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,   
  ct.contract_type_name as contract_type_name, 
  cba.sales_contract_date as sales_contract_date,
  coalesce(ec.sales_contract_date, cba.sales_contract_date) as current_sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  ec.vin as external_vin,
  ec.car_licence_plate as external_licence_plate,
  ec.sales_contract_date as external_sales_contract_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.registration_date as external_registration_date,
  dbo.resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.car_line_name as external_car_line_name,       
  (ec.car_line_code + ec.car_body_code + ec.car_design_code + ec.car_engine_type + ec.car_gear_type + ec.car_country_code + ec.car_customer_segment + ec.car_model_year + ec.car_model_version) as external_car_version,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  (select sum(cbap2.amount) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) as amount,   
  cbap.payment_number as payment_number, 
  cbap.payment_date as payment_date, 
  case when ((select count(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) > 1) then 1 else 0 end as is_more_payments   
   
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
     left outer join dca_car_bonus_application_payment cbap on (cbap.car_bonus_application_id = cba.car_bonus_application_id)
where (cbap.car_bonus_application_payment_id is null) or 
      (cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id))))


go

