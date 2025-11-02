CREATE PROCEDURE dbo.generateNextId (
	@TableName VARCHAR(100)
	,@Value BIGINT OUTPUT
	)
AS
BEGIN
	SELECT @Value = sequence_value
	FROM dsy_table_sequence
	WHERE sequence_name = 's_' + @TableName;

	UPDATE dsy_table_sequence
	SET sequence_value = @Value + 1
	WHERE sequence_name = 's_' + @TableName;
END
GO

CREATE PROCEDURE dbo.copyCustomerPersonInterest (@SourceCustomerPersonId BIGINT, @CustomerPersonId BIGINT)
AS
BEGIN
	DECLARE @CustomerInterestCode NVARCHAR(30);
	DECLARE @CustomerInterestType CHAR(1);
	DECLARE @MandantId BIGINT;
	DECLARE @OtherMandantId BIGINT;
	DECLARE @CustomerInterestId BIGINT;

	DECLARE customer__person_interest_data CURSOR LOCAL
	FOR
	SELECT ci.customer_interest_code
		,cig.customer_interest_type
		,cig.mandant_id
	FROM dbo.dcu_customer_person_interest cpi
	JOIN dbo.lcu_customer_interest AS ci ON cpi.customer_person_interest_id = ci.customer_interest_id
	JOIN dbo.lcu_customer_interest_group AS cig ON ci.customer_interest_group_id = cig.customer_interest_group_id
	WHERE cpi.customer_person_id = @SourceCustomerPersonId

	OPEN customer__person_interest_data;

	FETCH NEXT
	FROM customer__person_interest_data
	INTO @CustomerInterestCode
		,@CustomerInterestType
		,@MandantId;

	WHILE @@FETCH_STATUS = 0
	BEGIN
		IF @MandantId = 1
			SET @OtherMandantId = 2
		ELSE
			SET @OtherMandantId = 1

		FETCH NEXT
		FROM customer__person_interest_data
		INTO @CustomerInterestCode
			,@CustomerInterestType
			,@MandantId;

		SELECT @CustomerInterestId = nci.customer_interest_id
		FROM dbo.lcu_customer_interest AS nci
		JOIN dbo.lcu_customer_interest_group AS ncig ON nci.customer_interest_group_id = ncig.customer_interest_group_id
		WHERE ncig.mandant_id = @OtherMandantId
			AND ncig.customer_interest_type = @CustomerInterestType
			AND nci.customer_interest_code = @CustomerInterestCode
			AND nci.active = 1

		IF (@CustomerInterestId IS NOT NULL)
		BEGIN
			DECLARE @NecustomerPersonInterestId BIGINT;

			EXECUTE dbo.generateNextId 'dcu_customer_person_interest'
				,@NecustomerPersonInterestId OUTPUT;

			INSERT INTO dcu_customer_person_interest (
				customer_person_interest_id
				,customer_person_id
				,customer_interest_id
				)
			VALUES (
				@NecustomerPersonInterestId
				,@CustomerPersonId
				,@CustomerInterestId
				);
		END
	END

	CLOSE customer__person_interest_data;

	DEALLOCATE customer__person_interest_data;
END
GO

CREATE PROCEDURE dbo.copyCustomerPerson (
	@PeuCustomerId BIGINT
	,@CitCustomerId BIGINT
	)
AS
BEGIN
	DECLARE @SourceCustomerPersonId BIGINT;
	DECLARE @FirstName NVARCHAR(30);
	DECLARE @LastName NVARCHAR(50);
	DECLARE @Street NVARCHAR(50);
	DECLARE @StreetNumber NVARCHAR(20);
	DECLARE @City NVARCHAR(50);
	DECLARE @Zip NVARCHAR(20);
	DECLARE @BusinessPhone NVARCHAR(20);
	DECLARE @PrivatePhone NVARCHAR(20);
	DECLARE @Mobile NVARCHAR(20);
	DECLARE @Email NVARCHAR(100);
	DECLARE @IsMain BIT;
	DECLARE @Title NVARCHAR(50);
	DECLARE @Birthday DATE;
	DECLARE @Comment NVARCHAR(max);
	DECLARE @JobName NVARCHAR(100);
	DECLARE @IsDriver BIT;
	DECLARE @Fax NVARCHAR(20);
	DECLARE @Active BIT;
	DECLARE @NoEmailReason CHAR(1);
	DECLARE @EmailSupportType CHAR(1);
	DECLARE @LastConsentToPersonalDataProcessingId BIGINT;
	DECLARE @ConsentGiven BIT;
	DECLARE @ConsentChangedBy BIGINT;
	DECLARE @ConsentChangedAt DATETIME;
	DECLARE @PhoneNotAllowed BIT;
	DECLARE @MobileNotAllowed BIT;
	DECLARE @PostNotAllowed BIT;
	DECLARE @EmailNotAllowed BIT;
	DECLARE @UndeliverableAddress BIT;
	DECLARE @MarketResearchNotAllowed BIT;
	DECLARE @IncorrectAddress BIT;
	DECLARE @CustomerPersonDeceased BIT;

	DECLARE person_data CURSOR LOCAL
	FOR
	SELECT cp.customer_person_id
		,cp.first_name
		,cp.last_name
		,cp.street
		,cp.street_number
		,cp.city
		,cp.zip
		,cp.business_phone
		,cp.private_phone
		,cp.mobile
		,cp.email
		,cp.is_main
		,cp.title
		,cp.birthday
		,cp.comment
		,cp.job_name
		,cp.is_driver
		,cp.fax
		,cp.active
		,cp.no_email_reason
		,cp.email_support_type
		,dp.consent_to_personal_data_processing_id
		,dp.consent_given
		,dp.consent_changed_by
		,dp.consent_changed_at
		,dp.phone_not_allowed
		,dp.mobile_not_allowed
		,dp.post_not_allowed
		,dp.email_not_allowed
		,dp.undeliverable_address
		,dp.market_research_not_allowed
		,dp.incorrect_address
		,dp.customer_person_deceased
	FROM dbo.dcu_customer_person cp
	LEFT JOIN dbo.dcu_consent_to_personal_data_processing AS dp ON dp.consent_to_personal_data_processing_id = cp.last_consent_to_personal_data_processing_id
	WHERE cp.customer_id = @PeuCustomerId
		AND NOT EXISTS (
			SELECT op.customer_person_id
			FROM dbo.dcu_customer_person op
			WHERE op.customer_id = @CitCustomerId
				AND op.first_name = @FirstName
				AND op.last_name = @LastName
			);

	OPEN person_data;

	FETCH NEXT
	FROM person_data
	INTO @SourceCustomerPersonId
		,@FirstName
		,@LastName
		,@Street
		,@StreetNumber
		,@City
		,@Zip
		,@BusinessPhone
		,@PrivatePhone
		,@Mobile
		,@Email
		,@IsMain
		,@Title
		,@Birthday
		,@Comment
		,@JobName
		,@IsDriver
		,@Fax
		,@Active
		,@NoEmailReason
		,@EmailSupportType
		,@LastConsentToPersonalDataProcessingId
		,@ConsentGiven
		,@ConsentChangedBy
		,@ConsentChangedAt
		,@PhoneNotAllowed
		,@MobileNotAllowed
		,@PostNotAllowed
		,@EmailNotAllowed
		,@UndeliverableAddress
		,@MarketResearchNotAllowed
		,@IncorrectAddress
		,@CustomerPersonDeceased;

	WHILE @@FETCH_STATUS = 0
	BEGIN
		DECLARE @newCustomerPersonId BIGINT;
		DECLARE @newConsentToPersonalDataProcessingId BIGINT;

		EXECUTE dbo.generateNextId 'dcu_customer_person'
			,@newCustomerPersonId OUTPUT;

		IF (@LastConsentToPersonalDataProcessingId IS NOT NULL)
		BEGIN
			EXECUTE dbo.generateNextId 'dcu_consent_to_personal_data_processing'
				,@newConsentToPersonalDataProcessingId OUTPUT;

			INSERT INTO dbo.dcu_consent_to_personal_data_processing (
				consent_to_personal_data_processing_id
				,consent_given
				,consent_changed_by
				,consent_changed_at
				,phone_not_allowed
				,mobile_not_allowed
				,post_not_allowed
				,email_not_allowed
				,undeliverable_address
				,market_research_not_allowed
				,incorrect_address
				,customer_person_deceased
				)
			VALUES (
				@newConsentToPersonalDataProcessingId
				,@ConsentGiven
				,@ConsentChangedBy
				,@ConsentChangedAt
				,@PhoneNotAllowed
				,@MobileNotAllowed
				,@PostNotAllowed
				,@EmailNotAllowed
				,@UndeliverableAddress
				,@MarketResearchNotAllowed
				,@IncorrectAddress
				,@CustomerPersonDeceased
				);
		END;

		INSERT INTO dbo.dcu_customer_person (
			customer_person_id
			,first_name
			,last_name
			,street
			,street_number
			,city
			,zip
			,business_phone
			,private_phone
			,mobile
			,email
			,is_main
			,title
			,birthday
			,comment
			,job_name
			,is_driver
			,fax
			,active
			,no_email_reason
			,email_support_type
			,last_consent_to_personal_data_processing_id
			)
		VALUES (
			@newCustomerPersonId
			,@FirstName
			,@LastName
			,@Street
			,@StreetNumber
			,@City
			,@Zip
			,@BusinessPhone
			,@PrivatePhone
			,@Mobile
			,@Email
			,@IsMain
			,@Title
			,@Birthday
			,@Comment
			,@JobName
			,@IsDriver
			,@Fax
			,@Active
			,@NoEmailReason
			,@EmailSupportType
			,@newConsentToPersonalDataProcessingId
			);

		EXECUTE dbo.copyCustomerPersonInterest @SourceCustomerPersonId, @newCustomerPersonId

		FETCH NEXT
		FROM person_data
		INTO @SourceCustomerPersonId
			,@FirstName
			,@LastName
			,@Street
			,@StreetNumber
			,@City
			,@Zip
			,@BusinessPhone
			,@PrivatePhone
			,@Mobile
			,@Email
			,@IsMain
			,@Title
			,@Birthday
			,@Comment
			,@JobName
			,@IsDriver
			,@Fax
			,@Active
			,@NoEmailReason
			,@EmailSupportType
			,@ConsentGiven
			,@ConsentChangedBy
			,@ConsentChangedAt
			,@PhoneNotAllowed
			,@MobileNotAllowed
			,@PostNotAllowed
			,@EmailNotAllowed
			,@UndeliverableAddress
			,@MarketResearchNotAllowed
			,@IncorrectAddress
			,@CustomerPersonDeceased
			,@newConsentToPersonalDataProcessingId
	END

	CLOSE person_data;

	DEALLOCATE person_data;
END;
GO

BEGIN TRANSACTION

DECLARE @PeuCustomerId BIGINT;
DECLARE @CitCustomerId BIGINT;

/* PEU ->CIT */
DECLARE customer_data CURSOR LOCAL
FOR
SELECT peu_customer.customer_id AS peu_customer_id
	,cit_customer.customer_id AS cit_customer_id
FROM dbo.dcu_customer peu_customer
/* PEU customer data */
JOIN dbo.dcu_customer_mandant_group AS mg ON mg.peugeot_customer_id = peu_customer.customer_id
JOIN dbo.dcu_contract AS peu_contract ON peu_contract.contract_id = peu_customer.last_contract_id
JOIN dbo.dcu_contract_history AS peu_history ON peu_history.contract_history_id = peu_contract.last_contract_history_id
/* CIT customer data */
JOIN dbo.dcu_customer AS cit_customer ON mg.citroen_customer_id = cit_customer.customer_id
JOIN dbo.dcu_contract AS cit_contract ON cit_contract.contract_id = cit_customer.last_contract_id
JOIN dbo.dcu_contract_history AS cit_history ON cit_history.contract_history_id = cit_contract.last_contract_history_id
WHERE peu_history.contract_type_id = 3
	AND cit_history.contract_type_id = 114

OPEN customer_data;

FETCH NEXT
FROM customer_data
INTO @PeuCustomerId
	,@CitCustomerId;

WHILE @@FETCH_STATUS = 0
BEGIN
	EXECUTE dbo.copyCustomerPerson @PeuCustomerId
		,@CitCustomerId

	FETCH NEXT
	FROM customer_data
	INTO @PeuCustomerId
		,@CitCustomerId;
END

CLOSE customer_data;

DEALLOCATE customer_data;

/* CIT-> PEU */
DECLARE customer_data CURSOR LOCAL
FOR
SELECT peu_customer.customer_id AS peu_customer_id
	,cit_customer.customer_id AS cit_customer_id
FROM dbo.dcu_customer cit_customer
/* CIT customer data */
JOIN dbo.dcu_customer_mandant_group AS mg ON mg.citroen_customer_id = cit_customer.customer_id
JOIN dbo.dcu_contract AS cit_contract ON cit_contract.contract_id = cit_customer.last_contract_id
JOIN dbo.dcu_contract_history AS cit_history ON cit_history.contract_history_id = cit_contract.last_contract_history_id
/* CIT customer data */
JOIN dbo.dcu_customer AS peu_customer ON mg.peugeot_customer_id = peu_customer.customer_id
JOIN dbo.dcu_contract AS peu_contract ON peu_contract.contract_id = peu_customer.last_contract_id
JOIN dbo.dcu_contract_history AS peu_history ON peu_history.contract_history_id = peu_contract.last_contract_history_id
WHERE peu_history.contract_type_id = 3
	AND cit_history.contract_type_id = 114

OPEN customer_data;

FETCH NEXT
FROM customer_data
INTO @PeuCustomerId
	,@CitCustomerId;

WHILE @@FETCH_STATUS = 0
BEGIN
	EXECUTE dbo.copyCustomerPerson @CitCustomerId
		,@PeuCustomerId

	FETCH NEXT
	FROM customer_data
	INTO @PeuCustomerId
		,@CitCustomerId;
END

CLOSE customer_data;

DEALLOCATE customer_data;

/* Type 2 PEU->CIT */
DECLARE customer_data CURSOR LOCAL
FOR
SELECT peu_customer.customer_id AS peu_customer_id
	,cit_customer.customer_id AS cit_customer_id
FROM dbo.dcu_customer peu_customer
/* PEU customer data */
JOIN dbo.dcu_customer_mandant_group AS mg ON mg.peugeot_customer_id = peu_customer.customer_id
JOIN dbo.dcu_contract AS peu_contract ON peu_contract.contract_id = peu_customer.last_contract_id
JOIN dbo.dcu_contract_history AS peu_history ON peu_history.contract_history_id = peu_contract.last_contract_history_id
/* CIT customer data */
JOIN dbo.dcu_customer AS cit_customer ON mg.citroen_customer_id = cit_customer.customer_id
JOIN dbo.dcu_contract AS cit_contract ON cit_contract.contract_id = cit_customer.last_contract_id
JOIN dbo.dcu_contract_history AS cit_history ON cit_history.contract_history_id = cit_contract.last_contract_history_id
WHERE (
		peu_history.contract_type_id = 4
		OR peu_history.contract_type_id = 5
		)
	AND cit_history.contract_type_id = 108

OPEN customer_data;

FETCH NEXT
FROM customer_data
INTO @PeuCustomerId
	,@CitCustomerId;

WHILE @@FETCH_STATUS = 0
BEGIN
	EXECUTE dbo.copyCustomerPerson @PeuCustomerId
		,@CitCustomerId

	FETCH NEXT
	FROM customer_data
	INTO @PeuCustomerId
		,@CitCustomerId;
END

CLOSE customer_data;

DEALLOCATE customer_data;

/* Type 2 CIT->PEU */
DECLARE customer_data CURSOR LOCAL
FOR
SELECT peu_customer.customer_id AS peu_customer_id
	,cit_customer.customer_id AS cit_customer_id
FROM dbo.dcu_customer cit_customer
/* CIT customer data */
JOIN dbo.dcu_customer_mandant_group AS mg ON mg.citroen_customer_id = cit_customer.customer_id
JOIN dbo.dcu_contract AS cit_contract ON cit_contract.contract_id = cit_customer.last_contract_id
JOIN dbo.dcu_contract_history AS cit_history ON cit_history.contract_history_id = cit_contract.last_contract_history_id
/* CIT customer data */
JOIN dbo.dcu_customer AS peu_customer ON mg.peugeot_customer_id = peu_customer.customer_id
JOIN dbo.dcu_contract AS peu_contract ON peu_contract.contract_id = peu_customer.last_contract_id
JOIN dbo.dcu_contract_history AS peu_history ON peu_history.contract_history_id = peu_contract.last_contract_history_id
WHERE (
		peu_history.contract_type_id = 4
		OR peu_history.contract_type_id = 5
		)
	AND cit_history.contract_type_id = 108

OPEN customer_data;

FETCH NEXT
FROM customer_data
INTO @PeuCustomerId
	,@CitCustomerId;

WHILE @@FETCH_STATUS = 0
BEGIN
	EXECUTE dbo.copyCustomerPerson @CitCustomerId
		,@PeuCustomerId

	FETCH NEXT
	FROM customer_data
	INTO @PeuCustomerId
		,@CitCustomerId;
END

CLOSE customer_data;

DEALLOCATE customer_data;

ROLLBACK;

DROP PROCEDURE dbo.generateNextId;

DROP PROCEDURE dbo.copyCustomerPerson;

DROP PROCEDURE dbo.copyCustomerPersonInterest;
