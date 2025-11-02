
select ea.*
from v_esr_vkf_incentive_action ea
     join dpa_promote_action pa on (pa.promote_action_id = ea.promote_action_id)
where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781');     


select ea.*, pa.promote_action_code
from v_esr_vkf_bank_action_group ea
     join dpa_promote_action pa on (pa.promote_action_id = ea.promote_action_id)
where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781');     


delete from dpa_pa_budget_actual_item
where promote_action_section_id in (select pas.promote_action_section_id 
                                    from dpa_promote_action_section pas
                                         join dpa_promote_action_version pav on (pav.promote_action_version_id = pas.promote_action_version_id) 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_budget_plan_item
where promote_action_section_id in (select pas.promote_action_section_id 
                                    from dpa_promote_action_section pas
                                         join dpa_promote_action_version pav on (pav.promote_action_version_id = pas.promote_action_version_id) 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_section_document
where promote_action_section_id in (select pas.promote_action_section_id 
                                    from dpa_promote_action_section pas
                                         join dpa_promote_action_version pav on (pav.promote_action_version_id = pas.promote_action_version_id) 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_section_approval
where promote_action_section_id in (select pas.promote_action_section_id 
                                    from dpa_promote_action_section pas
                                         join dpa_promote_action_version pav on (pav.promote_action_version_id = pas.promote_action_version_id) 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_promote_action_section
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_toc_text_block
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_customer_category
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_car_model
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_promote_action_document
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_pa_external_action
where promote_action_version_id in (select pav.promote_action_version_id 
                                    from dpa_promote_action_version pav 
                                         join dpa_promote_action pa on (pa.promote_action_id = pav.promote_action_id) 
                                    where pa.promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

update dpa_promote_action
set current_pa_version_id = null
where promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781');

delete from dpa_external_bank_action
where promote_action_id in (select promote_action_id from dpa_promote_action where promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_promote_action_version 
where promote_action_id in (select promote_action_id from dpa_promote_action where promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781'));

delete from dpa_promote_action 
where promote_action_code in ('2023-00807', '2023-00830', '2023-00814', '2023-00800', '2023-00861', '2023-00867', '2023-00781');

rollback;