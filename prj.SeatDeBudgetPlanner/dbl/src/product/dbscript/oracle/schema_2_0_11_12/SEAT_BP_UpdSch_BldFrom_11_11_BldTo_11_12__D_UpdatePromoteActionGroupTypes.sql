select * from lpa_pa_type_group where pa_type_group_name='VKF-Prämien Aktion ohne Detailplanung';
select * from lpa_pa_type_group where pa_type_group_name='VKF-Prämien ohne Detailplanung, ohne monetäre Förderung';


update lpa_pa_type_group set pa_type_group_name='VKF/Prämien Aktion ohne Detailplanung' where pa_type_group_name='VKF-Prämien Aktion ohne Detailplanung';
update lpa_pa_type_group set pa_type_group_name='VKF/Prämien ohne Detailplanung, ohne monetäre Förderung' where pa_type_group_name='VKF-Prämien ohne Detailplanung, ohne monetäre Förderung';
commit;