/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dco_contact
  DROP CONSTRAINT check_dco_contact_2
go

ALTER TABLE dco_contact
  ADD CONSTRAINT check_dco_contact_2 CHECK ((dealer_id is not null and customer_buy_phase_state is null) or
                                              (customer_id is not null and customer_buy_phase_state is not null))

go


CREATE FUNCTION resolveContactParticipants (@aContactId bigint)
RETURNS NVarChar(max)
BEGIN
  DECLARE @contactParticipants NVarChar(max);     
  DECLARE @participantName NVarChar(100);     
  
  DECLARE participantsCursor CURSOR FOR 
    select 
      case 
        when dp.dealer_person_id is not null then dbo.resolveDisplayName(dp.first_name, dp.last_name)
        when cp.customer_person_id is not null then dbo.resolveDisplayName(cp.first_name, cp.last_name)
        else null
      end as participant_name  
    from dco_contact_participant cop
         left outer join dsy_dealer_person dp on (dp.dealer_person_id = cop.dealer_person_id)
         left outer join dcu_customer_person cp on (cp.customer_person_id = cop.customer_person_id)
    where cop.contact_id = @aContactId;
         
  
  SET @contactParticipants = ''

  OPEN participantsCursor;
  FETCH NEXT FROM participantsCursor INTO @participantName;

  WHILE @@FETCH_STATUS = 0
  BEGIN
    if (@contactParticipants <> '') begin
      SET @contactParticipants = @contactParticipants + ', ';
    end
    SET @contactParticipants = @contactParticipants + @participantName; 

    FETCH NEXT FROM participantsCursor INTO @participantName;
  END

  CLOSE participantsCursor;
  DEALLOCATE participantsCursor; 

  return @contactParticipants;
END
go


DROP VIEW v_contact_for_grid
go

CREATE VIEW v_contact_for_grid
 AS
  select
  c.contact_id as contact_id,   
  coalesce(d.mandant_id, cud.mandant_id) as mandant_id, 
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  coalesce(d.dealer_name, cu.customer_name) as contact_target_name,  
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,    
  dbo.resolveDisplayName(u.first_name, u.last_name) as contact_by_user_name,
  c.contact_at as contact_at,
  dbo.resolveContactParticipants(c.contact_id) as contact_participants,
  c.customer_buy_phase_state as customer_buy_phase_state, 
  c.is_confidential as is_confidential
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join dsy_dealer cud on (cud.dealer_id = cu.dealer_id)
     join dsy_user u on (u.user_id = c.contact_by)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
go


