-- exec up_INFO_MODELL_SET_LW_DEFINITION 2021
-- exec up_INFO_MODELL_SET_VFW_DEFINITION 2021


-- rollback
begin tran 

update MODELL_IN_MODELL_SET
set DATUM_GUELTIG_BIS = '2021-02-28'
where MODELL_NAME = 'KONA PRE-FL Elektro (100kW)'
  and ID_MODELL_GRUPPE_IN_MODELL_SET = (select ID_MODELL_GRUPPE_IN_MODELL_SET
                                        from MODELL_GRUPPE_IN_MODELL_SET g
										     join MODELL_SET s on (g.ID_MODELL_SET = s.ID_MODELL_SET)
											 join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = s.ID_MODELL_SET_GRUPPE)
										where MODELL_GRUPPE_NAME = 'KONA'
										     and s.NAME = 'KONA EV'
										     and msg.NUTZUNG_TYP = 'LW'
											 and msg.JAHR = 2021
										)

update MODELL_IN_MODELL_SET
set DATUM_GUELTIG_BIS = '2021-02-28'
where MODELL_NAME = 'KONA PRE-FL Elektro (150kW)'
  and ID_MODELL_GRUPPE_IN_MODELL_SET = (select ID_MODELL_GRUPPE_IN_MODELL_SET
                                        from MODELL_GRUPPE_IN_MODELL_SET g
										     join MODELL_SET s on (g.ID_MODELL_SET = s.ID_MODELL_SET)
											 join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = s.ID_MODELL_SET_GRUPPE)
										where MODELL_GRUPPE_NAME = 'KONA'
										     and s.NAME = 'KONA EV'
										     and msg.NUTZUNG_TYP = 'LW'
											 and msg.JAHR = 2021
										)


-- commit							  


