
/**
 * Update of the approval user role
 
 * (c) 2020 Baader Computer, Marketa Jarkovska
 */

delete LPA_PACC_APPROVAL_USER_ROLE aur
where exists (select 1 from lcu_cc_structure_item csi where csi.cc_structure_item_id = aur.cc_structure_item_id 
AND csi.customer_category_id = 65);

delete LPA_PAP_APPROVAL_USER_ROLE aur
where exists (select 1 from LSY_USER_ROLE_DEF lurd where lurd.USER_ROLE_DEF_ID = aur.USER_ROLE_DEF_ID 
AND lurd.user_role_code = 'P2073R401' AND aur.promote_action_parameter_id = 1);

update LPA_PAP_APPROVAL_USER_ROLE aur
set user_role_def_id = (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF urd where urd.user_role_code = 'P2073R400')
where exists (select 1 from LSY_USER_ROLE_DEF lurd where lurd.USER_ROLE_DEF_ID = aur.USER_ROLE_DEF_ID 
AND lurd.user_role_code = 'P2073R420' AND aur.promote_action_parameter_id = 1);

update LPA_PAP_APPROVAL_USER_ROLE aur
set user_role_def_id = (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF urd where urd.user_role_code = 'P2073R400')
where exists (select 1 from LSY_USER_ROLE_DEF lurd where lurd.USER_ROLE_DEF_ID = aur.USER_ROLE_DEF_ID 
AND lurd.user_role_code = 'P2073R401' AND aur.promote_action_parameter_id = 2);

update LPA_PAP_APPROVAL_USER_ROLE aur
set user_role_def_id = (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF urd where urd.user_role_code = 'P2073R410')
where exists (select 1 from LSY_USER_ROLE_DEF lurd where lurd.USER_ROLE_DEF_ID = aur.USER_ROLE_DEF_ID 
AND lurd.user_role_code = 'P2073R411' AND aur.promote_action_parameter_id = 2);

update LPA_PAP_APPROVAL_USER_ROLE aur
set user_role_def_id = (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF urd where urd.user_role_code = 'P2073R430')
where exists (select 1 from LSY_USER_ROLE_DEF lurd where lurd.USER_ROLE_DEF_ID = aur.USER_ROLE_DEF_ID 
AND lurd.user_role_code = 'P2073R421' AND aur.promote_action_parameter_id = 2);

insert into LPA_PAP_APPROVAL_USER_ROLE (
  PAP_APPROVAL_USER_ROLE_ID,
  PROMOTE_ACTION_PARAMETER_ID,
  USER_ROLE_DEF_ID,
  SORT_ORDER
)
values (
  105,
  1,
  (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF urd where urd.user_role_code = 'P2073R430'),
  5
);

commit;

