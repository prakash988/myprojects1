
CREATE VIEW V_EXT_IMP_HAENDLER
 AS
  select 
  [Haupthändler Legal] as /*F*/HAENDLER_NUMMER_ALS_HAUPT_LEGAL/*/F*/,
  [Haupthändler Statistik] as /*F*/HAENDLER_NUMMER_ALS_HAUPT_STATISTIK/*/F*/,
  [Distrikt] as /*F*/DISTRIKT_CODE/*/F*/,
  [HändlerartCode] as /*F*/HAENDLER_ART_CODE/*/F*/,  
  [Händlerart] as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/, 
  [Händler] as /*F*/NUMMER/*/F*/, 
  [SAP Nr.] as /*F*/SAP_NUMMER/*/F*/,   
  [Name1] as /*F*/NAME_1/*/F*/,
  [Name2] as /*F*/NAME_2/*/F*/,
  [Name3] as /*F*/NAME_3/*/F*/,
  convert(datetime, [Sales Eröffnung zum], 104) as /*F*/SALES_EROEFFNUNG_DATUM/*/F*/,
  convert(datetime, [Sales Kündigung zum], 104) as /*F*/SALES_KUENDIGUNG_DATUM/*/F*/, 
  [Ort] as /*F*/ORT/*/F*/, 
  case [Aktiv] when 'J' then 1 /*when 'N' then 0 else null*/ else 0 end as /*F*/IST_AKTIV/*/F*/ 
from [imp].[HÄNDLERSTAMM] e
 
go