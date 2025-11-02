package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationLogEO}
 * </p>
 * <p>
 * Description: Car bonus application log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 17.12.2015 13:36:58
 * @version $Rev: 133 $
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationLogEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_LOG_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationLogId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@Type(type = BCcDateTimeUserType.PATH)
	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.REFERENCE_DATE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.REFERENCE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.REFERENCE_DATE_NULLABLE)
	private Date referenceDate;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_LOG_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	/**
	 * Constructs {@link BCcCarBonusApplicationLogEO}
	 */
	public BCcCarBonusApplicationLogEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationLogId();
	}

	/**
	 * @return the carBonusApplicationLogId
	 */
	public BCcDataId getCarBonusApplicationLogId() {
		return carBonusApplicationLogId;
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
	 * @return the referenceDate
	 */
	public Date getReferenceDate() {
		return referenceDate;
	}

	/**
	 * @param aReferenceDate the referenceDate to set
	 */
	public void setReferenceDate(Date aReferenceDate) {
		referenceDate = aReferenceDate;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

}
