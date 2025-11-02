package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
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
 * @version $Rev: 100 $
 * @date 27.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_REGION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME)
})
public class BCcRegionEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_REGION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.REGION_ID_NULLABLE, unique = true)
	private BCcDataId regionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_REGION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_REGION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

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
	private boolean dealerRegion;

	@Nullable(BCcgMetadata.LSY_REGION_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@Nullable(BCcgMetadata.LSY_REGION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_REGION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LSY_REGION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_REGION_EO.REGION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalRegionEO> externalRegionCollection = new ArrayList<>();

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

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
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
	 * @return the dealerRegion
	 */
	public boolean isDealerRegion() {
		return dealerRegion;
	}

	/**
	 * @param aDealerRegion the dealerRegion
	 */
	public void setDealerRegion(boolean aDealerRegion) {
		dealerRegion = aDealerRegion;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the externalRegionCollection
	 */
	public Collection<BCcExternalRegionEO> getExternalRegionCollection() {
		return externalRegionCollection;
	}
}
