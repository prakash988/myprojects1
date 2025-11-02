select c.customer_id as ID_KUNDE, 
       'FleetSales' as Quelle, 
       case c.customer_type
         when 'C' then 'Kunde'
         when 'P' then 'Interessent'
         when 'F' then 'Ex-Kunde'
         when 'E' then 'Ex-Interessent'
       end as KT_NAME,
       c.customer_name as FIRMNAME, 
       cp.last_name as NAME, 
       cp.first_name as VORNAME, 
       c.street as STRASSE, 
       c.street_number as STRASSE_NR, 
       c.zip as PLZ, 
       c.city as ORT, 
       d.dealer_number as HDL_NR, 
       null as URN, 
       c.phone as TELEFON, 
       cp.business_phone as TELEFON2, 
       cp.private_phone as TELEFON3, 
       null as INTERESSE
from dcu_customer c
     join dsy_dealer d on d.dealer_id = c.dealer_id 
     left outer join dcu_customer_person cp on (cp.customer_id = c.customer_id and cp.is_main = 1)
where d.mandant_id = 1     
