package com.bcpraha.prj.sdbp.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalNadinActionDefinitionEO}
 * </p>
 * <p>
 * Description: External NADIN action definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.4.2020 13:57
 */
@Entity
@Table(name = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalNadinActionDefinitionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE, unique = true)
	private BCcDataId nadinActionDefinitionId;

	@Nullable(BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_CODE_NULLABLE, length = BCcgMetadata.ESR_NADIN_ACTION_DEF_ENTITY.NADIN_ACTION_CODE_LENGTH)
	private String nadinActionCode;

	/**
	 * Constructs {@link BCcExternalNadinActionDefinitionEO}
	 */
	public BCcExternalNadinActionDefinitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getNadinActionDefinitionId();
	}

	/**
	 * @return nadin action definition id
	 */
	public BCcDataId getNadinActionDefinitionId() {
		return nadinActionDefinitionId;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the nadinActionCode
	 */
	public String getNadinActionCode() {
		return nadinActionCode;
	}

	/**
	 * @param aNadinActionCode the nadinActionCode
	 */
	public void setNadinActionCode(String aNadinActionCode) {
		nadinActionCode = aNadinActionCode;
	}
}
