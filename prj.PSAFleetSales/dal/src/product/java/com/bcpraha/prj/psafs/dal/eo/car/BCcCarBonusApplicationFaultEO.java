package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationFaultTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationFaultEO}
 * </p>
 * <p>
 * Description: Car bonus application fault EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 14.3.2019 21:02:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationFaultEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_FAULT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_FAULT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_FAULT_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationFaultId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.APPLICATION_FAULT_TYPE_NULLABLE)
	@Type(type = BCcCarBonusApplicationFaultTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.APPLICATION_FAULT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY.APPLICATION_FAULT_TYPE_NULLABLE)
	private BCnCarBonusApplicationFaultType applicationFaultType;

	/**
	 * Constructs {@link BCcCarBonusApplicationFaultEO}
	 */
	public BCcCarBonusApplicationFaultEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationFaultId();
	}

	/**
	 * @return the carBonusApplicationFaultId
	 */
	public BCcDataId getCarBonusApplicationFaultId() {
		return carBonusApplicationFaultId;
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
	 * @return the applicationFaultType
	 */
	public BCnCarBonusApplicationFaultType getApplicationFaultType() {
		return applicationFaultType;
	}

	/**
	 * @param aApplicationFaultType the applicationFaultType
	 */
	public void setApplicationFaultType(BCnCarBonusApplicationFaultType aApplicationFaultType) {
		applicationFaultType = aApplicationFaultType;
	}
}
