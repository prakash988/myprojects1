package com.bcpraha.prj.psafs.dal.eo.car;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractAdvertisingSubsidyTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationAdvertisingSubsidyExportEO}
 * </p>
 * <p>
 * Description: Car bonus application advertising subsidy export EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 19.10.2015 14:40:58
 * @version $Rev: 133 $
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationAdvertisingSubsidyExportEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationAdvertisingSubsidyExportId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	@Type(type = BCcCustomerContractAdvertisingSubsidyTypeEnumUserType.PATH)
	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_TYPE_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_TYPE_LENGTH)
	private BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	private BigDecimal advertisingSubsidy;

	/**
	 * Constructs {@link BCcCarBonusApplicationAdvertisingSubsidyExportEO}
	 */
	public BCcCarBonusApplicationAdvertisingSubsidyExportEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationAdvertisingSubsidyExportId();
	}

	/**
	 * @return the carBonusApplicationAdvertisingSubsidyExportId
	 */
	public BCcDataId getCarBonusApplicationAdvertisingSubsidyExportId() {
		return carBonusApplicationAdvertisingSubsidyExportId;
	}

	/**
	 * @return the carBonusApplication
	 */
	public BCcCarBonusApplicationEO getCarBonusApplication() {
		return carBonusApplication;
	}

	/**
	 * @param aCarBonusApplication the carBonusApplication to set
	 */
	public void setCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplication) {
		carBonusApplication = aCarBonusApplication;
	}

	/**
	 * @return the externalSystemLog
	 */
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * @param aExternalSystemLog the externalSystemLog to set
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}

	/**
	 * @return the advertisingSubsidyType
	 */
	public BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType() {
		return advertisingSubsidyType;
	}

	/**
	 * @param aAdvertisingSubsidyType the advertisingSubsidyType to set
	 */
	public void setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType aAdvertisingSubsidyType) {
		advertisingSubsidyType = aAdvertisingSubsidyType;
	}

	/**
	 * @return the advertisingSubsidy
	 */
	public BigDecimal getAdvertisingSubsidy() {
		return advertisingSubsidy;
	}

	/**
	 * @param aAdvertisingSubsidy the advertisingSubsidy to set
	 */
	public void setAdvertisingSubsidy(BigDecimal aAdvertisingSubsidy) {
		advertisingSubsidy = aAdvertisingSubsidy;
	}

}
