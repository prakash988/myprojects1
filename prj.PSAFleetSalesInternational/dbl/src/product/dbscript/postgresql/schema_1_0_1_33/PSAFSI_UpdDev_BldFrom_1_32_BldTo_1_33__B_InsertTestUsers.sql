
begin transaction;

-- SUPERVISOR_READONLY
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (21,
        'WIENER',
        'Rudolf',
        'Wiener',
        'rudolf.wiener@psa.de',
        true, true,
        'WIENER',
        'WIENER'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (210,
        21,
        2,
        null,
        2
       );

-- INTERNATIONAL_BACK_OFFICE
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (22,
        'ODELIA',
        'Odelia',
        'Spitz',
        'odelia.spitz@psa.de',
        true, true,
        'ODELIA',
        'ODELIA'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (220,
        22,
        21,
        null,
        1
       );
	   

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  220,
  220,
  2	
);

-- INTERNATIONAL_POA
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (23,
        'PETERS',
        'Erma',
        'Peters',
        'erma.peters@psa.de',
        true, true,
        'PETERS',
        'PETERS'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (230,
        23,
        22,
        null,
        1
       );

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  230,
  230,
  2	
);

-- INTERNATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (24,
        'SACHS',
        'Jurian',
        'Sachs',
        'jurian.sachs@psa.de',
        true, true,
        'SACHS',
        'SACHS'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (240,
        24,
        23,
        null,
        1
       );

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  240,
  240,
  2	
);

-- INTERNATIONAL_KEY_ACCOUNT_MANAGER
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (25,
        'HAHN',
        'Rike',
        'Hahn',
        'rike.hahn@psa.de',
        true, true,
        'HAHN',
        'HAHN'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (250,
        25,
        24,
        null,
        1
       );
	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  250,
  250,
  2	
);	   

-- INTERNATIONAL_MARKETING
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (26,
        'WALTZ',
        'Hermann',
        'Waltz',
        'hermann.waltz@psa.de',
        true, true,
        'WALTZ',
        'WALTZ'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (260,
        26,
        25,
        null,
        1
       );

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  260,
  260,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  260,
  260,
  1	
);


insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (27,
        'FISCHER',
        'Waldemar',
        'Fischer',
        'waldemar.fischer@psa.de',
        true, true,
        'FISCHER',
        'FISCHER'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (270,
        27,
        25,
        null,
        1
       );
	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  270,
  270,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  270,
  270,
  2	
);
	   

insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (28,
        'GERVER',
        'Dieter',
        'Gerver',
        'dieter.gerver@psa.de',
        true, true,
        'GERVER',
        'GERVER'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (280,
        28,
        25,
        null,
        1
       );
	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  280,
  280,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  280,
  280,
  3	
);
	   

-- INTERNATIONAL_READ_ONLY
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (29,
        'VOGEL',
        'Hella',
        'Vogel',
        'hella.vogel@psa.de',
        true, true,
        'VOGEL',
        'VOGEL'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (290,
        29,
        26,
        null,
        1
       );
	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  290,
  290,
  2	
);
	   

-- NATIONAL_POA
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (30,
        'BECKER',
        'Elizabeth',
        'Becker',
        'elizabeth.becker@psa.de',
        true, true,
        'BECKER',
        'BECKER'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (300,
        30,
        18,
        null,
        1
       );

insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  300,
  300,
  2	
);


-- NATIONAL_MARKETING
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (31,
        'GANTZMANN',
        'Aksel',
        'Gantzmann',
        'aksel.gantzman@psa.de',
        true, true,
        'GANTZMANN',
        'GANTZMANN'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (310,
        31,
        7,
        null,
        2
       );

	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  310,
  310,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  310,
  310,
  1	
);


insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (32,
        'KRANZ',
        'Stephan',
        'Kranz',
        'stephan.kranz@psa.de',
        true, true,
        'KRANZ',
        'KRANZ'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (320,
        32,
        7,
        null,
        2
       );

	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  320,
  320,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  320,
  320,
  1	
);
	   


insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (33,
        'KIEFER',
        'Herrick',
        'Kiefer',
        'herrick.kiefer@psa.de',
        true, true,
        'KIEFER',
        'KIEFER'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (330,
        33,
        7,
        null,
        2
       );

	   
insert into dsy_user_role_market_restriction (
  user_role_market_restriction_id,
  user_role_id,
  market_id	
)
values (
  330,
  330,
  2	
);

insert into dsy_user_role_market_mandant_restriction (
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id	
)
values (
  330,
  330,
  3	
);


-- WS_SDH
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (35,
        'WS_SDH',
        'SDH',
        'Webservice',
        'ws.sdh@psa.de',
        false, true,
        'WS_SDH',
        'WS_SDH'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (350,
        35,
        28,
        null,
        2
       );

-- WS_C1ST
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (36,
        'WS_C1ST',
        'C1ST',
        'Webservice',
        'ws.c1st@psa.de',
        false, true,
        'WS_C1ST',
        'WS_C1ST'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (360,
        36,
        29,
        null,
        2
       );

-- WS_CONTRIB_RENTABILITY
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (37,
        'WS_CONTRIB_RENTABILITY',
        'ContribRentability',
        'Webservice',
        'ws.contrib.rentability@psa.de',
        false, true,
        'WS_CONTRIB_RENTABILITY',
        'WS_CONTRIB_RENTABILITY'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (370,
        37,
        30,
        null,
        2
       );

-- WS_CONTRIB_COMMERCIAL
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (38,
        'WS_CONTRIB_COMMERCIAL',
        'ContribCommercial',
        'Webservice',
        'ws.contrib.commercial@psa.de',
        false, true,
        'WS_CONTRIB_COMMERCIAL',
        'WS_CONTRIB_COMMERCIAL'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (380,
        38,
        31,
        null,
        2
       );

-- WS_CONTRIB_PROTOCOL_INFO
insert into dsy_user (user_id,
                      username,
                      first_name,
                      last_name,
                      email,
                      visible,
                      active,
                      user_ident,
                      user_code)
VALUES (39,
        'WS_CONTRIB_PROTOCOL_INFO',
        'ContribProtocolInfo',
        'Webservice',
        'ws.contrib.protocol.info@psa.de',
        false, true,
        'WS_CONTRIB_PROTOCOL_INFO',
        'WS_CONTRIB_PROTOCOL_INFO'
       );

insert into dsy_user_role (user_role_id,
                           user_id,
                           user_role_def_id,
                           mandant_id,
                           market_id)
VALUES (390,
        39,
        32,
        null,
        2
       );


commit;
