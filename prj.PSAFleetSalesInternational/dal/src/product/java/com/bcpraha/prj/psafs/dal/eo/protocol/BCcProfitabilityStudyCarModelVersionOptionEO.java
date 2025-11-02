package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelVersionOptionEO}
 * </p>
 * <p>
 * Description: profitability study car model version option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.02.2022 9:26
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcProfitabilityStudyCarModelVersionOptionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId profitabilityStudyCarModelVersionOptionId;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcProfitabilityStudyCarModelVersionEO profitabilityStudyCarModelVersion;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcExternalCarModelOptionEO externalCarModelOption;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	private String carModelOptionCode;

	/**
	 * Constructs {@link BCcProtocolCarModelVersionEO}
	 */
	public BCcProfitabilityStudyCarModelVersionOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProfitabilityStudyCarModelVersionOptionId();
	}

	/**
	 * Gets profitability study car model version option id.
	 *
	 * @return the profitability study car model version option id
	 */
	public BCcDataId getProfitabilityStudyCarModelVersionOptionId() {
		return profitabilityStudyCarModelVersionOptionId;
	}

	/**
	 * Gets profitability study car model version.
	 *
	 * @return the profitability study car model version
	 */
	public BCcProfitabilityStudyCarModelVersionEO getProfitabilityStudyCarModelVersion() {
		return profitabilityStudyCarModelVersion;
	}

	/**
	 * Sets profitability study car model version.
	 *
	 * @param aProfitabilityStudyCarModelVersion the profitability study car model version
	 */
	public void setProfitabilityStudyCarModelVersion(BCcProfitabilityStudyCarModelVersionEO aProfitabilityStudyCarModelVersion) {
		profitabilityStudyCarModelVersion = aProfitabilityStudyCarModelVersion;
	}

	/**
	 * Gets external car model option.
	 *
	 * @return the external car model option
	 */
	public BCcExternalCarModelOptionEO getExternalCarModelOption() {
		return externalCarModelOption;
	}

	/**
	 * Sets external car model option.
	 *
	 * @param aExternalCarModelOption the external car model option
	 */
	public void setExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOption) {
		externalCarModelOption = aExternalCarModelOption;
	}

	/**
	 * Gets car model option code.
	 *
	 * @return the car model option code
	 */
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * Sets car model option code.
	 *
	 * @param aCarModelOptionCode the car model option code
	 */
	public void setCarModelOptionCode(String aCarModelOptionCode) {
		carModelOptionCode = aCarModelOptionCode;
	}
}
