package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUpeEO}
 * </p>
 * <p>
 * Description: UPE EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.06.2020 11:27
 */
@Entity
@Table(name = BCcgMetadata.LPL_UPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPL_UPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPL_UPE_ENTITY.SEQUENCE_NAME)
})
public class BCcUpeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPL_UPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPL_UPE_ENTITY.UPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPL_UPE_ENTITY.UPE_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ENTITY.UPE_ID_NULLABLE, unique = true)
	private BCcDataId upeId;

	@Nullable(BCcgMetadata.LPL_UPE_ENTITY.UPE_CC_CONTEXT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_UPE_ENTITY.UPE_CC_CONTEXT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_UPE_ENTITY.UPE_CC_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ENTITY.UPE_CC_CONTEXT_ID_NULLABLE)
	private BCcUpeCustomerCategoryContextEO upeCustomerCategoryContext;

	@Nullable(BCcgMetadata.LPL_UPE_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	@Type(type = BCcPlanningInstrumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPL_UPE_ENTITY.PLANNING_INSTRUMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE, length = BCcgMetadata.LPL_UPE_ENTITY.PLANNING_INSTRUMENT_TYPE_LENGTH)
	private BCnPlanningInstrumentType planningInstrumentType;

	@Nullable(BCcgMetadata.LPL_UPE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LPL_UPE_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ENTITY.DESCRIPTION_NULLABLE)
	@Lob
	private String description;

	/**
	 * Constructs {@link BCcUpeEO}
	 */
	public BCcUpeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getUpeId();
	}

	/**
	 * @return the identifier of the upe
	 */
	public BCcDataId getUpeId() {
		return upeId;
	}

	/**
	 * @return upe customer category context
	 */
	public BCcUpeCustomerCategoryContextEO getUpeCustomerCategoryContext() {
		return upeCustomerCategoryContext;
	}

	/**
	 * @param aUpeCustomerCategoryContext upe customer category context
	 */
	public void setUpeCustomerCategoryContext(BCcUpeCustomerCategoryContextEO aUpeCustomerCategoryContext) {
		upeCustomerCategoryContext = aUpeCustomerCategoryContext;
	}

	/**
	 * @return planning instrument type
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	/**
	 * @param aPlanningInstrumentType planning instrument type
	 */
	public void setPlanningInstrumentType(BCnPlanningInstrumentType aPlanningInstrumentType) {
		planningInstrumentType = aPlanningInstrumentType;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}
}
