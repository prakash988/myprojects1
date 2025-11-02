-- Created by Martin Jurcik, Baader Computer, 2024
BEGIN TRANSACTION;

-- clear
DELETE FROM dsy_task_executor;

-- insert user session
INSERT INTO dsy_user_session(user_session_id,user_id,mandant_id,user_role_def_id,dealer_id,login_date,last_activity_at,logout_date,create_date,create_user_id,change_date,change_user_id,market_id)
VALUES (1,1,null,1,null,'2024-02-28 09:28:00.000','2024-02-28 09:31:00.000',null,'2024-02-28 09:28:00.000',null,null,null,2);

-- task in state CREATED
INSERT INTO dsy_task(task_id,task_type_code,task_state,task_executor_id,user_session_id,encoded_parameters,created_at,scheduled_at,started_at,performed_at,task_result,create_date,create_user_id,change_date,change_user_id)
VALUES(1,'DUMMY','C',null,1,E'\\xfc2051756172746572506f756e64657257697468436865657365496e4672616e6365','2024-02-28 09:30:00.000',null,null,null,null,'2024-02-28 09:30:00.000', 1,null,null);

-- task executor
INSERT INTO dsy_task_executor(task_executor_id,last_checkin_at,create_date,create_user_id,change_date,change_user_id)
VALUES (1,'2024-02-27 09:30:00.000','2024-02-26 09:30:00.000',1,null,null);

-- Outdated task executor and a task in state IN_PROCESS connected to the executor
INSERT INTO dsy_task_executor(task_executor_id,last_checkin_at,create_date,create_user_id,change_date,change_user_id)
VALUES (2,'2024-02-27 09:30:00.000','2024-02-26 09:30:00.000',1,null,null);

INSERT INTO dsy_task(task_id,task_type_code,task_state,task_executor_id,user_session_id,encoded_parameters,created_at,scheduled_at,started_at,performed_at,task_result,create_date,create_user_id,change_date,change_user_id)
VALUES(2,'DUMMY','R',2,1,E'\\xfc2051756172746572506f756e64657257697468436865657365496e4672616e6365','2024-02-28 09:30:00.000','2024-02-28 09:35:00.000','2024-02-28 09:40:00.000',null,null,'2024-02-28 09:30:00.000',1,null,null);

COMMIT;

