/**
 * Updates promote action type names
 
 * (c) 2020 Baader Computer, Simon Kohout
 */
 
update LPA_PA_TYPE_GROUP set pa_type_group_name='Abrechnung VKF/Prämien' where pa_type_group_name='Förderung VKF/Prämien';
update LPA_PA_TYPE_GROUP set pa_type_group_name='Abrechnung FS AG' where pa_type_group_name='Förderung FS AG';
update LPA_PA_TYPE_GROUP set pa_type_group_name='Abrechnung NADIN' where pa_type_group_name='Förderung NADIN';
commit;


