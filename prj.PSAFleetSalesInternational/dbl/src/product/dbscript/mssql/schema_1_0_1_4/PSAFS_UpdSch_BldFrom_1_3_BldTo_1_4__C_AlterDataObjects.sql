/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer_person DROP CONSTRAINT ak_dsy_dealer_person_1
go


ALTER TABLE dsy_dealer_person DROP COLUMN person_ident
go

CREATE FUNCTION resolveTaskTrafficLight (@aTaskState char(1), 
@aDeadline datetime2(3))
RETURNS char(1)
begin
  declare
    @locCurrentTimestamp datetime2(3),
    @locDeadline datetime2(3),
    @locDayCount int,
    @locDayOfWeek int;

  if ((@aTaskState = 'D') or (@aTaskState = 'C')) begin
    return 'N';
  end;

  SET @locCurrentTimestamp = current_timestamp;
  SET @locCurrentTimestamp = dateadd(dd, datediff(dd,0, @locCurrentTimestamp), 0);
  
  SET @locDeadline = dateadd(dd, datediff(dd,0, @aDeadline), 0);

  if (@locDeadline < @locCurrentTimestamp) begin
    return 'R';
  end;

  SET @locDayCount = 0;
  while ((@locCurrentTimestamp < @locDeadline) and (@locDayCount <= 3)) begin
    SET @locDayOfWeek = datepart(weekday, @locCurrentTimestamp);
    SET @locDayOfWeek = @locDayOfWeek + (@@datefirst - 1);
    if (@locDayOfWeek > 7) begin
      SET @locDayOfWeek = @locDayOfWeek - 7; 
    end;
    
    if (@locDayOfWeek < 6) begin
      SET @locDayCount = @locDayCount + 1;
    end;

    SET @locCurrentTimestamp = DATEADD(DD, 1, @locCurrentTimestamp);
  end;

  if (@locDayCount <= 2) begin
    return 'Y';
  end;

  return 'G';
end;
go


CREATE VIEW v_contact_for_grid
 AS
  select
  c.contact_id as contact_id,   
  d.dealer_id as dealer_id,                                                       
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cu.customer_id as customer_id,                                                       
  cu.customer_name as customer_name,
  coalesce(dsa.sales_area_name, cusa.sales_area_name) as sales_area_name,  
  coalesce(d.mandant_id, cud.mandant_id) as mandant_id, 
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,    
  dbo.resolveDisplayName(u.first_name, u.last_name) as contact_by_user_name,
  c.contact_at as contact_at
--  resolveContactParticipants(c.contact_id) as contact_participants 
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join lsy_sales_area dsa on (dsa.sales_area_id = d.sales_area_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join dsy_dealer cud on (cud.dealer_id = c.dealer_id)
     left outer join lsy_sales_area cusa on (cusa.sales_area_id = coalesce(cu.preferred_sales_area_id, cud.sales_area_id))
     join dsy_user u on (u.user_id = c.contact_by)
go


CREATE VIEW v_task_for_grid
 AS
  select 
  t.task_id as task_id,
  t.mandant_id as mandant_id,
  t.dealer_id as dealer_id,
  dbo.resolveTaskTrafficLight(th.state, th.deadline) as traffic_light,
  ru.user_id as responsible_user_id,
  dbo.resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  tc.task_category_name as task_category_name,  
  t.description as description,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  t.task_created_at as task_created_at,
  dbo.resolveDisplayName(tcu.first_name, tcu.last_name) as task_created_by_user_name,
  th.deadline as deadline,
  th.state as state,
  th.state_changed_at as state_changed_at,
  dbo.resolveDisplayName(scu.first_name, scu.last_name) as state_changed_by_user_name,
  th.comment as comment
  
from dta_task t
     join dta_task_history th on (th.task_history_id = t.last_task_history_id)
     left outer join dsy_user ru on (ru.user_id = th.responsible_user_id)
     join dsy_user tcu on (tcu.user_id = t.task_created_by)
     join dsy_user scu on (scu.user_id = th.state_changed_by)
     join lta_task_category tc on (t.task_category_id = tc.task_category_id)
     left outer join dsy_dealer d on (t.dealer_id = d.dealer_id)
     
     
     
go