/*
  Copy user approvals

  (c) 2020 Baader Computer, Marketa Jarkovska
*/

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID, 
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DA_EMAIL,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT)
values (
  1000,
  1000,
  'HASLER',
  'Herbert',
  'Hašler',
  'haslerh123@test.test',
  'M',
  'haslerh123@test.test',
  null,
  'A',
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT)
values (
  1000,
  1000,
  'A',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10001,
  1000,
  14
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  1000,
  1000,
  'HASLER',
  'Herbert',
  'Hašler',
  'M',
  40789,
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  10001,
  1000,
  'P2062R400'
);

insert into DCM_MEMBER(
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATION_TYPE,
  MEMBER_NAME,
  DEPARTMENT_ID
)
values (
  1000,
  1000,
  null,
  null,
  null,
  'N',
  'Herbert Hašler',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10000,
  1000,
  1000,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID, 
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DA_EMAIL,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT)
values (
  1001,
  1001,
  'LUWAK',
  'Inka',
  'Luwak',
  'luwak123@test.test',
  'R',
  'luwak123@test.test',
  null,
  'A',
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT)
values (
  1001,
  1001,
  'A',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10011,
  1001,
  15
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  1001,
  1001,
  'LUWAK',
  'Inka',
  'Luwak',
  'R',
  40789,
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  10011,
  1001,
  'P2062R410'
);

insert into DCM_MEMBER(
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATION_TYPE,
  MEMBER_NAME,
  DEPARTMENT_ID
)
values (
  1001,
  1001,
  null,
  null,
  null,
  'N',
  'Inka Luwak',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10010,
  1001,
  1000,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID, 
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DA_EMAIL,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT)
values (
  1002,
  1002,
  'RIGL',
  'Artur',
  'Rigl',
  'rigl@test.test',
  'M',
  'rigl@test.test',
  null,
  'A',
  to_date('2020-10-06', 'yyyy-mm-dd hh24:mi:ss'));
  
insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT)
values (
  1002,
  1002,
  'A',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10021,
  1002,
  16
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  1002,
  1002,
  'RIGL',
  'Artur',
  'Rigl',
  'M',
  40789,
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  10021,
  1002,
  'P2062R420'
);

insert into DCM_MEMBER(
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATION_TYPE,
  MEMBER_NAME,
  DEPARTMENT_ID
)
values (
  1002,
  1002,
  null,
  null,
  null,
  'N',
  'Artur Rigl',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10020,
  1002,
  1000,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
  insert into DCM_MEMBER(
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATION_TYPE,
  MEMBER_NAME,
  DEPARTMENT_ID
)
values (
  990012,
  99001,
  null,
  null,
  null,
  'N',
  'Markus Brown',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  99001,
  99001,
  1000,
  to_date('2020-10-06', 'yyyy-mm-dd'));
  
insert into DCM_ACTIVITY(
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1000,
  'A',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_ARTICLE(
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT,
  ARTICLE_ABSTRACT
)
values (
  1000,
  'test article title',
  'test article text',
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_ARTICLE_IMAGE(
  ARTICLE_IMAGE_ID,
  ARTICLE_ID,
  IMAGE_ID
)
values (
  1000,
  1000,
  40101
);

insert into DCM_COMMUNITY_HIGHLIGHT(
  COMMUNITY_HIGHLIGHT_ID,
  ARTICLE_ID,
  IMAGE_ID,
  LINK_URL,
  ACTIVE,
  SORT_ORDER,
  CHANGED_BY,
  CHANGED_AT,
  DEPARTMENT_ID
)
values (
  1000,
  1000,
  40101,
  'https://tomee.bcpraha.com/seatdec/#category/eyJmb3J1bUNhdGVnb3J5SWQiOiJEOkRDTV9GT1JVTV9DQVRFR09SWS5GT1JVTV9DQVRFR09SWV9JRDoxMDAwMDIwIn0=',
  1,
  1,
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  2
);

insert into DCM_FORUM(
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE,
  SORT_ORDER,
  DEPARTMENT_ID
)
values (
  1000,
  'test forum name',
  1,
  1,
  1,
  2
);

insert into DCM_FORUM_CATEGORY(
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE,
  IS_PINNED,
  PIN_CHANGED_AT
)
values (
  10001,
  1000,
  'test forum category name',
  1,
  1,
  1,
  to_date('2020-10-06', 'yyyy-mm-dd')
);

insert into DCM_FORUM_CATEGORY(
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE,
  IS_PINNED,
  PIN_CHANGED_AT
)
values (
  10002,
  1000,
  'test forum category name2',
  1,
  1,
  1,
  to_date('2020-10-06', 'yyyy-mm-dd')
);

insert into DCM_FORUM_TOPIC(
  FORUM_TOPIC_ID,
  FORUM_CATEGORY_ID,
  FORUM_TOPIC_NAME,
  ACTIVE,
  VISIBLE,
  IS_RESPONSE_ALLOWED,
  IS_PINNED,
  PIN_CHANGED_AT,
  LAST_ARTICLE_CREATED_AT
)
values (
  100011,
  10001,
  'test forum topic name',
  1,
  1,
  1,
  1,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  to_date('2020-10-06', 'yyyy-mm-dd')
);

insert into DCM_ARTICLE(
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT,
  ARTICLE_ABSTRACT
)
values (
  1001,
  'test article title2',
  'test article text2',
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_ARTICLE_LIKE(
  ARTICLE_LIKE_ID,
  ARTICLE_ID,
  MEMBER_ID
)
values (
  1001,
  1001,
  990012
);

insert into DCM_FORUM_TOPIC_ARTICLE(
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_ID,
  ARTICLE_ID,
  IS_MAIN_ARTICLE
)
values (
  100011,
  100011,
  1001,
  1
);

insert into DCM_FORUM_TOPIC_SETTING(
  FORUM_TOPIC_SETTING_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  IS_FAVOURITE,
  IS_NOTIFIED
)
values (
  100011,
  100011,
  990012,
  1,
  0
);

insert into DCM_FORUM_TOPIC_VISIT(
  FORUM_TOPIC_VISIT_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  VISITED_AT
)
values (
  100011,
  100011,
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd')
);

insert into DCM_FTA_ACTIVITY(
  ACTIVITY_ID,
  FORUM_TOPIC_ARTICLE_ID
)
values (
  1000,
  100011
);

insert into DCM_FTA_SEARCH_INDEX(
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_NAME,
  ARTICLE_TEXT
)
values (
  100011,
  'test forum topic name',
  'test article text'
);

insert into DCM_GALLERY(
  GALLERY_ID,
  GALLERY_NAME,
  GALLERY_DESCRIPTION,
  THUMBNAIL_IMAGE_ID,
  ACTIVE,
  VISIBLE,
  SORT_ORDER,
  CREATED_AT,
  MEMBER_ID,
  DEPARTMENT_ID
)
values (
  1000,
  'test gallery name',
  'test gallery description',
  10101,
  1,
  1,
  3,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  990012,
  2
);

insert into DCM_ACTIVITY(
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1001,
  'N',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_GALLERY_ACTIVITY(
  ACTIVITY_ID,
  GALLERY_ID
)
values (
  1001,
  1000
);

insert into DCM_KEYWORD(
  KEYWORD_ID,
  KEYWORD
)
values (
  1000,
  'test'
);

insert into DCM_GALLERY_KEYWORD(
  GALLERY_KEYWORD_ID,
  GALLERY_ID,
  KEYWORD_ID
)
values (
  1000,
  1000,
  1000
);

insert into DCM_GALLERY_MEDIA(
  GALLERY_MEDIA_ID,
  GALLERY_ID,
  MEDIA_NAME,
  MEDIA_DESCRIPTION,
  IMAGE_ID,
  THUMBNAIL_IMAGE_ID,
  VISIBLE,
  IS_MAIN_MEDIA,
  IS_DOWNLOAD_ALLOWED,
  CREATED_AT,
  MEMBER_ID
)
values (
  1000,
  1000,
  'Image 1',
  'Image description',
  10102,
  10101,
  1,
  1,
  1,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  990012
);

insert into DCM_ACTIVITY(
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1002,
  'G',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_GALLERY_MEDIA_ACTIVITY(
  ACTIVITY_ID,
  GALLERY_MEDIA_ID
)
values (
  1002,
  1000
);

insert into DCM_ARTICLE(
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT,
  ARTICLE_ABSTRACT
)
values (
  1002,
  'test article title3',
  'test article text3',
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_GALLERY_MEDIA_ARTICLE(
  GALLERY_MEDIA_ARTICLE_ID,
  GALLERY_MEDIA_ID,
  ARTICLE_ID
)
values (
  1000,
  1000,
  1002
);

insert into DCM_GALLERY_MEDIA_KEYWORD(
  GALLERY_MEDIA_KEYWORD_ID,
  GALLERY_MEDIA_ID,
  KEYWORD_ID
)
values (
  1000,
  1000,
  1000
);

insert into DCM_GALLERY_MEDIA_LIKE(
  GALLERY_MEDIA_LIKE_ID,
  GALLERY_MEDIA_ID,
  MEMBER_ID
)
values (
  1000,
  1000,
  990012
);

insert into DCM_GALLERY_SETTING(
  GALLERY_SETTING_ID,
  GALLERY_ID,
  MEMBER_ID,
  IS_FAVOURITE
)
values (
  1000,
  1000,
  990012,
  1
);

insert into DCM_GM_SEARCH_INDEX(
  GALLERY_MEDIA_ID,
  MEDIA_NAME,
  KEYWORDS
)
values (
  1000,
  'Image 1',
  'test, media'
);

insert into DCM_ACTIVITY(
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1003,
  'C',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_GMA_ACTIVITY(
  ACTIVITY_ID,
  GALLERY_MEDIA_ARTICLE_ID
)
values (
  1003,
  1000
);

insert into DCM_ACTIVITY(
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1004,
  'I',
  99001,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  null
);

insert into DCM_MEMBER_ACTIVITY(
  ACTIVITY_ID,
  MEMBER_ID,
  IMAGE_ID
)
values (
  1004,
  990012,
  null
);

insert into DCM_MEMBER_CONTACT(
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT,
  CONTACT_STATE
)
values (
  1000,
  990012,
  1000,
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  'A'
);

insert into DCM_MEMBER_CONTACT(
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT,
  CONTACT_STATE
)
values (
  1001,
  1000,
  990012,
  990012,
  to_date('2020-10-06', 'yyyy-mm-dd'),
  'A'
);

insert into DCM_MEMBER_IMAGE(
  MEMBER_IMAGE_ID,
  MEMBER_ID,
  IMAGE_ID
)
values (
  1000,
  990012,
  10102
);

insert into DCM_MEMBER_SEARCH_QUERY(
  MEMBER_SEARCH_QUERY_ID,
  MEMBER_ID,
  SEARCH_QUERY,
  LAST_USAGE_AT,
  USAGE_COUNT
)
values (
  1000,
  990012,
  'test',
  to_date('2020-10-06', 'yyyy-mm-dd'),
  3
);

commit;