select u1.last_name as "Vorname", u1.first_name as "Nachname",
 case s1.salesman_status
   when 'N' then 'Neutral'
   when 'S' then 'Silber'
   when 'G' then 'Gold'
   when 'P' then 'Platin'
   else s1.salesman_status
  end
  as "Status",
  d1.dealer_number as "Hdl.-Nr.", d1.dealer_name as "Hdl.-Name.", d1.zip as "PLZ", d1.city as "Stadt", d1.street as "Straße", r1.region_name as "Region", di1.district_name as "Gebiet",
  u1.portal_user_id as "SSO-ID", u1.sc_email as "Email", 
   case 
      when d1.is_a_dealer = 1 then 'Ja'
      else 'Nein'
    end
  as "A-Händler",
    case s1.salesman_type
      when 'R' then 'Verkäufer Einzelkunden'
      when 'W' then 'Verkäufer Großkunden'
      else s1.salesman_type
    end
  as "Verkäufer Typ",
  vdst1.annual_sales_target as "AK´s Vorjahr",
  salesman_group.salesman_group_name as "Verkäufer Gruppe",
  s1.seat_number as "SEAT Verkäufer Nummer", s1.seat_bank_number as "SEAT Bank", s1.create_date as "Registrierungsdatum",
  user_agreement.agreement_date as "TOC Datum",
  user_login_history.login_date as "Letzter Login", sr5.all_registed_cars as "Verkäufe 2014",
  sr2.registred_mii as "registered Mii 2014", sr3.valid_registed_mii as "valid Mii´s 2014", sr4.invalid_registed_mii as "invalid Mii´s"
from dsy_user u1
  
  inner join dsy_salesman s1
  on u1.user_id = s1.salesman_id
  
  -- salesman group
  left outer join (
        select * from dsc_salesman_group sg1
  
        inner join dsc_salesman_group_def sgd1
        on sgd1.salesman_group_def_id = sg1.salesman_group_def_id and sgd1.sale_evaluation_group_id in(23001, 23002)
        ) salesman_group
        
  on salesman_group.salesman_id = s1.salesman_id
  
  left outer join (
        select * from dsc_salesman_agreement sa1
        where sa1.agreement_id = 12
       ) user_agreement
  on s1.salesman_id = user_agreement.salesman_id
  
  inner join dsy_dealer d1
  on d1.dealer_id = s1.dealer_id
  
  -- annual sales target
  left outer join v_esr_gs_dealer_sales_target vdst1
  on vdst1.dealer_id = d1.external_dealer_id and vdst1.year = 2014
  
  -- region and district
  left outer join dsy_district di1
  on di1.district_id = d1.district_id
  
  left outer join dsy_region r1
  on r1.region_id = di1.region_id
  
  -- login history
  left outer join (select * 
                  from dsy_user_login_history ulh1
                  where ulh1.login_date = (select max(ulh2.login_date)   
                                   from dsy_user_login_history ulh2
                                   where ulh1.user_id = ulh2.user_id)
                                   
                  )
  user_login_history
  on u1.user_id = user_login_history.user_id
  
   
  --registred mii
  left outer join (
    select sr1.salesman_id, count(*) as registred_mii 
    from dsc_sale_registration sr1
      where sr1.car_model_code like 'KF1%'
      and sr1.registration_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    group by sr1.salesman_id 
  ) sr2
  on s1.salesman_id = sr2.salesman_id
  
 /*left outer join (
    select *
    from dsy_salesman_status_history ssh1
    where ssh1.status_change_date = (select max(ssh2.status_change_date)   
                                   from dsy_salesman_status_history ssh2
                                   where ssh2.salesman_id in(ssh1.salesman_id) 
                                   and ssh2.status_change_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
                                   )
    ) previous_salesman_status
  on previous_salesman_status.salesman_id = s1.salesman_id*/

   --registred and valid mii
   left outer join (
    select sr1.salesman_id, count(*) as valid_registed_mii 
    from dsc_sale_registration sr1
      where sr1.car_model_code like 'KF1%'
      and sr1.registration_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
      and exists(
        select 1
        from dsc_sale_evaluation dse1
        where dse1.sale_registration_id = sr1.sale_registration_id and dse1.points > 0
      )
    group by sr1.salesman_id 
  ) sr3
  on s1.salesman_id = sr3.salesman_id
  
   --registred but invalid mii
   left outer join (
    select sr1.salesman_id, count(*) as invalid_registed_mii 
    from dsc_sale_registration sr1
    where sr1.car_model_code like 'KF1%'
      and sr1.registration_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
      and (not exists(
        select 1
        from dsc_sale_evaluation dse1
        where dse1.sale_registration_id = sr1.sale_registration_id) or ( exists(select 1 from dsc_sale_evaluation dse2
        where dse2.sale_registration_id = sr1.sale_registration_id and dse2.points < 1)))
    group by sr1.salesman_id 
  ) sr4
  on s1.salesman_id = sr4.salesman_id
  
  --all sale registrations for salesmen, who sold some mii
   left outer join (
    select sr1.salesman_id, count(*) as all_registed_cars 
    from dsc_sale_registration sr1
    where sr1.registration_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    and sr1.selling_date between to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    group by sr1.salesman_id 
  ) sr5
  on s1.salesman_id = sr5.salesman_id
  
  order by u1.last_name
