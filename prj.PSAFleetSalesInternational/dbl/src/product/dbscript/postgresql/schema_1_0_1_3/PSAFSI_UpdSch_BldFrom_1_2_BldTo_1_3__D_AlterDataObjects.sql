/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer_selection DROP CONSTRAINT rel_dcu_customer_selection_1;
DROP INDEX idx_dcu_customer_selection_1;
ALTER TABLE dcu_customer_selection DROP CONSTRAINT ak_dcu_customer_selection_1;

ALTER TABLE dcu_customer_business_number_sequence DROP CONSTRAINT rel_dcu_customer_business_number_sequence_1;
DROP INDEX uidx_dcu_customer_business_number_sequence_1;

ALTER TABLE lsy_financing_provider DROP CONSTRAINT rel_lsy_financing_provider_1;
DROP INDEX idx_lsy_financing_provider_1;
ALTER TABLE lsy_financing_provider DROP CONSTRAINT ak_lsy_financing_provider_1;

ALTER TABLE lca_vehicle_segment DROP CONSTRAINT rel_lca_vehicle_segment_1;
DROP INDEX idx_lca_vehicle_segment_1;
ALTER TABLE lca_vehicle_segment DROP CONSTRAINT ak_lca_vehicle_segment_1;
ALTER TABLE lca_vehicle_segment DROP CONSTRAINT ak_lca_vehicle_segment_2;

ALTER TABLE lcu_customer_branch_group DROP CONSTRAINT rel_lcu_customer_branch_group_1;
DROP INDEX idx_lcu_customer_branch_group_1;
ALTER TABLE lcu_customer_branch_group DROP CONSTRAINT ak_lcu_customer_branch_group_1;


ALTER TABLE lcu_customer_classification DROP CONSTRAINT rel_lcu_customer_classification_1;
DROP INDEX idx_lcu_customer_classification_1;
ALTER TABLE lcu_customer_classification DROP CONSTRAINT ak_lcu_customer_classification_1;

ALTER TABLE lcu_customer_origin_group DROP CONSTRAINT rel_lcu_customer_origin_group_1;
DROP INDEX idx_lcu_customer_origin_group_1;
ALTER TABLE lcu_customer_origin_group DROP CONSTRAINT ak_lcu_customer_origin_group_1;

ALTER TABLE lcu_customer_interest_group DROP CONSTRAINT rel_lcu_customer_interest_group_1;
DROP INDEX idx_lcu_customer_interest_group_1;
ALTER TABLE lcu_customer_interest_group DROP CONSTRAINT ak_lcu_customer_interest_group_1;

ALTER TABLE dsy_user_role DROP CONSTRAINT ak_dsy_user_role_1;


ALTER TABLE dsy_user DROP COLUMN contact_documentation_max_days;
ALTER TABLE dsy_user ADD preferred_language_id Integer;
CREATE INDEX idx_dsy_user_1 ON dsy_user (preferred_language_id);


ALTER TABLE dsy_user_role ADD market_id Integer;

begin transaction;

update dsy_user_role
set market_id = 2;

commit;

ALTER TABLE dsy_user_role ALTER COLUMN market_id SET NOT NULL;
CREATE INDEX idx_dsy_user_role_4 ON dsy_user_role (market_id);
ALTER TABLE dsy_user_role ADD CONSTRAINT ak_dsy_user_role_1 UNIQUE (user_id, user_role_def_id, mandant_id, market_id);


ALTER TABLE dcu_customer ADD market_id Integer;

begin transaction;

update dcu_customer
set market_id = 2,
    customer_classification_id = (select newcc.customer_classification_id from lcu_customer_classification cc
								                                                join lcu_customer_classification newcc on (newcc.mandant_id = 3 and newcc.customer_classification_code = cc.customer_classification_code)
								  where cc.customer_classification_id = dcu_customer.customer_classification_id),
    customer_origin_id = (select newco.customer_origin_id from lcu_customer_origin co
								                                join lcu_customer_origin newco on (newco.customer_origin_group_id in (201, 202, 203) and newco.customer_origin_code = co.customer_origin_code)
								  where co.customer_origin_id = dcu_customer.customer_origin_id),
    customer_branch_id = (select newcb.customer_branch_id from lcu_customer_branch cb
								                                join lcu_customer_branch newcb on (newcb.customer_branch_group_id = 1 and newcb.customer_branch_id = cb.customer_branch_id % 1000)
								  where cb.customer_branch_id = dcu_customer.customer_branch_id),
    financing_provider_id = (select newfp.financing_provider_id from lsy_financing_provider fp
						                                              join lsy_financing_provider newfp on (newfp.mandant_id = 1 and newfp.financing_provider_id = fp.financing_provider_id % 1000)
								  where fp.financing_provider_id = dcu_customer.financing_provider_id);

update dca_car_bonus_application
set financing_provider_id = (select newfp.financing_provider_id from lsy_financing_provider fp
						                                              join lsy_financing_provider newfp on (newfp.mandant_id = 1 and newfp.financing_provider_id = fp.financing_provider_id % 1000)
								  where fp.financing_provider_id = dca_car_bonus_application.financing_provider_id);

delete from dcu_customer_customer_interest
where (select newci.customer_interest_id from lcu_customer_interest ci
								                                    join lcu_customer_interest newci on (newci.customer_interest_group_id in (201, 202, 203, 251) and newci.customer_interest_code = ci.customer_interest_code)
								  where ci.customer_interest_id = dcu_customer_customer_interest.customer_interest_id) is null;

update dcu_customer_customer_interest
set customer_interest_id = (select newci.customer_interest_id from lcu_customer_interest ci
								                                    join lcu_customer_interest newci on (newci.customer_interest_group_id in (201, 202, 203, 251) and newci.customer_interest_code = ci.customer_interest_code)
								  where ci.customer_interest_id = dcu_customer_customer_interest.customer_interest_id);

delete from dcu_customer_person_interest
where customer_interest_id >= 1000000;

update dcu_customer_person_interest
set customer_interest_id = (select newci.customer_interest_id from lcu_customer_interest ci
								                                    join lcu_customer_interest newci on (newci.customer_interest_group_id in (201, 202, 203, 251) and newci.customer_interest_code = ci.customer_interest_code)
								  where ci.customer_interest_id = dcu_customer_person_interest.customer_interest_id);

update dcu_customer_vehicle_segment
set vehicle_segment_id = (select newvs.vehicle_segment_id from lca_vehicle_segment vs
								                                join lca_vehicle_segment newvs on (newvs.mandant_id = 1 and newvs.vehicle_segment_id = vs.vehicle_segment_id % 100)
								  where vs.vehicle_segment_id = dcu_customer_vehicle_segment.vehicle_segment_id);


delete from lcu_customer_classification
where mandant_id <> 3;

update lcu_customer_classification
set mandant_id = 2
where mandant_id = 3;


delete from lcu_customer_origin
where not (customer_origin_group_id in (201, 202, 203));

delete from lcu_customer_origin_group
where not (customer_origin_group_id in (201, 202, 203));

update lcu_customer_origin_group
set mandant_id = 2
where customer_origin_group_id in (201, 202, 203);


delete from lcu_customer_branch
where customer_branch_group_id <> 1;

delete from lcu_customer_branch_group
where customer_branch_group_id <> 1;

update lcu_customer_branch_group
set mandant_id = 2
where customer_branch_group_id = 1;


delete from lsy_financing_provider
where mandant_id <> 1;

update lsy_financing_provider
set mandant_id = 2
where mandant_id = 1;


delete from lcu_customer_interest
where not customer_interest_group_id in (201, 202, 203, 251);

delete from lcu_customer_interest_group
where not customer_interest_group_id in (201, 202, 203, 251);

update lcu_customer_interest_group
set mandant_id = 2
where customer_interest_group_id in (201, 202, 203, 251);


delete from dcu_customer_business_number_sequence
where mandant_id <> 2;


delete from lca_vehicle_segment
where mandant_id <> 1;

update lca_vehicle_segment
set mandant_id = 2
where mandant_id = 1;

commit;


ALTER TABLE dcu_customer ALTER COLUMN market_id SET NOT NULL;
CREATE INDEX idx_dcu_customer_17 ON dcu_customer (market_id);


ALTER TABLE lcu_customer_origin_group RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lcu_customer_origin_group_1 ON lcu_customer_origin_group (market_id);
ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT ak_lcu_customer_origin_group_1 UNIQUE (market_id,customer_origin_group_code);

ALTER TABLE lcu_customer_interest_group RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lcu_customer_interest_group_1 ON lcu_customer_interest_group (market_id);
ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT ak_lcu_customer_interest_group_1 UNIQUE (market_id,customer_interest_group_code);

ALTER TABLE lcu_customer_classification RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lcu_customer_classification_1 ON lcu_customer_classification (market_id);
ALTER TABLE lcu_customer_classification ADD CONSTRAINT ak_lcu_customer_classification_1 UNIQUE (market_id,customer_classification_code);

ALTER TABLE lcu_customer_branch_group RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lcu_customer_branch_group_1 ON lcu_customer_branch_group (market_id);
ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT ak_lcu_customer_branch_group_1 UNIQUE (market_id,customer_branch_group_code);

ALTER TABLE lsy_financing_provider RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lsy_financing_provider_1 ON lsy_financing_provider (market_id);
ALTER TABLE lsy_financing_provider ADD CONSTRAINT ak_lsy_financing_provider_1 UNIQUE (market_id,financing_provider_context,financing_provider_name);

ALTER TABLE lca_vehicle_segment RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_lca_vehicle_segment_1 ON lca_vehicle_segment (market_id);
ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_1 UNIQUE (market_id,vehicle_segment_code);
ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_2 UNIQUE (market_id,sort_order);

ALTER TABLE dcu_customer_business_number_sequence RENAME COLUMN mandant_id TO market_id;
CREATE UNIQUE INDEX uidx_dcu_customer_business_number_sequence_1 ON dcu_customer_business_number_sequence (market_id);


ALTER TABLE dsy_user_session ADD market_id Integer;

begin transaction;

update dsy_user_session
set market_id = 2;

commit;

ALTER TABLE dsy_user_session ALTER COLUMN market_id SET NOT NULL;
ALTER TABLE dsy_user_session ALTER COLUMN mandant_id DROP NOT NULL;

CREATE INDEX idx_dsy_user_session_5 ON dsy_user_session (market_id);


ALTER TABLE dcu_customer_selection RENAME COLUMN mandant_id TO market_id;
CREATE INDEX idx_dcu_customer_selection_1 ON dcu_customer_selection (market_id);

begin transaction;

update dcu_customer_selection
set customer_selection_name = market_id || '_' || customer_selection_name, market_id = 2;

commit;

ALTER TABLE dcu_customer_selection ADD CONSTRAINT ak_dcu_customer_selection_1 UNIQUE (market_id,customer_selection_name);


ALTER TABLE dsy_user ADD CONSTRAINT rel_dsy_user_1 FOREIGN KEY (preferred_language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_4 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_5 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_17 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dcu_customer_business_number_sequence ADD CONSTRAINT rel_dcu_customer_business_number_sequence_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lcu_customer_classification ADD CONSTRAINT rel_lcu_customer_classification_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT rel_lcu_customer_origin_group_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT rel_lcu_customer_branch_group_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT rel_lcu_customer_interest_group_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE dcu_customer_selection ADD CONSTRAINT rel_dcu_customer_selection_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lca_vehicle_segment ADD CONSTRAINT rel_lca_vehicle_segment_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
ALTER TABLE lsy_financing_provider ADD CONSTRAINT rel_lsy_financing_provider_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
