/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_external_system_log_item DROP COLUMN is_total_data_context;


ALTER TABLE dsy_task_hazelcast_queue_item DROP CONSTRAINT rel_dsy_task_hazelcast_queue_item_1;

DROP INDEX idx_dsy_task_hazelcast_queue_item_1;

