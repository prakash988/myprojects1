package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAreaEO}
 * </p>
 * <p>
 * Description: Sales area EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesAreaEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE, unique = true)
	private BCcDataId salesAreaId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_NULLABLE, length = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_LENGTH)
	private String salesAreaCode;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE, length = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_LENGTH)
	private String salesAreaName;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	private BCcRegionEO region;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_KAM_SALES_AREA_NULLABLE)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_KAM_SALES_AREA_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_KAM_SALES_AREA_NULLABLE)
	private boolean isKamSalesArea;

	@OneToMany(mappedBy = BCcgEntityMetadata.ZIP_SALES_AREA_EO.SALES_AREA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcZipSalesAreaEO> zipSalesAreaCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSalesAreaEO}
	 */
	public BCcSalesAreaEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalesAreaId();
	}

	/**
	 * @return the salesAreaId
	 */
	public BCcDataId getSalesAreaId() {
		return salesAreaId;
	}

	@Override
	public BCcDataId getItemId() {
		return getSalesAreaId();
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the salesAreaCode
	 */
	public String getSalesAreaCode() {
		return salesAreaCode;
	}

	@Override
	public String getItemCode() {
		return getSalesAreaCode();
	}

	/**
	 * @param aSalesAreaCode the salesAreaCode to set
	 */
	public void setSalesAreaCode(String aSalesAreaCode) {
		salesAreaCode = aSalesAreaCode;
	}

	/**
	 * @return the salesAreaName
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	@Override
	public String getItemName() {
		return getSalesAreaName();
	}

	/**
	 * @param aSalesAreaName the salesAreaName to set
	 */
	public void setSalesAreaName(String aSalesAreaName) {
		salesAreaName = aSalesAreaName;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @param aRegion the region to set
	 */
	public void setRegion(BCcRegionEO aRegion) {
		region = aRegion;
	}

	/**
	 * @return the isKamSalesArea
	 */
	public boolean isKamSalesArea() {
		return isKamSalesArea;
	}

	/**
	 * @param aIsKamSalesArea the isKamSalesArea to set
	 */
	public void setKamSalesArea(boolean aIsKamSalesArea) {
		isKamSalesArea = aIsKamSalesArea;
	}

	/**
	 * @return the zipSalesAreaCollection
	 */
	public Collection<BCcZipSalesAreaEO> getZipSalesAreaCollection() {
		return zipSalesAreaCollection;
	}

}
