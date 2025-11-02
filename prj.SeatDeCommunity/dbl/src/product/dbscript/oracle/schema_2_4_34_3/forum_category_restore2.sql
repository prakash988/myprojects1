
/* CATEGORY */

insert into vwb_p2062.DCM_FORUM_CATEGORY select * from vwb_p2062_2506.DCM_FORUM_CATEGORY where forum_category_id=1000024;

/* TOPIC */
insert into vwb_p2062.DCM_FORUM_TOPIC select * from vwb_p2062_2506.DCM_FORUM_TOPIC where forum_category_id=1000024;

/* ARTICLE */

insert into vwb_p2062.dcm_article select ar.* from VWB_P2062_2506.dcm_article ar 
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ar.article_id=fta.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* FORUM TOPIC ARTICLE */
insert into vwb_p2062.DCM_FORUM_TOPIC_ARTICLE 
  select fta.* from vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id where ft.forum_category_id=1000024;
  
/* ARTICLE LIKE */

insert into vwb_p2062.dcm_article_like  select arl.* from VWB_P2062_2506.dcm_article_like arl
  join VWB_P2062_2506.dcm_article ar on arl.article_id=ar.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ar.article_id=fta.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* ACTIVITY */

insert into vwb_p2062.dcm_activity select activity.* from VWB_P2062_2506.dcm_activity activity
  join VWB_P2062_2506.dcm_fta_activity ftactivity on ftactivity.activity_id = activity.activity_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ftactivity.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;  
  
/* FORUM TOPIC ACTIVITY */  

insert into vwb_p2062.dcm_fta_activity ftactivity select ftactivity.* from VWB_P2062_2506.dcm_fta_activity ftactivity
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ftactivity.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;  

/* FTA_SEARCH_INDEX */  
insert into vwb_p2062.dcm_fta_search_index select fsi.* from VWB_P2062_2506.dcm_fta_search_index fsi
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on fsi.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;

/* FORUM_TOPIC_SETTING */ 
insert into vwb_p2062.dcm_forum_topic_setting select fts.* from VWB_P2062_2506.dcm_forum_topic_setting fts
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fts.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* FORUM_TOPIC_VISIT */  

insert into vwb_p2062.dcm_forum_topic_visit select ftv.* from VWB_P2062_2506.dcm_forum_topic_visit ftv
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on ftv.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;  

commit;