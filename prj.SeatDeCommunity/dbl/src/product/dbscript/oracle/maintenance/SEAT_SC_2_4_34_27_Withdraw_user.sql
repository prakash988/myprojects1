
declare

procedure withdrawUser(aUserId IN int)   is
    locMemberId int;
begin   
select member_id into locMemberId from dcm_member where user_id=aUserId;

update dsy_user set state='W', sc_email=null,da_email=null, state_changed_at=systimestamp where user_id=aUserId;
insert into dsy_user_state_history(user_state_history_id,user_id,state,changed_by,changed_at) values(S_DSY_USER_STATE_HISTORY.nextval,aUserId,'W',1040410,systimestamp);
update dcm_member set image_id=null,hobby_description=null,signature=null,email_notification_type='N' where user_id=aUserId;
delete DCM_MEMBER_SEARCH_QUERY where member_id=locMemberId;
delete DCM_MEMBER_CONTACT where member_id=locMemberId or contact_id=locMemberId;

end; 

begin

withdrawUser(1040794);

commit;
end;
