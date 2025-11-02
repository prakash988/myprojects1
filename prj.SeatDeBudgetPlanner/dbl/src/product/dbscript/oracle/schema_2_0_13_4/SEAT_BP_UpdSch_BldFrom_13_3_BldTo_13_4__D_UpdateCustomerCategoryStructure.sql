declare
    start_date   varchar(19);
    end_date     varchar(19);


    procedure update_customer_category(
        a_cc_code IN nvarchar2,
        a_valid_since IN nvarchar2,
        a_valid_until IN nvarchar2) is
    begin
        update LCU_CC_STRUCTURE_ITEM
        set VALID_SINCE = to_date(a_valid_since, 'yyyy-mm-dd hh24:mi:ss'),
            VALID_UNTIL = to_date(a_valid_until, 'yyyy-mm-dd hh24:mi:ss')
        where CC_STRUCTURE_ID = 14000
          and CUSTOMER_CATEGORY_ID = (select cc.CUSTOMER_CATEGORY_ID from V_CUSTOMER_CATEGORY_STRUCTURE cc where cc.CC_STRUCTURE_ID = 14000 and cc.CUSTOMER_CATEGORY_CODE = a_cc_code);
    end;
begin
    start_date := '1900-01-01 00:00:00';
    end_date := '2099-12-31 23:59:59';

    update_customer_category('PRIVAT', start_date, end_date);
    update_customer_category('FSPRIVAT', '2011-10-12 00:00:00', '2021-06-08 23:59:59');
    update_customer_category('EKA_PRIVAT', '2021-08-05 00:00:00', end_date);
    update_customer_category('SA8100', start_date, end_date);
    update_customer_category('SA3000', start_date, end_date);
    update_customer_category('SA7000', start_date, end_date);
    update_customer_category('SA1000', '2021-08-01 00:00:00', end_date);
    update_customer_category('EKA_SA8100', '2021-08-05 00:00:00', end_date);
    update_customer_category('EKA_SA3000', '2021-08-05 00:00:00', end_date);
    update_customer_category('EKA_SA7000', '2021-08-05 00:00:00', end_date);
    update_customer_category('EKA_SA1000', '2021-08-05 00:00:00', end_date);
    update_customer_category('SERVICEP', '2010-01-01 00:00:00', end_date);
    update_customer_category('DEMOCAR', start_date, end_date);
    update_customer_category('EKA_DEMOCAR', '2021-08-05 00:00:00', end_date);
    update_customer_category('GKSFDEMO', '2021-01-01 00:00:00', end_date);
    update_customer_category('MOBILP', '2021-01-01 00:00:00', end_date);
    update_customer_category('AGKTEST', '2020-01-01 00:00:00', end_date);
    update_customer_category('GKSERVICEP', '2021-01-01 00:00:00', end_date);
    update_customer_category('HDLAKTIO', '2017-01-01 00:00:00', end_date);
    update_customer_category('HDL TW', '2011-01-03 00:00:00', '2016-12-31 23:59:59');
    update_customer_category('DEMOCAR+', '2011-01-04 00:00:00', '2016-12-31 23:59:59');
    update_customer_category('EKA_AKTION', '2021-08-05 00:00:00', end_date);
    update_customer_category('HDLFLAT', '2020-01-01 00:00:00', end_date);
    update_customer_category('GKSFAKTIO', '2021-01-01 00:00:00', end_date);
    update_customer_category('EASYO', '2017-01-30 00:00:00', end_date);
    update_customer_category('GKKONZ', '2011-01-03 00:00:00', end_date);
    update_customer_category('GKSEAT', '2011-01-03 00:00:00', end_date);
    update_customer_category('GKTEST', start_date, end_date);
    update_customer_category('GKFAHRS', '2011-01-04 00:00:00', end_date);
    update_customer_category('GKTAXI', '2011-01-04 00:00:00', end_date);
    update_customer_category('GKPFLEGE', '2011-01-04 00:00:00', end_date);
    update_customer_category('GKBEHOER', '2011-01-04 00:00:00', end_date);
    update_customer_category('GKKIRCHE', '2011-01-04 00:00:00', end_date);
    update_customer_category('GKDIPLOM', '2017-01-01 00:00:00', end_date);
    update_customer_category('GKRETTUN', '2017-01-01 00:00:00', end_date);
    update_customer_category('GK9000', start_date, end_date);
    update_customer_category('EKA_GK9000', '2021-08-05 00:00:00', end_date);
    update_customer_category('GKSFTEST', '2016-02-16 00:00:00', end_date);
    update_customer_category('413550', start_date, '2019-12-31 23:59:59');
    update_customer_category('413520', start_date, '2019-12-31 23:59:59');
    update_customer_category('413460', start_date, '2019-12-31 23:59:59');
    update_customer_category('413600', start_date, '2019-12-31 23:59:59');
    update_customer_category('413540', start_date, '2019-12-31 23:59:59');
    update_customer_category('413510', start_date, '2019-08-22 23:59:59');
    update_customer_category('413490', start_date, '2019-08-22 23:59:59');
    update_customer_category('413470', start_date, '2019-08-22 23:59:59');
    update_customer_category('413440', start_date, '2019-08-22 23:59:59');
    update_customer_category('413420', start_date, '2019-08-22 23:59:59');
    update_customer_category('494250', '2014-11-03 00:00:00', '2014-11-10 23:59:59');
    update_customer_category('AGKKONZERN', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKFAHRSCHULE', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKTAXI', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKPFLEGE', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKBEHOERDE', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKDIPLOMAT', '2020-01-01 00:00:00', '2020-10-07 23:59:59');
    update_customer_category('AGKRETTUNG', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKEUROMOBIL', '2020-01-01 00:00:00', '2020-04-30 23:59:59');
    update_customer_category('AGKENTERPRISE', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKEUROPASERVIC', '2020-01-01 00:00:00', '2020-04-30 23:59:59');
    update_customer_category('AGKCHOICE', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKEUROPCAR', '2020-06-01 00:00:00', end_date);
    update_customer_category('AGKAVIS', '2020-01-01 00:00:00', end_date);
    update_customer_category('AGKSTAREUROPAS', '2020-05-01 00:00:00', end_date);
    update_customer_category('AGKEUROLEASING', '2020-05-01 00:00:00', end_date);
    update_customer_category('RACBBAV', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBEC', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBHZ', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBSX', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBEP', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBCC', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBES', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBVW', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBCA', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACBBFP', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBAV', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBEC', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBHZ', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBSX', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBEP', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBCC', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBES', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBVW', '2014-11-03 00:00:00', end_date);
    update_customer_category('RACOBBCA', '2014-11-03 00:00:00', end_date);
    update_customer_category('GKDIREKT', start_date, end_date);
    update_customer_category('INTERN', start_date, end_date);
    update_customer_category('INTMLHDL', '2017-04-17 00:00:00', end_date);

    commit;
end;


