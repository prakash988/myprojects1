/*
  TOC test data

  (c) 2022 Baader Computer, Simon Kohout
*/

insert into dpa_toc_category (toc_category_id,category_name) values(1,'Aktionsmodelle');
insert into dpa_toc_category (toc_category_id,category_name) values(2,'Aktionszeitraum');
insert into dpa_toc_category (toc_category_id,category_name) values(3,'Berechtigte Kundenkategorie');
insert into dpa_toc_category (toc_category_id,category_name) values(4,'Fahrzeugbezug');
insert into dpa_toc_category (toc_category_id,category_name) values(5,'Aktionskombination');
insert into dpa_toc_category (toc_category_id,category_name) values(6,'ISA');
insert into dpa_toc_category (toc_category_id,category_name) values(7,'NADIN');
insert into dpa_toc_category (toc_category_id,category_name) values(8,'VKF7Prämien');
insert into dpa_toc_category (toc_category_id,category_name) values(9,'Aktionshinweis');


insert into dpa_toc_text_block(toc_text_block_id,toc_text_block_code,toc_category_id,keyword,active,is_for_internal,is_for_dealer,is_for_customer,formatted_text,plain_text,created_by,created_at,changed_by,changed_at) 
values(101,'TESTBLOCK001',1,'test',1,1,1,1,'<ul><li>Lorem ipsum dolor sit amet, consectetuer adipiscing elit.</li><li>Aliquam tincidunt mauris eu risus.</li><li>Vestibulum auctor dapibus neque.</li></ul>','Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aliquam tincidunt mauris eu risus. Vestibulum auctor dapibus neque.',1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'),1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into dpa_toc_text_block(toc_text_block_id,toc_text_block_code,toc_category_id,keyword,active,is_for_internal,is_for_dealer,is_for_customer,formatted_text,plain_text,created_by,created_at,changed_by,changed_at) 
values(201,'TESTBLOCK002',2,'test',1,1,0,1,'<ul><li><b>Lorem ipsum dolor sit amet test, consectetuer adipiscing elit.</b></li><li>Aliquam tincidunt mauris eu risus.</li><li>Vestibulum auctor dapibus neque.</li></ul>','Lorem ipsum dolor sit amet test, consectetuer adipiscing elit. Aliquam tincidunt mauris eu risus. Vestibulum auctor dapibus neque.',1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'),1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into dpa_toc_text_block(toc_text_block_id,toc_text_block_code,toc_category_id,keyword,active,is_for_internal,is_for_dealer,is_for_customer,formatted_text,plain_text,created_by,created_at,changed_by,changed_at) 
values(301,'TESTBLOCK003',3,'test',1,1,1,1,'<b>Test 123</b>','Test 123',1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'),1,to_date('2022-09-04 16:15:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DPA_PA_TOC_TEXT_BLOCK(pa_toc_text_block_id,promote_action_version_id,toc_text_block_id,sort_order) values (2101,21,101,1);
insert into DPA_PA_TOC_TEXT_BLOCK(pa_toc_text_block_id,promote_action_version_id,toc_text_block_id,sort_order) values (2102,21,201,2);

commit;


