/*
  Inserts the central accounts

  (c) 2034 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dsy_central_account_system_configuration (
  central_account_system_configuration_id,
  system_configuration_id,
  actor_type	
)
values (
  20101,
  201,
  'INT'	
);

insert into dsy_central_account_system_configuration (
  central_account_system_configuration_id,
  system_configuration_id,
  actor_type	
)
values (
  20102,
  201,
  'XX'	
);

insert into dsy_central_account_system_configuration (
  central_account_system_configuration_id,
  system_configuration_id,
  actor_type	
)
values (
  20201,
  202,
  'INT'	
);

insert into esy_arcad_actor(arcad_actor_id,
                            market_mandant_id,
                            rrdi_number,
                            ref_type_acteur,
                            mot_directeur,
                            nom_commercial,
                            raison_sociale,
                            date_cre_amont,
                            date_res,
                            code_marque,
                            code_pays,
                            code_pays_i,
                            ind_vn,
                            ind_vl,
                            ind_pr,
                            ind_apv,
                            ind_apvl,
                            ind_vo,
                            date_deb_vn,
                            date_fin_vn,
                            date_deb_pr,
                            date_fin_pr,
                            date_deb_apv,
                            date_fin_apv,
                            date_deb_vo,
                            date_fin_vo,
                            date_perte_vn,
                            date_perte_pr,
                            date_perte_apv,
                            date_perte_vo,
                            rue_princ,
                            lieu_princ,
                            code_postal_princ,
                            ville_princ,
                            code_pays_princ,
                            lib_pays_princ,
                            prov_princ,
                            langue_princ,
                            resp_princ,
                            email_princ,
                            tel_princ,
                            fax_princ,
                            num_siren,
                            code_fiscal,
                            tax_id)
values (
        2104,
        201,
        '000500X',
        'INT',
        'Central PEU DE',
        'Central PEU DE',
        'Central PEU DE',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        'AP',
        'DE',
        'DE',
        true,
	    false,
        true,
        true,
	    false,
        false,
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        null,
        null,
        '2099-12-31 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1901-01-01 00:00:00.000',
        'SIEMENSSTR. 10',
        null,
        '63263',
        'NEU-ISENBURG',
        'DE',
        'GERMANY',
        63,
        'DE',
        null,
        null,
        '06102/302-212',
        null,
        null,
        '0',
        null
       );

insert into esy_arcad_actor(arcad_actor_id,
                            market_mandant_id,
                            rrdi_number,
                            ref_type_acteur,
                            mot_directeur,
                            nom_commercial,
                            raison_sociale,
                            date_cre_amont,
                            date_res,
                            code_marque,
                            code_pays,
                            code_pays_i,
                            ind_vn,
                            ind_vl,
                            ind_pr,
                            ind_apv,
                            ind_apvl,
                            ind_vo,
                            date_deb_vn,
                            date_fin_vn,
                            date_deb_pr,
                            date_fin_pr,
                            date_deb_apv,
                            date_fin_apv,
                            date_deb_vo,
                            date_fin_vo,
                            date_perte_vn,
                            date_perte_pr,
                            date_perte_apv,
                            date_perte_vo,
                            rue_princ,
                            lieu_princ,
                            code_postal_princ,
                            ville_princ,
                            code_pays_princ,
                            lib_pays_princ,
                            prov_princ,
                            langue_princ,
                            resp_princ,
                            email_princ,
                            tel_princ,
                            fax_princ,
                            num_siren,
                            code_fiscal,
                            tax_id)
values (
        2204,
        202,
        '000999x',
        'XX',
        'Central CIT DE',
        'Central CIT DE',
        'Central CIT DE',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        'AC',
        'DE',
        'DE',
        true,
	    false,
        true,
        true,
	    false,
        false,
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1997-02-21 00:00:00.000',
        '2099-12-31 00:00:00.000',
        null,
        null,
        '2099-12-31 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '2099-12-31 00:00:00.000',
        '1901-01-01 00:00:00.000',
        'SIEMENSSTR. 10',
        null,
        '63263',
        'NEU-ISENBURG',
        'DE',
        'GERMANY',
        63,
        'DE',
        null,
        null,
        '06102/302-212',
        null,
        null,
        '0',
        null
       );

insert into dsy_central_account (
  central_account_id,
  market_mandant_id,
  rrdi_number,
  webdac_number,
  account_name,
  actor_type,
  city,
  zip) 
values (
  20101,
  201,
  '000500X',
  null,
  'Central PEU DE',
  'INT',
  'NEU-ISENBURG',	
  '63263'
);

insert into dsy_central_account_protocol_sales_type (
  central_account_protocol_sales_type_id,
  central_account_id,
  protocol_sales_type	
)
values (
  201011,
  20101,
  'I'	
);

commit;
