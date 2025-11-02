/*
  Updating of salesman meeting

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  locNewSalesmanMeetingId int;

  cursor salesmanMeetingCursor is
    select u.PORTAL_USER_ID, to_date('2011-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') as MEETING_DATE
    from DSY_USER u
    where u.USER_ID in (
        1008040,
        1007980,
        1000620,
        1000062,
        1005300,
        1011160,
        1004021,
        1002320,
        1001340,
        1002400,
        1004080,
        1001380,
        1000860,
        1001061,
        1007656,
        1000820,
        1008960,
        1000940,
        1003260,
        1001582,
        1007600,
        1005520,
        1000980,
        1000240,
        1007480,
        1000300,
        1007661,
        1000561,
        1000640,
        1005260,
        1004740,
        1010000,
        1001120,
        1000380,
        1006700,
        1005560,
        1007644,
        1003160,
        1006721,
        1002540,
        1007720,
        1007647,
        1001760,
        1000260,
        1005591,
        1000701,
        1000202,
        1001200,
        1001401,
        1000321,
        1005840,
        1000284,
        1006040,
        1015500,
        1003980,
        1001460,
        1000720,
        1000100,
        1001360,
        1003121,
        1000301,
        1000920,
        1001980,
        1001240,
        1004460,
        1001920,
        1008560,
        1006320,
        1018240,
        1005585,
        1000221,
        1001280,
        1007646,
        1008880,
        1004180,
        1006800,
        1000780,
        1003200,
        1000560,
        1001880,
        1009600,
        1006900,
        1004942,
        1000320,
        1004600,
        1006300,
        1006460,
        1003240,
        1005592,
        1018200,
        1003080,
        1002340,
        1001860,
        1002601,
        1000060,
        1006380,
        1007060,
        1001300,
        1007663,
        1004100,
        1001480,
        1003060,
        1015940,
        1005860,
        1002920,
        1001500,
        1000063,
        1001540,
        1004141,
        1010300,
        1001700,
        1001140,
        1005100,
        1002000,
        1009200,
        1000360,
        1000181,
        1000022,
        1002420,
        1000000,
        1001080,
        1004940,
        1000201,
        1000520,
        1002740,
        1002600,
        1002220,
        1000140,
        1000580,
        1009520,
        1000801,
        1001560,
        1002100,
        1002300,
        1003120,
        1007160,
        1010820,
        1008920,
        1003000,
        1015860,
        1005720,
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



