
CREATE VIEW V_EXT_IMP_HAENDLER_VERTRAG
AS /*select_statement*/
select 
  [SAP Nr.] as /*F*/SAP_NUMMER/*/F*/,
  [VID] as /*F*/VERTRAG_ART_ID/*/F*/,
  [Vertragsart] as /*F*/VERTRAG_ART_BEZEICHNUNG/*/F*/,
  case [Aktiv] when 'J' then 1 when 'N' then 0 else null end as /*F*/IST_AKTIV/*/F*/,
  [Beginn] as /*F*/DATUM_BEGINN/*/F*/,
  [Ende] as /*F*/DATUM_ENDE/*/F*/,
  [Bemerkung] as /*F*/BEMERKUNG/*/F*/,
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/
from imp.VERTRAEGE
go