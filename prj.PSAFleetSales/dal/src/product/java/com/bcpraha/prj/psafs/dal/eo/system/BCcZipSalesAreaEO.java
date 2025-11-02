package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcZipSalesAreaEO}
 * </p>
 * <p>
 * Description: Zip sales area EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 10.2.2016 14:28:58
 * @version $Rev: 1842 $
 */

@Entity
@Table(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SEQUENCE_NAME)
})
public class BCcZipSalesAreaEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_SALES_AREA_ID_NULLABLE, unique = true)
	private BCcDataId zipSalesAreaId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_RULE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_RULE_LENGTH)
	@Column(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_RULE_FIELD_NAME, nullable = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_RULE_NULLABLE, length = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.ZIP_RULE_LENGTH)
	private String zipRule;

	@Nullable(BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LSY_ZIP_SALES_AREA_ENTITY.INCLUDED_NULLABLE)
	private boolean included;

	/**
	 * Constructs {@link BCcZipSalesAreaEO}
	 */
	public BCcZipSalesAreaEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getZipSalesAreaId();
	}

	/**
	 * @return the zipSalesAreaId
	 */
	public BCcDataId getZipSalesAreaId() {
		return zipSalesAreaId;
	}

	/**
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * @param aSalesArea the salesArea to set
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * @return the zipRule
	 */
	public String getZipRule() {
		return zipRule;
	}

	/**
	 * @param aZipRule the zipRule to set
	 */
	public void setZipRule(String aZipRule) {
		zipRule = aZipRule;
	}

	/**
	 * @return the included
	 */
	public boolean isIncluded() {
		return included;
	}

	/**
	 * @param aIncluded the included to set
	 */
	public void setIncluded(boolean aIncluded) {
		included = aIncluded;
	}

}
