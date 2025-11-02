/*
  Inserts the highlights

  (c) 2019 Baader Computer, Simon Kohout
*/


declare

procedure insertImage(aImageId Number, aFileName VarChar2, aResourceDataId Number, aResponsiveImageId Number, aImageWidth Integer, aImageHeight Integer) IS
begin
  insert into DRE_IMAGE (
    IMAGE_ID,
    FILE_NAME,
    TEMPORAL
  )
  values (
    aImageId,
    aFileName,
    0
  );
  
  insert into DRE_RESOURCE_DATA (
    RESOURCE_DATA_ID,
    RESOURCE_DATA_FORMAT_TYPE,
    DATA_SIZE,
    STORED_DATA_SIZE
  )
  values (
    aResourceDataId,
    'B',
    0,
    0
  );
  
  insert into DRE_RESPONSIVE_IMAGE (
    RESPONSIVE_IMAGE_ID,
    IMAGE_ID,
    RESOURCE_DATA_ID,
    IMAGE_TYPE,
    WIDTH,
    HEIGHT
  )
  values (
    aResponsiveImageId,
    aImageId,
    aResourceDataId,
    'O',
    aImageWidth,
    aImageHeight
  );

  return;
end;

begin

insertImage(101, 'Highlight1.png', 101, 101, 400, 300);
insertImage(102, 'Highlight2.png', 102, 111, 844, 361);

insert into DCM_ARTICLE (
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT
)
values (
  101,
  'SEAT Arona',
  'Neue Details zum SEAT Arona',
  99001,
  to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_COMMUNITY_HIGHLIGHT(
COMMUNITY_HIGHLIGHT_ID,
ARTICLE_ID,
IMAGE_ID,
LINK_URL,
ACTIVE,
SORT_ORDER,
CHANGED_BY,
CHANGED_AT
)
values (
1,
101,
101,
'https://tomee.bcpraha.com/seatdec/#category/eyJmb3J1bUNhdGVnb3J5SWQiOiJEOkRDTV9GT1JVTV9DQVRFR09SWS5GT1JVTV9DQVRFR09SWV9JRDoxMDAwMDIwIn0=',
1,
1,
99001,
to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DCM_ARTICLE (
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT
)
values (
  102,
  'Top-Verkaufer Event',
  'Talle Eindrücke aus Mailand vom Top-Verkäufer Event <br><br> <ul><li><a href="https://tomee.bcpraha.com/seatdec/#topic/eyJmb3J1bVRvcGljSWQiOiJEOkRDTV9GT1JVTV9UT1BJQy5GT1JVTV9UT1BJQ19JRDoxMDAwMzAwIn0=">Zur Diskussion</a></li></ul>',
  99001,
 to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_COMMUNITY_HIGHLIGHT(
COMMUNITY_HIGHLIGHT_ID,
ARTICLE_ID,
IMAGE_ID,
LINK_URL,
ACTIVE,
SORT_ORDER,
CHANGED_BY,
CHANGED_AT
)
values (
2,
102,
102,
'https://tomee.bcpraha.com/seatdec/#topic/eyJmb3J1bVRvcGljSWQiOiJEOkRDTV9GT1JVTV9UT1BJQy5GT1JVTV9UT1BJQ19JRDoxMDAwMzAwIn0=',
1,
2,
99001,
to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
  
end;