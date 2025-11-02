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
      1000080,
      1000600,
      1000062,
      1005300,
      1011160,
      1004021,
      1005940,
      1001340,
      1002400,
      1000860,
      1001061,
      1007656,
      1000820,
      1004682,
      1000940,
      1003260,
      1000840,
      1005520,
      1000240,
      1010000,
      1002260,
      1002020,
      1005603,
      1010520,
      1019880,
      1000180,
      1002180,
      1013620,
      1005591,
      1017080,
      1001060,
      1005840,
      1000284,
      1019660,
      1006540,
      1000282,
      1006040,
      1003980,
      1003680,
      1000100,
      1001780,
      1006880,
      1000920,
      1001980,
      1001661,
      1001240,
      1004620,
      1008900,
      1000220,
      1022000,
      1012380,
      1002880,
      1008880,
      1006800,
      1010460,
      1000780,
      1003200,
      1005160,
      1001880,
      1006160,
      1004942,
      1000320,
      1004600,
      1006300,
      1006460,
      1003240,
      1018200,
      1003080,
      1015840,
      1001641,
      1015940,
      1005860,
      1002920,
      1004141,
      1006080,
      1005100,
      1001960,
      1019040,
      1009200,
      1000360,
      1000181,
      1000200,
      1001221,
      1008800,
      1002680,
      1000283,
      1000140,
      1011201,
      1000340,
      1000540,
      1001040,
      1009520,
      1000801,
      1001420,
      1002100,
      1010820,
      1008920,
      1005460,
      1003280,
      1021640,
      1008420);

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



