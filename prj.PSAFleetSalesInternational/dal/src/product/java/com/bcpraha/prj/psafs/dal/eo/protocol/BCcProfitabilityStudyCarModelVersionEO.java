package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyCarModelVersionEO}
 * </p>
 * <p>
 * Description: profitability study car model  version EO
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
@Table(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcProfitabilityStudyCarModelVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId profitabilityStudyCarModelVersionId;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE)
	private BCcProfitabilityStudyCarModelEO profitabilityStudyCarModel;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcExternalCarModelVersionEO externalCarModelVersion;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	private String carModelVersionCode;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_EO.PROFITABILITY_STUDY_CAR_MODEL_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyCarModelVersionOptionEO> profitabilityStudyCarModelVersionOptionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolCarModelVersionEO}
	 */
	public BCcProfitabilityStudyCarModelVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProfitabilityStudyCarModelVersionId();
	}

	/**
	 * Gets profitability study car model version id.
	 *
	 * @return the profitability study car model version id
	 */
	public BCcDataId getProfitabilityStudyCarModelVersionId() {
		return profitabilityStudyCarModelVersionId;
	}

	/**
	 * Gets profitability study car model.
	 *
	 * @return the profitability study car model
	 */
	public BCcProfitabilityStudyCarModelEO getProfitabilityStudyCarModel() {
		return profitabilityStudyCarModel;
	}

	/**
	 * Sets profitability study car model.
	 *
	 * @param aProfitabilityStudyCarModel the profitability study car model
	 */
	public void setProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModel) {
		profitabilityStudyCarModel = aProfitabilityStudyCarModel;
	}

	/**
	 * Gets external car model version.
	 *
	 * @return the external car model version
	 */
	public BCcExternalCarModelVersionEO getExternalCarModelVersion() {
		return externalCarModelVersion;
	}

	/**
	 * Sets external car model version.
	 *
	 * @param aExternalCarModelVersion the external car model version
	 */
	public void setExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersion) {
		externalCarModelVersion = aExternalCarModelVersion;
	}

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * Sets lcdv code.
	 *
	 * @param aCarModelVersionCode the lcdv code
	 */
	public void setCarModelVersionCode(String aCarModelVersionCode) {
		carModelVersionCode = aCarModelVersionCode;
	}

	/**
	 * Gets profitability study car model version option collection.
	 *
	 * @return the profitability study car model version option collection
	 */
	public Collection<BCcProfitabilityStudyCarModelVersionOptionEO> getProfitabilityStudyCarModelVersionOptionCollection() {
		return profitabilityStudyCarModelVersionOptionCollection;
	}
}
