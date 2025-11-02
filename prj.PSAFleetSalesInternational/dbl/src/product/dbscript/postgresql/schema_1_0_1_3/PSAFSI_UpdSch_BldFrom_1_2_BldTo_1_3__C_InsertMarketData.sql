/*
  Inserts "market" data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_language (language_id, language_code, language_name, iso2_code) values (82, 'DUTCH', 'Dutch', 'nl');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (83, 'NORWEGIAN', 'Norwegian', 'no');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (88, 'POLISH', 'Polish', 'pl');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (90, 'PORTUGUESE', 'Portuguese', 'pt');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (94, 'ROMANIAN', 'Romanian', 'ro');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (95, 'RUSSIAN', 'Russian', 'ru');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (102, 'SLOVAK', 'Slovak', 'sk');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (103, 'SLOVENIAN', 'Slovenian', 'sl');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (107, 'ALBANIAN', 'Albanian', 'sq');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (108, 'SERBIAN', 'Serbian', 'sr');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (112, 'SWEDISH', 'Swedish', 'sv');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (123, 'TURKISH', 'Turkish', 'tr');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (128, 'UKRAINIAN', 'Ukrainian', 'uk');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (11, 'BULGARIAN', 'Bulgarian', 'bg');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (16, 'BRETON', 'Breton', 'br');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (17, 'CATALAN', 'Catalan', 'ca');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (18, 'CORSICAN', 'Corsican', 'co');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (19, 'CZECH', 'Czech', 'cs');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (20, 'WELSH', 'Welsh', 'cy');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (21, 'DANISH', 'Danish', 'da');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (22, 'GERMAN', 'German', 'de');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (24, 'GREEK', 'Greek', 'el');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (25, 'ENGLISH', 'English', 'en');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (27, 'SPANISH', 'Spanish', 'es');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (28, 'ESTONIAN', 'Estonian', 'et');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (29, 'BASQUE', 'Basque', 'eu');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (31, 'FINNISH', 'Finnish', 'fi');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (34, 'FRENCH', 'French', 'fr');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (36, 'IRISH', 'Irish', 'ga');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (44, 'CROATIAN', 'Croatian', 'hr');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (45, 'HUNGARIAN', 'Hungarian', 'hu');
insert into lsy_language (language_id, language_code, language_name, iso2_code) values (52, 'ITALIAN', 'Italian', 'it');


insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (57, 'CZECH_REPUBLIC', 'Czech Republic', 'CZ', 'CZE');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (58, 'DENMARK', 'Denmark', 'DK', 'DNK');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (68, 'ESTONIA', 'Estonia', 'EE', 'EST');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (73, 'FINLAND', 'Finland', 'FI', 'FIN');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (74, 'FRANCE', 'France', 'FR', 'FRA');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (82, 'GERMANY', 'Germany', 'DE', 'DEU');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (98, 'HUNGARY', 'Hungary', 'HU', 'HUN');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (99, 'ICELAND', 'Iceland', 'IS', 'ISL');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (104, 'IRELAND', 'Ireland', 'IE', 'IRL');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (118, 'LATVIA', 'Latvia', 'LV', 'LVA');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (125, 'LUXEMBOURG', 'Luxembourg', 'LU', 'LUX');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (161, 'NORWAY', 'Norway', 'NO', 'NOR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (178, 'RUSSIAN_FEDERATION', 'Russian Federation', 'RU', 'RUS');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (33, 'BULGARIA', 'Bulgaria', 'BG', 'BGR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (54, 'CROATIA', 'Croatia', 'HR', 'HRV');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (106, 'ITALY', 'Italy', 'IT', 'ITA');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (133, 'MALTA', 'Malta', 'MT', 'MLT');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (173, 'PORTUGAL', 'Portugal', 'PT', 'PRT');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (184, 'SAN_MARINO', 'San Marino', 'SM', 'SMR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (123, 'LIECHTENSTEIN', 'Liechtenstein', 'LI', 'LIE');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (172, 'POLAND', 'Poland', 'PL', 'POL');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (192, 'SLOVENIA', 'Slovenia', 'SI', 'SVN');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (197, 'SPAIN', 'Spain', 'ES', 'ESP');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (151, 'NETHERLANDS', 'Netherlands', 'NL', 'NLD');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (177, 'ROMANIA', 'Romania', 'RO', 'ROU');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (191, 'SLOVAKIA', 'Slovakia', 'SK', 'SVK');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (205, 'SWEDEN', 'Sweden', 'SE', 'SWE');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (206, 'SWITZERLAND', 'Switzerland', 'CH', 'CHE');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (217, 'TURKEY', 'Turkey', 'TR', 'TUR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (222, 'UKRAINE', 'Ukraine', 'UA', 'UKR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (224, 'UNITED_KINGDOM', 'United Kingdom', 'GB', 'GBR');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (230, 'VATICAN_CITY_STATE__HOLY_SEE', 'Vatican City State  Holy See', 'VA', 'VAT');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (238, 'YUGOSLAVIA', 'Yugoslavia', 'YU', 'YUG');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (27, 'BOSNIA_AND_HERZEGOWINA', 'Bosnia And Herzegowina', 'BA', 'BIH');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (85, 'GREECE', 'Greece', 'GR', 'GRC');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (2, 'ALBANIA', 'Albania', 'AL', 'ALB');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (5, 'ANDORRA', 'Andorra', 'AD', 'AND');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (14, 'AUSTRIA', 'Austria', 'AT', 'AUT');
insert into lsy_country (country_id, country_code, country_name, iso2_code, iso3_code) values (21, 'BELGIUM', 'Belgium', 'BE', 'BEL');

insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (1, 'EURO', 'Euro', '€', null, 'EUR');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (2, 'US_DOLLAR', 'US dollar', '$', null, 'USD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (4, 'JAPANESE_YEN', 'Japanese yen', 'JPY', null, 'JPY');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (5, 'CYPRUS_POUND', 'Cyprus pound', 'CYP', null, 'CYP');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (6, 'CZECH_KORUNA', 'Czech koruna', 'CZK', null, 'CZK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (7, 'DANISH_KRONE', 'Danish krone', 'DKK', null, 'DKK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (8, 'ESTONIAN_KROON', 'Estonian kroon', 'EEK', null, 'EEK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (9, 'POUND_STERLING', 'Pound sterling', '£', null, 'GBP');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (10, 'HUNGARIAN_FORINT', 'Hungarian forint', 'HUF', null, 'HUF');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (11, 'LITHUANIAN_LITAS', 'Lithuanian litas', 'LTL', null, 'LTL');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (12, 'LATVIAN_LATS', 'Latvian lats', 'LVL', null, 'LVL');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (13, 'MALTESE_LIRA', 'Maltese lira', 'MTL', null, 'MTL');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (14, 'POLISH_ZLOTY', 'Polish zloty', 'PLN', null, 'PLN');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (15, 'SWEDISH_KRONA', 'Swedish krona', 'SEK', null, 'SEK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (16, 'SLOVENIAN_TOLAR', 'Slovenian tolar', 'SIT', null, 'SIT');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (17, 'SLOVAK_KORUNA', 'Slovak koruna', 'SKK', null, 'SKK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (18, 'SWISS_FRANC', 'Swiss franc', 'CHF', null, 'CHF');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (19, 'ICELANDIC_KRONA', 'Icelandic krona', 'ISK', null, 'ISK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (20, 'NORWEGIAN_KRONE', 'Norwegian krone', 'NOK', null, 'NOK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (21, 'BULGARIAN_LEV', 'Bulgarian lev', 'BGN', null, 'BGN');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (22, 'CROATIAN_KUNA', 'Croatian kuna', 'HRK', null, 'HRK');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (23, 'ROMANIAN_LEU', 'Romanian leu', 'ROL', null, 'ROL');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (24, 'RUSSIAN_ROUBLE', 'Russian rouble', 'RUB', null, 'RUB');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (25, 'NEW_TURKISH_LIRA', 'New Turkish lira', 'TRY', null, 'TRY');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (26, 'AUSTRALIAN_DOLLAR', 'Australian dollar', 'AUD', null, 'AUD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (27, 'CANADIAN_DOLLAR', 'Canadian dollar', 'CAD', null, 'CAD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (28, 'CHINESE_YUAN_RENMINBI', 'Chinese yuan renminbi', 'CNY', null, 'CNY');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (29, 'HONG_KONG_DOLLAR', 'Hong Kong dollar', 'HKD', null, 'HKD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (30, 'INDONESIAN_RUPIAH', 'Indonesian rupiah', 'IDR', null, 'IDR');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (31, 'SOUTH_KOREAN_WON', 'South Korean won', 'KRW', null, 'KRW');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (32, 'MALAYSIAN_RINGGIT', 'Malaysian ringgit', 'MYR', null, 'MYR');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (33, 'NEW_ZEALAND_DOLLAR', 'New Zealand dollar', 'NZD', null, 'NZD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (34, 'PHILIPPINE_PESO', 'Philippine peso', 'PHP', null, 'PHP');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (35, 'SINGAPORE_DOLLAR', 'Singapore dollar', 'SGD', null, 'SGD');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (36, 'THAI_BAHT', 'Thai baht', 'THB', null, 'THB');
insert into lsy_currency (currency_id, currency_code, currency_name, currency_symbol, iso2_code, iso3_code) values (37, 'SOUTH_AFRICAN_RAND', 'South African rand', 'ZAR', null, 'ZAR');


insert into lsy_market (
	market_id,
	market_code,
	market_name,
	is_international_market,
	preferred_language_id,
	currency_id
)
values (
	1,
	'INT',
	'International',
	true,
	25,
	1
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
select 
  10 + mandant_id,
  1,
  mandant_id
from lsy_mandant;


insert into lsy_market (
	market_id,
	market_code,
	market_name,
	is_international_market,
	preferred_language_id,
	currency_id
)
values (
	2,
	'GERMANY',
	'Germany',
	false,
	22,
	1
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
select 
  20 + mandant_id,
  2,
  mandant_id
from lsy_mandant;


insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	21,
	2,
	82
);


commit;
