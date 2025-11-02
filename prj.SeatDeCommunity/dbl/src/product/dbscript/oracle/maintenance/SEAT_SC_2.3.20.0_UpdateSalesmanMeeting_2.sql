/*
  Updating of salesman meeting

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  locNewSalesmanMeetingId int;

  cursor salesmanMeetingCursor is
    select u.PORTAL_USER_ID, to_date('2011-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') as MEETING_DATE
    from DSY_USER u
    where u.USER_ID in (
        1001640,
        1004021,
        1008960,
        1001582,
        1007660,
        1000980,
        1005481,
        1020280,
        1005260,
        1006400,
        1000380,
        1000700,
        1000081,
        1005560,
        1003160,
        1002540,
        1006780,
        1007900,
        1001160,
        1002900,
        1001401,
        1000321,
        1008720,
        1008080,
        1003121,
        1003161,
        1020360,
        1005585,
        1000221,
        1001280,
        1004180,
        1000560,
        1001800,
        1002340,
        1008480,
        1001300,
        1007663,
        1005608,
        1013540,
        1001700,
        1000520,
        1010160,
        1000580,
        1004020,
        1001580,
        1001560,
        1018320,
        1003120,
        1003180,
        1007160,
        1003000,
        1003100
      );

begin
  
  for locSalesmanMeetingRec in salesmanMeetingCursor loop

    select S_ESC_SALESMAN_MEETING.nextval 
    into locNewSalesmanMeetingId 
    from dual;
  
    insert into ESC_SALESMAN_MEETING (
      SALESMAN_MEETING_ID,
      PORTAL_USER_ID,
      PARTICIPATION_DATE
    )
    values (
      locNewSalesmanMeetingId,
      locSalesmanMeetingRec.PORTAL_USER_ID,
      locSalesmanMeetingRec.MEETING_DATE
    );
  
    dbms_output.put_line('User - ' ||locSalesmanMeetingRec.PORTAL_USER_ID || ' : inserted');
  
  end loop;

  commit;
end;
/

select count(*) from ESC_SALESMAN_MEETING;
/



