declare 
  cursor l_NEW_PERMISSIONS_CURSOR is
    select uo.OBJECT_NAME, u.USER_NAME, p.PERMISSION_TYPE
    from /* ----- BEGIN OF ENVIRONMENT SPECIFIC PART (the only environment specific part in this SQL script -------------- */
         (-- List of user group names (or user names) that we want grant permissions to + OUR_ACCESS_TYPE which might 'READ_WRITE' or 'READ_ONLY'
          select 'VKFB_USER' USER_NAME, 'READ_WRITE' OUR_ACCESS_TYPE from dual  -- user for BP2 (924)
          union select 'VKFP_USER', 'READ_WRITE' from dual -- user for VKF internal module (925)
          union select 'VKFPD_USER', 'READ_WRITE' from dual  --user for VKF DataAdapter (926)
          union select 'VKFPH_USER', 'READ_WRITE' from dual  --user for VKF-HDL Module (927)
          ) u
         /* ----- END OF ENVIRONMENT SPECIFIC PART (the only environment specific part in this SQL script ---------------- */                         
         join USER_OBJECTS uo on (1=1)
         join (-- List of permissions that can be granted according to the OBJECT_TYPE and OUR_ACCESS_TYPE
               select 'READ_WRITE' OUR_ACCESS_TYPE, 'PROCEDURE' OBJECT_TYPE, 'EXECUTE' PERMISSION_TYPE from dual
               union select 'READ_WRITE', 'FUNCTION', 'EXECUTE'  from dual
               union select 'READ_WRITE', 'VIEW', 'SELECT'  from dual
               union select 'READ_WRITE', 'SEQUENCE', 'SELECT'  from dual
               union select 'READ_WRITE', 'TABLE', 'SELECT'  from dual
               union select 'READ_WRITE', 'TABLE', 'INSERT'  from dual
               union select 'READ_WRITE', 'TABLE', 'UPDATE'  from dual
               union select 'READ_WRITE', 'TABLE', 'DELETE'  from dual
               union select 'READ_ONLY', 'VIEW', 'SELECT'  from dual
               union select 'READ_ONLY', 'TABLE', 'SELECT'  from dual) p on (p.OBJECT_TYPE = uo.OBJECT_TYPE 
                                                                             and p.OUR_ACCESS_TYPE = u.OUR_ACCESS_TYPE)
    where not exists (-- The permission is not granted at this moment
                      select 1
                      from user_tab_privs_made pm
                      where pm.table_name=uo.OBJECT_NAME 
                            and pm.grantee=u.USER_NAME
                            and pm.PRIVILEGE = p.PERMISSION_TYPE
                      )
    order by 1, 2, case PERMISSION_TYPE when 'SELECT' then 1 when 'INSERT' then 2 when 'UPDATE' then 3 when 'DELETE' then 4 else 10 end;
                             
begin
  for l_cursor_row IN l_NEW_PERMISSIONS_CURSOR
  loop
    begin     
      execute immediate 'grant ' || l_cursor_row.PERMISSION_TYPE || ' on ' || l_cursor_row.OBJECT_NAME || ' to ' || l_cursor_row.USER_NAME; 
    exception when OTHERS then
      dbms_output.put_line('Exception on ' || l_cursor_row.OBJECT_NAME || ' grated for ' || l_cursor_row.USER_NAME || '(most probably the DB object is invalid)'); -- or DB user does not exist
    end;
  end loop;
end;
/
