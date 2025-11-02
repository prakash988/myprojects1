/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer ADD external_slave_customer_document_id Int NULL
go

CREATE INDEX idx_dcu_customer_15 ON dcu_customer (external_slave_customer_document_id)
go



ALTER FUNCTION resolveCustomerRelationType (@aCustomerId bigint)
RETURNS char(1)
begin
  declare
    @locMasterCustomerId bigint,
    @locExternalSlaveCustomerDocumentId bigint,
    @locCustomerCount int;
    
  select @locMasterCustomerId = master_customer_id, 
         @locExternalSlaveCustomerDocumentId = external_slave_customer_document_id
  from dcu_customer 
  where customer_id = @aCustomerId;
  
  if (@locMasterCustomerId is not null) begin
    return 'S';
  end;

  select @locCustomerCount = count(customer_id) from dcu_customer where master_customer_id = @aCustomerId;
  if ((@locCustomerCount > 0) or (@locExternalSlaveCustomerDocumentId is not null)) begin
    return 'M';
  end;
  
  return 'N';
end;

go


ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_15 FOREIGN KEY (external_slave_customer_document_id) REFERENCES dre_document (document_id)
go