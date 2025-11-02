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
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcRegionEO}
 * </p>
 * <p>
 * Description: Region EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 27.2.2013 19:29:58
 * @version $Rev: 100 $
 */

@Entity
@Table(name = BCcgMetadata.LSY_REGION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME)
})
public class BCcRegionEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_NULLABLE, unique = true)
	private BCcDataId regionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_REGION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_REGION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.LSY_REGION_ENTITY.REGION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_REGION_ENTITY.REGION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.REGION_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.REGION_CODE_NULLABLE, length = BCcgMetadata.LSY_REGION_ENTITY.REGION_CODE_LENGTH)
	private String regionCode;

	@Nullable(BCcgMetadata.LSY_REGION_ENTITY.REGION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_REGION_ENTITY.REGION_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.REGION_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.REGION_NAME_NULLABLE, length = BCcgMetadata.LSY_REGION_ENTITY.REGION_NAME_LENGTH)
	private String regionName;

	@Nullable(BCcgMetadata.LSY_REGION_ENTITY.IS_DEALER_REGION_NULLABLE)
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.IS_DEALER_REGION_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.IS_DEALER_REGION_NULLABLE)
	private boolean isDealerRegion;
	
	/**
	 * Constructs {@link BCcRegionEO}
	 */
	public BCcRegionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getRegionId();
	}

	/**
	 * @return the regionId
	 */
	public BCcDataId getRegionId() {
		return regionId;
	}

	@Override
	public BCcDataId getItemId() {
		return getRegionId();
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
	 * @return the regionCode
	 */
	public String getRegionCode() {
		return regionCode;
	}

	@Override
	public String getItemCode() {
		return getRegionCode();
	}
	
	/**
	 * @param aRegionCode the regionCode to set
	 */
	public void setRegionCode(String aRegionCode) {
		regionCode = aRegionCode;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	@Override
	public String getItemName() {
		return getRegionName();
	}
	
	/**
	 * @param aRegionName the regionName to set
	 */
	public void setRegionName(String aRegionName) {
		regionName = aRegionName;
	}

	/**
	 * @return the isDealerRegion
	 */
	public boolean isDealerRegion() {
		return isDealerRegion;
	}

	/**
	 * @param aIsDealerRegion the isDealerRegion to set
	 */
	public void setDealerRegion(boolean aIsDealerRegion) {
		isDealerRegion = aIsDealerRegion;
	}

	
}
