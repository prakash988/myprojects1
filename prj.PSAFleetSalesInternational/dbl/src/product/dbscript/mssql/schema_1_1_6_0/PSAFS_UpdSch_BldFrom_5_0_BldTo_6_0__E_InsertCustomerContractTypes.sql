/* 
  Inserts new customer contract types  

  (c) 2017 Baader Computer, Šimon Kohout 

*/ 
BEGIN TRANSACTION 

go 

/* BK RA "G" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (26, 
             1, 
             '26', 
             'BK RA "G"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1267, 
             26, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1268, 
             26, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1269, 
             26, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1270, 
             26, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1271, 
             26, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1272, 
             26, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1273, 
             26, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1274, 
             26, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1275, 
             26, 
             12); 

/* BK RA "G+1" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (27, 
             1, 
             '27', 
             'BK RA "G+1"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1276, 
             27, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1277, 
             27, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1278, 
             27, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1279, 
             27, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1280, 
             27, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1281, 
             27, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1282, 
             27, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1283, 
             27, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1284, 
             27, 
             12); 

/* BK RA "G+2 */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (28, 
             1, 
             '28', 
             'BK RA "G+2"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1285, 
             28, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1286, 
             28, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1287, 
             28, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1288, 
             28, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1289, 
             28, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1290, 
             28, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1291, 
             28, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1292, 
             28, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1293, 
             28, 
             12); 

/* BK RA "G+3" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (29, 
             1, 
             '29', 
             'BK RA "G+3"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1294, 
             29, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1295, 
             29, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1296, 
             29, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1297, 
             29, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1298, 
             29, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1299, 
             29, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1300, 
             29, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1301, 
             29, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1302, 
             29, 
             12); 

/* BK RA "G+4" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (30, 
             1, 
             '30', 
             'BK RA "G+4"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1303, 
             30, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1304, 
             30, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1305, 
             30, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1306, 
             30, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1307, 
             30, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1308, 
             30, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1309, 
             30, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1310, 
             30, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1311, 
             30, 
             12); 

/* Verband "A" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (31, 
             1, 
             '31', 
             'Verband "A"', 
             'A', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1312, 
             31, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1313, 
             31, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1314, 
             31, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1315, 
             31, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1316, 
             31, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1317, 
             31, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1318, 
             31, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1319, 
             31, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1320, 
             31, 
             12); 

/* Verband "A+1" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (32, 
             1, 
             '32', 
             'Verband "A+1"', 
             'A', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1321, 
             32, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1322, 
             32, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1323, 
             32, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1324, 
             32, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1325, 
             32, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1326, 
             32, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1327, 
             32, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1328, 
             32, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1329, 
             32, 
             12); 

/* Verband "A+2 */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (33, 
             1, 
             '33', 
             'Verband "A+2"', 
             'A', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1330, 
             33, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1331, 
             33, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1332, 
             33, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1333, 
             33, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1334, 
             33, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1335, 
             33, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1336, 
             33, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1337, 
             33, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1338, 
             33, 
             12); 

/* Verband "A+3 */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (34, 
             1, 
             '34', 
             'Verband "A+3"', 
             'A', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1339, 
             34, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1340, 
             34, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1341, 
             34, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1342, 
             34, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1343, 
             34, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1344, 
             34, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1345, 
             34, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1346, 
             34, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1347, 
             34, 
             12); 

/* Verband "A+4 */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (35, 
             1, 
             '35', 
             'Verband "A+4"', 
             'A', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1348, 
             35, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1349, 
             35, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1350, 
             35, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1351, 
             35, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1352, 
             35, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1353, 
             35, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1354, 
             35, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1355, 
             35, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1356, 
             35, 
             12); 

/* EU Vertrag "G+3" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (36, 
             1, 
             '36', 
             'EU Vertrag "G+3"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1357, 
             36, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1358, 
             36, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1359, 
             36, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1360, 
             36, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1361, 
             36, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1362, 
             36, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1363, 
             36, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1364, 
             36, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1365, 
             36, 
             12); 

/* EU Vertrag "G+4" */ 
INSERT INTO lcu_contract_type 
            (contract_type_id, 
             contract_type_group_id, 
             contract_type_code, 
             contract_type_name, 
             contract_usage_type, 
             for_mandant_customer, 
             for_non_mandant_customer, 
             active, 
             action_code_supported, 
             action_bonus_supported, 
             contract_bonus_type) 
VALUES      (37, 
             1, 
             '37', 
             'EU Vertrag "G+4"', 
             'G', 
             1, 
             0, 
             1, 
             0, 
             0, 
             'D'); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1366, 
             37, 
             1); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1367, 
             37, 
             2); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1368, 
             37, 
             3); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1369, 
             37, 
             4); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1370, 
             37, 
             5); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1371, 
             37, 
             6); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1372, 
             37, 
             7); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1373, 
             37, 
             11); 

INSERT INTO lcu_contract_type_user_role 
            (contract_type_user_role_id, 
             contract_type_id, 
             user_role_def_id) 
VALUES      (1374, 
             37, 
             12); 

COMMIT
go 