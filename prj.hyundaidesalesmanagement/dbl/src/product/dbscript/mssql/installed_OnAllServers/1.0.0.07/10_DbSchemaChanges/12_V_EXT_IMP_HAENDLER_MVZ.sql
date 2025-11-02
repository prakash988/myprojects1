CREATE VIEW V_EXT_IMP_HAENDLER_MVZ
 AS
  select 
  [Händler] as /*F*/HAENDLER_NUMMER/*/F*/, 
  [Jahr] as /*F*/JAHR/*/F*/,   
  [Monat] as /*F*/MONAT/*/F*/,
  [MVZ] as /*F*/MVZ/*/F*/ 
from [imp].[JVZ_MONTHLY] e
