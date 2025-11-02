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

insert into dcm_keyword(keyword_id,keyword) values(1,'seat'); 
insert into dcm_keyword(keyword_id,keyword) values(2,'arona'); 
insert into dcm_keyword(keyword_id,keyword) values(3,'iaa'); 

/* Gallery 1 */

insertImage(10101, 'Thumbnail_1.png', 10101, 10101, 400, 300);

insert into dcm_gallery (
  gallery_id,
  gallery_name,
  gallery_description,
  thumbnail_image_id,
  active,
  visible,
  sort_order,
  created_by,
  created_at) 
values (
  1,
  'Der neue SEAT Arona',
  'Der neue SEAT Arona - test',
  10101,
  1,
  1,
  1,
  99001,
  to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss')
  );

insert into dcm_gallery_keyword(gallery_keyword_id,gallery_id,keyword_id) values(101,1,1);
insert into dcm_gallery_keyword(gallery_keyword_id,gallery_id,keyword_id) values(102,1,2);

/* Media 1 */

insertImage(10102, 'Gallery1-image1.png', 10102, 10102, 400, 300);

insert into dcm_gallery_media(
    gallery_media_id,
    gallery_id,
    media_name,
    media_description,
    image_id,
    thumbnail_image_id,
    visible,
    is_main_media,
    is_download_allowed,
    created_by,
    created_at) 
  values(
    101,
    1,
    'Image 1',
    'Image description',
    10102,
    10101,
    1,
    1,
    1,
    99001,
    to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'));
    
insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(10101,101,1);
insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(10102,101,2);  

insert into dcm_gm_search_index(gallery_media_id,media_name,media_description,keywords) values (101, 'Image 1','Image description','seat, arona');

insert into dcm_gallery_media_like(gallery_media_like_id,gallery_media_id,member_id) values(10101,101,10601);


/* Media 1 - articles */

insert into DCM_ARTICLE (
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT
)
values (
  10101,
  'SEAT Arona',
  'Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Nunc auctor. Vivamus luctus egestas leo',
  99001,
  to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into dcm_gallery_media_article(gallery_media_article_id,gallery_media_id,article_id) values (10101,101,10101);

insert into DCM_ARTICLE (
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT
)
values (
  10102,
  'Lorem ipsum',
  'Lorem ipsum dolor sit amet, consectetuer adipiscing elit.',
  10601,
  to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into dcm_gallery_media_article(gallery_media_article_id,gallery_media_id,article_id) values (10102,101,10102);

/* Media 2 */

insertImage(10201, 'Gallery1-image2 - thumb.png', 10201, 10201, 400, 300);
insertImage(10202, 'Gallery1-image2.png', 10202, 10202, 400, 300);

insert into dcm_gallery_media(
    gallery_media_id,
    gallery_id,
    media_name,
    media_description,
    image_id,
    thumbnail_image_id,
    visible,
    is_main_media,
    is_download_allowed,
    created_by,
    created_at) 
  values(
    102,
    1,
    'Image 2',
    'Image description',
    10202,
    10201,
    1,
    0,
    1,
    10601,
    to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(10201,102,1);

insert into dcm_gm_search_index(gallery_media_id,media_name,media_description,keywords) values (102, 'Image 2','Image description','seat');

insert into dcm_gallery_media_like(gallery_media_like_id,gallery_media_id,member_id) values(10201,102,10601);

/* Media 2 - articles */

insert into DCM_ARTICLE (
  ARTICLE_ID,
  ARTICLE_TITLE,
  ARTICLE_TEXT,
  MEMBER_ID,
  CREATED_AT,
  CHANGED_AT
)
values (
  10201,
  'Lorem',
  'Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Nunc auctor. Vivamus luctus egestas leo',
  99001,
  to_date('2019-03-07 08:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
insert into dcm_gallery_media_article(gallery_media_article_id,gallery_media_id,article_id) values (10201,102,10201);

/* Gallery 2 */

insertImage(20101, 'Thumbnail_2.png', 20101, 20101, 400, 300);

insert into dcm_gallery (
  gallery_id,
  gallery_name,
  gallery_description,
  thumbnail_image_id,
  active,
  visible,
  sort_order,
  created_by,
  created_at) 
values (
  2,
  'IAA 2017',
  'IAA 2017',
  20101,
  0,
  1,
  2,
  99001,
  to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss')
  );

insert into dcm_gallery_keyword(gallery_keyword_id,gallery_id,keyword_id) values(201,2,1);
insert into dcm_gallery_keyword(gallery_keyword_id,gallery_id,keyword_id) values(202,2,3);

/* Media 1 */

insertImage(20102, 'Gallery2-image2.png', 20102, 20102, 400, 300);

insert into dcm_gallery_media(
    gallery_media_id,
    gallery_id,
    media_name,
    media_description,
    image_id,
    thumbnail_image_id,
    visible,
    is_main_media,
    is_download_allowed,
    created_by,
    created_at) 
  values(
    201,
    2,
    'Image 1',
    'Image description',
    20102,
    20101,
    1,
    1,
    0,
    99001,
    to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'));
    
insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(20101,201,1);
insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(20102,201,2);
insert into dcm_gallery_media_keyword(gallery_media_keyword_id,gallery_media_id,keyword_id) values(20103,201,3);  

insert into dcm_gm_search_index(gallery_media_id,media_name,media_description,keywords) values (201, 'Image 1','Image description','seat, iaa');
  
commit;
  
end;