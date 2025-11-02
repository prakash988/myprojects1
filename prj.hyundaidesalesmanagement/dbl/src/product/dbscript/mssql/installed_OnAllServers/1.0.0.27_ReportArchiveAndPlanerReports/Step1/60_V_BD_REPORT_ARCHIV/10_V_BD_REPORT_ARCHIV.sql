
alter VIEW V_BD_REPORT_ARCHIV
 AS
  SELECT
    ra./*F*/ID_REPORT_ARCHIV/*/F*/, 
    -- rt./*F*/ID_RECHT/*/F*/,
    rt.BEZEICHNUNG /*F*/REPORT_TYP_BEZEICHNUNG/*/F*/,
    ra./*F*/DATENSTAND_DATUM/*/F*/,
    ra.CREATE_DATE /*F*/AUSGEFUEHRT_AM/*/F*/,
    bu.VORNAME + ' ' + bu.NACHNAME AS /*F*/AUSGEFUEHRT_DURCH/*/F*/,
    r.BEZEICHNUNG /*F*/ROLLE_BEZEICHNUNG/*/F*/,
    ra./*F*/PARAMETER/*/F*/,
    ra./*F*/PARAMETER_BESCHREIBUNG/*/F*/
    --ra.DAUER,
    --ra.BEMERKUNG
FROM REPORT_ARCHIV ra
    join REPORT_TYP rt ON ra.ID_REPORT_TYP = rt.ID_REPORT_TYP  
    left outer join BENUTZER bu ON ra.CREATE_USER = bu.ID_BENUTZER
    left outer join ROLLE r ON r.ID_ROLLE = ra.ID_ROLLE 
go

go