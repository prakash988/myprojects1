/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  1,
  'Verkäuferclub',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  2,
  'Modelle und Zubehör',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  3,
  'Vertriebsinformationen',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  4,
  'Erfahrungen, Meinungen, Tipps',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  5,
  'Presse und Social Media',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  6,
  'Veranstaltungen',
  1,
  1
);

insert into DCM_FORUM (
  FORUM_ID,
  FORUM_NAME,
  ACTIVE,
  VISIBLE
)
values (
  7,
  'Platz für alles andere',
  0,
  0
);


insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  11,
  1,
  'CLUB 2016',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  12,
  1,
  'CLUB 2017',
  1,
  1
);


insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  21,
  2,
  'SEAT Leon',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  31,
  3,
  'Quartalsprogramme und Aktionen',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  32,
  3,
  'Profi-Tipps von SEAT',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  33,
  3,
  'Der Automarkt',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  34,
  3,
  'Unsere Mitbewerber',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  35,
  3,
  'SEAT-Informationen',
  1,
  1
);


insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  36,
  3,
  'ISA',
  1,
  1
);


insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  41,
  4,
  'Aus den Autohäusern - Veranstaltungen und Ideen',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  42,
  4,
  'Aus den Autohäusern - Warnhinweise',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  43,
  4,
  'Was sich Kunden (von SEAT) wünschen',
  1,
  1
);


insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  51,
  5,
  'Was SEAT schreibt',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  52,
  5,
  'Pressespiegel',
  1,
  1
);
 
insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  53,
  5,
  'Neues von Youtube, Facebook, Twitter',
  1,
  1
);



insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  61,
  6,
  'Messen und Präsentationen',
  1,
  1
);
 
insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  62,
  6,
  'Gewinnerreisen',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  63,
  6,
  'Schulungen',
  1,
  1
);

insert into DCM_FORUM_CATEGORY (
  FORUM_CATEGORY_ID,
  FORUM_ID,
  FORUM_CATEGORY_NAME,
  ACTIVE,
  VISIBLE
)
values (
  64,
  6,
  'Stammtische',
  1,
  1
);
 

insert into DCM_FORUM_TOPIC (
  FORUM_TOPIC_ID,
  FORUM_CATEGORY_ID,
  FORUM_TOPIC_NAME,
  ACTIVE,
  VISIBLE,
  VISIBLE_SINCE,
  IS_RESPONSE_ALLOWED
)
values (
  211,
  21,
  'Leon facelift',
  1,
  1,
  null,
  1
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
  1,
  'Leon facelift',
  'Gerade bei Autobild gefunden.<br>http://www.autobild.de/artikel/seat-leon-facelift-2016-frontschuerze-geleakt-9019953.html',
  99001,
  to_date('2016-10-01 16:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
 
insert into DCM_FORUM_TOPIC_ARTICLE (
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_ID,
  ARTICLE_ID,
  IS_MAIN_ARTICLE
)
values (
  2111,
  211,
  1,
  1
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
  2,
  'Also vom oberen Teil des Grills ...',
  'Also vom oberen Teil des Grills und der neuen Nebelscheinwerfer mal abgesehen bleibt zumindest hier alles beim alten, ist auch nicht Wild wie ich finde. Wichtig finde ich das der Leon neue ordentliche Felgen bekommt das wird doch häufiger angesprochen.',
  10601,
  to_date('2016-10-02 09:45:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
 
insert into DCM_FORUM_TOPIC_ARTICLE (
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_ID,
  ARTICLE_ID,
  IS_MAIN_ARTICLE
)
values (
  2112,
  211,
  2,
  0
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
  3,
  'Weis man denn schon mittlerweile wann ein Facelift oder gar Neuer Leon kommt?',
  'Weis man denn schon mittlerweile wann ein Facelift oder gar Neuer Leon kommt? Oder passiert bis Ende nächsten Jahres nix?<br><br>Es wäre doch schön wenn seitens Seat immermal (jedes Jahr im Januar zum Beispiel oder wann auch immer) eine offizielle 2 Jahresvorschau den Händlern gibt was man wann erwarten kann um auch vorm Kunden kompetent wirkt und nicht schwimmt bei Diesem Thema: Denn ich weis hier garnix mehr was passiert nach unserem Ateca.',
  10602,
  to_date('2016-10-04 11:22:30', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
 
insert into DCM_FORUM_TOPIC_ARTICLE (
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_ID,
  ARTICLE_ID,
  IS_MAIN_ARTICLE
)
values (
  2113,
  211,
  3,
  0
);


insert into DCM_ARTICLE_LIKE (
  ARTICLE_LIKE_ID,
  ARTICLE_ID,
  MEMBER_ID
)
values (
  11,
  1,
  10601
);

insert into DCM_ARTICLE_LIKE (
  ARTICLE_LIKE_ID,
  ARTICLE_ID,
  MEMBER_ID
)
values (
  12,
  1,
  10605
);

insert into DCM_ARTICLE_LIKE (
  ARTICLE_LIKE_ID,
  ARTICLE_ID,
  MEMBER_ID
)
values (
  21,
  2,
  10605
);


insert into DCM_FORUM_TOPIC_SETTING (
  FORUM_TOPIC_SETTING_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  IS_FAVOURITE,
  IS_NOTIFIED,
  VISIT_COUNT
)
values (
  2111,
  211,
  99001,
  0,
  0,
  3
);

insert into DCM_FORUM_TOPIC_SETTING (
  FORUM_TOPIC_SETTING_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  IS_FAVOURITE,
  IS_NOTIFIED,
  VISIT_COUNT
)
values (
  2112,
  211,
  10601,
  1,
  0,
  2
);

insert into DCM_FORUM_TOPIC_SETTING (
  FORUM_TOPIC_SETTING_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  IS_FAVOURITE,
  IS_NOTIFIED,
  VISIT_COUNT
)
values (
  2113,
  211,
  10602,
  1,
  0,
  2
);

insert into DCM_FORUM_TOPIC_SETTING (
  FORUM_TOPIC_SETTING_ID,
  FORUM_TOPIC_ID,
  MEMBER_ID,
  IS_FAVOURITE,
  IS_NOTIFIED,
  VISIT_COUNT
)
values (
  2114,
  211,
  10605,
  0,
  0,
  4
);


commit;