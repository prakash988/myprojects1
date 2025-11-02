/* CATEGORY */
select * from vwb_p2062_2506.DCM_FORUM_CATEGORY where forum_category_id=1000024;

/* TOPIC */
select * from vwb_p2062_2506.DCM_FORUM_TOPIC where forum_category_id=1000024;

/* ARTICLE */

select ar.* from VWB_P2062_2506.dcm_article ar 
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ar.article_id=fta.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;

/* FORUM TOPIC ARTICLE */
select fta.* from vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id where ft.forum_category_id=1000024;

/* ARTICLE LIKE */

select arl.* from VWB_P2062_2506.dcm_article_like arl
  join VWB_P2062_2506.dcm_article ar on arl.article_id=ar.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ar.article_id=fta.article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* ACTIVITY */

select activity.* from VWB_P2062_2506.dcm_activity activity
  join VWB_P2062_2506.dcm_fta_activity ftactivity on ftactivity.activity_id = activity.activity_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ftactivity.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* FORUM TOPIC ACTIVITY */  

select ftactivity.* from VWB_P2062_2506.dcm_fta_activity ftactivity
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on ftactivity.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;

/* FTA_SEARCH_INDEX */

select fsi.* from VWB_P2062_2506.dcm_fta_search_index fsi
  join vwb_p2062_2506.DCM_FORUM_TOPIC_ARTICLE fta on fsi.forum_topic_article_id =fta.forum_topic_article_id
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fta.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* FORUM_TOPIC_SETTING */ 
select fts.* from VWB_P2062_2506.dcm_forum_topic_setting fts
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on fts.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;
  
/* FORUM_TOPIC_VISIT */  

select ftv.* from VWB_P2062_2506.dcm_forum_topic_visit ftv
  join vwb_p2062_2506.DCM_FORUM_TOPIC ft on ftv.forum_topic_id = ft.forum_topic_id
  where ft.forum_category_id=1000024;


